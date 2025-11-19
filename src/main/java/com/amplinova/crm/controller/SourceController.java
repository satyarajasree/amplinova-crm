package com.amplinova.crm.controller;

import com.amplinova.crm.dto.ApiResponse;
import com.amplinova.crm.dto.source.SourceRequest;
import com.amplinova.crm.dto.source.SourceResponse;
import com.amplinova.crm.service.SourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sources")
@RequiredArgsConstructor
public class SourceController {

    private final SourceService sourceService;

    /** Create new source (ADMIN only) */
    @PostMapping("/add-source")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('CREATE_SOURCE') or hasAuthority('*')")
    public ResponseEntity<ApiResponse> createSource(@RequestBody SourceRequest request) {
        SourceResponse response = sourceService.createSource(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Source created successfully", response));
    }

    /** Get all sources */
    @GetMapping("/get-all-sources")
    @PreAuthorize("hasAnyRole('ADMIN') or hasAuthority('GET_ALL_SOURCE') or hasAuthority('*')")
    public ResponseEntity<List<SourceResponse>> getAllSources() {
        return ResponseEntity.ok(sourceService.getAllSources());
    }

    /** Get single source by ID */
    @GetMapping("/get-source/{id}")
    @PreAuthorize("hasAnyRole('ADMIN') or hasAuthority('GET_SOURCE') or hasAuthority('*')")
    public ResponseEntity<SourceResponse> getSource(@PathVariable Long id) {
        return ResponseEntity.ok(sourceService.getSource(id));
    }

    /** Update source by ID (ADMIN only) */
    @PutMapping("/edit-source/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('UPDATE_SOURCE') or hasAuthority('*')")
    public ResponseEntity<ApiResponse> updateSource(@PathVariable Long id,
                                                    @RequestBody SourceRequest request) {
        SourceResponse response = sourceService.updateSource(id, request);
        return ResponseEntity.ok(ApiResponse.success("Source updated successfully", response));
    }

    /** Delete source by ID (ADMIN only) */
    @DeleteMapping("/delete-source/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('DELETE_SOURCE') or hasAuthority('*')")
    public ResponseEntity<ApiResponse> deleteSource(@PathVariable Long id) {
        sourceService.deleteSource(id);
        return ResponseEntity.ok(ApiResponse.success("Source deleted successfully", null));
    }
}
