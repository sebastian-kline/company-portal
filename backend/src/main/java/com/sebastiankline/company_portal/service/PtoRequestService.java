package com.sebastiankline.company_portal.service;

import com.sebastiankline.company_portal.model.PtoRequest;
import com.sebastiankline.company_portal.model.PtoStatus;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.repository.PtoRequestRepository;
import com.sebastiankline.company_portal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PtoRequestService {

    private final PtoRequestRepository ptoRequestRepository;
    private final UserRepository userRepository;

    public PtoRequestService(PtoRequestRepository ptoRequestRepository, UserRepository userRepository) {
        this.ptoRequestRepository = ptoRequestRepository;
        this.userRepository = userRepository;
    }

    // CREATE a new PTO Request for a User
    public PtoRequest createPtoRequest(Long userId, PtoRequest ptoRequest) {
        User user = userRepository.findById(userId).orElse(null);

        if (user == null) { // Makes sure not to create a Pto Request for invalid user
            return null;
        }

        ptoRequest.setUser(user);
        ptoRequest.setStatus(PtoStatus.PENDING);

        return ptoRequestRepository.save(ptoRequest);

    }

    // GET ptoRequest by user ID
    public List<PtoRequest> getPtoRequestByUserId(Long userId) {
        return ptoRequestRepository.findByUserId(userId);
    }

    // GET all pto requests
    public List<PtoRequest> getAllPtoRequests() {
        return ptoRequestRepository.findAll();
    }

    // APPROVE pto
    public PtoRequest approvePto(Long ptoId) {
        PtoRequest pto = ptoRequestRepository.findById(ptoId).orElse(null);

        if(pto != null) {
            pto.setStatus(PtoStatus.APPROVED);
            return ptoRequestRepository.save(pto);
        }

        return null;
    }

    // DENY pto
    public PtoRequest denyPto(Long ptoId) {
        PtoRequest pto = ptoRequestRepository.findById(ptoId).orElse(null);

        if(pto != null) {
            pto.setStatus(PtoStatus.DENIED);
            return ptoRequestRepository.save(pto);
        }

        return null;
    }

}