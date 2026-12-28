package com.ecommerce.inventoryservice.service;

import com.ecommerce.inventoryservice.dto.ReserveBody;
import com.ecommerce.inventoryservice.dto.ReserveResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
public class InventoryRetryService {

    @Autowired
    private InventoryService inventoryService;

    public ReserveResponse reserveWithRetry(ReserveBody reserveBody) {

        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                return inventoryService.reserve(reserveBody);

            } catch (ObjectOptimisticLockingFailureException exception) {

                if (attempt == 3) {
                    throw exception;
                }
            }
        }
        throw new IllegalStateException("Unexpected retry execution");
    }
}
