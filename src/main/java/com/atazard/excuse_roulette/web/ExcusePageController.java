package com.atazard.excuse_roulette.web;

import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExcusePageController {

    @GetMapping("/")
    String index(Model model) {
        model.addAttribute("categories", ExcuseCategory.values());
        model.addAttribute("severities",  ExcuseSeverity.values());

        return "index";
    }
}
