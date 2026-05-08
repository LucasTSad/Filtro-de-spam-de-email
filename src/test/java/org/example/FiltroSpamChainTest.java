package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FiltroSpamChainTest {

    private FiltroSpam cadeia;

    @BeforeEach
    void montarCadeia() {
        // PalavrasChave -> Remetente -> Anexo
        FiltroSpam palavras  = new FiltroPalavrasChave();
        FiltroSpam remetente = new FiltroRemetente();
        FiltroSpam anexo     = new FiltroAnexo();
        palavras.setProximo(remetente).setProximo(anexo);
        cadeia = palavras;
    }

    // -- E-mail legitimo ---------------------------------------------------

    @Test
    void emailLegitimoPassa() {
        Email email = new Email("amigo@email.com", "Oi tudo bem?", "Como voce esta?", null);
        assertFalse(cadeia.filtrar(email));
    }

    @Test
    void emailComAnexoSeguroPassa() {
        Email email = new Email("chefe@empresa.com", "Relatorio mensal", "Segue em anexo.", "relatorio.pdf");
        assertFalse(cadeia.filtrar(email));
    }

    // -- Filtro de palavras-chave ------------------------------------------

    @Test
    void emailComPalavraSpamEBloqueado() {
        Email email = new Email("desconhecido@x.com", "Ganhe dinheiro rapido", "Clique aqui!", null);
        assertTrue(cadeia.filtrar(email));
    }

    @Test
    void emailComOfertaExclusivaEBloqueado() {
        Email email = new Email("loja@normal.com", "Oferta exclusiva para voce", "Aproveite!", null);
        assertTrue(cadeia.filtrar(email));
    }

    @Test
    void palavraSpamNoCorporBloqueado() {
        Email email = new Email("alguem@email.com", "Assunto normal", "Clique aqui para ganhar!", null);
        assertTrue(cadeia.filtrar(email));
    }

    // -- Filtro de remetente -----------------------------------------------

    @Test
    void remetenteNaListaNegrasEBloqueado() {
        Email email = new Email("spam@marketing.com", "Assunto normal", "Corpo normal", null);
        assertTrue(cadeia.filtrar(email));
    }

    @Test
    void remetentePhishingEBloqueado() {
        Email email = new Email("noreply@phishing.net", "Confirme sua conta", "Acesse o link", null);
        assertTrue(cadeia.filtrar(email));
    }

    // -- Filtro de anexo ---------------------------------------------------

    @Test
    void anexoExeEBloqueado() {
        Email email = new Email("desconhecido@email.com", "Assunto normal", "Corpo normal", "virus.exe");
        assertTrue(cadeia.filtrar(email));
    }

    @Test
    void anexoBatEBloqueado() {
        Email email = new Email("alguem@email.com", "Assunto normal", "Corpo normal", "script.bat");
        assertTrue(cadeia.filtrar(email));
    }

    @Test
    void anexoVbsEBloqueado() {
        Email email = new Email("alguem@email.com", "Assunto normal", "Corpo normal", "macro.vbs");
        assertTrue(cadeia.filtrar(email));
    }

    // -- Sem anexo nao dispara filtro de anexo -----------------------------

    @Test
    void semAnexoNaoBloqueaPorAnexo() {
        Email email = new Email("amigo@email.com", "Reuniao amanha", "Podemos nos encontrar?", "");
        assertFalse(cadeia.filtrar(email));
    }
}