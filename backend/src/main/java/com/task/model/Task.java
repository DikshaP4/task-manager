
package com.task.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Task{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Integer id;

 @Column(nullable=false,length=100)
 private String title;

 private String description;
 private Boolean isCompleted=false;
 private LocalDateTime dueDate;
 private LocalDateTime createdAt;
 private LocalDateTime updatedAt;
}
