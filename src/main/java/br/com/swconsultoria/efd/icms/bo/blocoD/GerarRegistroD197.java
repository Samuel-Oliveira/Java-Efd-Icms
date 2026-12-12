/**
 *
 */
package br.com.swconsultoria.efd.icms.bo.blocoD;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoD.RegistroD197;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Yuri Lemes
 *
 */
public class GerarRegistroD197 {

    public static StringBuilder gerar(RegistroD197 registroD197, StringBuilder sb) {
        return gerar(registroD197, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroD197 registroD197, StringBuilder sb) {
        return gerar(registroD197, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroD197 registroD197, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroD197.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getCod_aj()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getCod_item()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getVl_bc_icms()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getAliq_icms()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getVl_icms()));
        sb.append("|").append(Util.preencheRegistro(registroD197.getVl_outros()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroD197.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
