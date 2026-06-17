package task_manager_api.Task.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import task_manager_api.Task.Entity.User;

public interface UserRepo extends MongoRepository<User,String> {
    User findByUsername(String username);

    @Override
    void deleteById(String id);

    void deleteByUsername(String name);
}
