package com.sakshi.numberguessinggame.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Random;

@Controller
public class GameController {

    @GetMapping("/")
    public String startGame(HttpSession session, Model model) {

        int randomNumber = new Random().nextInt(100) + 1;

        session.setAttribute("number", randomNumber);
        session.setAttribute("attempts", 5);

        model.addAttribute("message", "🎯 Guess a number between 1 and 100");
        return "game";
    }

    @PostMapping("/guess")
    public String guessNumber(@RequestParam int guess,
                              HttpSession session,
                              Model model) {

        int number = (int) session.getAttribute("number");
        int attempts = (int) session.getAttribute("attempts");

        attempts--;
        session.setAttribute("attempts", attempts);

        if (guess == number) {
            model.addAttribute("message", "🎉 You won! Number was " + number);
        } else if (attempts == 0) {
            model.addAttribute("message", "😢 Game Over! Number was " + number);
        } else if (guess > number) {
            model.addAttribute("message", "📉 Too High! Attempts left: " + attempts);
        } else {
            model.addAttribute("message", "📈 Too Low! Attempts left: " + attempts);
        }

        return "game";
    }
}
