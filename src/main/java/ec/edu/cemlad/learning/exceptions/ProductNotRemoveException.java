package ec.edu.cemlad.learning.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ProductNotRemoveException extends RuntimeException {
    public ProductNotRemoveException(String message) {
        super(message);
    }
}
