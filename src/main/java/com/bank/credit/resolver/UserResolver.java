package com.bank.credit.resolver;

import com.bank.credit.entity.User;
import com.bank.credit.service.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserResolver {
    private final UserService userService;

    public UserResolver(UserService userService) {
        this.userService = userService;
    }

    @QueryMapping
    public List<User> allUsers(){
        return userService.getAllUsers();
    }

    @QueryMapping
    public User userById(@Argument Long userId){
        return userService.getUser(userId);
    }

    @MutationMapping
    public User addUser(@Argument Long customerId, @Argument String email,
                                @Argument String password, @Argument User.Role role){

        return userService.addUser(customerId, email, password, role);
    }
}
