package AkademiK;

public class MataKuliah {
    public String kodeMk;
    public String namaMk;

    public MataKuliah(String kodeMk, String namaMk) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
    }

    public void tampilkanData() {
        System.out.println("--- Data Mata Kuliah ---");
        System.out.println("Kode MK  : " + kodeMk);
        System.out.println("Nama MK  : " + namaMk);
    }
}