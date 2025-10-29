package KhushalPrep.net.entity;//package KhushalPrep.net.entity;
//
//import org.bson.types.ObjectId;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import java.time.LocalDateTime;
//
//@Document(collection = "journal_entries")
//public class JournalEntry {
//
//    @Id
//    private ObjectId id;   // MongoDB ObjectId
//
//    private String title;
//    private String content;
//
//    private LocalDateTime createdAt;   // when entry is created
//    private LocalDateTime updatedAt;   // when entry is last updated
//
//    // --- Getters & Setters ---
//
//    public ObjectId getId() {
//        return id;
//    }
//
//    public void setId(ObjectId id) {
//        this.id = id;
//    }
//
//    // For exposing id as string in APIs if needed
//    public String getIdAsString() {
//        return id != null ? id.toHexString() : null;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(LocalDateTime createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public LocalDateTime getUpdatedAt() {
//        return updatedAt;
//    }
//
//    public void setUpdatedAt(LocalDateTime updatedAt) {
//        this.updatedAt = updatedAt;
//    }
//
//    @Override
//    public String toString() {
//        return "JournalEntry{" +
//                "id=" + (id != null ? id.toHexString() : null) +
//                ", title='" + title + '\'' +
//                ", content='" + content + '\'' +
//                ", createdAt=" + createdAt +
//                ", updatedAt=" + updatedAt +
//                '}';
//    }
//}



import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "journal_entries")
@Getter
@Setter
@NoArgsConstructor
public class JournalEntry {

    @Id
    private ObjectId id;   // MongoDB ObjectId

    private String title;
    private String content;

    private LocalDateTime createdAt;   // set when entry is created
    private LocalDateTime updatedAt;   // set when entry is updated

}
    // --- Getters & Setters ---

//    public ObjectId getId() {
//        return id;
//    }
//
//    public void setId(ObjectId id) {
//        this.id = id;
//    }
//
//    // To expose ObjectId as string if needed
//    public String getIdAsString() {
//        return id != null ? id.toHexString() : null;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(LocalDateTime createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public LocalDateTime getUpdatedAt() {
//        return updatedAt;
//    }
//
//    public void setUpdatedAt(LocalDateTime updatedAt) {
//        this.updatedAt = updatedAt;
//    }
//
//    @Override
//    public String toString() {
//        return "JournalEntry{" +
//                "id=" + (id != null ? id.toHexString() : null) +
//                ", title='" + title + '\'' +
//                ", content='" + content + '\'' +
//                ", createdAt=" + createdAt +
//                ", updatedAt=" + updatedAt +
//                '}';
//    }
//}
