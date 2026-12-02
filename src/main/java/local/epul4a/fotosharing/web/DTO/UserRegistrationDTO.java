package local.epul4a.fotosharing.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import local.epul4a.fotosharing.web.validation.PasswordsMatch;
import local.epul4a.fotosharing.web.validation.StrongPassword;

/**
 * Données du formulaire d'inscription.
 * Volontairement SANS champ « role » : un utilisateur s'inscrit toujours en USER.
 * Pas de toString() : on évite que le mot de passe finisse dans les logs.
 */
@PasswordsMatch
public class UserRegistrationDTO {

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Size(min = 3, max = 50, message = "Le nom d'utilisateur doit contenir entre 3 et 50 caractères")
    @Pattern(regexp = "^[A-Za-z0-9._-]*$",
            message = "Lettres, chiffres, point, tiret et underscore uniquement")
    private String username;

    @NotBlank(message = "L'e-mail est obligatoire")
    @Email(message = "Adresse e-mail invalide")
    @Size(max = 255, message = "L'e-mail est trop long")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @StrongPassword
    private String password;

    @NotBlank(message = "Veuillez confirmer le mot de passe")
    private String confirmPassword;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}
