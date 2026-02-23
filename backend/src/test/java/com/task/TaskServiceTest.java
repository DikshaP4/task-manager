
package com.task;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import com.task.repo.TaskRepository;
import com.task.service.TaskService;
import com.task.model.Task;
import java.util.Optional;

public class TaskServiceTest{
 @Test
 void getTask(){
  TaskRepository r=Mockito.mock(TaskRepository.class);
  Task t=new Task(); t.setId(1); t.setTitle("demo");
  Mockito.when(r.findById(1)).thenReturn(Optional.of(t));
  TaskService s=new TaskService(r);
  assertEquals("demo",s.get(1).getTitle());
 }
}
