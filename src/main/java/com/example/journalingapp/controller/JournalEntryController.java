
package com.example.journalingapp.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntryMap = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journalEntryMap.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry entry) {
        journalEntryMap.put(entry.getId(), entry);
        return true;
    }

    @DeleteMapping("id/{id}")
    public JournalEntry delete(@PathVariable long id) {
        return journalEntryMap.remove(id);
    }

    @GetMapping("id/{id}")
    public JournalEntry getEntry(@PathVariable long id) {
        return journalEntryMap.get(id);
    }

    @PutMapping("id")
    public boolean putEntry(@RequestBody JournalEntry entry){
        journalEntryMap.put(entry.getId(), entry);
        return true;
    }
}