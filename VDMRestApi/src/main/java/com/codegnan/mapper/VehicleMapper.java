package com.codegnan.mapper;

import org.mapstruct.Mapper;
import com.codegnan.dto.VehicleDto;
import com.codegnan.entity.Vehicle;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    VehicleDto toDto(Vehicle vehicle);

    Vehicle toEntity(VehicleDto vehicleDto);
}
