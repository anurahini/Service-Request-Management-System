package com.srms.service;

import com.srms.model.ServiceRequest;
import com.srms.repository.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private FileHandlingService fileHandlingService;

    public ServiceRequest createRequest(ServiceRequest request) {
        ServiceRequest saved = requestRepository.save(request);
        fileHandlingService.saveRequestLog(saved);
        return saved;
    }

    public List<ServiceRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public Optional<ServiceRequest> getRequestById(Long id) {
        return requestRepository.findById(id);
    }

    public ServiceRequest updateRequestStatus(Long id, String status) {
        Optional<ServiceRequest> opt = requestRepository.findById(id);
        if (opt.isPresent()) {
            ServiceRequest req = opt.get();
            req.setStatus(status);
            ServiceRequest saved = requestRepository.save(req);
            fileHandlingService.saveRequestLog(saved);
            return saved;
        }
        return null;
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }
}
