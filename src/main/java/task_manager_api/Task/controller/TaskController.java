package task_manager_api.Task.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task_manager_api.Task.Entity.Task;
import task_manager_api.Task.Service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @PostMapping("/create-Task")
    public ResponseEntity<?>addTask( @Valid @RequestBody Task task){
        taskService.saveTask(task);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable String id
    ){

        return ResponseEntity.ok(
                taskService.taskbyid(id)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@Valid
            @PathVariable String id,
            @RequestBody Task updatedTask
    ) {

        return ResponseEntity.ok(taskService.updateTask(id, updatedTask));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable String id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok("Task deleted successfully");
    }
}
