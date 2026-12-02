package local.epul4a.fotosharing.web.mapper;

import local.epul4a.fotosharing.domain.Role;
import local.epul4a.fotosharing.domain.User;
import local.epul4a.fotosharing.web.dto.UserRegistrationDTO;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class UserMapper {

    /**
     * Construit un nouvel utilisateur à partir du formulaire.
     * Le hash est calculé par le service ; le rôle est TOUJOURS USER ici.
     */
    public User toNewUser(UserRegistrationDTO dto, String passwordHash) {
        return new User(
                dto.getUsername().trim(),
                dto.getEmail().trim().toLowerCase(Locale.ROOT),
                passwordHash,
                Role.USER);
    }
}
