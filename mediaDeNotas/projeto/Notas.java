public class Notas {
    private Integer portugues;
    private Integer matematica;
    private Integer ciencias;
    private Integer historia;

    public Integer getPortugues() {
        return portugues;
    }

    public void setPortugues(Integer portugues) {
        this.portugues = portugues;
    }

    public Integer getMatematica() {
        return matematica;
    }

    public void setMatematica(Integer matematica) {
        this.matematica = matematica;
    }

    public Integer getCiencias() {
        return ciencias;
    }

    public void setCiencias(Integer ciencias) {
        this.ciencias = ciencias;
    }

    public Integer getHistoria() {
        return historia;
    }

    public void setHistoria(Integer historia) {
        this.historia = historia;
    }

    public Double calculaMedia() {
        Double media = (portugues + matematica + ciencias + historia) / 4D;
        if (media >= 7) {

            System.out.println("Média: " + media + " - APROVADO");

        } else if (media >= 5) {

            System.out.println("Média: " + media + " - RECUPERAÇÃO ");

        } else {

            System.out.println("Média: " + media + " - REPROVADO");

        }
        return media;
    }

}
