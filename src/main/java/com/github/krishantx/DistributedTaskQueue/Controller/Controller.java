package com.github.krishantx.DistributedTaskQueue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.github.krishantx.DistributedTaskQueue.Model.TaskModel;
import com.github.krishantx.DistributedTaskQueue.Service.Service;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Controller {
  @Autowired
  Service service;


  @GetMapping("/nextTask")
  public TaskModel nextTask(HttpServletRequest request) {
      System.out.println("Hello world");
      return null;
      // return service.nextTask();
    }

    @PostMapping("/queueTask")
    public ResponseEntity<?> queueTask() {
      System.out.println("queryTask");
      return ResponseEntity.status(200).build();
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<?> status() {
      System.out.println("queryTask");
      return ResponseEntity.status(200).build();
    }
}
