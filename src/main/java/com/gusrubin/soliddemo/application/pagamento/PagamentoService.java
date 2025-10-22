package com.gusrubin.soliddemo.application.pagamento;

import com.gusrubin.soliddemo.domain.pagamento.model.Pagamento;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Gustavo Rubin
 */
@Slf4j
@Service
public class PagamentoService implements ProcessarPagamentoUseCase {

  private final PagamentoRepositoryPort pagamentoRepository;

  public PagamentoService(PagamentoRepositoryPort pagamentoRepository) {
    this.pagamentoRepository = pagamentoRepository;
  }

  @Override
  public void processar(Pagamento pagamento) {
    // Regras de negócio simples
    if (pagamento.getValor().doubleValue() <= 0) {
      throw new IllegalArgumentException("Valor inválido");
    }

    switch (pagamento.getMetodo()) {
      case PIX -> log.info("Processando pagamento via PIX...");
      case CARTAO -> log.info("Processando pagamento via Cartão...");
    }

    pagamentoRepository.salvar(pagamento);
  }
}
