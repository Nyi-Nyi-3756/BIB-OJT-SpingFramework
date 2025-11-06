package com.example.ojt01.system.web.controller;

import com.example.ojt01.system.bl.service.mail.mailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class homeController {

    @GetMapping("/")
    public ModelAndView home() {
        ModelAndView view = new ModelAndView("index");
        return view;
    }

    @Autowired
    private mailService mailService;
    @GetMapping("/send-mail")
    public String sendMail() {
        String to = "receiver@example.com";
        String subject = "Test Email from Spring Boot";
        String text = "Hello! This is a test email sent from Spring Boot.";

        mailService.sendSimpleEmail(to, subject, text);
        return "Mail Sent Successfully!";
    }
}
