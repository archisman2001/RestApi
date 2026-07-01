package com.example.RestApi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.apache.logging.log4j.message.Message;

@Data
public class AddStudentRequestDto {
    @NotBlank(message = "Name is required")
    @Size(min=3, max=30, message = "Size of name should be between 3 to 30")
    private String name;

    @Email
    @NotBlank(message="Email is required")
    private String email;
}
