package org.example.java_web_dgnl1_001.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.java_web_dgnl1_001.model.Artwork;
import org.example.java_web_dgnl1_001.service.ArtworkService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class ArtworkController {
    private final ArtworkService service;

    @GetMapping
    public String list(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model
    ){
        Pageable pageable = PageRequest.of(page, 5);
        Page<Artwork> artworkPage = service.getAll(keyword, pageable);
        model.addAttribute("list", artworkPage.getContent());
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", artworkPage.getTotalPages());
        return "list";
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("artwork", new Artwork());
        return "form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute Artwork artwork,
            BindingResult result
    ){
        if (result.hasErrors()){
            return "form";
        }
        service.save(artwork);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model
    ){
        model.addAttribute("artwork", service.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id
    ){
        service.delete(id);
        return "redirect:/";
    }
}
