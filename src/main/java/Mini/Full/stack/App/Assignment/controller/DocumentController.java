package Mini.Full.stack.App.Assignment.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import Mini.Full.stack.App.Assignment.model.Document;
import Mini.Full.stack.App.Assignment.service.DocumentService;

import java.util.List;

@RestController
@RequestMapping("/documents")
@CrossOrigin(origins = "http://localhost:5173")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    // ---------------- Upload File ----------------
    @PostMapping("/upload")
    public Document uploadFile(@RequestParam("file") MultipartFile file) throws Exception {
        return service.uploadFile(file);
    }

    // ---------------- List All Files ----------------
    @GetMapping
    public List<Document> listFiles() {
        return service.getAllDocuments();
    }

    // ---------------- Download File ----------------
    @GetMapping("/{id}")
    public ResponseEntity<FileSystemResource> downloadFile(@PathVariable Long id) {
        return service.downloadFile(id);
    }

    // ---------------- Delete File ----------------
    @DeleteMapping("/{id}")
    public String deleteFile(@PathVariable Long id) {
        return service.deleteFile(id);
    }
}
