package org.example.session10.repository;

import java.util.List;
import java.util.Optional;

import org.example.session10.entities.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByPatientId(Long patientId);

    Optional<Prescription> findByIdAndPatientId(Long id, Long patientId);
}
