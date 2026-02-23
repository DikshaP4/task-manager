
package com.task.mapper;
import org.springframework.stereotype.Component;
import com.task.dto.TaskDTO;
import com.task.model.Task;
import org.springframework.beans.BeanUtils;

@Component
public class TaskMapper{
 public Task toEntity(TaskDTO d){
  Task t=new Task();
  BeanUtils.copyProperties(d,t);
  return t;
 }
 public TaskDTO toDTO(Task t){
  TaskDTO d=new TaskDTO();
  BeanUtils.copyProperties(t,d);
  return d;
 }
}
