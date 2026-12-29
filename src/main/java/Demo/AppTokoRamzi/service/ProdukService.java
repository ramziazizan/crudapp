package Demo.AppTokoRamzi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Demo.AppTokoRamzi.dao.ProdukDao;
import Demo.AppTokoRamzi.model.Produk;

@Service
public class ProdukService {

    @Autowired
    private ProdukDao produkDao;

    public void simpanProduk(Produk p) {
        produkDao.simpan(p);
    }

    public List<Produk> daftarProduk() {
        return produkDao.ambilSemua();
    }

    public Produk cariProduk(int kdProduk) {
        return produkDao.ambilById(kdProduk);
    }

    public void updateProduk(Produk p) {
        produkDao.update(p);
    }

    public void hapusProduk(int kdProduk) {
        produkDao.hapus(kdProduk);
    }
}
