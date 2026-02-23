
package com.task.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.*;

@Data
public class TaskDTO{
 private Integer id;

 @NotBlank(message="Title required")
 @Size(max=100)
 private String title;

 private String description;
 private Boolean isCompleted;
 private LocalDateTime dueDate;
}
