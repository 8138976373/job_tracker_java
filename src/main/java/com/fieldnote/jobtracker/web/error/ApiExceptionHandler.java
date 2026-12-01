package com.fieldnote.jobtracker.web.error;

import com.fieldnote.jobtracker.application.AccountEmailTakenException;
import com.fieldnote.jobtracker.application.InvalidCredentialsException;
import com.fieldnote.jobtracker.application.JobApplicationNotFoundException;
import com.fieldnote.jobtracker.application.StaleApplicationException;
import jakarta.validation.ConstraintViolationException;
import java.net.URI;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ProblemDetail> invalidRequest(MethodArgumentNotValidException exception) {
        Map<String, String> fields = exception.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(FieldError::getField, error -> safeMessage(error.getDefaultMessage()), (first, ignored) -> first));
        var problem = problem(HttpStatus.BAD_REQUEST, "Validation failed.", "VALIDATION_ERROR");
        problem.setProperty("fields", fields);
        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, IllegalArgumentException.class, MethodArgumentTypeMismatchException.class, ConstraintViolationException.class})
    ResponseEntity<ProblemDetail> malformedRequest(Exception exception) {
        return response(HttpStatus.BAD_REQUEST, "Request body or query parameter is invalid.", "BAD_REQUEST");
    }

    @ExceptionHandler(JobApplicationNotFoundException.class)
    ResponseEntity<ProblemDetail> notFound() {
        return response(HttpStatus.NOT_FOUND, "Job application was not found.", "NOT_FOUND");
    }

    @ExceptionHandler(AccountEmailTakenException.class)
    ResponseEntity<ProblemDetail> duplicateAccount() {
        return response(HttpStatus.CONFLICT, "An account already exists for this email.", "ACCOUNT_EXISTS");
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    ResponseEntity<ProblemDetail> invalidCredentials() {
        return response(HttpStatus.UNAUTHORIZED, "Email or password is incorrect.", "INVALID_CREDENTIALS");
    }

    @ExceptionHandler({StaleApplicationException.class, ObjectOptimisticLockingFailureException.class})
    ResponseEntity<ProblemDetail> staleUpdate() {
        return response(HttpStatus.CONFLICT, "This application changed elsewhere. Refresh and try again.", "STALE_VERSION");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ResponseEntity<ProblemDetail> dataConflict() {
        return response(HttpStatus.CONFLICT, "The change conflicts with existing account data.", "DATA_CONFLICT");
    }

    private static ResponseEntity<ProblemDetail> response(HttpStatus status, String detail, String code) {
        return ResponseEntity.status(status).body(problem(status, detail, code));
    }

    private static ProblemDetail problem(HttpStatus status, String detail, String code) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setType(URI.create("https://api.fieldnote.local/problems/" + code.toLowerCase()));
        problem.setTitle(code.replace('_', ' '));
        problem.setProperty("code", code);
        return problem;
    }

    private static String safeMessage(String message) { return message == null ? "Invalid value." : message; }
}
