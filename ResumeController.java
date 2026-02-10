package com.example.resumebuilder.controller;

import com.example.resumebuilder.model.Resume;
import com.example.resumebuilder.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("resume", new Resume());
        return "index";
    }

    @PostMapping("/create")
    public String createResume(@ModelAttribute Resume resume, Model model) {
        try {
            resumeService.saveResume(resume);
            model.addAttribute("resume", resume);
            return "resume";
        } catch (IOException e) {
            model.addAttribute("error", "Error saving resume: " + e.getMessage());
            return "index";
        }
    }

    @GetMapping("/load")
    public String loadResumeForm() {
        return "load";
    }

    @PostMapping("/load")
    public String loadResume(@RequestParam String name, Model model) {
        try {
            Resume resume = resumeService.loadResume(name);
            model.addAttribute("resume", resume);
            return "resume";
        } catch (IOException e) {
            model.addAttribute("error", "Error loading resume: " + e.getMessage());
            return "load";
        }
    }

    @GetMapping("/generate-pdf")
    public String generatePdf(@RequestParam String name, Model model) {
        try {
            Resume resume = resumeService.loadResume(name);
            String pdfPath = "resumes/" + name.replaceAll("\\s+", "_") + ".pdf";
            resumeService.generatePdf(resume, pdfPath);
            model.addAttribute("pdfPath", pdfPath);
            return "pdf-generated";
        } catch (IOException e) {
            model.addAttribute("error", "Error generating PDF: " + e.getMessage());
            return "resume";
        }
    }
}
