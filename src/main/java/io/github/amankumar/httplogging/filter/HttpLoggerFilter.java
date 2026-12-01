
package io.github.amankumar.httplogging.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;


public class HttpLoggerFilter implements Filter {

    private static final Logger log =
            LoggerFactory.getLogger(HttpLoggerFilter.class);

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        ContentCachingResponseWrapper responseWrapper =
                new ContentCachingResponseWrapper(httpResponse);
        ContentCachingRequestWrapper requestWrapper =
                new ContentCachingRequestWrapper(httpRequest,0);

        long startTime = System.nanoTime();

        try {
            log.info("Request received");
            log.info("HTTP Method: {}", httpRequest.getMethod());
            log.info("URI: {}", httpRequest.getRequestURI());
            log.info("Protocol: {}", httpRequest.getProtocol());
            log.info("Client IP: {}", httpRequest.getRemoteAddr());
            log.info("Content Type: {}", httpRequest.getContentType());
            log.info("Query String: {}", httpRequest.getQueryString());

            chain.doFilter(requestWrapper, responseWrapper);

        } finally {
            long duration =
                    (System.nanoTime() - startTime) / 1_000_000;

            try {
                byte[] responseBody =
                        responseWrapper.getContentAsByteArray();

                String responseString = new String(
                        responseBody,
                        responseWrapper.getCharacterEncoding()
                );

                log.info("Response received");
                log.info("Status: {}", responseWrapper.getStatus());
                log.info("Response Body: {}", responseString);
                log.info("Content Type: {}", responseWrapper.getContentType());
                log.info("Duration: {} ms", duration);

            } finally {
                responseWrapper.copyBodyToResponse();
            }
        }
    }
}
