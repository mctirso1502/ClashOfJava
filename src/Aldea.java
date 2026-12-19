public class Aldea {
    private int oro;
    private int elixir;
    private int ayuntamiento;
    private int canion;

    public Aldea(int oroInicial, int elixirInicial) {
        this.oro = oroInicial;
        this.elixir = elixirInicial;
        this.ayuntamiento = 1;
        this.canion = 1;
    }

    public int getOro() {
        return oro;
    }

    public int getElixir() {
        return elixir;
    }

    public int getAyuntamiento() {
        return ayuntamiento;
    }

    public int getCanion() {
        return canion;
    }

    public void setOro(int oro) {
        if (oro >= 0) {
            this.oro = oro;
        }
    }

    public void setElixir(int elixir) {
        if (elixir >= 0) {
            this.elixir = elixir;
        }
    }

    public void setAyuntamiento(int ayuntamiento) {
        if (ayuntamiento >= 1 && ayuntamiento <= Main.MAX_NIVEL) {
            this.ayuntamiento = ayuntamiento;
        }
    }

    public void setCanion(int canion) {
        if (canion >= 1 && canion <= Main.MAX_NIVEL) {
            this.canion = canion;
        }
    }
}