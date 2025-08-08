package dev.example.HelloWorld.Exeception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ExeceptionWithError extends RuntimeException{
    public ExeceptionWithError(String message) {
        super(message);
    }
}
