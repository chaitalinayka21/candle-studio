package com.example.candle.controller;

import com.example.candle.model.Candle;
import com.example.candle.repository.CandleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Controller
public class CandleWebController {

    private static final Logger log = LoggerFactory.getLogger(CandleWebController.class);
    private final CandleRepository repository;

    public CandleWebController(CandleRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/candles/new";
    }

    // PAGE 1: Enter Candle Details
    @GetMapping("/candles/new")
    public String showForm() {
        log.info("Opened Page 1: Enter Candle Details");
        return "candle-form";
    }

    // Save Form & Redirect to Page 2
    @PostMapping("/candles/save")
    public String saveCandle(
            @RequestParam("candleTitle") String title,
            @RequestParam("candleDescription") String description,
            @RequestParam(value = "candleImage", required = false) MultipartFile imageFile,
            RedirectAttributes redirectAttributes) throws IOException {

        log.info("Saving new candle from form: {}", title);
        Candle candle = new Candle();
        candle.setTitle(title);
        candle.setDescription(description);

        if (imageFile != null && !imageFile.isEmpty()) {
            String contentType = imageFile.getContentType() != null ? imageFile.getContentType() : "image/png";
            String base64 = Base64.getEncoder().encodeToString(imageFile.getBytes());
            candle.setImageDataUrl("data:" + contentType + ";base64," + base64);
        }

        Candle saved = repository.save(candle);
        redirectAttributes.addFlashAttribute("submitted", true);
        return "redirect:/candles?id=" + saved.getId();
    }

    // PAGE 2: View & Display Candle Details
    @GetMapping("/candles")
    public String viewCandles(@RequestParam(value = "id", required = false) Long id, Model model) {
        log.info("Opened Page 2: View Candle Details (id={})", id);
        List<Candle> candles = repository.findAll();
        model.addAttribute("candles", candles);

        Candle selected = null;
        if (id != null) {
            selected = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Candle not found with ID: " + id));
        } else if (!candles.isEmpty()) {
            selected = candles.get(candles.size() - 1);
        }

        model.addAttribute("selectedCandle", selected);
        return "candle-detail";
    }
}