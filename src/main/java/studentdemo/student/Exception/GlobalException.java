package studentdemo.student.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalException {

//   @ExceptionHandler(
//        studentnotfoundexception.class
//)
//public ResponseEntity<Map<String,String>>
//handle(studentnotfoundexception ex){
//
//    Map<String,String> map =
//            new HashMap<>();
//
//    map.put(
//            "message",
//            ex.getMessage()
//    );
//
//    return ResponseEntity
//            .status(HttpStatus.NOT_FOUND)
//            .body(map);
//}
@ExceptionHandler(
        studentnotfoundexception.class
)
public ResponseEntity<Map<String,String>>
handle(studentnotfoundexception ex){

    Map<String,String> map =
            new HashMap<>();

    map.put(
            "message",
            ex.getMessage()
    );

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(map);
}


    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<Map<String,String>>
    handleValidation(
            MethodArgumentNotValidException ex){

        Map<String,String> errors =
                new HashMap<>();

        ex.getBindingResult()

                .getFieldErrors()

                .forEach(error ->

                        errors.put(

                                error.getField(),

                                error.getDefaultMessage()
                        )
                );

        return ResponseEntity
                .badRequest()
                .body(errors);
    }
}