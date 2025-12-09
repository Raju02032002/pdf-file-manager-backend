package Mini.Full.stack.App.Assignment.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;
    private String filepath;
    private long filesize;

    private LocalDateTime createdAt = LocalDateTime.now();
}
