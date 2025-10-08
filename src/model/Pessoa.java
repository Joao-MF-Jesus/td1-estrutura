package model;


import util.ModelException;

public class Pessoa {
    private String cpf;
    private String nome;
    private int idade;

    public Pessoa(String cpf, String nome, int idade) throws ModelException {
        setCpf(cpf);
        setNome(nome);
        setIdade(idade);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) throws ModelException {
        if (cpf == null || cpf.isEmpty() || cpf.length() != 11)
            throw new ModelException("CPF inválido. Deve ter 11 caracteres.");
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws ModelException {
        if (nome == null || nome.isEmpty())
            throw new ModelException("Nome não pode ser vazio.");
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) throws ModelException {
        if (idade < 0 || idade > 120)
            throw new ModelException("Idade inválida.");
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Pessoa [CPF=" + cpf + ", Nome=" + nome + ", Idade=" + idade + "]";
    }
}
