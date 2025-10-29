//package KhushalPrep.net.controller;
//import KhushalPrep.net.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//import java.util.*;

//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//    private Map<Long,JournalEntry> journalEntries = new HashMap<>();
//
//    @GetMapping
//    public List<JournalEntry> getAll() {
//        return new ArrayList<>(journalEntries.values());
//    }
//
//    @PostMapping
//    public boolean createEntry(@RequestBody JournalEntry myEntry){
//        return true;
//    }
//
//    @GetMapping("id/{myId}")
//    public JournalEntry getJournalEntry(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//
//    @DeleteMapping("id/{myId}")
//    public JournalEntry deleteJournalEntry(@PathVariable Long myId){
//        return journalEntries.remove(myId);
//    }
//
//    @PutMapping("id/{id}")
//    public JournalEntry UpdateJournalEntry(@PathVariable Long id,@RequestBody JournalEntry myEntry){
//        return journalEntries.put(id, myEntry);
//    }
//}