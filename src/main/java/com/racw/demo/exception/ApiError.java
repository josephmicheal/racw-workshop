package com.racw.demo.exception;

public record ApiError(int status, String message) {
}
