package com.example.lecture4.exception;

import java.util.List;

public class ApiErrorResponse {
    private int status;
    private String error;
    private List<ValidationError> errorDetailList;

    public ApiErrorResponse(int status, String error, List<ValidationError> errorDetailList) {
        this.status = status;
        this.error = error;
        this.errorDetailList = errorDetailList;
    }

    // getters och setters
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public List<ValidationError> getErrorDetailList() {
        return errorDetailList;
    }

    public void setErrorDetailList(List<ValidationError> errorDetailList) {
        this.errorDetailList = errorDetailList;
    }
}