package hei.modele;
public class VenduParModele {
    private int GETZ;
    private int PRIDE;
    private int LACETTI;

    public VenduParModele() {
    }

    public VenduParModele(int gETZ, int pRIDE, int lACETTI) {
        GETZ = gETZ;
        PRIDE = pRIDE;
        LACETTI = lACETTI;
    }

    public int getGETZ() {
        return GETZ;
    }

    public void setGETZ(int gETZ) {
        GETZ = gETZ;
    }

    public int getPRIDE() {
        return PRIDE;
    }

    public void setPRIDE(int pRIDE) {
        PRIDE = pRIDE;
    }

    public int getLACETTI() {
        return LACETTI;
    }

    public void setLACETTI(int lACETTI) {
        LACETTI = lACETTI;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + GETZ;
        result = prime * result + PRIDE;
        result = prime * result + LACETTI;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        VenduParModele other = (VenduParModele) obj;
        if (GETZ != other.GETZ)
            return false;
        if (PRIDE != other.PRIDE)
            return false;
        if (LACETTI != other.LACETTI)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "VenduParModele [GETZ=" + GETZ + ", PRIDE=" + PRIDE + ", LACETTI=" + LACETTI + "]";
    }

}