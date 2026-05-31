package com.github.krishantx.DistributedTaskQueue.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Repo.Repo;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private Repo repo;
    public TaskModel nextTask() {
        TaskModel taskModel = repo.findTopByOrderByPriorityDesc();
        return taskModel;
    }
}