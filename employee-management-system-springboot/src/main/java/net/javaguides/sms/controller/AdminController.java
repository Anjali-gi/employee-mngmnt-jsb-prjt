package net.javaguides.sms.controller;

import jakarta.servlet.http.HttpSession;
import net.javaguides.sms.entity.Admin;
import net.javaguides.sms.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("admin") Admin admin,
                        Model model, HttpSession session) {

        Admin valid = adminService.validateLogin(admin.getUsername(), admin.getPassword());

        if (valid != null) {
            session.setAttribute("adminUser", valid.getUsername());   // store username
            return "redirect:/dashboard";
        }

        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("admin") Admin admin, Model model) {

        if (adminService.usernameExists(admin.getUsername())) {
            model.addAttribute("error", "Username already exists. Choose another");
            return "register";
        }

        adminService.register(admin);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        if (session.getAttribute("adminUser") == null) {
            return "redirect:/login"; // protect route
        }

        model.addAttribute("adminName",
                (String) session.getAttribute("adminUser"));

        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
