package com.example.monitor.repository;

import com.example.monitor.model.ApiHealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ApiHealthRecordRepository extends JpaRepository<ApiHealthRecord, Long> {
    List<ApiHealthRecord> findByApiNameAndCheckedAtAfter(String apiName, LocalDateTime after);
    List<ApiHealthRecord> findByCheckedAtAfter(LocalDateTime after);
}
