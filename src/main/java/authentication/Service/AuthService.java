package authentication.Service;

import authentication.Dtos.AdminRegisterReq;
import authentication.Dtos.LoginReq;
import authentication.Dtos.RegisterReqDto;
import authentication.Entity.AuthUser;
import authentication.Entity.Role;
import authentication.Repository.AuthRepository;
import authentication.Repository.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.Set;

@Service
public class AuthService {

    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthRepository authRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    private final String adminKey;

    public AuthService(RoleRepository roleRepository, PasswordEncoder passwordEncoder,
                       AuthRepository authRepository, AuthenticationManager authenticationManager
    , @Value("${app.security.admin-key}") String adminKey, JwtService jwtService){
        this.roleRepository=roleRepository;
        this.passwordEncoder=passwordEncoder;
        this.authRepository=authRepository;
        this.authenticationManager=authenticationManager;
        this.adminKey=adminKey;
        this.jwtService=jwtService;
    }


    @Transactional
    public String registerUser(RegisterReqDto request){

        Optional<AuthUser> user=authRepository.findByUsername(request.getUsername());
        if(user.isPresent()){
            throw new RuntimeException("User Already Exists");
        }

        Role role=roleRepository.findByName("ROLE_USER").orElseThrow(()->
                new RuntimeException("Role Not Found.."));

        String password=passwordEncoder.encode(request.getPassword());

        AuthUser authUser=new AuthUser();
        authUser.setUsername(request.getUsername());
        authUser.setPassword(password);
        authUser.setRoles(Set.of(role));
        authRepository.save(authUser);

        return "User Registerd Successfully.";

    }

    @Transactional
    public  String RegisterAdmin(AdminRegisterReq req){
        Optional<AuthUser> user=authRepository.findByUsername(req.getUsername());
        if(user.isPresent()){
            throw new RuntimeException("User Already Exists..");
        }

        Role role=roleRepository.findByName("ROLE_ADMIN").orElseThrow(()->
                new RuntimeException("Role Not Found..")
        );

        String password=passwordEncoder.encode(req.getPassword());

        AuthUser res=new AuthUser();
        res.setUsername(req.getUsername());
        res.setPassword(password);
        res.setRoles(Set.of(role));
        authRepository.save(res);
        return "Admin User Regitered Succesfully";

    }

    @Transactional
    public String LoginUser(LoginReq request){

        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails principal=(UserDetails) authentication.getPrincipal();
        String token=jwtService.generateToken(principal);

//        String username=authentication.getName();
//        Collection<? extends GrantedAuthority> role=authentication.getAuthorities();
//        System.out.println("Logged Username : "+username);
//        System.out.println("Logged User Role : "+role);
//        System.out.println("Authenticated  : "+authentication.isAuthenticated());
        return "Login Successfully Your Generated Token is "+token;

    }
}
