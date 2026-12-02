package local.epul4a.fotosharing.service;

public class UsernameAlreadyUsedException extends RuntimeException {
    public UsernameAlreadyUsedException(String username) {
        super("Nom d'utilisateur déjà utilisé : " + username);
    }
}
