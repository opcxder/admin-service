package com.cdac.admin.exception;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	// Handle downstream (WebClient) errors
	@ExceptionHandler(WebClientResponseException.class)
	public ResponseEntity<Map<String, Object>> handleWebClientException(WebClientResponseException ex,
			HttpServletRequest request) {
		log.error("Errro:  Calling Downdstream service. Endpoint {}", request.getRequestURL(), ex);

		return ResponseEntity.status(ex.getStatusCode())
				.body(Map.of("message", ex.getResponseBodyAsString(), "downstreamStatus", ex.getStatusCode().value()));

	}

    // Handle bad input
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex,
			HttpServletRequest request) {

		log.error("Bad request at endpoint: {}", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", ex.getMessage()));
	}
	
	
     //	Fallback - any other error
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String , String>> handleGenericException(
			Exception ex, 
			HttpServletRequest request
			){
		log.error("Unexpected error at endpoint: {}", request.getRequestURI(), ex);
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message" , "Internal Server Error"));
	}

}
