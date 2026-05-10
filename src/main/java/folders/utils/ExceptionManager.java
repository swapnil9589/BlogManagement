package folders.utils;

import com.mongodb.MongoSocketException;
import com.mongodb.MongoWriteException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

import org.springframework.web.bind.annotation.ExceptionHandler;

@SuppressWarnings("unused")
@RequiredArgsConstructor
@RestControllerAdvice
public class ExceptionManager {

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> httpmethod(HttpRequestMethodNotSupportedException e) {
        return new ResponseEntity<>(e.getMethod() + ": Method not Supported !", HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> validationExceptionHandler(MethodArgumentNotValidException e) throws NullPointerException {
        return new ResponseEntity<>(
                new ExceptionResponse(
                        Objects.requireNonNull(Objects.requireNonNull(e.getFieldError())
                                .getDefaultMessage()),
                        HttpStatus.METHOD_NOT_ALLOWED)
                , HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(RunTimeExceptionManager.class)
    public ResponseEntity<?> nullPointerManager(RunTimeExceptionManager e) {
        return new ResponseEntity<>(
                new ExceptionResponse(
                        e.getMessage()
                        , HttpStatus.NOT_FOUND)
                , HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MongoWriteException.class)
    public ResponseEntity<ExceptionResponse> MongoErroror(MongoWriteException e) {
        return new ResponseEntity<>(new ExceptionResponse(
                e.getMessage(),
                HttpStatus.BAD_REQUEST),
                HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(MongoSocketException.class)
    public ResponseEntity<ExceptionResponse> MongoExcptionHandler(MongoSocketException e) {
        return new ResponseEntity<>(new ExceptionResponse(
                "DATABASE SERVER ERROR :" + e.getMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> GlobalErrorException(Exception e) {
        return new ResponseEntity<>(
                new ExceptionResponse(
                        e.getMessage(),
                        HttpStatus.CONFLICT),
                HttpStatus.CONFLICT
        );
    }
}
