package br.com.swconsultoria.efd.icms.bo.blocoC;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC597;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Samuel Oliveira
 */
public class GerarRegistroC597 {

    public static StringBuilder gerar(RegistroC597 registroC597, StringBuilder sb) {
        return gerar(registroC597, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroC597 registroC597, StringBuilder sb) {
        return gerar(registroC597, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroC597 registroC597, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroC597.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getCod_aj()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getCod_item()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getVl_bc_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getAliq_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getVl_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC597.getVl_outros()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroC597.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
