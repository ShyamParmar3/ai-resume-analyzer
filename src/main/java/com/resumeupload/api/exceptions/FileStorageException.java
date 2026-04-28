package com.resumeupload.api.exceptions;

public class FileStorageException extends RuntimeException{
    public FileStorageException(String message){
        super(message);
    }
}
