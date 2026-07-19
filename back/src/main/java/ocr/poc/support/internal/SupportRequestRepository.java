package ocr.poc.support.internal;

import ocr.poc.support.RequestType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, UUID> {

    List<SupportRequest> findAllByUserIdAndType(UUID userId, RequestType type);
    boolean existsByUserIdAndId(UUID userId, UUID requestId);

    List<SupportRequest> findAllByType(RequestType type);
}
