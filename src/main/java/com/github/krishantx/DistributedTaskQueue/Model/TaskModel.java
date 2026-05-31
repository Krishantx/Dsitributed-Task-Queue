package com.github.krishantx.DistributedTaskQueue.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TaskModel {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int taskId;
    private String payload;
    private String priority;
    private long queueValue;
    private long timestamp;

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
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    
}
