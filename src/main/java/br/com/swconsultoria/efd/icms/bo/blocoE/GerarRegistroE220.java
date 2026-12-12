/**
 *
 */
package br.com.swconsultoria.efd.icms.bo.blocoE;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoE.RegistroE220;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Yuri Lemes
 *
 */
public class GerarRegistroE220 {

    public static StringBuilder gerar(RegistroE220 registroE220, StringBuilder sb) {
        return gerar(registroE220, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroE220 registroE220, StringBuilder sb) {
        return gerar(registroE220, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroE220 registroE220, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroE220.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroE220.getCod_aj_apur()));
        sb.append("|").append(Util.preencheRegistro(registroE220.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registroE220.getVl_aj_apur()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroE220.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
