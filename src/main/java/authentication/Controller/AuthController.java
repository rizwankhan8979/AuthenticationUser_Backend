package authentication.Controller;

import authentication.Dtos.AdminRegisterReq;
import authentication.Dtos.LoginReq;
import authentication.Dtos.RegisterReqDto;
import authentication.Service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterReqDto reqDto){
        String res=authService.registerUser(reqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }


    @PostMapping("/adminregister")
    public ResponseEntity<String> registerAdmin(@RequestBody AdminRegisterReq req){
        String res=authService.RegisterAdmin(req);
        return ResponseEntity.
                status(HttpStatus.CREATED)
                .body(res);
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginReq loginReq){
        String res=authService.LoginUser(loginReq);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/profile")
    public String getCurrentLoggedUser(){
        Authentication authentication=
                SecurityContextHolder.getContext().getAuthentication();

        String getUsername=authentication.getName();

        return "Welcome :  "+getUsername;
    }
}
