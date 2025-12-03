package ec.edu.cemlad.learning.api;

import java.time.Instant;

public record ApiResponse<T>(Meta meta, T data) {
    public record Meta(
            Instant timestamp,
            String path,
            String method
    ) {}
}
