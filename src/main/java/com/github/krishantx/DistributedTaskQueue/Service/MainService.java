package com.github.krishantx.DistributedTaskQueue.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Repo.Repo;

@org.springframework.stereotype.Service
public class MainService {
    @Autowired
    private Repo repo;

    public TaskModel nextTask() {
        TaskModel taskModel = repo.findTopByOrderByQueueValueDesc();
        return taskModel;
    }

    public TaskModel queueTask(TaskModel taskModel) {
        long fpt = (60*2) * (taskModel.getPriority() - 1) - taskModel.getTimestamp(); 
        taskModel.setQueueValue(fpt);
        repo.save(taskModel);
        return taskModel;
    }
}