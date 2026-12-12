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
import br.com.swconsultoria.efd.icms.registros.bloco0.Bloco0;
import br.com.swconsultoria.efd.icms.registros.bloco0.Registro0000;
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
 * Leiaute 021 (NT 2026.001 v1.0), valido a partir de 01/01/2027: COD_VER 021, campo IND_BENEFICIO nos registros
 * C197, C597, D197, D737 (campo 09), E111, E220 e 1921 (campo 05) e campo COD_PROD no registro C180 (campo 12).
 */
public class Leiaute2027Test {

    private static EfdIcms efdIcms(String dtIni) {
        Registro0000 registro0000 = new Registro0000();
        registro0000.setDt_ini(dtIni);
        Bloco0 bloco0 = new Bloco0();
        bloco0.setRegistro0000(registro0000);
        EfdIcms efdIcms = new EfdIcms();
        efdIcms.setBloco0(bloco0);
        return efdIcms;
    }

    @Test
    public void codigoDaVersaoDoLeiaute() {
        assertEquals("021", Util.getCodVersao(efdIcms("01012027")));
        assertEquals("020", Util.getCodVersao(efdIcms("31122026")));
        assertEquals("020", Util.getCodVersao(efdIcms("01122026")));
    }

    @Test
    public void ajustesDaApuracaoInformamOIndicadorDeBeneficioSomenteNoLeiaute2027() {
        RegistroE111 registroE111 = new RegistroE111();
        registroE111.setCod_aj_apur("RS001501");
        registroE111.setVl_aj_apur("10,00");
        registroE111.setInd_beneficio("0");
        RegistroE220 registroE220 = new RegistroE220();
        registroE220.setCod_aj_apur("RS130708");
        registroE220.setVl_aj_apur("2,00");
        registroE220.setInd_beneficio("1");
        Registro1921 registro1921 = new Registro1921();
        registro1921.setCod_aj_apur("RS001900");
        registro1921.setVl_aj_apur("3,00");
        registro1921.setInd_beneficio("9");

        assertEquals("|E111|RS001501||10,00|0|\n",
                GerarRegistroE111.gerar(efdIcms("01012027"), registroE111, new StringBuilder()).toString());
        assertEquals("|E111|RS001501||10,00|\n",
                GerarRegistroE111.gerar(efdIcms("01122026"), registroE111, new StringBuilder()).toString());
        assertEquals("|E111|RS001501||10,00|\n", GerarRegistroE111.gerar(registroE111, new StringBuilder()).toString());
        assertEquals("|E220|RS130708||2,00|1|\n",
                GerarRegistroE220.gerar(efdIcms("01012027"), registroE220, new StringBuilder()).toString());
        assertEquals("|E220|RS130708||2,00|\n",
                GerarRegistroE220.gerar(efdIcms("01122026"), registroE220, new StringBuilder()).toString());
        assertEquals("|E220|RS130708||2,00|\n", GerarRegistroE220.gerar(registroE220, new StringBuilder()).toString());
        assertEquals("|1921|RS001900||3,00|9|\n",
                GerarRegistro1921.gerar(efdIcms("01012027"), registro1921, new StringBuilder()).toString());
        assertEquals("|1921|RS001900||3,00|\n",
                GerarRegistro1921.gerar(efdIcms("01122026"), registro1921, new StringBuilder()).toString());
        assertEquals("|1921|RS001900||3,00|\n", GerarRegistro1921.gerar(registro1921, new StringBuilder()).toString());
    }

    @Test
    public void ajustesDeDocumentoInformamOIndicadorDeBeneficioSomenteNoLeiaute2027() {
        RegistroC197 registroC197 = new RegistroC197();
        registroC197.setCod_aj("RS10000001");
        registroC197.setVl_icms("1,00");
        registroC197.setInd_beneficio("2");
        RegistroC597 registroC597 = new RegistroC597();
        registroC597.setCod_aj("RS10000001");
        registroC597.setVl_icms("1,00");
        registroC597.setInd_beneficio("3");
        RegistroD197 registroD197 = new RegistroD197();
        registroD197.setCod_aj("RS10000001");
        registroD197.setVl_icms("1,00");
        registroD197.setInd_beneficio("0");
        RegistroD737 registroD737 = new RegistroD737();
        registroD737.setCod_aj("RS10000001");
        registroD737.setVl_icms("1,00");
        registroD737.setInd_beneficio("1");

        assertEquals("|C197|RS10000001|||||1,00||2|\n",
                GerarRegistroC197.gerar(efdIcms("01012027"), registroC197, new StringBuilder()).toString());
        assertEquals("|C197|RS10000001|||||1,00||\n",
                GerarRegistroC197.gerar(efdIcms("31122026"), registroC197, new StringBuilder()).toString());
        assertEquals("|C197|RS10000001|||||1,00||\n", GerarRegistroC197.gerar(registroC197, new StringBuilder()).toString());
        assertEquals("|C597|RS10000001|||||1,00||3|\n",
                GerarRegistroC597.gerar(efdIcms("01012027"), registroC597, new StringBuilder()).toString());
        assertEquals("|C597|RS10000001|||||1,00||\n",
                GerarRegistroC597.gerar(efdIcms("01122026"), registroC597, new StringBuilder()).toString());
        assertEquals("|C597|RS10000001|||||1,00||\n", GerarRegistroC597.gerar(registroC597, new StringBuilder()).toString());
        assertEquals("|D197|RS10000001|||||1,00||0|\n",
                GerarRegistroD197.gerar(efdIcms("01012027"), registroD197, new StringBuilder()).toString());
        assertEquals("|D197|RS10000001|||||1,00||\n",
                GerarRegistroD197.gerar(efdIcms("01122026"), registroD197, new StringBuilder()).toString());
        assertEquals("|D197|RS10000001|||||1,00||\n", GerarRegistroD197.gerar(registroD197, new StringBuilder()).toString());
        assertEquals("|D737|RS10000001|||||1,00||1|\n",
                GerarRegistroD737.gerar(efdIcms("01012027"), registroD737, new StringBuilder()).toString());
        assertEquals("|D737|RS10000001|||||1,00||\n",
                GerarRegistroD737.gerar(efdIcms("01122026"), registroD737, new StringBuilder()).toString());
        assertEquals("|D737|RS10000001|||||1,00||\n", GerarRegistroD737.gerar(registroD737, new StringBuilder()).toString());
    }

    @Test
    public void ressarcimentoInformaOCodigoDoProdutoDoFornecedorSomenteNoLeiaute2027() {
        RegistroC180 registroC180 = new RegistroC180();
        registroC180.setCod_resp_ret("1");
        registroC180.setCod_prod("PROD-77");

        assertEquals("|C180|1||||||||||PROD-77|\n",
                GerarRegistroC180.gerar(efdIcms("01012027"), registroC180, new StringBuilder()).toString());
        assertEquals("|C180|1||||||||||\n",
                GerarRegistroC180.gerar(efdIcms("01122026"), registroC180, new StringBuilder()).toString());
        assertEquals("|C180|1||||||||||\n", GerarRegistroC180.gerar(registroC180, new StringBuilder()).toString());
    }
}
