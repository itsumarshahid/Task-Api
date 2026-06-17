package task_manager_api.Task.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import task_manager_api.Task.Entity.Task;
import task_manager_api.Task.Repo.TaskRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepo taskRepo;

    public void saveTask(Task task) {
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setCompleted(false);
        taskRepo.save(task);
    }
public List<Task>getalltask(){
        return taskRepo.findAll();
}
    public Task taskbyid(String id){

        return taskRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Task not found with id " + id));
    }
public void deleteTask(String id){
        taskRepo.deleteById(id);
}
    public Task updateTask(String id, Task updatedTask) {

        Task existingTask = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());
        existingTask.setDueDate(updatedTask.getDueDate());
        existingTask.setUserId(updatedTask.getUserId());


        existingTask.setUpdatedAt(LocalDateTime.now());

        return taskRepo.save(existingTask);
    }

}
