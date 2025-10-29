package KhushalPrep.net.service;

import KhushalPrep.net.entity.JournalEntry;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

//public interface JournalEntryService {
//    void saveEntry(JournalEntry journalEntry, String userName);
//    List<JournalEntry> getAllEntries();
//    JournalEntry createEntry(JournalEntry entry, String user);
//    Optional<JournalEntry> getEntryById(String id);
//    Optional<JournalEntry> updateEntry(String id, JournalEntry entry);
//    boolean deleteEntry(String id);
//}


//public interface JournalEntryService {
//
//    // Save entry for a specific user
//    void saveEntry(JournalEntry journalEntry, String userName);
//
//    void deleteById(ObjectId id, String userName);
//
//    // Create a new entry (generic, without linking user explicitly)
//    JournalEntry createEntry(JournalEntry entry, String user);
//
//    // Get all entries
//    List<JournalEntry> getAllEntries();
//
//    // Get entry by ID
//    Optional<JournalEntry> getEntryById(String id);
//
//    // Update an entry
//    Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry);
//
//    // Delete entry by ID
//    boolean deleteEntry(String id, String userName);
//}


import KhushalPrep.net.entity.JournalEntry;

import java.util.List;
import java.util.Optional;
public interface JournalEntryService {

    // Create and link to user
    void saveEntry(JournalEntry journalEntry, String userName);

    // Create directly (not user-linked)
    JournalEntry createEntry(JournalEntry entry, String user);

    // Get all entries (admin-level use case)
    List<JournalEntry> getAllEntries();

    // Get single entry by ID
    Optional<JournalEntry> getEntryById(String id);

    // Update entry by ID
    Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry);

    // Delete entry belonging to a specific user
    boolean deleteEntry(String id, String userName);

    // Get all entries for a specific user
    List<JournalEntry> getEntriesByUser(String userName);
}
