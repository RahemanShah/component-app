package in.ex.serviceI.mpl.Exc;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandelingException {

	@ExceptionHandler(EmployeeException.class)
	public ResponseEntity<Payload> handlesExceptionss(EmployeeException exe){
		
		Payload build = Payload.builder()
		         .message(exe.getMessage())
		         .httpStatus(HttpStatus.NOT_FOUND)
		         .timeStamp(LocalDateTime.now())
		         .build();
		
		return new ResponseEntity<Payload>(build, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(EmployeeException.class)
     public ResponseEntity<Payload> handelingEmpException(EmployeeException exe){
		
		String message = exe.getMessage();
		HttpStatus noContent = HttpStatus.NO_CONTENT;
		LocalDateTime now = LocalDateTime.now();
		
		Payload build = Payload.builder()
		          .message(message)
		          .httpStatus(noContent)
		          .timeStamp(now)
		          .build();
		
    	 return new ResponseEntity<Payload>(build, HttpStatus.NOT_FOUND);
     }
}
