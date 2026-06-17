package task_manager_api.Task.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task_manager_api.Task.Entity.User;
import task_manager_api.Task.Service.TaskService;
import task_manager_api.Task.Service.UserService;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserService userService;
    @Autowired
    private TaskService taskService;
    @GetMapping("/users")
    public List<User> getalluser(){
        return userService.allUser();
    }
    @GetMapping("/tasks")
    public ResponseEntity<?> gettask(){
        return new ResponseEntity<>(taskService.getalltask(), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<?>deleteByUserid(@PathVariable String id){
        userService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PostMapping("/create-admin")
    public void saveadmin(User user){
        userService.saveadmin(user);
    }
}
