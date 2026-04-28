package com.resumeupload.api.exceptions;

public class FileIsEmptyException extends RuntimeException{
    public FileIsEmptyException(String exceptionmessage) {
        super(exceptionmessage);
    }
}
