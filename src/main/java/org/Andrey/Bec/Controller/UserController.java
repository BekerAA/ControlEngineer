package org.Andrey.Bec.Controller;

import org.Andrey.Bec.Model.NoEntity.Role;
import org.Andrey.Bec.Model.User;
import org.Andrey.Bec.Service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/users")
    public String listUser(ModelMap model){
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        model.addAttribute("userCount", users.size());
        return "users";
    }

    @PostMapping(value = "/users/delete")
    public String deleteUser(@RequestParam("id") Long id){
        userService.delete(id);
        return "redirect:/users";
    }

    @PostMapping(value = "/users/edit")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String name,
                             @RequestParam String lastname,
                             @RequestParam String email,
                             @RequestParam Role role) {
        User userUpdate = User.builder().name(name).lastName(lastname).email(email).role(role).build();
        userService.update(id, userUpdate);
        return "redirect:/users";
    }

    @PostMapping(value = "/users/create")
    public String createUser(@RequestParam String name,
                             @RequestParam String lastname,
                             @RequestParam String email,
                             @RequestParam Role role) {
        User userCreate = User.builder().name(name).lastName(lastname).email(email).role(role).build();
        userService.save(userCreate);
        return "redirect:/users";
    }
}
