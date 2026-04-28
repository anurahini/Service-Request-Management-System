package com.srms.repository;

import com.srms.model.ServiceStaff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<ServiceStaff, Long> {
}
