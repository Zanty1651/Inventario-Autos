package com.inventarioAutos.autos_santiago.mapper;

import com.inventarioAutos.autos_santiago.dto.AutoRequest;
import com.inventarioAutos.autos_santiago.dto.AutoResponse;
import com.inventarioAutos.autos_santiago.model.Auto;

import org.springframework.stereotype.Component;  // ← Este falta

import java.util.List;
import java.util.stream.Collectors;


@Component
public class AutoMapper {

  
    public Auto toModel(AutoRequest request) {
        Auto auto = new Auto();
        auto.setMarca(request.getMarca());
        auto.setModelo(request.getModelo());
        auto.setPrecio(request.getPrecio());
        return auto;
    }

  
    public AutoResponse toResponse(Auto auto) {
        return new AutoResponse(
                auto.getId(),
                auto.getMarca(),
                auto.getModelo(),
                auto.getPrecio()
        );
    }

    public List<AutoResponse> toResponseList(List<Auto> autos) {
        return autos.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}