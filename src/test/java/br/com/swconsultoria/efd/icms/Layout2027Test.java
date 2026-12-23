package br.com.swconsultoria.efd.icms;

import br.com.swconsultoria.efd.icms.bo.bloco1.GerarRegistro1921;
import br.com.swconsultoria.efd.icms.bo.blocoC.GerarRegistroC180;
import br.com.swconsultoria.efd.icms.bo.blocoC.GerarRegistroC197;
import br.com.swconsultoria.efd.icms.bo.blocoC.GerarRegistroC597;
import br.com.swconsultoria.efd.icms.bo.blocoD.GerarRegistroD197;
import br.com.swconsultoria.efd.icms.bo.blocoD.GerarRegistroD737;
import br.com.swconsultoria.efd.icms.bo.blocoE.GerarRegistroE111;
import br.com.swconsultoria.efd.icms.bo.blocoE.GerarRegistroE220;
import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.bloco1.Registro1921;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC180;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC197;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC597;
import br.com.swconsultoria.efd.icms.registros.blocoD.RegistroD197;
import br.com.swconsultoria.efd.icms.registros.blocoD.RegistroD737;
import br.com.swconsultoria.efd.icms.registros.blocoE.RegistroE111;
import br.com.swconsultoria.efd.icms.registros.blocoE.RegistroE220;
import br.com.swconsultoria.efd.icms.util.Util;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Campos incluidos no leiaute 021 (NT 2026.001): so podem sair em periodos a
 * partir de 01/01/2027. Ate 31/12/2026 a linha tem que continuar no leiaute 020.
 *
 * @author Samuel Oliveira
 */
public class Layout2027Test {

    private static final EfdIcms EFD_2026 = efdIcms("01122026");
    private static final EfdIcms EFD_2027 = efdIcms("01012027");

    private static EfdIcms efdIcms(String dtIni) {
        EfdIcms efdIcms = new EfdIcms();
        efdIcms.setBloco0(Bloco0Test.preencheBloco0());
        efdIcms.getBloco0().getRegistro0000().setDt_ini(dtIni);
        return efdIcms;
    }

    @Test
    public void codigoDaVersao() {
        assertEquals("020", Util.getCodVersao(EFD_2026));
        assertEquals("021", Util.getCodVersao(EFD_2027));
    }

    @Test
    public void registroC197() {
        RegistroC197 registroC197 = new RegistroC197();
        registroC197.setVl_outros("ULTIMO");
        registroC197.setInd_beneficio("1");

        assertEquals("|C197|||||||ULTIMO|\n", GerarRegistroC197.gerar(EFD_2026, registroC197, new StringBuilder()).toString());
        assertEquals("|C197|||||||ULTIMO|1|\n", GerarRegistroC197.gerar(EFD_2027, registroC197, new StringBuilder()).toString());
    }

    @Test
    public void registroC597() {
        RegistroC597 registroC597 = new RegistroC597();
        registroC597.setVl_outros("ULTIMO");
        registroC597.setInd_beneficio("1");

        assertEquals("|C597|||||||ULTIMO|\n", GerarRegistroC597.gerar(EFD_2026, registroC597, new StringBuilder()).toString());
        assertEquals("|C597|||||||ULTIMO|1|\n", GerarRegistroC597.gerar(EFD_2027, registroC597, new StringBuilder()).toString());
    }

    @Test
    public void registroC180() {
        RegistroC180 registroC180 = new RegistroC180();
        registroC180.setNum_da("ULTIMO");
        registroC180.setCod_prod("PROD1");

        assertEquals("|C180||||||||||ULTIMO|\n", GerarRegistroC180.gerar(EFD_2026, registroC180, new StringBuilder()).toString());
        assertEquals("|C180||||||||||ULTIMO|PROD1|\n", GerarRegistroC180.gerar(EFD_2027, registroC180, new StringBuilder()).toString());
    }

    @Test
    public void registroD197() {
        RegistroD197 registroD197 = new RegistroD197();
        registroD197.setVl_outros("ULTIMO");
        registroD197.setInd_beneficio("1");

        assertEquals("|D197|||||||ULTIMO|\n", GerarRegistroD197.gerar(EFD_2026, registroD197, new StringBuilder()).toString());
        assertEquals("|D197|||||||ULTIMO|1|\n", GerarRegistroD197.gerar(EFD_2027, registroD197, new StringBuilder()).toString());
    }

    @Test
    public void registroD737() {
        RegistroD737 registroD737 = new RegistroD737();
        registroD737.setVl_outros("ULTIMO");
        registroD737.setInd_beneficio("1");

        assertEquals("|D737|||||||ULTIMO|\n", GerarRegistroD737.gerar(EFD_2026, registroD737, new StringBuilder()).toString());
        assertEquals("|D737|||||||ULTIMO|1|\n", GerarRegistroD737.gerar(EFD_2027, registroD737, new StringBuilder()).toString());
    }

    @Test
    public void registroE111() {
        RegistroE111 registroE111 = new RegistroE111();
        registroE111.setVl_aj_apur("ULTIMO");
        registroE111.setInd_beneficio("1");

        assertEquals("|E111|||ULTIMO|\n", GerarRegistroE111.gerar(EFD_2026, registroE111, new StringBuilder()).toString());
        assertEquals("|E111|||ULTIMO|1|\n", GerarRegistroE111.gerar(EFD_2027, registroE111, new StringBuilder()).toString());
    }

    @Test
    public void registroE220() {
        RegistroE220 registroE220 = new RegistroE220();
        registroE220.setVl_aj_apur("ULTIMO");
        registroE220.setInd_beneficio("1");

        assertEquals("|E220|||ULTIMO|\n", GerarRegistroE220.gerar(EFD_2026, registroE220, new StringBuilder()).toString());
        assertEquals("|E220|||ULTIMO|1|\n", GerarRegistroE220.gerar(EFD_2027, registroE220, new StringBuilder()).toString());
    }

    @Test
    public void registro1921() {
        Registro1921 registro1921 = new Registro1921();
        registro1921.setVl_aj_apur("ULTIMO");
        registro1921.setInd_beneficio("1");

        assertEquals("|1921|||ULTIMO|\n", GerarRegistro1921.gerar(EFD_2026, registro1921, new StringBuilder()).toString());
        assertEquals("|1921|||ULTIMO|1|\n", GerarRegistro1921.gerar(EFD_2027, registro1921, new StringBuilder()).toString());
    }
}
