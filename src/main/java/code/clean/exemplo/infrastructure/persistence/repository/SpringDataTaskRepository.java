package code.clean.exemplo.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import code.clean.exemplo.infrastructure.persistence.entity.TaskEntity;

public interface SpringDataTaskRepository extends JpaRepository<TaskEntity, Long> {
    List<TaskEntity> findByUserId(Long userId);
    long countByUserIdAndCompletedFalse(Long userId);
    
}
