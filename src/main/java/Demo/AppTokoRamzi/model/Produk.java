package Demo.AppTokoRamzi.model;

public class Produk {
    private int kdProduk;
    private String jnsProduk;
    private String nmProduk;

    // Constructor kosong
    public Produk() {}

    // Constructor dengan parameter
    public Produk(int kdProduk, String jnsProduk, String nmProduk) {
        this.kdProduk = kdProduk;
        this.jnsProduk = jnsProduk;
        this.nmProduk = nmProduk;
    }

    // Getter dan Setter
    public int getKdProduk() { return kdProduk; }
    public void setKdProduk(int kdProduk) { this.kdProduk = kdProduk; }
    public String getJnsProduk() { return jnsProduk; }
    public void setJnsProduk(String jnsProduk) { this.jnsProduk = jnsProduk; }
    public String getNmProduk() { return nmProduk; }
    public void setNmProduk(String nmProduk) { this.nmProduk = nmProduk; }
}
