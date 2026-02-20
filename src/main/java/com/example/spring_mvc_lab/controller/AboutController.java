package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Jordan from about page");
        model.addAttribute("tempatTanggalLahir", "Pekanbaru, 23 September 2005");
        model.addAttribute("alamat", "Pekanbaru, Riau");
        model.addAttribute("email", "2481033@unai.edu");
        model.addAttribute("noTelepon", "082283195667");
        model.addAttribute("pendidikan", "S1 Teknik Infromatika");
        model.addAttribute("hobi", "Playing Music");
        return "about";
    }
}
