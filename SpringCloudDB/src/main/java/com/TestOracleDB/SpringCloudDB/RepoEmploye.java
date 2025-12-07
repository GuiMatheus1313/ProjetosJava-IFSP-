package com.TestOracleDB.SpringCloudDB;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoEmploye extends JpaRepository<Employe, Long> {
}
