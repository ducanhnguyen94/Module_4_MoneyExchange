package com.codegym.moneyexchange.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExchangeController {

    @RequestMapping("/")
    public String frontPage() {
        return "index";
    }

    @PostMapping("/")
    public String calculate(@RequestParam("usd") String usdString, Model model) {
        Integer usd = -1, vnd;
        try {
            usd = Integer.parseInt(usdString);
        } catch (NumberFormatException e) {
            System.out.println("Cannot convert to USD!");
        }

        vnd = usd * 26000;

        String msg;
        if (vnd < 0) {
            msg = "Invalid input!";
        } else {
            msg = vnd.toString();
        }

        model.addAttribute("message", msg);
        model.addAttribute("usd", usdString);
        return "index";
    }
}
