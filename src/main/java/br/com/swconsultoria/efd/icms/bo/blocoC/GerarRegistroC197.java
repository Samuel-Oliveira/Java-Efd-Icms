package br.com.swconsultoria.efd.icms.bo.blocoC;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC197;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Samuel Oliveira
 */
public class GerarRegistroC197 {

    public static StringBuilder gerar(RegistroC197 registroC197, StringBuilder sb) {
        return gerar(registroC197, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroC197 registroC197, StringBuilder sb) {
        return gerar(registroC197, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroC197 registroC197, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroC197.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getCod_aj()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getCod_item()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getVl_bc_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getAliq_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getVl_icms()));
        sb.append("|").append(Util.preencheRegistro(registroC197.getVl_outros()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroC197.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
