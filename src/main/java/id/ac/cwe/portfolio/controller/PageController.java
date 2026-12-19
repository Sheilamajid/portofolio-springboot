package id.ac.cwe.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import id.ac.cwe.portfolio.service.PortfolioService;

@Controller
public class PageController {
    private final PortfolioService portfolioService;

    public PageController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("profile", portfolioService.getProfile());
        model.addAttribute("educations", portfolioService.getEducations());
        model.addAttribute("skills", portfolioService.getSkills());
        model.addAttribute("projects", portfolioService.getAllProjects());
        return "index";
}
}
