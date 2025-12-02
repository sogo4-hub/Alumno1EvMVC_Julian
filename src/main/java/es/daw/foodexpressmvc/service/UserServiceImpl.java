package es.daw.foodexpressmvc.service;

import es.daw.foodexpressmvc.dto.UserRegisterDTO;
import es.daw.foodexpressmvc.entity.Role;
import es.daw.foodexpressmvc.entity.User;
import es.daw.foodexpressmvc.exception.PasswordsDoNotMatchException;
import es.daw.foodexpressmvc.exception.UsernameAlreadyExistsException;
import es.daw.foodexpressmvc.repository.RoleRepository;
import es.daw.foodexpressmvc.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void register(UserRegisterDTO dto) {

        // 1. Verificar que las contraseñas coincidan
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new PasswordsDoNotMatchException("Las contraseñas no coinciden");
        }

        // 2. Verificar que el username no exista
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException("El nombre de usuario ya existe");
        }

        // 3. Buscar el rol USER por defecto
        Role roleUser = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Rol USER no encontrado"));

        // 4. Crear el usuario
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // Contraseña codificada
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.addRole(roleUser); // Rol por defecto USER

        // 5. Guardar en base de datos
        userRepository.save(user);
    }
}