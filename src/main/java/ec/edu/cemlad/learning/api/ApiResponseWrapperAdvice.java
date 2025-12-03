package ec.edu.cemlad.learning.api;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.Instant;

@RestControllerAdvice
public class ApiResponseWrapperAdvice implements ResponseBodyAdvice<Object> {

    private final HttpServletRequest httpServletRequest;

    public ApiResponseWrapperAdvice(HttpServletRequest httpServletRequest) {
        this.httpServletRequest = httpServletRequest;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        String requestUri = httpServletRequest.getRequestURI();
        return !requestUri.contains("/v1/api-docs") 
                && !requestUri.contains("/swagger-ui") 
                && !requestUri.contains("/webjars/");
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response
    ) {
        if (body instanceof ApiResponse<?> || body instanceof ApiErrorResponse<?>) return body;

        var meta = new ApiResponse.Meta(
                Instant.now(),
                httpServletRequest.getRequestURI(),
                httpServletRequest.getMethod()
        );

        return new ApiResponse<>(meta, body);
    }
}
