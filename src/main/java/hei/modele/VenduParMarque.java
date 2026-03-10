package hei.modele;
public class VenduParMarque {
    private Marque marque;
    private int nbVendu;

    public VenduParMarque(){}

    public VenduParMarque(Marque marque, int nbVendu) {
        this.marque = marque;
        this.nbVendu = nbVendu;
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public int getNbVendu() {
        return nbVendu;
    }

    public void setNbVendu(int nbVendu) {
        this.nbVendu = nbVendu;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((marque == null) ? 0 : marque.hashCode());
        result = prime * result + nbVendu;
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
        VenduParMarque other = (VenduParMarque) obj;
        if (marque != other.marque)
            return false;
        if (nbVendu != other.nbVendu)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "VenduParMarque [marque=" + marque + ", nbrePiece=" + nbVendu + "]";
    }

}