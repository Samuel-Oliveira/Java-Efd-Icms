package br.com.swconsultoria.efd.icms.registros.blocoD;

/**
 * @author Samuel Oliveira
 */
public class RegistroD737 {

    private final String reg = "D737";
    private String cod_aj;
    private String descr_compl_aj;
    private String cod_item;
    private String vl_bc_icms;
    private String aliq_icms;
    private String vl_icms;
    private String vl_outros;
    private String ind_beneficio;

    public String getCod_aj() {
        return cod_aj;
    }

    public void setCod_aj(String cod_aj) {
        this.cod_aj = cod_aj;
    }

    public String getDescr_compl_aj() {
        return descr_compl_aj;
    }

    public void setDescr_compl_aj(String descr_compl_aj) {
        this.descr_compl_aj = descr_compl_aj;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public String getVl_bc_icms() {
        return vl_bc_icms;
    }

    public void setVl_bc_icms(String vl_bc_icms) {
        this.vl_bc_icms = vl_bc_icms;
    }

    public String getAliq_icms() {
        return aliq_icms;
    }

    public void setAliq_icms(String aliq_icms) {
        this.aliq_icms = aliq_icms;
    }

    public String getVl_icms() {
        return vl_icms;
    }

    public void setVl_icms(String vl_icms) {
        this.vl_icms = vl_icms;
    }

    public String getVl_outros() {
        return vl_outros;
    }

    public void setVl_outros(String vl_outros) {
        this.vl_outros = vl_outros;
    }

    /**
     * @return the reg
     */
    public String getReg() {
        return reg;
    }

    /**
     * @return the ind_beneficio
     */
    public String getInd_beneficio() {
        return ind_beneficio;
    }

    /**
     * @param ind_beneficio the ind_beneficio to set
     */
    public void setInd_beneficio(String ind_beneficio) {
        this.ind_beneficio = ind_beneficio;
    }
}
