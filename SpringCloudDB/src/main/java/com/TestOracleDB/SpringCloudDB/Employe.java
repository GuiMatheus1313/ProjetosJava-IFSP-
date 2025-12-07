package com.TestOracleDB.SpringCloudDB;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.data.relational.core.mapping.Table;

@Entity
@Table(name = "Employe")
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idzin;

    private String name;

    private String job;

    private Long salary;

    private Long comission;

    public Employe() {
    }

    public Employe(Long idzin, String name, String job, Long salary, Long comission) {
        this.idzin = idzin;
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.comission = comission;
    }

    public Long getIdzin() {
        return idzin;
    }

    public void setIdzin(Long idzin) {
        this.idzin = idzin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public Long getComission() {
        return comission;
    }

    public void setComission(Long comission) {
        this.comission = comission;
    }


}
