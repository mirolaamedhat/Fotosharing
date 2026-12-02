package local.epul4a.fotosharing.service;

import local.epul4a.fotosharing.domain.User;
import local.epul4a.fotosharing.repository.UserRepository;
import local.epul4a.fotosharing.web.dto.UserRegistrationDTO;
import local.epul4a.fotosharing.web.mapper.UserMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    /**
     * Inscrit un nouvel utilisateur (rôle USER, compte actif, mot de passe haché en BCrypt).
     *
     * @throws UsernameAlreadyUsedException si le nom d'utilisateur existe déjà
     * @throws EmailAlreadyUsedException    si l'e-mail existe déjà
     */
    @Transactional
    public void register(UserRegistrationDTO dto) {
        String username = dto.getUsername().trim();
        String email = dto.getEmail().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new UsernameAlreadyUsedException(username);
        }
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new EmailAlreadyUsedException(email);
        }

        User user = userMapper.toNewUser(dto, passwordEncoder.encode(dto.getPassword()));
        try {
            // saveAndFlush : la contrainte UNIQUE de la base est vérifiée ici (course entre deux inscriptions)
            userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException e) {
            // Deux inscriptions simultanées ont passé les existsBy… : on retombe sur la base, qui fait foi.
            if (userRepository.existsByUsernameIgnoreCase(username)) {
                throw new UsernameAlreadyUsedException(username);
            }
            throw new EmailAlreadyUsedException(email);
        }
    }
}
