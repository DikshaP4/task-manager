
package com.task.exception;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.*;

@RestControllerAdvice
public class GlobalHandler{

 @ExceptionHandler(NotFoundException.class)
 public ResponseEntity<?> nf(NotFoundException e){
  return ResponseEntity.status(404).body(Map.of("error",e.getMessage()));
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<?> val(MethodArgumentNotValidException e){
  Map<String,String> m=new HashMap<>();
  e.getBindingResult().getFieldErrors()
  .forEach(er->m.put(er.getField(),er.getDefaultMessage()));
  return ResponseEntity.badRequest().body(m);
 }
}
