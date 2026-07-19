package ocr.poc.repository;

import ocr.poc.model.SupportRequest;
import ocr.poc.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, UUID> {

    List<SupportRequest> findAllByUserIdAndType(UUID userId, String type);
    boolean existsByUserIdAndId(UUID userId, UUID requestId);
}
