package com.raj.service.lock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.feign.UserServiceClient;
import com.raj.util.AvailabilityConstants;

@Service
public class AvailabilityLockMgmtServiceImpl
        implements IAvailabilityLockService {

    @Autowired
    private UserServiceClient userClient;

    @Override
    public boolean lockElectrician(
            Long electricianId) {

        return userClient
                .lockElectrician(
                        electricianId);
    }

    @Override
    public void unlockElectrician(
            Long electricianId) {

        userClient.updateAvailability(
                electricianId,
                AvailabilityConstants.AVAILABLE);
    }
}