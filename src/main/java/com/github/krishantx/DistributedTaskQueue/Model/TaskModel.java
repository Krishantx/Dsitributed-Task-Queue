package com.github.krishantx.DistributedTaskQueue.Model;

import com.github.krishantx.DistributedTaskQueue.Enums.TaskStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TaskModel {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int taskId;
    private String payload;
    private int priority;
    private long queueValue;
    private long timestamp;
    
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    public long getQueueValue() {
        return queueValue;
    }
    public void setQueueValue(long queueValue) {
        this.queueValue = queueValue;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    public int getTaskId() {
        return taskId;
    }
    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }
    public String getPayload() {
        return payload;
    }
    public void setPayload(String payload) {
        this.payload = payload;
    }
    public int getPriority() {
        return priority;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    
}
