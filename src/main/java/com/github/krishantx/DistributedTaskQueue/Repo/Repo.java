package com.github.krishantx.DistributedTaskQueue.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;

@Repository
public interface Repo extends JpaRepository<TaskModel, Integer> {
    public Optional<TaskModel> findTopByOrderByQueueValueDesc();

    @Query(value="""
            SELECT * FROM task_model
            WHERE status='IN_PROGRESS'
            ORDER by queue_value Asc
            FOR UPDATE SKIP LOCKED
            LIMIT 1
            """, nativeQuery=true)
    public Optional<TaskModel> getNextPendingTask();
}
