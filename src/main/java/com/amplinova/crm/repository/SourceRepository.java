package com.amplinova.crm.repository;

import com.amplinova.crm.entity.Source;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SourceRepository extends JpaRepository<Source, Long> {

    boolean existsByName(String name);
}
