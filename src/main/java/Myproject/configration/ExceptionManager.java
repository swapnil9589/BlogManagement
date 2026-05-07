package Myproject.configration;

import Myproject.userentity.UserEntity;
import Myproject.utils.ExceptionObject;
import com.mongodb.MongoSocketException;
import com.mongodb.MongoWriteException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aopalliance.intercept.Interceptor;
import org.apache.tomcat.util.modeler.Registry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.reactive.WebFluxRegistrations;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionManager {


    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ExceptionObject> nullPointerManager(NullPointerException e) {
        String message = e.getMessage() == null || e.getMessage().isEmpty() ? "User Not Found" : e.getMessage();
        return new ResponseEntity<>(new ExceptionObject(message, HttpStatus.NOT_FOUND, LocalDateTime.now()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MongoWriteException.class)
    public ResponseEntity<ExceptionObject> mongoerror(MongoWriteException e) {
        return new ResponseEntity<>(new ExceptionObject("Duplicate Username Found: ", HttpStatus.BAD_REQUEST, LocalDateTime.now()), HttpStatus.BAD_GATEWAY);
    }
@ExceptionHandler(MongoSocketException.class)
    public ResponseEntity<ExceptionObject> mongoexception(MongoSocketException e){
        return new ResponseEntity<>(new ExceptionObject("DATABASE SERVER ERROR PLEASE TRY AFRTER SOMETIME",HttpStatus.BAD_REQUEST,LocalDateTime.now()),HttpStatus.BAD_REQUEST);
    }
}
