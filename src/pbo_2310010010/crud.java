package pbo_2310010010;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class crud {

    private String database = "pbo_2310010010"; 
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksiDB;
    public boolean validasi = false; 

    
    public crud () {
        try {
            // Memuat Driver MySQL
            // Menggunakan com.mysql.jdbc.Driver sesuai contoh yang diberikan
            Driver driverKoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverKoneksi);
            koneksiDB = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil koneksi ke database " + database + "!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Koneksi Database: " + e.getMessage());
        }
    }
    
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            
            for (int i = 1; i <= kolom; i++){
                model.addColumn(data.getColumnName(i));
            }
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for(int j=1; j<=kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);  
            }
            tabel.setModel(model);
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null, "Error Load Data: " + e.getMessage());
        }
    }

    // -------------------------- HELPER METHOD --------------------------
    private java.sql.Date convertToSqlDate(String dateString) throws Exception {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd"); 
        java.util.Date parsed = format.parse(dateString);
        return new java.sql.Date(parsed.getTime());
    }

    // -------------------------- CRUD USER --------------------------
    public void simpanUser(int id, String pass, String level) {
        try {
            String sql = "INSERT INTO user(userid, passid, level_user) VALUE (?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, pass);
            perintah.setString(3, level);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data User Berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan User: " + e.getMessage());
        }
    }
    
    public void ubahUser(int id, String pass, String level) {
        try {
            String sqlUbah = "UPDATE user SET passid=?, level_user=? WHERE userid=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, pass);
            ubah.setString(2, level);
            ubah.setInt(3, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data User Berhasil Diubah!");          
        } catch (Exception e) {  
            JOptionPane.showMessageDialog(null, "Error Ubah User: " + e.getMessage());
        }
    }
    
    public void hapusUser(int id) {
        try {
            String sqlHapus = "DELETE FROM user WHERE userid=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data User Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus User: " + e.getMessage());
        }
    }

    // -------------------------- CRUD BARANG --------------------------
    // Menggunakan String untuk kode_barang karena Anda menggunakan String di contoh yang diberikan, 
    // meskipun di DB bertipe INT, tapi akan di-handle oleh JDBC
    public void simpanBarang(String kode, String nama, String satuan, int h_beli, int h_jual) {
        try {
            String sql = "INSERT INTO barang(kode_barang, nama_barang, satuan, harga_beli, harga_jual) VALUE (?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setString(1, kode);
            perintah.setString(2, nama);
            perintah.setString(3, satuan);
            perintah.setInt(4, h_beli);
            perintah.setInt(5, h_jual);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Barang Berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Barang: " + e.getMessage());
        }
    }
    
    public void ubahBarang(String kode, String nama, String satuan, int h_beli, int h_jual) {
        try {
            String sqlUbah = "UPDATE barang SET nama_barang=?, satuan=?, harga_beli=?, harga_jual=? WHERE kode_barang=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama);
            ubah.setString(2, satuan);
            ubah.setInt(3, h_beli);
            ubah.setInt(4, h_jual);
            ubah.setString(5, kode);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Barang Berhasil Diubah!");           
        } catch (Exception e) {   
            JOptionPane.showMessageDialog(null, "Error Ubah Barang: " + e.getMessage());
        }
    }
    
    public void hapusBarang(String kode) {
        try {
            String sqlHapus = "DELETE FROM barang WHERE kode_barang=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, kode);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Barang Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Barang: " + e.getMessage());
        }
    }

    // -------------------------- CRUD PELANGGAN --------------------------
    public void simpanPelanggan(String kode, String nama, String alamat, String telp, String fax, String email, String tanggalStr) {
        try {
            String sql = "INSERT INTO pelanggan(kode_pelanggan, nama_pelanggan, alamat_pelanggan, telp_pelanggan, fax_pelanggan, email_pelanggan, tgl) VALUE (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            
            java.sql.Date tglSQL = convertToSqlDate(tanggalStr);

            perintah.setString(1, kode);
            perintah.setString(2, nama);
            perintah.setString(3, alamat);
            perintah.setString(4, telp);
            perintah.setString(5, fax);
            perintah.setString(6, email);
            perintah.setDate(7, tglSQL); 
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pelanggan Berhasil disimpan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Pelanggan: " + e.getMessage());
        }
    }

    
    public void ubahPelanggan(String kode, String nama, String alamat, String telp, String fax, String email, String tanggalStr) {
        try {
            String sqlUbah = "UPDATE pelanggan SET nama_pelanggan=?, alamat_pelanggan=?, telp_pelanggan=?, fax_pelanggan=?, email_pelanggan=?, tgl=? WHERE kode_pelanggan=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);

            java.sql.Date tglSQL = convertToSqlDate(tanggalStr);
            
            ubah.setString(1, nama);
            ubah.setString(2, alamat);
            ubah.setString(3, telp);
            ubah.setString(4, fax);
            ubah.setString(5, email);
            ubah.setDate(6, tglSQL); 
            ubah.setString(7, kode);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pelanggan Berhasil Diubah!");           
        } catch (Exception e) {  
            JOptionPane.showMessageDialog(null, "Error Ubah Pelanggan: " + e.getMessage());
        }
    }
    
    public void hapusPelanggan(String kode) {
        try {
            String sqlHapus = "DELETE FROM pelanggan WHERE kode_pelanggan=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, kode);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pelanggan Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Pelanggan: " + e.getMessage());
        }
    }

    // -------------------------- CRUD SUPPLIER --------------------------
    public void simpanSupplier(String kode, String nama, String alamat, String telp, String fax, String email) {
        try {
            String sql = "INSERT INTO supplier(kode_supplier, nama_supplier, alamat_supplier, telp_supplier, fax_supplier, email_supplier) VALUE (?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setString(1, kode);
            perintah.setString(2, nama);
            perintah.setString(3, alamat);
            perintah.setString(4, telp);
            perintah.setString(5, fax);
            perintah.setString(6, email);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Supplier Berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Supplier: " + e.getMessage());
        }
    }
    
    public void ubahSupplier(String kode, String nama, String alamat, String telp, String fax, String email) {
        try {
            String sqlUbah = "UPDATE supplier SET nama_supplier=?, alamat_supplier=?, telp_supplier=?, fax_supplier=?, email_supplier=? WHERE kode_supplier=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama);
            ubah.setString(2, alamat);
            ubah.setString(3, telp);
            ubah.setString(4, fax);
            ubah.setString(5, email);
            ubah.setString(6, kode);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Supplier Berhasil Diubah!");           
        } catch (Exception e) {   
            JOptionPane.showMessageDialog(null, "Error Ubah Supplier: " + e.getMessage());
        }
    }
    
    public void hapusSupplier(String kode) {
        try {
            String sqlHapus = "DELETE FROM supplier WHERE kode_supplier=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, kode);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Supplier Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Supplier: " + e.getMessage());
        }
    }

    // -------------------------- CRUD PEMBELIAN --------------------------
    public void simpanPembelian(int id, int k_barang, int k_supplier, String no_faktur, String tgl_faktur_str, int h_beli, int banyak, int user_id) {
        try {
            String sql = "INSERT INTO pembelian(id_pembelian, kode_barang, kode_supplier, nofaktur, tglfaktur, harga_beli, banyak_keluar, userid) VALUE (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            
            java.sql.Date tglSQL = convertToSqlDate(tgl_faktur_str);

            perintah.setInt(1, id);
            perintah.setInt(2, k_barang);
            perintah.setInt(3, k_supplier);
            perintah.setString(4, no_faktur);
            perintah.setDate(5, tglSQL); 
            perintah.setInt(6, h_beli);
            perintah.setInt(7, banyak);
            perintah.setInt(8, user_id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pembelian Berhasil disimpan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Pembelian: " + e.getMessage());
        }
    }

    public void ubahPembelian(int id, int k_barang, int k_supplier, String no_faktur, String tgl_faktur_str, int h_beli, int banyak, int user_id) {
        try {
            String sqlUbah = "UPDATE pembelian SET kode_barang=?, kode_supplier=?, nofaktur=?, tglfaktur=?, harga_beli=?, banyak_keluar=?, userid=? WHERE id_pembelian=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);

            java.sql.Date tglSQL = convertToSqlDate(tgl_faktur_str);
            
            ubah.setInt(1, k_barang);
            ubah.setInt(2, k_supplier);
            ubah.setString(3, no_faktur);
            ubah.setDate(4, tglSQL); 
            ubah.setInt(5, h_beli);
            ubah.setInt(6, banyak);
            ubah.setInt(7, user_id);
            ubah.setInt(8, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pembelian Berhasil Diubah!");          
        } catch (Exception e) {  
            JOptionPane.showMessageDialog(null, "Error Ubah Pembelian: " + e.getMessage());
        }
    }
    
    public void hapusPembelian(int id) {
        try {
            String sqlHapus = "DELETE FROM pembelian WHERE id_pembelian=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pembelian Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Pembelian: " + e.getMessage());
        }
    }

    // -------------------------- CRUD PENJUALAN --------------------------
    public void simpanPenjualan(int id, int k_pelanggan, int k_barang, String no_faktur, String tgl_faktur_str, int h_beli, int h_jual, int banyak, int user_id) {
        try {
            String sql = "INSERT INTO penjualan(id_penjualan, kode_pelanggan, kode_barang, nofaktur, tglfaktur, harga_beli, harga_jual, banyak_keluar, userid) VALUE (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            
            java.sql.Date tglSQL = convertToSqlDate(tgl_faktur_str);

            perintah.setInt(1, id);
            perintah.setInt(2, k_pelanggan);
            perintah.setInt(3, k_barang);
            perintah.setString(4, no_faktur);
            perintah.setDate(5, tglSQL); 
            perintah.setInt(6, h_beli);
            perintah.setInt(7, h_jual);
            perintah.setInt(8, banyak);
            perintah.setInt(9, user_id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penjualan Berhasil disimpan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Penjualan: " + e.getMessage());
        }
    }

    
    public void ubahPenjualan(int id, int k_pelanggan, int k_barang, String no_faktur, String tgl_faktur_str, int h_beli, int h_jual, int banyak, int user_id) {
        try {
            String sqlUbah = "UPDATE penjualan SET kode_pelanggan=?, kode_barang=?, nofaktur=?, tglfaktur=?, harga_beli=?, harga_jual=?, banyak_keluar=?, userid=? WHERE id_penjualan=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);

            java.sql.Date tglSQL = convertToSqlDate(tgl_faktur_str);
            
            ubah.setInt(1, k_pelanggan);
            ubah.setInt(2, k_barang);
            ubah.setString(3, no_faktur);
            ubah.setDate(4, tglSQL); 
            ubah.setInt(5, h_beli);
            ubah.setInt(6, h_jual);
            ubah.setInt(7, banyak);
            ubah.setInt(8, user_id);
            ubah.setInt(9, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penjualan Berhasil Diubah!");          
        } catch (Exception e) {  
            JOptionPane.showMessageDialog(null, "Error Ubah Penjualan: " + e.getMessage());
        }
    }
    
    
    public void hapusPenjualan(int id) {
        try {
            String sqlHapus = "DELETE FROM penjualan WHERE id_penjualan=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penjualan Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Penjualan: " + e.getMessage());
        }
    }
}