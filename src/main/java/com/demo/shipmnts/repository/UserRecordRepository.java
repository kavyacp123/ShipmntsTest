package com.demo.shipmnts.repository;

import com.demo.shipmnts.entity.UserRecord;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRecordRepository extends JpaRepository<UserRecord,Long> {

    boolean existsByUserId(@NonNull Long toId);
}
