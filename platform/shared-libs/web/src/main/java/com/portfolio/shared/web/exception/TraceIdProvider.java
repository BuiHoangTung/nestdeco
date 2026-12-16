package com.portfolio.shared.web.exception;

import io.micrometer.tracing.Tracer;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class TraceIdProvider {
    private final Optional<Tracer> tracer;

//    public TraceIdProvider(Optional<Tracer> tracer) {
//        this.tracer = tracer;
//    }

    public String getTraceId() {
        return tracer
                .map(Tracer::currentSpan)
                .map(span -> span.context().traceId())
                .orElse(null);
    }
}
