package com.github.krishantx.DistributedTaskQueue.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;

@Repository
public interface Repo extends JpaRepository<TaskModel, Integer> {
    public Optional<TaskModel> findTopByOrderByQueueValueDesc();
}
