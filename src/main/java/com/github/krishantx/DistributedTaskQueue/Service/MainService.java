package com.github.krishantx.DistributedTaskQueue.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Repo.Repo;

@org.springframework.stereotype.Service
public class MainService {
    @Autowired
    private Repo repo;

    //TODO - Implement row locking mechanism
    public TaskModel nextTask() {
        Optional<TaskModel> taskModel = repo.findTopByOrderByQueueValueDesc();
        if (taskModel.isEmpty())
            return null;
        return taskModel.get();
    }

    public TaskModel queueTask(TaskModel taskModel) {
        long fpt = (60*2) * (taskModel.getPriority() - 1) - taskModel.getTimestamp(); 
        taskModel.setQueueValue(fpt);
        taskModel.setStatus("QUEUED");
        repo.save(taskModel);
        return taskModel;
    }

    public TaskModel getStatus(int taskId) {
        Optional<TaskModel> taskModel = repo.findById(taskId);
        if (taskModel.isPresent()) {
            return taskModel.get();
        }
        return null;
    }
}