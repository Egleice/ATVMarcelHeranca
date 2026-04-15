public class Emprestimo {
    private Publicacao publicacao;
    private Usuario usuario;
    private int renovacoes;

    public Emprestimo(Publicacao publicacao, Usuario usuario) {
        if (publicacao.isEmprestado()) {
            throw new RuntimeException("Publicação já está emprestada");
        }

        if (!usuario.podeEmprestar()) {
            throw new RuntimeException("Usuário não pode pegar mais empréstimos");
        }

        this.publicacao = publicacao;
        this.usuario = usuario;
        this.renovacoes = 0;

        publicacao.setEmprestado(true);
        usuario.adicionarEmprestimo(this);
    }

    public void renovar() {
        renovacoes++;
    }

    public double calcularMulta() {
        if (renovacoes > 3) {
            return (renovacoes - 3) * publicacao.getValorMulta();
        }
        return 0;
    }

    public void devolver() {
        double multa = calcularMulta();
        System.out.println("Multa: " + multa);
        publicacao.setEmprestado(false);
    }
}