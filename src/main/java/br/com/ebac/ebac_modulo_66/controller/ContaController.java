package br.com.ebac.ebac_modulo_66.controller;

import br.com.ebac.ebac_modulo_66.dto.ContaDTO;
import br.com.ebac.ebac_modulo_66.service.ContaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @GetMapping
    public ResponseEntity<List<ContaDTO>> buscarContas() {
        return ResponseEntity.created(URI.create("/api/v1/contas")).body(contaService.buscarContas());
    }

    @PostMapping
    public ResponseEntity<String> adicionarConta(@RequestBody ContaDTO contaDTO) {
        return ResponseEntity.created(URI.create("/api/v1/contas")).body(contaService.adicionarConta(contaDTO));
    }
}
