package Pck_ClasseAbstrata;

public abstract class  PessoaAbstrata {
    protected String nome;
    protected String endereco;
    protected String telefone;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String getNome() ;

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public abstract String getEndereco();
    public abstract void setTelefone(String telefone);
    public abstract String getTelefone();
}
