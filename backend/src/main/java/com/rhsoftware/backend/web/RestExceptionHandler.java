package com.rhsoftware.backend.web;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class RestExceptionHandler {
  @ExceptionHandler(EntityNotFoundException.class)
  public ResponseEntity<Map<String,Object>> notFound(EntityNotFoundException ex){ return build(HttpStatus.NOT_FOUND,ex.getMessage()); }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
    String message=ex.getBindingResult().getFieldErrors().stream().findFirst().map(err -> err.getField()+" "+err.getDefaultMessage()).orElse("Validation error");
    return build(HttpStatus.BAD_REQUEST,message);
  }
  @ExceptionHandler({IllegalArgumentException.class, AccessDeniedException.class})
  public ResponseEntity<Map<String,Object>> badRequest(Exception ex){ return build(HttpStatus.BAD_REQUEST,ex.getMessage()); }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String,Object>> generic(Exception ex){ return build(HttpStatus.INTERNAL_SERVER_ERROR,ex.getMessage()); }
  private ResponseEntity<Map<String,Object>> build(HttpStatus status,String message){
    Map<String,Object> body=new HashMap<>(); body.put("timestamp", LocalDateTime.now().toString()); body.put("status",status.value()); body.put("error",status.getReasonPhrase()); body.put("message",message);
    return ResponseEntity.status(status).body(body);
  }
}