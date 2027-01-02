package vn.hoidanit.laptopshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import vn.hoidanit.laptopshop.service.UserService;

// @RestController
// public class UserController {

//     //DI: Dependence Injection
//     private UserService userService;

//     public UserController(UserService userService) {
//         this.userService = userService;
//     }

//     @RequestMapping("/")
//     public String getHomePage() {
//         return this.userService.handleHello();
//     }
// }

@Controller
public class UserController {

    // DI: Dependence Injection
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/")
    public String getHomePage(Model model) {
        String test = this.userService.handleHello();
        model.addAttribute("thieu", test);
        model.addAttribute("hoidanit", "from Controller with model");
        return "hello";
    }
}