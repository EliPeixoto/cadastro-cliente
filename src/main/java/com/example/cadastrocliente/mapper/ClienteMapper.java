package com.example.cadastrocliente.mapper;

import com.example.cadastrocliente.dto.ClienteDto;
import com.example.cadastrocliente.entities.Cliente;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

     List<Cliente> clientesDtoParaClientes(List<ClienteDto> dtos);
     List<ClienteDto> clientesParaClientesDto(List<Cliente> entity);
     ClienteDto toDto(Cliente entity);
     Cliente toEntity(ClienteDto dto);
}
