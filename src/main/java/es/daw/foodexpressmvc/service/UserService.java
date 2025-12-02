package es.daw.foodexpressmvc.service;


import es.daw.foodexpressmvc.dto.UserRegisterDTO;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    void register(UserRegisterDTO dto);
}
