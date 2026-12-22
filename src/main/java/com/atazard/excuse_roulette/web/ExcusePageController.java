package com.atazard.excuse_roulette.web;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.excuse.service.ExcuseService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ExcusePageController {

    static final String INDEX = "index";
    static final int ERROR_LENGTH = 50;

    final ExcuseService excuseService;

    final MessageSource messageSource;

    @GetMapping("/")
    String showIndex(Model model) {
        model.addAttribute("form", new ExcuseGenerationForm());
        populateFilters(model);

        return INDEX;
    }

    @GetMapping("/generate")
    String generate(@Valid @ModelAttribute("form")
                    ExcuseGenerationForm form,
                    BindingResult bindingResult, Model model, HttpServletResponse response, Locale locale) {
        populateFilters(model);

        if (bindingResult.hasErrors()) {
            model.addAttribute("validationMessages", getValidationMessages(bindingResult, locale));
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return INDEX;
        }

        ExcuseCriteria criteria = new ExcuseCriteria(form.getCategory(), form.getSeverity());

        List<Excuse> excuses = excuseService.generate(criteria, form.getCount());

        model.addAttribute("excuses", excuses);
        model.addAttribute("noResults", excuses.isEmpty());

        return INDEX;
    }

    Map<String, String> getValidationMessages(BindingResult bindingResult, Locale locale) {

        Map<String, String> messages = new HashMap<>();

        for (FieldError error : bindingResult.getFieldErrors()) {

            String resolvedMessage = messageSource.getMessage(error, locale);

            String rejectedValue = formatRejectedValue(error.getRejectedValue());

            String message = rejectedValue == null ? resolvedMessage : "\"" + rejectedValue + "\" " + resolvedMessage;

            messages.putIfAbsent(error.getField(), message);
        }

        return messages;
    }

    String formatRejectedValue(Object rejectedValue) {

        if (rejectedValue == null) {
            return null;
        }

        String value = rejectedValue.toString();

        if (value.isEmpty()) {
            return null;
        }

        return value.length() > ERROR_LENGTH ? value.substring(0, ERROR_LENGTH) + "..." : value;
    }

    void populateFilters(Model model) {
        model.addAttribute("categories", ExcuseCategory.values());
        model.addAttribute("severities",  ExcuseSeverity.values());
    }
}
