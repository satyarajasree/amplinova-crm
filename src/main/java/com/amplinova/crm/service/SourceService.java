package com.amplinova.crm.service;


import com.amplinova.crm.dto.source.SourceRequest;
import com.amplinova.crm.dto.source.SourceResponse;
import java.util.List;

public interface SourceService {

    SourceResponse createSource(SourceRequest request);

    List<SourceResponse> getAllSources();

    SourceResponse getSource(Long id);

    SourceResponse updateSource(Long id, SourceRequest request);

    void deleteSource(Long id);
}

