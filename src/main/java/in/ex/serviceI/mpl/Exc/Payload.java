package in.ex.serviceI.mpl.Exc;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payload {

	private String message;
	private HttpStatus httpStatus;
	private LocalDateTime timeStamp;
}
