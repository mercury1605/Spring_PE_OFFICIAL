package org.spring_pe_official.controller;


import jakarta.servlet.http.HttpSession;
import org.spring_pe_official.entity.UserAccount;
import org.spring_pe_official.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserAccountService userAccountService;


    @GetMapping("/")
    public String navigateToLogin() {
        return "login";
    }


    @PostMapping("/login")
    public String authenticate(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               Model model,
                               HttpSession session) {


        //set vao session

        UserAccount acc = userAccountService.authenticate(username, password);
        if (acc == null) {
            model.addAttribute("error", "Username or password is invalid");
            return "login";
        }

        if (acc.getRole() == 3) {
            model.addAttribute("error", "You have no permission to access this function");
            return "login";
        }

        session.setAttribute("loggedInUser", acc);
        return "redirect:/shipments";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/";
    }
}
