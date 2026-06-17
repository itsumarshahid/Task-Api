package task_manager_api.Task.Entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.*;

import java.time.LocalDateTime;

@Document(collection =  "users")
@Data
@NoArgsConstructor
public class User {
    @Id
    private String id;
    @Indexed(unique = true)
    @NotBlank
    private String username;
    @NotBlank
    private String email;
    @NotBlank
    private String password;
    private    List<String> roles;
    private LocalDateTime time;

}
