package com.edy.gestao_frotas.repository;

import com.edy.gestao_frotas.domain.entity.Revisao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RevisaoRepository extends JpaRepository<Revisao, UUID> {

    Optional<Revisao> findFirstByVeiculoPlacaOrderByKmRevisaoDesc(String placa);

    List<Revisao> findAllByVeiculoPlacaIgnoreCaseOrderByDataRevisaoDesc(String placa);

}
