package com.re.theme.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme_pref", defaultValue = "light") String theme,
            Model model) {

        model.addAttribute("theme", theme);
        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String themeValue, HttpServletResponse response) {

        Cookie cookie = new Cookie("theme_pref", themeValue);

        cookie.setMaxAge(30 * 24 * 60 * 60);

        cookie.setPath("/");

        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/";
    }
}