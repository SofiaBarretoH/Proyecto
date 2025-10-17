package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Usuario;
import com.empresa.crudmixto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login"; // busca login.html
    }

    @GetMapping("/register")
    public String register() {
        return "register"; // busca register.html
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password, Model model) {
        if (usuarioRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Usuario ya existe");
            return "register";
        }
        Usuario user = new Usuario();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        usuarioRepository.save(user);
        return "redirect:/login?success";
    }

    @GetMapping("/empleados")
    public String dashboard() {
        return "empleados"; // aquí luego ponemos el menú bonito
    }
}
