package com.example.Oauth.exceptions;
 
import java.time.LocalDateTime;
import java.util.Map;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;
 
import jakarta.servlet.http.HttpServletRequest;
 
@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<?> handleNoResourceRequest(NoResourceFoundException ex)
	{
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(createErrorResponse(ex.getMessage(),HttpStatus.BAD_REQUEST));
		
	}
	
	
	@ExceptionHandler(AppExceptions.class)
	public ResponseEntity<?> handleAppException(AppExceptions ex, HttpServletRequest request) {
	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(createErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
	}
	
	
	private Map<String,Object> createErrorResponse(String message,HttpStatus status){
	return Map.of(
			"timestamp" ,LocalDateTime.now(),
			"status",status.getReasonPhrase(),
			"message",message
			);
	}
}
 