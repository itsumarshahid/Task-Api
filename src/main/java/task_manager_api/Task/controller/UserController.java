package task_manager_api.Task.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task_manager_api.Task.Entity.User;
import task_manager_api.Task.Repo.UserRepo;
import task_manager_api.Task.Service.UserService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Users")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    UserRepo userRepo;
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable String id
    ){

        return ResponseEntity.ok(
                userService.findById(id)
        );
    }
    @PostMapping("/Create-User")
    public ResponseEntity<?>addnewUser(@Valid @RequestBody User user){
        System.out.println(user.getUsername());
        userService.saveNewUser(user);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    @DeleteMapping("/{username}")
    public ResponseEntity<Void> deleteUserByUsername(@PathVariable String username){
        userService.deleteByUsername(username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping("/{id}")
public  ResponseEntity<?>deleteByUserid(@PathVariable String id){
        userService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody User updatedUser) {

        try {
            User user = userService.updateUser(id, updatedUser);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
/*https://github.com/itsumarshahid/Task-Api.git*/

