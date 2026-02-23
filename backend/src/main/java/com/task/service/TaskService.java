
package com.task.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.task.repo.TaskRepository;
import com.task.model.Task;
import com.task.exception.NotFoundException;
import org.springframework.data.domain.*;
import java.time.*;

@Service
@RequiredArgsConstructor
public class TaskService{

 private final TaskRepository repo;

 public Page<Task> list(Boolean completed, Pageable p){
  if(completed==null) return repo.findAll(p);
  return repo.findAll((r,q,cb)->cb.equal(r.get("isCompleted"),completed),p);
 }

 public Task get(int id){
  return repo.findById(id).orElseThrow(()->new NotFoundException("Task not found"));
 }

 public Task create(Task t){
  t.setCreatedAt(LocalDateTime.now());
  return repo.save(t);
 }

 public Task update(int id,Task n){
  Task t=get(id);
  t.setTitle(n.getTitle());
  t.setDescription(n.getDescription());
  t.setIsCompleted(n.getIsCompleted());
  t.setDueDate(n.getDueDate());
  t.setUpdatedAt(LocalDateTime.now());
  return repo.save(t);
 }

 public void delete(int id){ repo.delete(get(id)); }
}
