package KhushalPrep.net.controller;//package KhushalPrep.net.controller;
//
//import KhushalPrep.net.entity.JournalEntry;
//import KhushalPrep.net.service.JournalEntryService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("Api/journal-entries")
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    // ✅ Get all journal entries
//    @GetMapping
//    public List<JournalEntry> getAllEntries() {
//        return journalEntryService.getAllEntries();
//    }
//
//    // ✅ Get a journal entry by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
//        if (journalEntry.isPresent()){
//            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        return
//    }
//
//    // ✅ Create a new journal entry
//    @PostMapping
//    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
//        try {
//            myEntry.setDate(LocalDateTime.now());
//            journalEntryService.saveEntry(myEntry);
//            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        } catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//
//    // ✅ Update an existing journal entry
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(@PathVariable String id, @RequestBody JournalEntry updatedEntry) {
//        JournalEntry old = JournalEntryService.findById(id).orElse(null);
//        if (old != null){
//            old.setTitle(newEntry.getTitle() != null !newEntry.getTitle.equal("") ? new Entry.getTitle() : old.getTitle());
//        }
//    }
//
//
//    // ✅ Delete a journal entry
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteEntry(@PathVariable String id) {
//        journalEntryService.deleteEntry(id);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//        }
//}
//
//package KhushalPrep.net.controller;
//
//import KhushalPrep.net.entity.JournalEntry;
//import KhushalPrep.net.service.JournalEntryService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("api/journal-entries")
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    // ✅ Get all journal entries
//    @GetMapping
//    public List<JournalEntry> getAllEntries() {
//        return journalEntryService.getAllEntries();
//    }
//
//    // ✅ Get a journal entry by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
//        return journalEntry.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Create a new journal entry
//    @PostMapping
//    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
//        try {
//            // If your entity field is "date"
//            myEntry.setCreatedAt(LocalDateTime.now()); // ✅ Use setCreatedAt (not setDate)
//
//            JournalEntry savedEntry = journalEntryService.createEntry(myEntry);
//            return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    // ✅ Update an existing journal entry
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(@PathVariable String id, @RequestBody JournalEntry updatedEntry) {
//        Optional<JournalEntry> entry = journalEntryService.updateEntry(id, updatedEntry);
//        return entry.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Delete a journal entry
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteEntry(@PathVariable String id) {
//        boolean deleted = journalEntryService.deleteEntry(id);
//        return deleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//}
//
//package KhushalPrep.net.controller;
//
//import KhushalPrep.net.entity.JournalEntry;
//import KhushalPrep.net.entity.User;
//import KhushalPrep.net.service.JournalEntryService;
//import KhushalPrep.net.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("api/journal-entries")
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    @Autowired
//    private UserService userService;
//
//    // ✅ Get all journal entries
//    @GetMapping("{userName}")
//    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String userName) {
//        User user = userService.findByUserName(userName);
//        List<JournalEntry> entries = user.getJournalEntries();
//        if (entries.isEmpty()) {
//            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//        }
//        return new ResponseEntity<>(entries, HttpStatus.OK);
//    }
//
//    // ✅ Get a journal entry by ID
//    @GetMapping("/{UserName}")
//    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
//        return journalEntry.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Create a new journal entry
//    @PostMapping("{userName}")
//    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry, @PathVariable String userName) {
//        try {
//            journalEntryService.saveEntry(myEntry,userName);
//           return new  ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    // ✅ Update an existing journal entry
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(@PathVariable String id, @RequestBody JournalEntry updatedEntry) {
//        updatedEntry.setUpdatedAt(LocalDateTime.now());
//        Optional<JournalEntry> entry = journalEntryService.updateEntry(id, updatedEntry);
//        return entry.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Delete a journal entry
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteEntry(@PathVariable String id) {
//        boolean deleted = journalEntryService.deleteEntry(id);
//        return deleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//}

import KhushalPrep.net.entity.JournalEntry;
import KhushalPrep.net.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
//
//@RestController
//@RequestMapping("/journal")
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    // ✅ Create entry for a specific user
//    @PostMapping("/{userName}")
//    public ResponseEntity<JournalEntry> createEntryForUser(
//            @PathVariable String userName,
//            @RequestBody JournalEntry myEntry) {
//        try {
//            journalEntryService.saveEntry(myEntry, userName);
//            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    // ✅ Get all journal entries
//    @GetMapping("{userName}")
//    public ResponseEntity<List<JournalEntry>> getAllEntries() {
//        List<JournalEntry> entries = journalEntryService.getAllEntries();
//        return entries.isEmpty()
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(entries, HttpStatus.OK);
//    }
//
//    // ✅ Get a journal entry by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
//        return journalEntry.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Update an existing journal entry
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(
//            @PathVariable String id,
//            @RequestBody JournalEntry updatedEntry) {
//        updatedEntry.setUpdatedAt(LocalDateTime.now());
//        Optional<JournalEntry> entry = journalEntryService.updateEntry(id, updatedEntry);
//        return entry.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    // ✅ Delete a journal entry
//    @DeleteMapping("/{userName}/{id}")
//    public ResponseEntity<Void> deleteEntry(@PathVariable String id, @PathVariable String userName) {
//        boolean deleted = journalEntryService.deleteEntry(id, userName);
//        return deleted
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//}
//
//@RestController
//@RequestMapping("/journal")
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    @PostMapping("/{userName}")
//    public ResponseEntity<JournalEntry> createEntryForUser(
//            @PathVariable String userName,
//            @RequestBody JournalEntry myEntry) {
//        try {
//            journalEntryService.saveEntry(myEntry, userName);
//            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    // ✅ Get ALL journal entries from DB
//    @GetMapping
//    public ResponseEntity<List<JournalEntry>> getAllEntries() {
//        List<JournalEntry> entries = journalEntryService.getAllEntries();
//        return entries.isEmpty()
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(entries, HttpStatus.OK);
//    }
//
//    // ✅ Get ALL journal entries for a specific user
//    @GetMapping("/{userName}/entries")
//    public ResponseEntity<List<JournalEntry>> getEntriesByUser(@PathVariable String userName) {
//        List<JournalEntry> entries = journalEntryService.getEntriesByUser(userName);
//        return entries.isEmpty()
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(entries, HttpStatus.OK);
//    }
//    @PutMapping("/{id}")
//    public ResponseEntity<JournalEntry> updateEntry(
//            @PathVariable String id,
//            @RequestBody JournalEntry updatedEntry) {
//        updatedEntry.setUpdatedAt(LocalDateTime.now());
//        Optional<JournalEntry> entry = journalEntryService.updateEntry(id, updatedEntry);
//        return entry.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//}


//    @GetMapping("/user/{userName}")
//    public ResponseEntity<List<JournalEntry>> getEntriesForUser(@PathVariable String userName) {
//        List<JournalEntry> entries = journalEntryService.getEntriesByUser(userName);
//        return entries.isEmpty()
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(entries, HttpStatus.OK);
//    }

//    @GetMapping("/id/{id}")
//    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
//        return journalEntry.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }

//    @DeleteMapping("/{userName}/{id}")
//    public ResponseEntity<Void> deleteEntry(@PathVariable String id, @PathVariable String userName) {
//        boolean deleted = journalEntryService.deleteEntry(id, userName);
//        return deleted
//                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//}

//// ✅ Get ALL journal entries for a specific user
//@GetMapping("/{userName}/entries")
//public ResponseEntity<List<JournalEntry>> getEntriesByUser(@PathVariable String userName) {
//    List<JournalEntry> entries = journalEntryService.getEntriesByUser(userName);
//    return entries.isEmpty()
//            ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
//            : new ResponseEntity<>(entries, HttpStatus.OK);
//}

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    // Create entry for a specific user
    @PostMapping("/{userName}")
    public ResponseEntity<JournalEntry> createEntryForUser(
            @PathVariable String userName,
            @RequestBody JournalEntry myEntry) {
        try {
            journalEntryService.saveEntry(myEntry, userName);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // All entries (DB-wide)
    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAllEntries() {
        List<JournalEntry> entries = journalEntryService.getAllEntries();
        return entries.isEmpty() ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(entries);
    }

    // Entries for a specific user (NO ambiguous /{userName})
    @GetMapping("/user/{userName}")
    public ResponseEntity<List<JournalEntry>> getEntriesByUser(@PathVariable String userName) {
        List<JournalEntry> entries = journalEntryService.getEntriesByUser(userName);
        return entries.isEmpty() ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(entries);
    }

    // Get by id (prefix path OR use regex below)
    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getEntryById(@PathVariable String id) {
        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);
        return journalEntry.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Update by id
    @PutMapping("/id/{id}")
    public ResponseEntity<JournalEntry> updateEntry(
            @PathVariable String id,
            @RequestBody JournalEntry updatedEntry) {
        updatedEntry.setUpdatedAt(LocalDateTime.now());
        Optional<JournalEntry> entry = journalEntryService.updateEntry(id, updatedEntry);
        return entry.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Delete requires user + id
    @DeleteMapping("/{userName}/id/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable String userName, @PathVariable String id) {
        boolean deleted = journalEntryService.deleteEntry(id, userName);
        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
