/**
 *
 */
package br.com.swconsultoria.efd.icms.bo.bloco1;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.bloco1.Registro1921;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Yuri Lemes
 *
 */
public class GerarRegistro1921 {

    public static StringBuilder gerar(Registro1921 registro1921, StringBuilder sb) {
        return gerar(registro1921, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, Registro1921 registro1921, StringBuilder sb) {
        return gerar(registro1921, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(Registro1921 registro1921, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registro1921.getReg()));
        sb.append("|").append(Util.preencheRegistro(registro1921.getCod_aj_apur()));
        sb.append("|").append(Util.preencheRegistro(registro1921.getDescr_compl_aj()));
        sb.append("|").append(Util.preencheRegistro(registro1921.getVl_aj_apur()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registro1921.getInd_beneficio()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
