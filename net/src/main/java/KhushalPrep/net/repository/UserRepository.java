package KhushalPrep.net.repository;

import KhushalPrep.net.entity.JournalEntry;
import KhushalPrep.net.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//public interface UserRepository extends MongoRepository <User, ObjectId> {
//User findByUserName(String userName);
//
//}
@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String userName);
}

//@Repository
//public interface UserRepository extends MongoRepository<User, ObjectId> {
//    // Find by exact username
//    User findByUserName(String userName);
//
//    // Find ignoring case
//    User findByUserNameIgnoreCase(String userName);
//
//    // Optional return type (better for null safety)
//    Optional<User> findByUserName(String userName);
//}
