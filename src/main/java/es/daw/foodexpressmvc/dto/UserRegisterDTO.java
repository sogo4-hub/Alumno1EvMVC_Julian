package es.daw.foodexpressmvc.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserRegisterDTO {

    // Username: obligatorio, mínimo 4 caracteres, sin espacios
    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 4, message = "El nombre de usuario debe tener al menos 4 caracteres")
    @Pattern(regexp = "^\\S+$", message = "El nombre de usuario no puede contener espacios")
    private String username;

    // Full Name: máximo 100 caracteres (según @Column(length = 100))
    @Size(max = 100, message = "El nombre completo no puede superar los 100 caracteres")
    private String fullName;

    // Email: obligatorio y formato válido (según @Column(nullable = false))
    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El formato del correo electrónico no es válido")
    private String email;

    // Password: obligatorio (según @Column(nullable = false))
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    // Confirm Password: obligatorio para validar coincidencia
    @NotBlank(message = "Debe confirmar la contraseña")
    private String confirmPassword;
}