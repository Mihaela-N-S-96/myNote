package ro.my.note.mynote.exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ErrorCode {
    ERR_VALIDATE("Validation error");

    private final String code;
}
