package com.govarzea.gestao_time.repository;

import com.govarzea.gestao_time.model.MuralAviso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MuralAvisoRepo extends JpaRepository<MuralAviso, Long> {
}
