//package KhushalPrep.net.repository;
//
//import KhushalPrep.net.entity.JournalEntry;
//import jakarta.persistence.Id;
//import org.bson.types.ObjectId;
//import org.springframework.data.mongodb.repository.MongoRepository;
//
//import java.util.Optional;
//
//public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
//
//}
package KhushalPrep.net.repository;

import KhushalPrep.net.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
    // You can add custom query methods if needed, e.g.
    // List<JournalEntry> findByTitleContaining(String keyword);
}

