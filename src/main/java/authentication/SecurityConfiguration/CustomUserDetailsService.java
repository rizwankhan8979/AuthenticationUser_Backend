package authentication.SecurityConfiguration;

import authentication.Entity.AuthUser;
import authentication.Repository.AuthRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AuthRepository authRepository;

    public CustomUserDetailsService(AuthRepository authRepository){
        this.authRepository=authRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       AuthUser user=authRepository.findByUsername(username).orElseThrow(()->
               new UsernameNotFoundException("User Not Found.."));
       return new CustomUserDetails(user);
    }
}
