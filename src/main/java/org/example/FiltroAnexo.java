package org.example;

public class FiltroAnexo extends FiltroSpam {

    private static final String[] EXTENSOES_PERIGOSAS = {
            ".exe", ".bat", ".vbs", ".scr"
    };

    @Override
    public boolean filtrar(Email email) {
        if (email.getAnexo() == null || email.getAnexo().isEmpty()) {
            return passarParaProximo(email);
        }
        String anexo = email.getAnexo().toLowerCase();
        for (String ext : EXTENSOES_PERIGOSAS) {
            if (anexo.endsWith(ext)) {
                return true; // e-mail bloqueado
            }
        }
        return passarParaProximo(email);
    }

    @Override
    public String getNome() {
        return "FiltroAnexo";
    }
}