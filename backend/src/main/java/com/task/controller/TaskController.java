
package com.task.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import com.task.service.TaskService;
import com.task.mapper.TaskMapper;
import com.task.dto.TaskDTO;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@CrossOrigin
public class TaskController{

 private final TaskService service;
 private final TaskMapper mapper;

 @GetMapping
 public Page<TaskDTO> all(@RequestParam(required=false) Boolean completed, Pageable p){
  return service.list(completed,p).map(mapper::toDTO);
 }

 @GetMapping("/{id}")
 public TaskDTO one(@PathVariable int id){
  return mapper.toDTO(service.get(id));
 }

 @PostMapping
 public ResponseEntity<TaskDTO> create(@Valid @RequestBody TaskDTO d){
  return new ResponseEntity<>(mapper.toDTO(service.create(mapper.toEntity(d))),HttpStatus.CREATED);
 }

 @PutMapping("/{id}")
 public TaskDTO update(@PathVariable int id,@Valid @RequestBody TaskDTO d){
  return mapper.toDTO(service.update(id,mapper.toEntity(d)));
 }

 @DeleteMapping("/{id}")
 public void delete(@PathVariable int id){ service.delete(id); }
}
