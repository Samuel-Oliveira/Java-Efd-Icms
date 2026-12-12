/**
 *
 */
package br.com.swconsultoria.efd.icms.bo.blocoE;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoE.RegistroE111;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Yuri Lemes
 *
 */
public class GerarRegistroE111 {

    public static StringBuilder gerar(RegistroE111 registroE111, StringBuilder sb) {
        return gerar(registroE111, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroE111 registroE111, StringBuilder sb) {
        return gerar(registroE111, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroE111 registroE111, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroE111.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroE111.getCod_aj_apur()));
        sb.append("|").append(Util.preencheRegistro(registroE111.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registroE111.getVl_aj_apur()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroE111.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
