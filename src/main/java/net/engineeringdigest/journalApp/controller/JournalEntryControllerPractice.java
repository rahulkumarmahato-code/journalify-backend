package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
public class JournalEntryControllerPractice {

private Map<Long,JournalEntry> journalEntries = new HashMap<>();

@GetMapping
public List<JournalEntry> getAll(){
    return new ArrayList<>(journalEntries.values());
}

@PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
//    journalEntries.put(myEntry.getId(), myEntry);
    return true;
}

//Get By Id
    @GetMapping("id/{myId}")
   public JournalEntry getJournalEntryById(@PathVariable Long myId){
     return journalEntries.get(myId);
    }

    // Delete by Id
    @DeleteMapping("id/{myId}")
    public JournalEntry deleteJournalEntryById(@PathVariable Long myId){
        return journalEntries.remove(myId);
    }

    // Update by Id
    @PutMapping("id/{myId}")
    public JournalEntry updateJournalEntryById(@PathVariable Long myId, @RequestBody JournalEntry myEntry){
        return journalEntries.put(myId, myEntry);
    }

}
