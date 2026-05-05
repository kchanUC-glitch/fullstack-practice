package app;

import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {
    
    UserRepository repo;
        
    public UserController (UserRepository repo) {
        this.repo = repo;
    };

}
