package com.edy.gestao_frotas.service;

import com.edy.gestao_frotas.repository.RevisaoRepository;
import com.edy.gestao_frotas.repository.VeiculoRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RevisaoServiceTest {

    @Mock
    private RevisaoRepository revisaoRepository;

    @Mock
    private VeiculoRepository veiculoRepository;

    @InjectMocks
    private RevisaoService revisaoService;

}