package local.epul4a.fotosharing.security;

import local.epul4a.fotosharing.domain.Role;
import local.epul4a.fotosharing.domain.User;
import local.epul4a.fotosharing.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AppUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AppUserDetailsService service;

    @Test
    void enabledUserIsLoadedWithRole() {
        when(userRepository.findByUsername("alice"))
                .thenReturn(Optional.of(new User("alice", "a@b.fr", "hash", Role.USER)));

        UserDetails details = service.loadUserByUsername("alice");

        assertThat(details.isEnabled()).isTrue();
        assertThat(details.getAuthorities()).extracting("authority").containsExactly("ROLE_USER");
        assertThat(details.getPassword()).isEqualTo("hash");
    }

    @Test
    void disabledUserCannotLogIn() {
        User banned = new User("bob", "b@b.fr", "hash", Role.USER);
        banned.setEnabled(false);
        when(userRepository.findByUsername("bob")).thenReturn(Optional.of(banned));

        assertThat(service.loadUserByUsername("bob").isEnabled()).isFalse();
    }

    @Test
    void unknownUserIsRejected() {
        when(userRepository.findByUsername("ghost")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.loadUserByUsername("ghost"))
                .isInstanceOf(UsernameNotFoundException.class);
    }
}
