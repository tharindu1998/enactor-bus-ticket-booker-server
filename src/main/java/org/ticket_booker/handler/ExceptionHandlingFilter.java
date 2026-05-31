package org.ticket_booker.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ticket_booker.exception.AppException;
import org.ticket_booker.models.responses.ErrorResponse;

import java.io.IOException;
import java.util.Map;

@WebFilter("/*")
public class ExceptionHandlingFilter implements Filter {

    private static final Map<Integer, String> STATUS_PHRASES = Map.of(
        400, "Bad Request",
        409, "Conflict",
        422, "Unprocessable Entity",
        500, "Internal Server Error"
    );

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException {

        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletResponse httpResp = (HttpServletResponse) response;

        try {
            chain.doFilter(request, response);
        } catch (AppException ex) {
            sendError(httpResp, ex.getHttpStatus(), ex.getMessage(), httpReq.getRequestURI());
        } catch (JsonProcessingException ex) {
            sendError(httpResp, 400, "Error in JSON format : " + ex.getOriginalMessage(), httpReq.getRequestURI());
        } catch (Exception ex) {
            sendError(httpResp, 500, "An unexpected error occurred", httpReq.getRequestURI());
        }

    }

    private void sendError(HttpServletResponse resp, int status, String message, String path) throws IOException {
        String phrase = STATUS_PHRASES.getOrDefault(status, "Error");

        ErrorResponse body = new ErrorResponse(status, phrase, message, path);

        byte[] json = mapper.writeValueAsBytes(body);

        resp.setContentType("application/json");
        resp.setStatus(status);
        resp.getOutputStream().write(json);
    }
}
