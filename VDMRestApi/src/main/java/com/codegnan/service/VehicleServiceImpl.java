package com.codegnan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.VehicleDto;
import com.codegnan.entity.Vehicle;
import com.codegnan.exceptions.VehicleNotFoundException;
import com.codegnan.mapper.VehicleMapper;
import com.codegnan.repository.VehicleRepository;

@Service
public class VehicleServiceImpl implements VehicleService {

    private static final Logger log =
            LoggerFactory.getLogger(VehicleServiceImpl.class);

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    public VehicleServiceImpl(
            VehicleRepository vehicleRepository,
            VehicleMapper vehicleMapper) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
    }

    @Override
    public VehicleDto saveVehicle(VehicleDto vehicleDto) {
        log.info("Saving vehicle {}", vehicleDto.getVehicleNumber());
        Vehicle vehicle = vehicleMapper.toEntity(vehicleDto);
        Vehicle saved = vehicleRepository.save(vehicle);
        return vehicleMapper.toDto(saved);
    }

    @Override
    public VehicleDto findByVehicleId(Integer vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with id " + vehicleId));
        return vehicleMapper.toDto(vehicle);
    }

    @Override
    public List<VehicleDto> findAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public VehicleDto updateVehicle(Integer vehicleId, VehicleDto vehicleDto) {

        Vehicle existing = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with id " + vehicleId));

        // MapStruct handles updates safely
        Vehicle updatedVehicle = vehicleMapper.toEntity(vehicleDto);
        updatedVehicle.setVehicleId(existing.getVehicleId());

        Vehicle saved = vehicleRepository.save(updatedVehicle);
        return vehicleMapper.toDto(saved);
    }

    @Override
    public void deleteByVehicleId(Integer vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with id " + vehicleId));
        vehicleRepository.delete(vehicle);
    }

    @Override
    public List<VehicleDto> saveAllVehicles(List<VehicleDto> vehicleDtos) {
        List<Vehicle> vehicles = vehicleDtos.stream()
                .map(vehicleMapper::toEntity)
                .collect(Collectors.toList());

        return vehicleRepository.saveAll(vehicles)
                .stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }
}
