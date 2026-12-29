package com.ashish.dsa.repository;


import com.ashish.dsa.entity.DsaEntiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DsaRepository extends JpaRepository<DsaEntiry, Long> {

    List<DsaEntiry> findByTopicIgnoreCase(String topic);

    List<DsaEntiry> findByDifficulty(DsaEntiry.Difficulty difficulty);

    List<DsaEntiry> findByTopicIgnoreCaseAndDifficulty(
            String topic, DsaEntiry.Difficulty difficulty);
}
