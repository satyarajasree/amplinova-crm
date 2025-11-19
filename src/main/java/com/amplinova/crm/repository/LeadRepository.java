package com.amplinova.crm.repository;

import com.amplinova.crm.entity.Lead;
import com.amplinova.crm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {

    List<Lead> findByAssignedTo(User user);
}
