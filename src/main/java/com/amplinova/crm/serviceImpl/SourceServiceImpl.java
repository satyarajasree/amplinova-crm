package com.amplinova.crm.serviceImpl;

import com.amplinova.crm.dto.source.SourceRequest;
import com.amplinova.crm.dto.source.SourceResponse;
import com.amplinova.crm.entity.Source;
import com.amplinova.crm.entity.User;
import com.amplinova.crm.repository.SourceRepository;
import com.amplinova.crm.service.SourceService;
import com.amplinova.crm.util.LoggedInUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SourceServiceImpl implements SourceService {

    private final SourceRepository sourceRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    /** Create a new source */
    @Override
    public SourceResponse createSource(SourceRequest request) {
        User user = loggedInUserUtil.get();

        if (sourceRepository.existsByName(request.getName())) {
            throw new RuntimeException("Source already exists");
        }

        Source source = Source.builder()
                .name(request.getName())
                .createdAt(LocalDateTime.now())
                .createdBy(user)
                .build();

        sourceRepository.save(source);

        return mapToResponse(source);
    }

    /** Get all sources */
    @Override
    public List<SourceResponse> getAllSources() {
        return sourceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /** Get a single source by ID */
    @Override
    public SourceResponse getSource(Long id) {
        Source source = sourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Source not found"));
        return mapToResponse(source);
    }

    /** Update a source by ID */
    @Override
    public SourceResponse updateSource(Long id, SourceRequest request) {
        User user = loggedInUserUtil.get();

        Source source = sourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Source not found"));

        if (sourceRepository.existsByName(request.getName()) &&
                !source.getName().equals(request.getName())) {
            throw new RuntimeException("Source name already exists");
        }

        source.setName(request.getName());
        sourceRepository.save(source);

        return mapToResponse(source);
    }

    /** Delete a source by ID */
    @Override
    public void deleteSource(Long id) {
        Source source = sourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Source not found"));
        sourceRepository.delete(source);
    }

    /** Map entity to DTO */
    private SourceResponse mapToResponse(Source s) {
        return SourceResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .createdBy(s.getCreatedBy() != null ? s.getCreatedBy().getFullName() : "Unknown")
                .createdAt(s.getCreatedAt() != null ? s.getCreatedAt().toString() : null)
                .build();
    }
}
