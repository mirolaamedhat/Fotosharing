package local.epul4a.fotosharing.service;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String email) {
        super("E-mail déjà utilisé : " + email);
    }
}
