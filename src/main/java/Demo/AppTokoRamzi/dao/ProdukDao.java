package Demo.AppTokoRamzi.dao;

import Demo.AppTokoRamzi.model.Produk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ProdukDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE — Menambah produk baru
    public void simpan(Produk p) {
        String sql = "INSERT INTO produk (jns_produk, nm_produk) VALUES (?, ?)";
        jdbcTemplate.update(sql, p.getJnsProduk(), p.getNmProduk());
    }

    // READ — Mengambil semua produk
    public List<Produk> ambilSemua() {
        String sql = "SELECT * FROM produk";
        return jdbcTemplate.query(sql, new ProdukRowMapper());
    }

    // READ — Mengambil satu produk berdasarkan kd_produk
    public Produk ambilById(int kdProduk) {
        String sql = "SELECT * FROM produk WHERE kd_produk = ?";
        return jdbcTemplate.queryForObject(sql, new ProdukRowMapper(), kdProduk);
    }

    // UPDATE — Mengubah data produk
    public void update(Produk p) {
        String sql = "UPDATE produk SET jns_produk = ?, nm_produk = ? WHERE kd_produk = ?";
        jdbcTemplate.update(sql, p.getJnsProduk(), p.getNmProduk(), p.getKdProduk());
    }

    // DELETE — Menghapus produk
    public void hapus(int kdProduk) {
        String sql = "DELETE FROM produk WHERE kd_produk = ?";
        jdbcTemplate.update(sql, kdProduk);
    }

    // RowMapper — Memetakan ResultSet ke objek Produk
    private static class ProdukRowMapper implements RowMapper<Produk> {
        @Override
        public Produk mapRow(ResultSet rs, int rowNum) throws SQLException {
            Produk p = new Produk();
            p.setKdProduk(rs.getInt("kd_produk"));
            p.setJnsProduk(rs.getString("jns_produk"));
            p.setNmProduk(rs.getString("nm_produk"));
            return p;
        }
    }
}
