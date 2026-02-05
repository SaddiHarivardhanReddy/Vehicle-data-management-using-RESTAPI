package com.codegnan.service;

import java.util.List;
import com.codegnan.dto.VehicleDto;

public interface VehicleService {

    VehicleDto saveVehicle(VehicleDto vehicleDto);

    VehicleDto findByVehicleId(Integer vehicleId);

    List<VehicleDto> findAllVehicles();

    VehicleDto updateVehicle(Integer vehicleId, VehicleDto vehicleDto);

    void deleteByVehicleId(Integer vehicleId);

    List<VehicleDto> saveAllVehicles(List<VehicleDto> vehicleDtos);
}
