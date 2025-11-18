package model.entidade;


    public class Sessao {
        private Conta contaLogada;

        public void login(Conta conta) {
            this.contaLogada = conta;
        }

        public void logout() {
            this.contaLogada = null;
        }

        public boolean estaLogado() {
            return contaLogada != null;
        }

        public Conta getContaLogada() {
            if (!estaLogado()) {
                throw new IllegalStateException("Nenhuma conta logada");
            }
            return contaLogada;
        }
    }

