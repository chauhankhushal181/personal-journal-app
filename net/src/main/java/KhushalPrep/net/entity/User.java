package KhushalPrep.net.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "user")
@Data
@NoArgsConstructor
public class User {

    @Id
    private String id;  // easier for JSON + Postman

    @Indexed(unique = true)
    private String userName;

    private String password;

    @DBRef(lazy = true)  // avoids unnecessary loading unless needed
    private List<JournalEntry> journalEntries = new ArrayList<>();
}
