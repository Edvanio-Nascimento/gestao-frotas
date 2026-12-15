package com.edy.gestao_frotas.domain.dto.revisao;

import com.edy.gestao_frotas.domain.entity.Revisao;
import com.edy.gestao_frotas.domain.entity.Veiculo;

import java.time.LocalDate;
import java.util.UUID;

public record RevisaoResponse(

        UUID id,

        LocalDate dataRevisao,

        long kmRevisao,

        String placa

) {

    public static RevisaoResponse toResponse(Revisao revisao) {

        return new  RevisaoResponse(
                revisao.getId(),
                revisao.getDataRevisao(),
                revisao.getKmRevisao(),
                revisao.getVeiculo() != null ? revisao.getVeiculo().getPlaca() : null
        );

    }

}
