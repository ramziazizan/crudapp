package Demo.AppTokoRamzi.controller;

import Demo.AppTokoRamzi.model.Produk;
import Demo.AppTokoRamzi.service.ProdukService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProdukController {

    @Autowired
    private ProdukService produkService;

    // READ — Menampilkan daftar produk
    @GetMapping("/produk")
    public String daftarProduk(Model model) {
        List<Produk> daftar = produkService.daftarProduk();
        model.addAttribute("daftarProduk", daftar);
        return "daftar-produk";
    }

    // CREATE — Menampilkan form tambah produk
    @GetMapping("/produk/baru")
    public String formTambah(Model model) {
        model.addAttribute("produk", new Produk());
        return "form-produk";
    }

    // CREATE — Menyimpan produk baru
    @PostMapping("/produk/simpan")
    public String simpanProduk(@ModelAttribute Produk produk) {
        produkService.simpanProduk(produk);
        return "redirect:/produk";
    }

    // UPDATE — Menampilkan form edit
    @GetMapping("/produk/edit/{kdProduk}")
    public String formEdit(@PathVariable int kdProduk, Model model) {
        Produk p = produkService.cariProduk(kdProduk);
        model.addAttribute("produk", p);
        return "form-produk";
    }

    // UPDATE — Menyimpan perubahan
    @PostMapping("/produk/update")
    public String updateProduk(@ModelAttribute Produk produk) {
        produkService.updateProduk(produk);
        return "redirect:/produk";
    }

    // DELETE — Menghapus produk
    @GetMapping("/produk/hapus/{kdProduk}")
    public String hapusProduk(@PathVariable int kdProduk) {
        produkService.hapusProduk(kdProduk);
        return "redirect:/produk";
    }
}
