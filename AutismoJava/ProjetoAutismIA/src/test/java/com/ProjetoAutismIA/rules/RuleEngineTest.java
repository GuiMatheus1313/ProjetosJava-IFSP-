package com.ProjetoAutismIA.rules;

import com.ProjetoAutismIA.busiObject.Rate;
import com.ProjetoAutismIA.busiObject.RateParameters;
import com.ProjetoAutismIA.fact.Participant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

public class RuleEngineTest {
    private KieContainer kieContainer;


    private RateParameters config;

    @BeforeEach
    void setup() {
        this.kieContainer = KieServices.Factory.get().getKieClasspathContainer();
        this.config = new RateParameters();
        config.setMinAge(18);
        config.setMinSalary(1200);
        config.setMaxDebtPercentage(0.40);
        config.setMinScore(550);
    }

    private Rate runRules(Participant p) {
        Rate rate = new Rate();
        KieSession ks = kieContainer.newKieSession("rulesKSession"); //Adaptação do session
        ks.setGlobal("rate", rate);
        ks.setGlobal("config", config);
        ks.insert(p);
        ks.fireAllRules();
        ks.dispose();
        return rate;
    }

    // -------------------------------------------------------
    // 1) REGRAS DE REPROVAÇÃO DIRETA
    // -------------------------------------------------------

    @Test
    void testReprovadoMenorIdade() {
        Participant p = new Participant();
        p.setAge(15);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals("Reprovado - Menor de idade", r.getCreditStatus());
        Assertions.assertEquals(0, r.getCreditRate());
    }


    @Test
    void testReprovadoSalarioBaixo() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(500);
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals("Reprovado - Salario muito baixo", r.getCreditStatus());
    }

    @Test
    void testReprovadoEndividamento() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setExistingDebt(2000); // > 40%
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals("Reprovado - Endividamento superior a 40% da renda", r.getCreditStatus());
    }

    @Test
    void testReprovadoEmprestimoMuitoAlto() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(2000);
        p.setLoanAmount(5000); // > 2x salario
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals("Reprovado - Valor do emprestimo muito alto para a renda", r.getCreditStatus());
    }

    // -------------------------------------------------------
    // 2) BASE SCORE
    // -------------------------------------------------------

    @Test
    void testReprovadoScoreBaixo() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(540);

        Rate r = runRules(p);
        Assertions.assertEquals("Reprovado - Score baixo (<550)", r.getCreditStatus());
    }

    @Test
    void testScore550to649() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(600);

        Rate r = runRules(p);
        Assertions.assertEquals("Aprovado", r.getCreditStatus());
        Assertions.assertEquals(3000 * 0.20, r.getCreditRate());
    }

    @Test
    void testScore650to749() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals("Aprovado", r.getCreditStatus());
        Assertions.assertEquals(3000 * 0.35, r.getCreditRate());
    }

    @Test
    void testScore750Plus() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(800);

        Rate r = runRules(p);
        Assertions.assertEquals("Aprovado", r.getCreditStatus());
        Assertions.assertEquals(3000 * 0.50, r.getCreditRate());
    }

    // -------------------------------------------------------
    // 3) BONUS
    // -------------------------------------------------------

    @Test
    void testClienteAntigoBonus() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);
        p.setCustomerMoreThan2Years(true);

        Rate r = runRules(p);
        Assertions.assertEquals(3000 * 0.35 * 1.25, r.getCreditRate());
    }

    @Test
    void testPriorApprovedBonus() {
        Participant p = new Participant();
        p.setAge(30);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);
        p.setPriorApprovedCredit(true);

        Rate r = runRules(p);
        Assertions.assertEquals(3000 * 0.35 * 1.05, r.getCreditRate());
    }

    // -------------------------------------------------------
    // 4) AJUSTES DE IDADE
    // -------------------------------------------------------

    @Test
    void testBonusIdade18a25() {
        Participant p = new Participant();
        p.setAge(22);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals(3000 * 0.35 * 1.20, r.getCreditRate());
    }

    @Test
    void testReducaoIdadeAcima55() {
        Participant p = new Participant();
        p.setAge(60);
        p.setAnnualSalary(3000);
        p.setCreditScore(700);

        Rate r = runRules(p);
        Assertions.assertEquals(3000 * 0.35 * 0.90, r.getCreditRate());
    }

}

