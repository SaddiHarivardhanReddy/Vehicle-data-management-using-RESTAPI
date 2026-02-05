package com.codegnan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.VehicleDto;
import com.codegnan.service.VehicleService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create vehicle")
    public VehicleDto create(@Valid @RequestBody VehicleDto dto) {
        return service.saveVehicle(dto);
    }

    @GetMapping("/{id}")
    public VehicleDto get(@PathVariable Integer id) {
        return service.findByVehicleId(id);
    }

    @GetMapping
    public List<VehicleDto> getAll() {
        return service.findAllVehicles();
    }

    @PutMapping("/{id}")
    public VehicleDto update(
            @PathVariable Integer id,
            @Valid@RequestBody VehicleDto dto) {
        return service.updateVehicle(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.deleteByVehicleId(id);
    }

    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<VehicleDto> bulkCreate(
            @RequestBody List<@Valid VehicleDto> dtos) {
        return service.saveAllVehicles(dtos);
    }
}
