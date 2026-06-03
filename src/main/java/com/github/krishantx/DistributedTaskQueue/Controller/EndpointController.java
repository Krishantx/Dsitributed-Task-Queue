package com.github.krishantx.DistributedTaskQueue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Service.MainService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class EndpointController {
  @Autowired
  MainService service;


  @GetMapping("/nextTask")
  public ResponseEntity<?> nextTask(HttpServletRequest request) {
      TaskModel nextTask = service.nextTask();
      return ResponseEntity.status(200).body(nextTask);
  }

    @PostMapping("/queueTask")
    public ResponseEntity<?> queueTask(@RequestBody TaskModel taskModel) {
      TaskModel task = service.queueTask(taskModel);
      return ResponseEntity.status(200).body(task);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<?> status(@PathVariable int id) {
      TaskModel taskModel = service.getStatus(id);
      return ResponseEntity.status(200).body(taskModel);
    }
}
