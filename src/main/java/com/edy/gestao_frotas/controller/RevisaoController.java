package com.edy.gestao_frotas.controller;

import com.edy.gestao_frotas.domain.dto.revisao.RevisaoRequest;
import com.edy.gestao_frotas.domain.dto.revisao.RevisaoResponse;
import com.edy.gestao_frotas.service.RevisaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/revisoes")
public class RevisaoController {

    private final RevisaoService revisaoService;

    public RevisaoController(RevisaoService revisaoService) {
        this.revisaoService = revisaoService;
    }

    @PostMapping
    public ResponseEntity<RevisaoResponse> criarRevisao(@RequestBody @Valid RevisaoRequest revisaoRequest) {

        RevisaoResponse revisao = revisaoService.salvarRevisao(revisaoRequest);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(revisao.id())
                .toUri();

        return ResponseEntity.created(location).body(revisao);
    }

    @GetMapping
    public ResponseEntity<List<RevisaoResponse>> buscarRevisao() {

        return ResponseEntity.ok(revisaoService.listarRevisao());

    }

    @GetMapping("/veiculo/{placa}")
    public ResponseEntity<List<RevisaoResponse>> buscarRevisoesPorVeiculo(@PathVariable String placa) {

        return ResponseEntity.ok(revisaoService.listarRevisoesPorVeiculo(placa));

    }

}
