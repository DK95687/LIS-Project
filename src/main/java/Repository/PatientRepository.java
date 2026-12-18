
package com.lis.lisproject.repository;

import com.lis.lisproject.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {
}
