package br.com.ebac.ebac_modulo_66.service;

import br.com.ebac.ebac_modulo_66.dto.ContaDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContaService {

    List<ContaDTO> contas = new ArrayList<>();

    public List<ContaDTO> buscarContas() {
        return contas;
    }

    public String adicionarConta(ContaDTO contaDTO) {
        contas.add(contaDTO);

        return "Conta -> " + contaDTO + ", adicionada com sucesso!";
    }
}
