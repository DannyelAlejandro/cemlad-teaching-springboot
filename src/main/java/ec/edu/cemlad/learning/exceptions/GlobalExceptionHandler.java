package ec.edu.cemlad.learning.exceptions;

import ec.edu.cemlad.learning.api.ApiErrorResponse;
import ec.edu.cemlad.learning.api.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final HttpServletRequest request;

    public GlobalExceptionHandler(HttpServletRequest request) {
        this.request = request;
    }

    @ExceptionHandler(RuntimeException.class)
    public ApiErrorResponse<Object> handleException(RuntimeException exception) {
        var meta = new ApiErrorResponse.Meta(
                Instant.now(),
                request.getRequestURI(),
                request.getMethod()
        );

        return new ApiErrorResponse<>(meta, Map.of(
                "error", "BAD_REQUEST",
                "message", exception.getMessage()
        ));
    }

    @ExceptionHandler(ProductNotRemoveException.class)
    public ApiErrorResponse<Object> handleProductNotRemoveException(ProductNotRemoveException exception) {
        var meta = new ApiErrorResponse.Meta(
                Instant.now(),
                request.getRequestURI(),
                request.getMethod()
        );

        return new ApiErrorResponse<>(meta, Map.of(
                "error", "Product cant't be removed",
                "message", exception.getMessage()
        ));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiErrorResponse<Object> handleResourceNotFoundException(ResourceNotFoundException exception) {
        var meta = new ApiErrorResponse.Meta(
                Instant.now(),
                request.getRequestURI(),
                request.getMethod()
        );

        return new ApiErrorResponse<>(meta, Map.of(
                "error", "RESOURCE_NOT_FOUND",
                "message", exception.getMessage()
        ));
    }
}
