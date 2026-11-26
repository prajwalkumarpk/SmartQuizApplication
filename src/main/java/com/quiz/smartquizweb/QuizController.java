package com.quiz.smartquizweb;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class QuizController {

    // Welcome page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Start quiz - receive player name
    @PostMapping("/start")
    public String startQuiz(
            @RequestParam String playerName,
            HttpSession session) {

        if (playerName.trim().isEmpty()) {
            return "redirect:/";
        }

        QuizManager quiz = new QuizManager();

        session.setAttribute("quiz", quiz);
        session.setAttribute("playerName", playerName.trim());
        session.setAttribute("currentQuestion", 0);

        return "redirect:/instructions";
    }

    // Display quiz instructions
    @GetMapping("/instructions")
    public String showInstructions(HttpSession session) {

        if (session.getAttribute("quiz") == null) {
            return "redirect:/";
        }

        return "instructions";
    }

    // Begin quiz after reading instructions
    @PostMapping("/begin")
    public String beginQuiz(HttpSession session) {

        if (session.getAttribute("quiz") == null) {
            return "redirect:/";
        }

        return "redirect:/quiz";
    }

    // Display question
    @GetMapping("/quiz")
    public String showQuiz(
            HttpSession session,
            Model model) {

        QuizManager quiz =
                (QuizManager) session.getAttribute("quiz");

        if (quiz == null) {
            return "redirect:/";
        }

        int currentQuestion =
                (int) session.getAttribute("currentQuestion");

        if (currentQuestion >= quiz.getTotalQuestions()) {
            return "redirect:/result";
        }

        Question question =
                quiz.getQuestions().get(currentQuestion);

        model.addAttribute("question", question);
        model.addAttribute("options", question.getOptions());

        model.addAttribute("questionNumber",
                currentQuestion + 1);

        model.addAttribute("totalQuestions",
                quiz.getTotalQuestions());

        model.addAttribute("playerName",
                session.getAttribute("playerName"));

        return "quiz";
    }

    // Submit answer
    @PostMapping("/answer")
    public String submitAnswer(
            @RequestParam(defaultValue = "0") int answer,
            HttpSession session) {

        QuizManager quiz =
                (QuizManager) session.getAttribute("quiz");

        if (quiz == null) {
            return "redirect:/";
        }

        int currentQuestion =
                (int) session.getAttribute("currentQuestion");

        if (currentQuestion >= quiz.getTotalQuestions()) {
            return "redirect:/result";
        }

        // Get current question
        Question question =
                quiz.getQuestions().get(currentQuestion);

        // Check answer
        boolean correct = question.isCorrect(answer);

        // Calculate score
        quiz.calculateScore(correct);

        // Move to next question
        session.setAttribute("currentQuestion",
                currentQuestion + 1);

        // Save score after final question
        if (currentQuestion + 1 >= quiz.getTotalQuestions()) {

            String playerName =
                    (String) session.getAttribute("playerName");

            LeaderboardService leaderboard =
                    new LeaderboardService();

            leaderboard.saveScore(
                    playerName,
                    quiz.getScore(),
                    quiz.getTotalQuestions()
            );

            return "redirect:/result";
        }

        return "redirect:/quiz";
    }

    // Display result
    @GetMapping("/result")
    public String showResult(
            HttpSession session,
            Model model) {

        QuizManager quiz =
                (QuizManager) session.getAttribute("quiz");

        if (quiz == null) {
            return "redirect:/";
        }

        model.addAttribute("playerName",
                session.getAttribute("playerName"));

        model.addAttribute("score",
                quiz.getScore());

        model.addAttribute("total",
                quiz.getTotalQuestions());

        double percentage =
                quiz.getScore() * 100.0 / quiz.getTotalQuestions();

        model.addAttribute("percentage", percentage);

        return "result";
    }

    // Display leaderboard
    @GetMapping("/leaderboard")
    public String showLeaderboard(Model model) {

        LeaderboardService leaderboard =
                new LeaderboardService();

        model.addAttribute(
                "leaderboard",
                leaderboard.getLeaderboard()
        );

        return "leaderboard";
    }
}