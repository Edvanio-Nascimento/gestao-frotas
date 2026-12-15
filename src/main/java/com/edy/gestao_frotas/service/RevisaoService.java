package com.edy.gestao_frotas.service;

import com.edy.gestao_frotas.domain.dto.revisao.RevisaoRequest;
import com.edy.gestao_frotas.domain.dto.revisao.RevisaoResponse;
import com.edy.gestao_frotas.domain.dto.veiculo.VeiculoRequest;
import com.edy.gestao_frotas.domain.entity.Revisao;
import com.edy.gestao_frotas.domain.entity.Veiculo;
import com.edy.gestao_frotas.exception.PlacaDuplicadaException;
import com.edy.gestao_frotas.exception.QuilometragemInvalidaException;
import com.edy.gestao_frotas.exception.VeiculoNaoEncontradoException;
import com.edy.gestao_frotas.repository.RevisaoRepository;
import com.edy.gestao_frotas.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RevisaoService {

    private final RevisaoRepository revisaoRepository;
    private final VeiculoRepository veiculoRepository;

    public RevisaoService(RevisaoRepository revisaoRepository, VeiculoRepository veiculoRepository) {
        this.revisaoRepository = revisaoRepository;
        this.veiculoRepository = veiculoRepository;
    }

    @Transactional
    public RevisaoResponse salvarRevisao(RevisaoRequest revisaoRequest) {

        Veiculo veiculo = veiculoRepository.findByPlaca(revisaoRequest.placa().trim().toUpperCase())
                .orElseThrow(() -> new VeiculoNaoEncontradoException("Veículo não encontrado com essa placa."));

        Optional<Revisao> ultimaRevisao = revisaoRepository.findFirstByVeiculoPlacaOrderByKmRevisaoDesc(veiculo.getPlaca());

        Long kmRevisao;

        kmRevisao = ultimaRevisao.map(Revisao::getKmProximaRevisao).orElseGet(revisaoRequest::kmRevisao);

        if (kmRevisao == null) {
            throw new QuilometragemInvalidaException("Informe a quilometragem da primeira revisão");
        }

        if (revisaoRequest.kmProximaRevisao() <= kmRevisao) {
            throw new QuilometragemInvalidaException("A quilometragem da próxima revisão deve ser maior que a quilometragem da revisão atual");
        }

        Revisao revisao = revisaoRequest.toEntity(veiculo, kmRevisao);
        revisao.setDataRevisao(LocalDate.now());

        Revisao revisaoSalva = revisaoRepository.save(revisao);

        return RevisaoResponse.toResponse(revisaoSalva);

    }

    @Transactional(readOnly = true)
    public List<RevisaoResponse> listarRevisao() {

        return revisaoRepository.findAll().stream().map(RevisaoResponse::toResponse).toList();

    }

    @Transactional(readOnly = true)
    public List<RevisaoResponse> listarRevisoesPorVeiculo(String placa) {

        Veiculo veiculo = veiculoRepository.findByPlaca(placa.toUpperCase().trim())
                .orElseThrow(() -> new VeiculoNaoEncontradoException("Veículo não encontrado com essa placa."));

        return revisaoRepository.findAllByVeiculoPlacaIgnoreCaseOrderByDataRevisaoDesc(veiculo.getPlaca())
                .stream()
                .map(RevisaoResponse::toResponse)
                .toList();

    }
}
