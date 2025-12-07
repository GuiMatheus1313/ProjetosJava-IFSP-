package com.ProjetoAutismIA.service;

import com.ProjetoAutismIA.busiObject.Rate;
import com.ProjetoAutismIA.busiObject.RateParameters;
import com.ProjetoAutismIA.fact.Participant;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DroolsService {
    @Autowired
    private KieContainer kieContainer;

    public Rate getRate(Participant applicantRequest) {
        Rate rate = new Rate();
        RateParameters parameters = new RateParameters();

        //Iniciando uma nova sessão
        KieSession kieSession = kieContainer.newKieSession();

        //Inserindo as "variaveis" globais
        kieSession.setGlobal("rate", rate); //Business Object
        kieSession.setGlobal("config", parameters); //Parameters
        kieSession.insert(applicantRequest); //Colocando o input definido do import
        kieSession.fireAllRules(); //Ativando todas as rules
        kieSession.dispose(); //Finaliza a sessão
        return rate;
    }
}
