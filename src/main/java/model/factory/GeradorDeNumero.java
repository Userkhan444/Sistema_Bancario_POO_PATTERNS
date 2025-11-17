package model.factory;

public class GeradorDeNumero {

    // O 'static' garante que o número seja o mesmo para todo o sistema
    private static long proximoNumero = 10001;


    public String getAgenciaPadrao() {
        return "0001"; // "Chumbado" (hardcoded) por enquanto
    }

    public String getProximoNumeroConta() {
        // Pega o próximo número do contador
        long numero = proximoNumero;
        proximoNumero++; // Incrementa para a próxima vez

        // Formata para "XXXXX-X" (ex: "10001-2")
        String numeroFormatado = String.format("%05d-%d", (numero / 10), (numero % 10));

        return numeroFormatado; //
    }
}
