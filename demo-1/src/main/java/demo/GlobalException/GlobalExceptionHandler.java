package demo.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


	@ExceptionHandler(Exception.class)
	public String ExceptionHandle(Exception e) {
		return e.getMessage()+"Exception handled---global";
	}
	
	
	@ExceptionHandler
	public String handleInvalidId(InvalidId e) {
		return e.getMessage()+"Exception handled---custom";
				
	}
//	@ExceptionHandler(value=Exception.class)
//public ResponseEntity<String>handleInvalidID(InvalidId e){
//		String msg=e.getMessage();
//		return new ResponseEntity<>(msg,HttpStatus.NO_CONTENT);
//	}
	
	
}
