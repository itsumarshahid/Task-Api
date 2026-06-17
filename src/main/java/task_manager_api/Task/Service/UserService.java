package task_manager_api.Task.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import task_manager_api.Task.Entity.User;
import task_manager_api.Task.Repo.UserRepo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public void saveNewUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("ROLE_USER"));
        userRepo.save(user);
    }
    public void saveadmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("ROLE_ADMIN"));
        userRepo.save(user);
    }

    public User findById(String id){

        return userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id " + id));
    }

    public User findByUsername(String username){
        return userRepo.findByUsername(username.trim());
    }

    public void deleteByUsername(String username){
        userRepo.deleteByUsername(username.trim());
    }

    public void deleteById(String id){
        userRepo.deleteById(id);
    }
    public List<User>allUser(){
        return userRepo.findAll();
    }
    public User updateUser(String id, User updatedUser){
        return userRepo.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setPassword(updatedUser.getPassword());
            user.setRoles(updatedUser.getRoles());
            return userRepo.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }
}