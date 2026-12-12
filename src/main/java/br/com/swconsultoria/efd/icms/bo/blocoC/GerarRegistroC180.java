package br.com.swconsultoria.efd.icms.bo.blocoC;

import br.com.swconsultoria.efd.icms.registros.EfdIcms;
import br.com.swconsultoria.efd.icms.registros.blocoC.RegistroC180;
import br.com.swconsultoria.efd.icms.util.Util;

/**
 * @author Samuel Oliveira
 */
public class GerarRegistroC180 {

    public static StringBuilder gerar(RegistroC180 registroC180, StringBuilder sb) {
        return gerar(registroC180, sb, false);
    }

    public static StringBuilder gerar(EfdIcms efdIcms, RegistroC180 registroC180, StringBuilder sb) {
        return gerar(registroC180, sb, Util.versao2027(efdIcms.getBloco0().getRegistro0000().getDt_ini()));
    }

    private static StringBuilder gerar(RegistroC180 registroC180, StringBuilder sb, boolean leiaute2027) {

        sb.append("|").append(Util.preencheRegistro(registroC180.getReg()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getCod_resp_ret()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getQuant_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getUnid()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getVl_unit_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getVl_unit_icms_op_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getVl_unit_bc_icms_st_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getVl_unit_icms_st_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getVl_unit_fcp_st_conv()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getCod_da()));
        sb.append("|").append(Util.preencheRegistro(registroC180.getNum_da()));
        if (leiaute2027) {
            sb.append("|").append(Util.preencheRegistro(registroC180.getCod_prod()));
        }
        sb.append("|").append('\n');

        return sb;
    }
}
