package com.raj.service.lock;

public interface IAvailabilityLockService {

    boolean lockElectrician(Long electricianId);

    void unlockElectrician(Long electricianId);
}