package tn.aymen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import tn.aymen.model.Role;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "fullName is required")
    @Size(min = 5,max = 50,message = "fullName must be between 3 and 50 characters")
    private String fullName;

    @NotBlank(message = "UserName is required")
    @Size(min = 5,max = 10,message = "userName must be between 3 and 10 characters")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 5,message = "Password must at least 5 charachters")
    private String password;

    private Role role;



}
