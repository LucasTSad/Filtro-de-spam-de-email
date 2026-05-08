package org.example;

public class FiltroPalavrasChave extends FiltroSpam {

    private static final String[] PALAVRAS_SPAM = {
            "ganhe dinheiro", "oferta exclusiva", "clique aqui", "gratis", "proomo"
    };

    @Override
    public boolean filtrar(Email email) {
        String conteudo = (email.getAssunto() + " " + email.getCorpo()).toLowerCase();
        for (String palavra : PALAVRAS_SPAM) {
            if (conteudo.contains(palavra)) {
                return true; // e-mail bloqueado
            }
        }
        return passarParaProximo(email);
    }

    @Override
    public String getNome() {
        return "FiltroPalavrasChave";
    }
}