public class Zaznam {
    private String datum;
    private String mesto;
    private double teplota;
    private String pocasi;
    private int srazky_mm;
    Zaznam(String datum, String mesto, double teplota, String pocasi, int srazky_mm) {
        this.datum = datum;
        this.mesto = mesto;
        this.teplota = teplota;
        this.pocasi = pocasi;
        this.srazky_mm = srazky_mm;
    }


    public boolean kontrolaVztupu() {
        String cisla = "1234567890";
        //kontrola datum
        if (datum.length() > 10)return false;
        String p1 = datum.substring(4, 5);
        String p2 = datum.substring(7, 8);
        if (!p1.equals("-") || p2.equals("-"))return false;
        String d = datum.substring(0, 4) + datum.substring(5, 7) + datum.substring(8, 11);
        for (int i = 0; i <= d.length(); i++) {
            if (!cisla.contains(d.substring(i, i + 1)))return false;
        }

        //kontrola srazky
        if(srazky_mm < 0)return false;

        //kontrola teplota
        if(teplota < -60 || teplota > 60)return false;

        //kontrola pocasi
        if(!pocasi.equals("jasno") || !pocasi.equals("oblacno") || !pocasi.equals("zatazeno") || !pocasi.equals("dest") || !pocasi.equals("snih"))return false;

        return true;
    }

    public String getDatum() {
        return datum;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public String getMesto() {
        return mesto;
    }

    public void setMesto(String mesto) {
        this.mesto = mesto;
    }

    public double getTeplota() {
        return teplota;
    }

    public void setTeplota(double teplota) {
        this.teplota = teplota;
    }

    public String getPocasi() {
        return pocasi;
    }

    public void setPocasi(String pocasi) {
        this.pocasi = pocasi;
    }

    public int getSrazky_mm() {
        return srazky_mm;
    }

    public void setSrazky_mm(int srazky_mm) {
        this.srazky_mm = srazky_mm;
    }

    @Override
    public String toString() {
        return "[" + datum + "]" +
                "[" + mesto + "]" +
                "[" + teplota + "]" +
                "[" + pocasi + "]" +
                "[" + srazky_mm + "]"
                ;
    }
}
