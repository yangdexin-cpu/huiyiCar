package com.example.huiyicar.controller.admin;

import com.example.huiyicar.entity.Dictionary;
import com.example.huiyicar.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/dictionary")
public class DictionaryController {
    @Autowired
    private DictionaryService dictionaryService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                      Model model) {
        List<Dictionary> dictionaries = dictionaryService.findAll();
        if (keyword != null && !keyword.isEmpty()) {
            String kw = keyword;
            dictionaries = dictionaries.stream()
                    .filter(d -> (d.getLabel() != null && d.getLabel().contains(kw))
                            || (d.getValue() != null && d.getValue().contains(kw)))
                    .toList();
        }
        model.addAttribute("dictionaries", dictionaries);
        model.addAttribute("keyword", keyword);
        model.addAttribute("activeMenu", "dictionary");
        return "admin/dictionary/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "admin/dictionary/add";
    }

    @PostMapping("/add")
    @ResponseBody
    public String add(@RequestParam String type,
                     @RequestParam String label,
                     @RequestParam String value,
                     @RequestParam(defaultValue = "0") Integer sort) {
        try {
            Dictionary dictionary = new Dictionary();
            dictionary.setType(type);
            dictionary.setLabel(label);
            dictionary.setValue(value);
            dictionary.setSort(sort);
            dictionaryService.insert(dictionary);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("dictionary", dictionaryService.findById(id));
        return "admin/dictionary/edit";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestParam Integer id,
                       @RequestParam String type,
                       @RequestParam String label,
                       @RequestParam String value,
                       @RequestParam(defaultValue = "0") Integer sort) {
        try {
            Dictionary dictionary = new Dictionary();
            dictionary.setId(id);
            dictionary.setType(type);
            dictionary.setLabel(label);
            dictionary.setValue(value);
            dictionary.setSort(sort);
            dictionaryService.update(dictionary);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer id) {
        try {
            dictionaryService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }
}

