package ec.edu.cemlad.learning.api;

import java.time.Instant;

public record ApiErrorResponse<T>(Meta meta, T errors) {
    public record Meta(
            Instant timestamp,
            String path,
            String method
    ) {}
}
