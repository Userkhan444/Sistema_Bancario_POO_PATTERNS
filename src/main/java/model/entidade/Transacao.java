package model.entidade;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private final LocalDateTime dataHora;
    private final String descricao;
    private final BigDecimal valor;
    private final BigDecimal saldoApos;

    public Transacao(String descricao, BigDecimal valor, BigDecimal saldoApos) {
        this.dataHora = LocalDateTime.now();
        this.descricao = descricao;
        this.valor = valor;
        this.saldoApos = saldoApos;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM HH:mm");

        return String.format("%s - %s: R$ %.2f | Saldo: %.2f",
                dataHora.format(fmt), descricao, valor, saldoApos);
    }
}
