package com.example.praticejpa.DTO.Response.ApiResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse <T>{
    private LocalDateTime createdAt;
    private String message;
    private HttpStatus status;
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private T payload;
}
