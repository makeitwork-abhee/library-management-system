package com.dexterBlaze.LMS.enums;

public enum ResponseCode {
    BOOK_NOT_FOUND_EXCEPTION("E01", "Book Not Found"),
    BOOK_UNAVAILABLE_EXCEPTION("E02", "Book Unavailable"),
    ISSUE_RECORD_NOT_FOUND_EXCEPTION("E03", "Issue Record Not Found"),
    MAXIMUM_BOOK_LIMIT_EXCEEDED_EXCEPTION("E04", "Maximum Book Limit Exceeded"),
    MEMBER_NOT_FOUND_EXCEPTION("E05", "Member not found");

    private final String code;
    private final String message;

    ResponseCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
