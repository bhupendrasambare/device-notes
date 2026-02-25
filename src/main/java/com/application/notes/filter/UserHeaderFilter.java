/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:47 pm
 * Project:notes
 **/
package com.application.notes.filter;

import com.application.notes.dto.ApiResponse;
import com.application.notes.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class UserHeaderFilter extends OncePerRequestFilter {

    private static final String HEADER_NAME = "X-User";
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        if ("POST".equalsIgnoreCase(request.getMethod())
                && request.getRequestURI().matches(".*/api/v1/devices/\\d+/notes$")) {

            String userHeader = request.getHeader(HEADER_NAME);

            if (userHeader == null || userHeader.isBlank()) {

                log.warn("Missing or blank X-User header for URI={}", request.getRequestURI());

                ApiResponse<Object> errorResponse = ApiResponse.builder()
                        .errorCode(ErrorCode.MISSING_HEADER.getCode())
                        .message("X-User header is required")
                        .data(null)
                        .success(false)
                        .build();

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
