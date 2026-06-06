package com.github.krishantx.DistributedTaskQueue.Service;

import java.time.Instant;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.github.krishantx.DistributedTaskQueue.Enums.TaskStatus;
import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Repo.Repo;

@org.springframework.stereotype.Service
public class MainService {
    @Autowired
    private Repo repo;

    //TODO - Implement row locking mechanism
    @Transactional
    public TaskModel nextTask() {
        Optional<TaskModel> taskModel = repo.getNextPendingTask();
        if (taskModel.isEmpty())
            return null;
        taskModel.get().setStatus(TaskStatus.IN_PROGRESS);
        return taskModel.get();
    }

    public TaskModel queueTask(TaskModel taskModel) {
        taskModel.setTimestamp(Instant.now().getEpochSecond());
        int weight = 120; //seconds before priorities get increased..
        // Lower the timestamp, more the ftp
        // Higher the priority, less the ftp
        long fpt = ((weight) * (taskModel.getPriority() - 1)) - taskModel.getTimestamp(); 
        taskModel.setQueueValue(fpt);
        taskModel.setStatus(TaskStatus.QUEUED);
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