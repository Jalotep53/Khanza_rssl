package surat;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.validasi;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public final class SuratBuktiPelayananBPJS extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private final Connection koneksi = koneksiDB.condb();
    private final validasi Valid = new validasi();
    private PreparedStatement ps;
    private ResultSet rs;

    private widget.InternalFrame internalFrame1;
    private widget.panelisi panelAtas;
    private widget.panelisi panelBawah;
    private widget.Label lblDari;
    private widget.Label lblSampai;
    private widget.Label lblCari;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox TCari;
    private widget.Button BtnCari;
    private widget.Button BtnAll;
    private widget.Button BtnBuka;
    private widget.Button BtnKeluar;
    private widget.ScrollPane Scroll;
    private widget.Table tbData;

    public SuratBuktiPelayananBPJS(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode = new DefaultTableModel(null, new Object[]{
            "No.Rawat", "No.RM", "Nama Pasien", "Tgl Registrasi", "Jam Reg", "Poliklinik", "Penjamin"
        }) {
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };
        tbData.setModel(tabMode);
        tbData.setPreferredScrollableViewportSize(new Dimension(500, 500));
        tbData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbData.setDefaultRenderer(Object.class, new WarnaTable());

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbData.getColumnModel().getColumn(i);
            if (i == 0) {
                column.setPreferredWidth(110);
            } else if (i == 1) {
                column.setPreferredWidth(80);
            } else if (i == 2) {
                column.setPreferredWidth(230);
            } else if (i == 3) {
                column.setPreferredWidth(90);
            } else if (i == 4) {
                column.setPreferredWidth(70);
            } else if (i == 5) {
                column.setPreferredWidth(180);
            } else {
                column.setPreferredWidth(150);
            }
        }

        TCari.setDocument(new batasInput((byte) 100).getKata(TCari));
        tampil();
    }

    private void initComponents() {
        internalFrame1 = new widget.InternalFrame();
        panelAtas = new widget.panelisi();
        panelBawah = new widget.panelisi();
        lblDari = new widget.Label();
        lblSampai = new widget.Label();
        lblCari = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        DTPCari2 = new widget.Tanggal();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        BtnBuka = new widget.Button();
        BtnKeluar = new widget.Button();
        Scroll = new widget.ScrollPane();
        tbData = new widget.Table();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)),
                "::[ Bukti Pelayanan BPJS ]::",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Tahoma", 0, 11),
                new java.awt.Color(50, 50, 50)));
        internalFrame1.setLayout(new BorderLayout(1, 1));

        panelAtas.setPreferredSize(new Dimension(100, 42));
        panelAtas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        lblDari.setText("Dari :");
        panelAtas.add(lblDari);

        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setPreferredSize(new Dimension(95, 23));
        panelAtas.add(DTPCari1);

        lblSampai.setText("Sampai :");
        panelAtas.add(lblSampai);

        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setPreferredSize(new Dimension(95, 23));
        panelAtas.add(DTPCari2);

        lblCari.setText("Key :");
        panelAtas.add(lblCari);

        TCari.setPreferredSize(new Dimension(230, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                    tampil();
                }
            }
        });
        panelAtas.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png")));
        BtnCari.setText("Cari");
        BtnCari.setPreferredSize(new Dimension(90, 30));
        BtnCari.addActionListener(evt -> tampil());
        panelAtas.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png")));
        BtnAll.setText("Semua");
        BtnAll.setPreferredSize(new Dimension(90, 30));
        BtnAll.addActionListener(evt -> {
            TCari.setText("");
            tampil();
        });
        panelAtas.add(BtnAll);

        internalFrame1.add(panelAtas, BorderLayout.PAGE_START);

        tbData.setAutoCreateRowSorter(true);
        tbData.setToolTipText("Double klik untuk membuka bukti pelayanan");
        tbData.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    bukaBukti();
                }
            }
        });
        Scroll.setViewportView(tbData);
        internalFrame1.add(Scroll, BorderLayout.CENTER);

        panelBawah.setPreferredSize(new Dimension(100, 44));
        panelBawah.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnBuka.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png")));
        BtnBuka.setText("Buka Bukti");
        BtnBuka.setPreferredSize(new Dimension(120, 30));
        BtnBuka.addActionListener(evt -> bukaBukti());
        panelBawah.add(BtnBuka);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png")));
        BtnKeluar.setText("Keluar");
        BtnKeluar.setPreferredSize(new Dimension(100, 30));
        BtnKeluar.addActionListener(evt -> dispose());
        panelBawah.add(BtnKeluar);

        internalFrame1.add(panelBawah, BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, BorderLayout.CENTER);
        pack();
    }

    private void tampil() {
        tabMode.setRowCount(0);
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            String sql = "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien," +
                    "reg_periksa.tgl_registrasi,reg_periksa.jam_reg,poliklinik.nm_poli,penjab.png_jawab " +
                    "from reg_periksa " +
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis " +
                    "inner join poliklinik on poliklinik.kd_poli=reg_periksa.kd_poli " +
                    "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj " +
                    "where reg_periksa.status_lanjut='Ranap' " +
                    "and reg_periksa.tgl_registrasi between ? and ? " +
                    "and (reg_periksa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? " +
                    "or poliklinik.nm_poli like ? or penjab.png_jawab like ?) " +
                    "order by reg_periksa.tgl_registrasi desc, reg_periksa.jam_reg desc";
            ps = koneksi.prepareStatement(sql);
            ps.setString(1, Valid.SetTgl(DTPCari1.getSelectedItem() + ""));
            ps.setString(2, Valid.SetTgl(DTPCari2.getSelectedItem() + ""));
            String key = "%" + TCari.getText().trim() + "%";
            ps.setString(3, key);
            ps.setString(4, key);
            ps.setString(5, key);
            ps.setString(6, key);
            ps.setString(7, key);
            rs = ps.executeQuery();
            while (rs.next()) {
                tabMode.addRow(new Object[]{
                    rs.getString("no_rawat"),
                    rs.getString("no_rkm_medis"),
                    rs.getString("nm_pasien"),
                    rs.getString("tgl_registrasi"),
                    rs.getString("jam_reg"),
                    rs.getString("nm_poli"),
                    rs.getString("png_jawab")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data bukti pelayanan BPJS: " + e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {
                System.out.println("Notifikasi : " + ex);
            }
            setCursor(Cursor.getDefaultCursor());
        }
    }

    private void bukaBukti() {
        if (tbData.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Silakan pilih data pasien terlebih dahulu.");
            return;
        }

        String noRawat = tbData.getValueAt(tbData.getSelectedRow(), 0).toString();
        try {
            String url = "http://192.168.100.161/klinik2/myproject/pdfbuktipelbpjs.php?no_rawat=" + noRawat;
            java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka link bukti pelayanan BPJS: " + e.getMessage());
        }
    }
}
