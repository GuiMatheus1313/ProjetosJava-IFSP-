public class Acao {
    String codigo;
    String empresa;
    double rent1A;
    double rent5A;
    double rent10A;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public double getRent1A() {
        return rent1A;
    }

    public void setRent1A(double rent1A) {
        this.rent1A = rent1A;
    }

    public double getRent5A() {
        return rent5A;
    }

    public void setRent5A(double rent5A) {
        this.rent5A = rent5A;
    }

    public double getRent10A() {
        return rent10A;
    }

    public void setRent10A(double rent10A) {
        this.rent10A = rent10A;
    }

    public Acao(String codigo, String empresa, double r1, double r5, double r10) {
        this.codigo = codigo;
        this.empresa = empresa;
        this.rent1A = r1;
        this.rent5A = r5;
        this.rent10A = r10;
    }

    // Retorna uma média ponderada (você pode ajustar)
    public double fitness() {
        return (rent1A * 0.3) + (rent5A * 0.3) + (rent10A * 0.4);
    }
}
