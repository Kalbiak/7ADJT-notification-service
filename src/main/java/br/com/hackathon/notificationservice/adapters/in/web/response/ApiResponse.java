package br.com.hackathon.notificationservice.adapters.in.web.response;

public record ApiResponse<T>(String message, T data) {
}
