package local.epul4a.fotosharing.domain;

/**
 * Rôle d'un compte sur le SITE.
 * À ne pas confondre avec le niveau de partage ADMIN d'une photo (section 5.3 du sujet).
 */
public enum Role {
    USER,
    MODERATOR,
    ADMIN
}
