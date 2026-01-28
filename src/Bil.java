public class Bil {
    private String märke;
    private String modell;
    private String reg_Nr;
    private int årsmodell;
    private int hastighet;
    public String getHastighet;

    public Bil (String bil_märke, String bil_modell, String bil_reg, int bil_årsmodell, int bil_hastighet){
        this.märke = bil_märke;
        this.modell = bil_modell;
        this.reg_Nr = bil_reg;
        this.årsmodell = bil_årsmodell;
        this.hastighet = bil_hastighet;

        if (märke.trim().isEmpty() || märke == null) {
            throw new IllegalArgumentException("märket får inte vara tomt!");
        }
        if (modell.trim().isEmpty() || modell == null) {
            throw new IllegalArgumentException("modellen får inte vara tomt!");
        }
        if (reg_Nr.trim().isEmpty() || reg_Nr == null) {
            throw new IllegalArgumentException("reg_Nr får inte vara tomt!");
        }
        if (årsmodell <1860 || årsmodell > 2026) {
            throw new IllegalArgumentException("årsmodellen måste vara mellan 1860 och 2026!");
        }
        hastighet = 0;
    }

    public String getModell()
    {
        return this.modell;
    }

    public void setModell(String modell)
    {
         if (modell.trim().isEmpty() || modell == null) {
            throw new IllegalArgumentException("modellen får inte vara tomt!");
        }
        this.modell=modell;
    }

    public String getMärke()
    {
        return this.märke;
    }

    public void setMärke(String märke)
    {
         if (märke.trim().isEmpty() || märke == null) {
            throw new IllegalArgumentException("modellen får inte vara tomt!");
        }
        this.märke=märke;
    }

    public String getReg_Nr()
    {
        return this.reg_Nr;
    }

    public void setÅrsmodell(int årsmodell)
    {
         if (årsmodell <1860 || årsmodell > 2026) {
            throw new IllegalArgumentException("årsmodellen måste vara mellan 1860 och 2026!");
        }
        this.årsmodell=årsmodell;
    }

    public int getÅrsmodell()
    {
        return this.årsmodell;
    }

    public int getHastighet(){
        return this.hastighet;
    }

    public void ökaHastighet(int ökning){
        if (hastighet < 0) {
            throw new IllegalArgumentException("Hastigheten måste vara större än 0");
        }
        this.hastighet +=ökning;
    }

    public void bromsa(int minskning)
    {
        if(minskning<0)
            throw new IllegalArgumentException("Minskiningen måste vara större än 0");
            this.hastighet -=minskning;
        if(this.hastighet<0)
            this.hastighet=0;
    }
}