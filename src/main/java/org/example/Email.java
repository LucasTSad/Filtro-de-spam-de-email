package org.example;

public class Email {

    private final String remetente;
    private final String assunto;
    private final String corpo;
    private final String anexo;

    public Email(String remetente, String assunto, String corpo, String anexo) {
        this.remetente = remetente;
        this.assunto   = assunto;
        this.corpo     = corpo;
        this.anexo     = anexo;
    }

    public String getRemetente() { return remetente; }
    public String getAssunto()   { return assunto; }
    public String getCorpo()     { return corpo; }
    public String getAnexo()     { return anexo; }
}