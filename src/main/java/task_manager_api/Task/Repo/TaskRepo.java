package task_manager_api.Task.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import task_manager_api.Task.Entity.Task;

import java.util.Optional;

public interface TaskRepo extends MongoRepository<Task,String> {
   Optional<Task> findById(String id);



}
