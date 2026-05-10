package folders.utilitiesConfigrations.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class ExceptionResponse {

    private String message;
    private HttpStatus statusCode;

    private final String dateAndTime =
            LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yy HH:mm:ss"));
}