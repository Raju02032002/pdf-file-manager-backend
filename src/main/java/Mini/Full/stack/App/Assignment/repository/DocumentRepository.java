package Mini.Full.stack.App.Assignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Mini.Full.stack.App.Assignment.model.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {

	Document save(Document doc);
}
