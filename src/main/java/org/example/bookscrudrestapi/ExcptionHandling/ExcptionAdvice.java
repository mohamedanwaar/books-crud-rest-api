package org.example.bookscrudrestapi.ExcptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExcptionAdvice {
    // This class can be used to handle exceptions globally for the REST API.
    // You can define methods annotated with @ExceptionHandler to handle specific exceptions.
    // For example, you can handle BookExcption or any other custom exceptions here.


    @ExceptionHandler(BookExcption.class)
    public ResponseEntity<ExcptionResponce> handleBookException(BookExcption ex) {
        ExcptionResponce responce = new ExcptionResponce(
                404,
                ex.getMessage(),
                String.valueOf(System.currentTimeMillis())
        );
        return new ResponseEntity<>(responce, HttpStatus.NOT_FOUND);

    }
    // You can add more exception handling methods here as needed.
    // For example, you can handle other exceptions like NullPointerException, IllegalArgumentException,
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExcptionResponce> handleIllegalArgumentException(IllegalArgumentException ex) {
        ExcptionResponce responce = new ExcptionResponce(
                400,
                ex.getMessage(),
                String.valueOf(System.currentTimeMillis())
        );
        return new ResponseEntity<>(responce, HttpStatus.BAD_REQUEST);
        // Handle the BookExcption and return an appropriate response.
    }
}
