package folders.utilitiesConfigrations.utils;

import com.mongodb.MongoSocketException;
import com.mongodb.MongoWriteException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

import org.springframework.web.bind.annotation.ExceptionHandler;

@SuppressWarnings("unused")
@Slf4j
@RequiredArgsConstructor
@RestControllerAdvice
public class ExceptionManager {

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> httpmethod(HttpRequestMethodNotSupportedException e) {
        log.debug(e.getMessage());
        return new ResponseEntity<>(e.getMethod() + ": Method not Supported !", HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> validationExceptionHandler(MethodArgumentNotValidException e) throws NullPointerException {
        log.debug(e.getMessage());
        return new ResponseEntity<>(
                new ExceptionResponse(
                        Objects.requireNonNull(Objects.requireNonNull(e.getFieldError())
                                .getDefaultMessage()),
                        HttpStatus.METHOD_NOT_ALLOWED)
                , HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(RunTimeExceptionManager.class)
    public ResponseEntity<?> nullPointerManager(RunTimeExceptionManager e) {

        log.debug(e.getMessage());
        return new ResponseEntity<>(
                new ExceptionResponse(
                        e.getMessage()
                        , HttpStatus.NOT_FOUND)
                , HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MongoWriteException.class)
    public ResponseEntity<ExceptionResponse> MongoErroror(MongoWriteException e) {
        log.debug(e.getMessage());
        return new ResponseEntity<>(new ExceptionResponse(
                e.getMessage(),
                HttpStatus.BAD_REQUEST),
                HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(MongoSocketException.class)
    public ResponseEntity<ExceptionResponse> MongoExcptionHandler(MongoSocketException e) {
        log.debug(e.getMessage());
        return new ResponseEntity<>(new ExceptionResponse(
                "DATABASE SERVER ERROR :" + e.getMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> GlobalErrorException(Exception e) {

        log.debug(e.getMessage());
        return new ResponseEntity<>(
                new ExceptionResponse(
                        e.getMessage(),
                        HttpStatus.CONFLICT),
                HttpStatus.CONFLICT
        );
    }
}
