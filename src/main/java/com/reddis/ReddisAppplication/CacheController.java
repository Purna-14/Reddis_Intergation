package com.reddis.ReddisAppplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cache")
public class CacheController {

    @Autowired
    private CacheService cacheService;

    @PostMapping("/save")
    public String save(@RequestParam String key, @RequestParam String value) {
        cacheService.save(key, value);
        return "Saved!";
    }

    @GetMapping("/get")
    public Object get(@RequestParam String key) {
        return cacheService.get(key);
    }
    @DeleteMapping("/delete")
    public String delete(@RequestParam String key) {
        cacheService.delete(key);
        return "Deleted!";
    }
}
