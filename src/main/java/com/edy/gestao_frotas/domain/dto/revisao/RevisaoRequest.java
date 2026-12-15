package com.edy.gestao_frotas.domain.dto.revisao;

import com.edy.gestao_frotas.domain.entity.Revisao;
import com.edy.gestao_frotas.domain.entity.Veiculo;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record RevisaoRequest(

        @PositiveOrZero(message = "A quilometragem não pode ser negativa.")
        Long kmRevisao,

        @NotNull(message = "O campo km da próxima revisão é obrigatório.")
        @PositiveOrZero(message = "A quilometragem não pode ser negativa.")
        Long kmProximaRevisao,

        @NotBlank(message = "O campo de itens revisados é obrigatório.")
        @Size(min = 5, max = 5000, message = "O campo itens revisados deve contér entre 5 e 5000 caracteres")
        String itensRevisados,

        @NotBlank(message = "O campo placa do veículo é obrigátorio.")
        @Size(min = 7, max = 10, message = "O Campo placa deve contér entre 7 e 10 caracteres.")
        String placa

) {

    public Revisao toEntity(Veiculo veiculo, Long km) {

        return Revisao.builder()
                .kmRevisao(km)
                .kmProximaRevisao(this.kmProximaRevisao)
                .itemsRevisados(this.itensRevisados)
                .veiculo(veiculo)
                .build();

    }

}
