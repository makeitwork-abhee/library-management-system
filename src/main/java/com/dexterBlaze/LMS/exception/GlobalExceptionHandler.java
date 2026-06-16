package com.dexterBlaze.LMS.exception;

import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.enums.ResponseCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<Result<Object>> handleBookNotFoundException(BookNotFoundException exception) {
        Result<Object> bookNotFound =
                new Result<>(ResponseCode.BOOK_NOT_FOUND_EXCEPTION.getCode(),
                        ResponseCode.BOOK_NOT_FOUND_EXCEPTION.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(bookNotFound);
    }

    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<Result<Object>> handleMemberNotFoundException(MemberNotFoundException exception) {
        Result<Object> memberNotFound =
                new Result<>(ResponseCode.MEMBER_NOT_FOUND_EXCEPTION.getCode(),
                        ResponseCode.MEMBER_NOT_FOUND_EXCEPTION.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(memberNotFound);
    }

    @ExceptionHandler(BookUnavailableException.class)
    public ResponseEntity<Result<Object>> handleBookUnavailableException(BookUnavailableException exception) {
        Result<Object> bookUnavailable =
                new Result<>(ResponseCode.BOOK_UNAVAILABLE_EXCEPTION.getCode(),
                        ResponseCode.BOOK_UNAVAILABLE_EXCEPTION.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(bookUnavailable);
    }

    @ExceptionHandler(MaximumBookLimitExceededException.class)
    public ResponseEntity<Result<Object>> handleMaximumBookLimitExceededException(MaximumBookLimitExceededException exception) {
        Result<Object> maxBookLimitExceeded =
                new Result<>(ResponseCode.MAXIMUM_BOOK_LIMIT_EXCEEDED_EXCEPTION.getCode(),
                        ResponseCode.MAXIMUM_BOOK_LIMIT_EXCEEDED_EXCEPTION.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(maxBookLimitExceeded);
    }

    @ExceptionHandler(IssueRecordNotFoundException.class)
    public ResponseEntity<Result<Object>> handleIssueRecordNotFoundException(IssueRecordNotFoundException exception) {
        Result<Object> issueRecordNotFound =
                new Result<>(ResponseCode.ISSUE_RECORD_NOT_FOUND_EXCEPTION.getCode(),
                        ResponseCode.ISSUE_RECORD_NOT_FOUND_EXCEPTION.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(issueRecordNotFound);
    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> handleValidationException(
//            MethodArgumentNotValidException ex) {
//
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult()
//                .getFieldErrors()
//                .forEach(error ->
//                        errors.put(error.getField(), error.getDefaultMessage()));
//
//        return ResponseEntity.badRequest().body(errors);
//    }
}
