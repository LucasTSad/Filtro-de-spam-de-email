package org.example;

public class FiltroRemetente extends FiltroSpam {

    private static final String[] REMETENTES_BLOQUEADOS = {
            "spam@marketing.com", "noreply@phishing.net", "promo@lixo.com"
    };

    @Override
    public boolean filtrar(Email email) {
        for (String bloqueado : REMETENTES_BLOQUEADOS) {
            if (bloqueado.equalsIgnoreCase(email.getRemetente())) {
                return true; // e-mail bloqueado
            }
        }
        return passarParaProximo(email);
    }

    @Override
    public String getNome() {
        return "FiltroRemetente";
    }
}