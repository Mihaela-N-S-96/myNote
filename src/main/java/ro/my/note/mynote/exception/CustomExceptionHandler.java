package ro.my.note.mynote.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    private ResponseEntity<ExceptionError> handlerException(MethodArgumentNotValidException ex) {

        ExceptionError exceptionError = new ExceptionError(ex.getMessage(), ErrorCode.ERR_VALIDATE.name());
        return ResponseEntity.badRequest().body(exceptionError);
    }
}
