//package KhushalPrep.net.service;
//
//import KhushalPrep.net.entity.JournalEntry;
//import KhushalPrep.net.repository.JournalEntryRepository;
//import org.bson.types.ObjectId;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class JournalEntryServiceImpl implements JournalEntryService {
//
//    @Autowired
//    private JournalEntryRepository journalEntryRepository;
//
//    @Override
//    public List<JournalEntry> getAllEntries() {
//        return journalEntryRepository.findAll();
//    }
//
////    @Override
////    public JournalEntry createEntry(JournalEntry entry) {
////        entry.setCreatedAt(LocalDateTime.now());
////        return journalEntryRepository.save(entry);
////    }
//
//    @Override
//    public Optional<JournalEntry> getEntryById(String id) {
//        return journalEntryRepository.findById(new ObjectId(id));
//    }
//
////    @Override
////    public Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry) {
////        Optional<JournalEntry> existingEntry = journalEntryRepository.findById(new ObjectId(id));
////
////        if (existingEntry.isPresent()) {
////            JournalEntry entry = existingEntry.get();
////            entry.setTitle(updatedEntry.getTitle());
////            entry.setContent(updatedEntry.getContent());
////            entry.setCreatedAt(LocalDateTime.now()); // using single date field
////            return Optional.of(journalEntryRepository.save(entry));
////        }
////        return Optional.empty();
////    }
//
//    @Override
//    public boolean deleteEntry(String id) {
//        ObjectId objectId = new ObjectId(id);
//        if (journalEntryRepository.existsById(objectId)) {
//            journalEntryRepository.deleteById(objectId);
//            return true;
//        }
//        return false;
//    }
//
//    @Override
//    public JournalEntry createEntry(JournalEntry entry) {
//        entry.setCreatedAt(LocalDateTime.now());
//        return journalEntryRepository.save(entry);
//    }
//
//    @Override
//    public Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry) {
//        Optional<JournalEntry> existingEntry = journalEntryRepository.findById(new ObjectId(id));
//        if (existingEntry.isPresent()) {
//            JournalEntry entry = existingEntry.get();
//            entry.setTitle(updatedEntry.getTitle());
//            entry.setContent(updatedEntry.getContent());
//            entry.setUpdatedAt(LocalDateTime.now()); // updated timestamp
//            return Optional.of(journalEntryRepository.save(entry));
//        }
//        return Optional.empty();
//    }
//}

//package KhushalPrep.net.service;
//
//import KhushalPrep.net.entity.JournalEntry;
//import KhushalPrep.net.entity.User;
//import KhushalPrep.net.repository.JournalEntryRepository;
//import org.bson.types.ObjectId;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class JournalEntryServiceImpl implements JournalEntryService {
//
//    @Autowired
//    private JournalEntryRepository journalEntryRepository;
//
//    @Autowired
//    private UserService userService;
//
//    public void saveEntry(JournalEntry  journalEntry , String userName){
//        User user = userService.findByUserName(userName);
//        journalEntry.setCreatedAt(LocalDateTime.now());
//        JournalEntry saved = journalEntryRepository.save(journalEntry);
//        user.getJournalEntries().add(saved);
//        userService.saveEntry(user);
//    }
//
//    @Override
//    public List<JournalEntry> getAllEntries() {
//        return journalEntryRepository.findAll();
//    }
//
//    @Override
//    public JournalEntry createEntry(JournalEntry entry, String user) {
//        entry.setCreatedAt(LocalDateTime.now());
//        entry.setUpdatedAt(LocalDateTime.now()); // set updatedAt same as createdAt initially
//        return journalEntryRepository.save(entry);
//    }
//
//    @Override
//    public Optional<JournalEntry> getEntryById(String id) {
//        return journalEntryRepository.findById(new ObjectId(id));
//    }
//
//    @Override
//    public Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry) {
//        Optional<JournalEntry> existingEntry = journalEntryRepository.findById(new ObjectId(id));
//
//        if (existingEntry.isPresent()) {
//            JournalEntry entry = existingEntry.get();
//            if (updatedEntry.getTitle() != null && !updatedEntry.getTitle().isEmpty()) {
//                entry.setTitle(updatedEntry.getTitle());
//            }
//            if (updatedEntry.getContent() != null && !updatedEntry.getContent().isEmpty()) {
//                entry.setContent(updatedEntry.getContent());
//            }
//            entry.setUpdatedAt(LocalDateTime.now());
//            return Optional.of(journalEntryRepository.save(entry));
//        }
//        return Optional.empty();
//    }
//
//    @Override
//    public boolean deleteEntry(String id) {
//        ObjectId objectId = new ObjectId(id);
//        if (journalEntryRepository.existsById(objectId)) {
//            journalEntryRepository.deleteById(objectId);
//            return true;
//        }
//        return false;
//    }
//}

package KhushalPrep.net.service;

import KhushalPrep.net.entity.JournalEntry;
import KhushalPrep.net.entity.User;
import KhushalPrep.net.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryServiceImpl implements JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    @Override
    public void saveEntry(JournalEntry journalEntry, String userName) {
        User user = userService.findByUserName(userName);
        journalEntry.setCreatedAt(LocalDateTime.now());
        JournalEntry saved = journalEntryRepository.save(journalEntry);

        user.getJournalEntries().add(saved);
        userService.saveEntry(user);
    }

    public void deleteById(ObjectId id, String userName){
        User user = userService.findByUserName(userName);
        user.getJournalEntries().removeIf(x -> x.getId().equals(id));
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);
    }

    @Override
    public List<JournalEntry> getAllEntries() {
        return journalEntryRepository.findAll();
    }

    @Override
    public JournalEntry createEntry(JournalEntry entry, String user) {
        entry.setCreatedAt(LocalDateTime.now());
        entry.setUpdatedAt(LocalDateTime.now());
        return journalEntryRepository.save(entry);
    }

//    @Override
//    public Optional<JournalEntry> getEntryById(String id) {
//        return journalEntryRepository.findById(new ObjectId(id));
//    }
    @Override
    public Optional<JournalEntry> getEntryById(String id) {
        if (!ObjectId.isValid(id)) return Optional.empty(); // prevents IllegalArgumentException
        return journalEntryRepository.findById(new ObjectId(id));
    }

    @Override
    public Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry) {
        Optional<JournalEntry> existingEntry = journalEntryRepository.findById(new ObjectId(id));

        if (existingEntry.isPresent()) {
            JournalEntry entry = existingEntry.get();
            if (updatedEntry.getTitle() != null && !updatedEntry.getTitle().isEmpty()) {
                entry.setTitle(updatedEntry.getTitle());
            }
            if (updatedEntry.getContent() != null && !updatedEntry.getContent().isEmpty()) {
                entry.setContent(updatedEntry.getContent());
            }
            entry.setUpdatedAt(LocalDateTime.now());
            return Optional.of(journalEntryRepository.save(entry));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteEntry(String id, String userName) {
        ObjectId objectId = new ObjectId(id);
        if (journalEntryRepository.existsById(objectId)) {
            // also remove from user’s list
            deleteById(objectId, userName);
            return true;
        }
        return false;
    }

    @Override
    public List<JournalEntry> getEntriesByUser(String userName) {
        User user = userService.findByUserName(userName);
        return user != null ? user.getJournalEntries() : List.of();
    }
}


