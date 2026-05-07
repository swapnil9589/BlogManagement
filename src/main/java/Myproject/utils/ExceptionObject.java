package Myproject.utils;

import lombok.*;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
public class ExceptionObject {
    public String message;
    public HttpStatus statusCode;
    public LocalDateTime DateTime;
}