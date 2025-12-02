package es.daw.foodexpressmvc.controller;

import es.daw.foodexpressmvc.dto.UserRegisterDTO;
import es.daw.foodexpressmvc.exception.PasswordsDoNotMatchException;
import es.daw.foodexpressmvc.exception.UsernameAlreadyExistsException;
import es.daw.foodexpressmvc.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class RegisterController {

    private final UserService userService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new UserRegisterDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") UserRegisterDTO userDTO,
            BindingResult bindingResult,
            Model model
    ) {
        // 1. Si hay errores de validación, volver al formulario
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            // 2. Intentar registrar al usuario
            userService.register(userDTO);

            // 3. Redirigir a login con parámetro de éxito
            return "redirect:/login?registered";

        } catch (PasswordsDoNotMatchException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";

        } catch (UsernameAlreadyExistsException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }
}