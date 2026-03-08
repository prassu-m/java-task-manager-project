
package com.prasanna.taskmanager.controller;

import com.prasanna.taskmanager.model.Task;
import com.prasanna.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

 private final TaskService service;

 public TaskController(TaskService service) {
  this.service = service;
 }

 @GetMapping
 public List<Task> getTasks() {
  return service.getAllTasks();
 }

 @PostMapping
 public Task createTask(@RequestBody Task task) {
  return service.saveTask(task);
 }

 @DeleteMapping("/{id}")
 public void deleteTask(@PathVariable Long id) {
  service.deleteTask(id);
 }
}
