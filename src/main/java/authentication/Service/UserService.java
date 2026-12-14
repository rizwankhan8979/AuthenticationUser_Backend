package authentication.Service;

import authentication.Dtos.ResponseUser;
import authentication.Entity.User;
import authentication.Exception.UserNotFoundExcepton;
import authentication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public ResponseUser mapToDto(User user){
        ResponseUser res=new ResponseUser();
        res.setName(user.getName());
        res.setEmail(user.getEmail());
        res.setAddress(user.getAddress());
        res.setAge(user.getAge());
        return res;
    }

    public String AddUser(User user){
        userRepository.save(user);
        return "User Added Succesfully.";
    }

    public ResponseUser getUserById(Long id){
        User res=userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundExcepton("User Not Found."));
        return mapToDto(res);
    }

    public ResponseUser getUserByEmail(String email){
        User res=userRepository.findByEmail(email).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found.."));
        return mapToDto(res);
    }

    public ResponseUser getByName(String name){
        User user=userRepository.findByname(name).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found.."));
        return mapToDto(user);
    }

    public List<ResponseUser> getAllUsers(){
        List<User> res=userRepository.findAll();
        List<ResponseUser>  list=new ArrayList<>();

        for(User users : res){
            ResponseUser response=mapToDto(users);
            list.add(response);
        }
        return list;
    }

    public ResponseUser updateUserById(Long id, User user){
        User res=userRepository.findById(id).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found."));

        res.setName(user.getName());
        res.setEmail(user.getEmail());
        res.setAddress(user.getAddress());
        res.setAge(user.getAge());
        User savedUser=userRepository.save(res);
        return mapToDto(savedUser);
    }

    public ResponseUser updateByEmail(String email, User user){
        User res=userRepository.findByEmail(email).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found."));

        res.setName(user.getName());
        res.setEmail(user.getEmail());
        res.setAddress(user.getAddress());
        res.setAge(user.getAge());
        User savedUser=userRepository.save(res);
        return mapToDto(savedUser);
    }

    public String deleteUserBtId(Long id){
        User user=userRepository.findById(id).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found."));
        userRepository.delete(user);
        return "User Deleted Successfully.";
    }

    public String deleteUSerByEmail(String email){
        User user=userRepository.findByEmail(email).orElseThrow(()->
                new UserNotFoundExcepton("User Not Found."));
        userRepository.delete(user);
        return "User Deleted Succesfully.";
    }
}
