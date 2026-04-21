package com.sebastiankline.company_portal.repository;

import com.sebastiankline.company_portal.model.PtoRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PtoRequestRepository extends JpaRepository<PtoRequest, Long> {

    List<PtoRequest> findByUserId(Long userId);

    void deleteByUserId(Long userId);

}
