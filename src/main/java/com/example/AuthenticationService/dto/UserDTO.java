package com.example.AuthenticationService.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    @NotBlank(message = "UserName cannot be null")
    private String username;

    @NotBlank(message = "Password cannot be null")
    private String password;

    @NotBlank(message = "Role cannot be null")
    private String role;

    @NotBlank(message=" Email cannot be null")
    @Email(message="Please provide a valid email address")
    private String email;

}
