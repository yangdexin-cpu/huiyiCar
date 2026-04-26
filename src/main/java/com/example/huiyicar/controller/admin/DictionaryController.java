package com.example.huiyicar.controller.admin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.huiyicar.common.Result;
import com.example.huiyicar.entity.Dictionary;
import com.example.huiyicar.service.DictionaryService;

@RestController
@RequestMapping("/admin/dictionary")
public class DictionaryController {
    @Autowired
    private DictionaryService dictionaryService;

    @GetMapping("/list")
    public Result<Map<String, Object>> list(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        List<Dictionary> dictionaries = dictionaryService.findAll();
        if (keyword != null && !keyword.isEmpty()) {
            String kw = keyword;
            dictionaries = dictionaries.stream()
                    .filter(d -> (d.getLabel() != null && d.getLabel().contains(kw))
                            || (d.getValue() != null && d.getValue().contains(kw))
                            || (d.getType() != null && d.getType().contains(kw)))
                    .toList();
        }
        result.put("dictionaries", dictionaries);
        result.put("keyword", keyword);
        return Result.success(result);
    }

    @GetMapping("/type/{type}")
    public Result<List<Dictionary>> getByType(@PathVariable String type) {
        return Result.success(dictionaryService.findByType(type));
    }

    @GetMapping("/detail/{id}")
    public Result<Dictionary> detail(@PathVariable Integer id) {
        Dictionary dictionary = dictionaryService.findById(id);
        if (dictionary == null) {
            return Result.error("字典不存在");
        }
        return Result.success(dictionary);
    }

    @PostMapping("/add")
    public Result<Dictionary> add(@RequestParam String type,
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
            return Result.success("添加成功", dictionary);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result<Dictionary> update(@RequestParam Integer id,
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
            return Result.success("更新成功", dictionary);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public Result<Void> delete(@RequestParam Integer id) {
        try {
            dictionaryService.deleteById(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
