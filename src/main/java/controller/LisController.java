
package com.lis.lisproject.controller;

import com.lis.lisproject.entity.Patient;
import com.lis.lisproject.service.LisService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LisController {

    private final LisService lisService;

    public LisController(LisService lisService) {
        this.lisService = lisService;
    }

    @GetMapping("/")
    public String homePage() {
        return "redirect:/lis";
    }

    @GetMapping("/lis")
    public String showForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "lis";
    }

    @PostMapping("/lis/save")
    public String saveRecord(
            @ModelAttribute("patient") Patient patient,
            @RequestParam("testName") String testName,
            @RequestParam("testStatus") String testStatus,
            @RequestParam("resultValue") String resultValue,
            @RequestParam("resultStatus") String resultStatus,
            RedirectAttributes redirectAttributes) {

        lisService.saveRecord(
                patient,
                testName,
                testStatus,
                resultValue,
                resultStatus
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "Record saved successfully."
        );

        return "redirect:/lis";
    }
}
