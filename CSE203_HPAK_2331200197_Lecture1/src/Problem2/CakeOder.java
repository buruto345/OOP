package Problem2;

import java.time.LocalDate;

public class CakeOder {
    private String typeCake;
    private int numberTier;
    private LocalDate evenDate;
    public CakeOder(String typeCake, int numberTier, LocalDate evenDate) {
        this.typeCake = typeCake;
        this.numberTier = numberTier;
        this.evenDate = evenDate;
    }
    public String getTypeCake() {
        return typeCake;
    }
    public void setTypeCake(String typeCake) {
        this.typeCake = typeCake;
    }
    public int getNumberTier() {
        return numberTier;
    }
    public void setNumberTier(int numberTier) {
        this.numberTier = numberTier;
    }
    public LocalDate getEvenDate() {
        return evenDate;
    }
    public void setEvenDate(LocalDate evenDate) {
        this.evenDate = evenDate;
    }

    
}
