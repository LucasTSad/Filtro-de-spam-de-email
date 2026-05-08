package org.example;

public abstract class FiltroSpam {

    private FiltroSpam proximo;

    public FiltroSpam setProximo(FiltroSpam proximo) {
        this.proximo = proximo;
        return proximo;
    }

    protected boolean passarParaProximo(Email email) {
        if (proximo != null) {
            return proximo.filtrar(email);
        }
        return false; // nenhum filtro bloqueou: e-mail e legitimo
    }

    public abstract boolean filtrar(Email email);
    public abstract String getNome();
}