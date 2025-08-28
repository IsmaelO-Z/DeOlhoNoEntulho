package com.bamaislimpa.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bamaislimpa.backend.model.Denuncia;
import com.bamaislimpa.backend.model.DenunciaRepository;

@RestController
@RequestMapping("/relato")
public class RelatoController {

    @Autowired
    DenunciaRepository denunciaRepository;

    @PostMapping
    public Denuncia receberRelato(@RequestBody Denuncia denuncia) {
        System.out.println("📥 Nova denúncia recebida:");
        System.out.println("Local: " + denuncia.getLocal());
        System.out.println("Descrição: " + denuncia.getDescricao());

        // Salvar no banco de dados
        return denunciaRepository.save(denuncia);

    }
    @GetMapping
	public List<Denuncia> listar() {
		return denunciaRepository.findAll();
	}
}