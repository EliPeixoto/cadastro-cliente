package com.example.cadastrocliente.service;

import com.example.cadastrocliente.dto.ClienteDto;
import com.example.cadastrocliente.entities.Cliente;
import com.example.cadastrocliente.mapper.ClienteMapper;
import com.example.cadastrocliente.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CadastroClienteService {

    private ClienteRepository repository;
    private ClienteMapper mapper;

    public List<ClienteDto> listarCliente(){
        List<Cliente> clientes = repository.findAll();
        return mapper.clientesParaClientesDto(clientes);
    }

}
