package com.github.krishantx.DistributedTaskQueue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
  public TaskModel nextTask(HttpServletRequest request) {
      return service.nextTask();
    }

    @PostMapping("/queueTask")
    public ResponseEntity<?> queueTask(@RequestBody TaskModel taskModel) {
      // return service.queueTask(taskModel);
      return ResponseEntity.status(200).body(taskModel);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<?> status() {
      System.out.println("queryTask");
      return ResponseEntity.status(200).build();
    }
}
