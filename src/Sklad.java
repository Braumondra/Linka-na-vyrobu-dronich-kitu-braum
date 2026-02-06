public class Sklad {
    private int Hlinik=10000;
    private int Plast=10000;
    private int Cipy=1000;


    public synchronized boolean uberplast(int pocet) {
        if (getPlast() >= pocet) {
            Plast=Plast-pocet;
            return true;
        }
        return false;
    }

    public synchronized boolean uberHlinit(int pocet) {
        if (getHlinik() >= pocet) {
            Hlinik=Hlinik-pocet;
            return true;
        }
        return false;
    }


    public synchronized boolean uberCipy(int pocet) {
        if (getCipy() >= pocet) {
            Cipy=Cipy-pocet;
            return true;
        }
        return false;
    }

    public int getCipy() {
        return Cipy;
    }

    public int getPlast() {
        return Plast;
    }

    public int getHlinik() {
        return Hlinik;
    }
}
