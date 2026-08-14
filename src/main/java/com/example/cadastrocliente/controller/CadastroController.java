package com.example.cadastrocliente.controller;

import com.example.cadastrocliente.dto.ClienteDto;
import com.example.cadastrocliente.service.CadastroClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/cadastro-cliente")
@Log4j2
@RequiredArgsConstructor
public class CadastroController {


    private final CadastroClienteService service;

    @GetMapping("/listar-todos")
    public ResponseEntity<List<ClienteDto>> listarClientes(){
        return ResponseEntity.ok(service.listarCliente());
    }

    @PostMapping("/salvar")
    public ResponseEntity<ClienteDto>salvarCliente(@RequestBody ClienteDto cliente){
        return ResponseEntity.ok(service.salvarCliente(cliente));
    }

}
