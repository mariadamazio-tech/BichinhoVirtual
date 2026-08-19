public class BichinhoVirtual {

    private String nome;
    private int energia;
    private int fome;
    private String humor;



    public BichinhoVirtual(String nome, int energia, int fome, String humor) {
        this.nome = nome;
        this.energia = energia;
        this.fome = fome;
        this.humor = humor;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        this.fome = fome;
    }

    public String getHumor() {
        int x = energia - fome;
        if (x > 75) {
            return humor = "Muito Feliz";
        } else if (x > 40) {
            return humor = "Feliz";
        } else if (x >= 0) {
            return humor = "Normal";
        } else if (x > -30) {
            return humor = "Cansado";
        } else {
            return humor = "Triste";
        }}

        public void setHumor (String humor){
            this.humor = humor;
        }

        @Override
        public String toString() {
            return "BichinhoVirtual{" +
                    "nome='" + nome + '\'' +
                    ", energia=" + energia +
                    ", fome=" + fome +
                    ", humor='" + humor + '\'' +
                    '}';
        }
    }