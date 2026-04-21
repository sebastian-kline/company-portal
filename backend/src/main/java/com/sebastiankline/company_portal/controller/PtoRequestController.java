package com.sebastiankline.company_portal.controller;

import com.sebastiankline.company_portal.model.PtoRequest;
import com.sebastiankline.company_portal.service.PtoRequestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pto")
public class PtoRequestController {

    private final PtoRequestService ptoRequestService;

    public PtoRequestController(PtoRequestService ptoRequestService) {
        this.ptoRequestService = ptoRequestService;
    }

    // POST
    @PostMapping("/{userId}")
    public ResponseEntity<PtoRequest> createPtoRequest(@PathVariable Long userId, @Valid @RequestBody PtoRequest ptoRequest) {
        PtoRequest created = ptoRequestService.createPtoRequest(userId, ptoRequest);

        if(created == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(created);

    }

    // GET
    @GetMapping("/{userId}")
    public List<PtoRequest> getPtoRequestsByUser(@PathVariable Long userId) {
        return ptoRequestService.getPtoRequestByUserId(userId);
    }
    @GetMapping("/all")
    public List<PtoRequest> getAllPtoRequests() {
        return ptoRequestService.getAllPtoRequests();
    }

    // APPROVE / DENY pto
    @PutMapping("/{ptoId}/approve")
    public ResponseEntity<PtoRequest> approvePto(@PathVariable Long ptoId) {
        PtoRequest pto = ptoRequestService.approvePto(ptoId);

        if (pto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pto);
    }
    @PutMapping("/{ptoId}/deny")
    public ResponseEntity<PtoRequest> denyPto(@PathVariable Long ptoId) {
        PtoRequest pto = ptoRequestService.denyPto(ptoId);

        if (pto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pto);
    }

}
