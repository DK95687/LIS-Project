
package com.lis.lisproject.service;

import com.lis.lisproject.entity.Patient;
import com.lis.lisproject.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class LisService {

    private final PatientRepository patientRepository;
    private final SecureRandom random = new SecureRandom();

    public LisService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public void saveRecord(
            Patient patient,
            String testName,
            String testStatus,
            String resultValue,
            String resultStatus) {

        patient.setTestName(testName);
        patient.setTestStatus(testStatus);
        patient.setResultValue(resultValue);
        patient.setResultStatus(resultStatus);

        Patient savedPatient = patientRepository.saveAndFlush(patient);

        savedPatient.setTestId(savedPatient.getPatientId());

        String orderId = String.format(
                "%08d",
                random.nextInt(90_000_000) + 10_000_000
        );

        savedPatient.setOrderId(orderId);

        patientRepository.save(savedPatient);
    }
}
