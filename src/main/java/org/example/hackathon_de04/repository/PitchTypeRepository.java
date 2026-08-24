package org.example.hackathon_de04.repository;

import org.example.hackathon_de04.model.entity.PitchType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PitchTypeRepository extends JpaRepository<PitchType, Long> {
    List<PitchType> findAllByName(String name);
}
