package Mini.Full.stack.App.Assignment.service;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;

import Mini.Full.stack.App.Assignment.model.Document;
import Mini.Full.stack.App.Assignment.repository.DocumentRepository;

import java.io.File;
import java.util.List;

@Service
public class DocumentService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final DocumentRepository repo;

    public DocumentService(DocumentRepository repo) {
        this.repo = repo;
    }

    // ---------------- Upload File ----------------
    public Document uploadFile(MultipartFile file) throws Exception {

        // Ensure the upload directory exists
        File folder = new File(uploadDir);
        if (!folder.exists() && !folder.mkdirs()) {
            throw new Exception("Could not create upload directory: " + uploadDir);
        }

        // Sanitize the filename
        String originalFilename = file.getOriginalFilename().replaceAll("[^a-zA-Z0-9\\.\\-_ ]", "_");

        // Build full path
        File destFile = new File(folder, originalFilename);

        // Save the file
        file.transferTo(destFile);

        // Save file info to DB
        Document doc = new Document();
        doc.setFilename(originalFilename);
        doc.setFilepath(destFile.getAbsolutePath());
        doc.setFilesize(file.getSize());

        return repo.save(doc);
    }

    // ---------------- List All Files ----------------
    public List<Document> getAllDocuments() {
        return repo.findAll();
    }

    // ---------------- Download File ----------------
    public ResponseEntity<FileSystemResource> downloadFile(Long id) {
        Document doc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id: " + id));

        File file = new File(doc.getFilepath());
        if (!file.exists()) {
            throw new RuntimeException("File does not exist on server: " + doc.getFilepath());
        }

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=\"" + doc.getFilename() + "\"")
                .body(new FileSystemResource(file));
    }

    // ---------------- Delete File ----------------
    public String deleteFile(Long id) {
        Document doc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id: " + id));

        File file = new File(doc.getFilepath());
        if (file.exists()) file.delete();

        repo.delete(doc);
        return "Deleted successfully!";
    }
}
