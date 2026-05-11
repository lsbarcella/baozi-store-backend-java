package com.example.backend.shared;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleNotFound(ResourceNotFoundException exception) {
		return buildResponse(HttpStatus.NOT_FOUND, List.of(exception.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
		List<String> messages = exception.getBindingResult()
			.getFieldErrors()
			.stream()
			.map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
			.toList();

		return buildResponse(HttpStatus.BAD_REQUEST, messages);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiErrorResponse> handleIntegrity(DataIntegrityViolationException exception) {
		return buildResponse(
			HttpStatus.CONFLICT,
			List.of("Nao foi possivel concluir a operacao por causa de relacionamento com outros registros")
		);
	}

	private ResponseEntity<ApiErrorResponse> buildResponse(HttpStatus status, List<String> messages) {
		ApiErrorResponse response = new ApiErrorResponse(
			LocalDateTime.now(),
			status.value(),
			status.getReasonPhrase(),
			messages
		);

		return ResponseEntity.status(status).body(response);
	}
}
