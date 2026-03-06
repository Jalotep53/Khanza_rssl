/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * kontribusi dari dokter Salim Mulyana
 */

package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;


/**
 * 
 * @author salimmulyana
 */
public final class RMLembarPemberianInformasi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private String tgl,finger="";
    private final DlgCariDokter dokter=new DlgCariDokter(null,false);
    private javax.swing.Timer timerRealtimeTanggalJam;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMLembarPemberianInformasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Surat","No.Rawat","No.R.M.","Nama Pasien","Tgl/Jam","Nama Pengantar",
            "Informasi","Kd Dokter DPJP","Nama Dokter DPJP","Evaluasi","Nama Petugas","Kode Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 12; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(130);
            }else if(i==5){
                column.setPreferredWidth(170);
            }else if(i==6){
                column.setPreferredWidth(200);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(180);
            }else if(i==9){
                column.setPreferredWidth(220);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        TNoRw.setDocument(new batasInput((byte)25).getKata(TNoRw));
        NamaPengantar.setDocument(new batasInput((int)200).getKata(NamaPengantar));
        KdDokter.setDocument(new batasInput((byte)20).getKata(KdDokter));
        DokterPenanggungJawab.setDocument(new batasInput((int)200).getKata(DokterPenanggungJawab));
        UntukKeperluan.setDocument(new batasInput((int)500).getKata(UntukKeperluan));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
            });
        }
        ChkInput.setSelected(false);
        DokterDokterPenanggungJawab.setVisible(false);
        jLabel3.setVisible(false);
        TanggungJawab.setVisible(true);
        jLabel17.setVisible(true);
        DokterPenanggungJawab.setVisible(true);
        jLabel18.setVisible(true);
        NipPetugasPenerima.setVisible(false);
        PetugasPenerima.setVisible(false);
        BtnDPJP.setVisible(true);
        jLabel20.setVisible(false);
        jLabel22.setVisible(true);
        jLabel25.setVisible(false);
        jLabel24.setVisible(true);
        TanggalPemberianBerkas.setVisible(true);
        Jam.setVisible(true);
        Menit.setVisible(true);
        Detik.setVisible(true);
        JamInput.setVisible(false);
        CkRealtimeTanggalJam.setVisible(true);
        CkRealtimeTanggalJam.setSelected(true);
        realtimeTanggalJam();
        isPegawai();
        isForm();
    }
        
        

    

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnCetakSuratSecondOpinion = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelInput = new javax.swing.JPanel();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel3 = new widget.Label();
        DokterDokterPenanggungJawab = new widget.TextBox();
        jLabel13 = new widget.Label();
        NamaPengantar = new widget.TextBox();
        jLabel16 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        UntukKeperluan = new widget.TextArea();
        jLabel17 = new widget.Label();
        TanggungJawab = new widget.ComboBox();
        jLabel18 = new widget.Label();
        KdDokter = new widget.TextBox();
        DokterPenanggungJawab = new widget.TextBox();
        jLabel23 = new widget.Label();
        NipPetugas = new widget.TextBox();
        Petugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        NipPetugasPenerima = new widget.TextBox();
        PetugasPenerima = new widget.TextBox();
        BtnDPJP = new widget.Button();
        jLabel20 = new widget.Label();
        jLabel22 = new widget.Label();
        jLabel25 = new widget.Label();
        jLabel24 = new widget.Label();
        TanggalPemberianBerkas = new widget.Tanggal();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        JamInput = new javax.swing.JSpinner();
        CkRealtimeTanggalJam = new widget.CekBox();
        ChkInput = new widget.CekBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakSuratSecondOpinion.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakSuratSecondOpinion.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakSuratSecondOpinion.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakSuratSecondOpinion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakSuratSecondOpinion.setText("Cetak Lembar pemberian Informasi");
        MnCetakSuratSecondOpinion.setName("MnCetakSuratSecondOpinion"); // NOI18N
        MnCetakSuratSecondOpinion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakSuratSecondOpinionActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakSuratSecondOpinion);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Lembar pemberian Informasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setAutoCreateRowSorter(true);
        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnAll);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl. Periksa :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(67, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        DTPCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DTPCari1ActionPerformed(evt);
            }
        });
        panelGlass9.add(DTPCari1);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        DTPCari2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DTPCari2ActionPerformed(evt);
            }
        });
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(205, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 320));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 320));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 70, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 124, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(332, 10, 390, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(218, 10, 111, 23);

        jLabel3.setText("Dokter DokterPenanggungJawab :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(0, 40, 100, 23);

        DokterDokterPenanggungJawab.setHighlighter(null);
        DokterDokterPenanggungJawab.setName("DokterDokterPenanggungJawab"); // NOI18N
        FormInput.add(DokterDokterPenanggungJawab);
        DokterDokterPenanggungJawab.setBounds(104, 40, 618, 23);

        jLabel13.setText("Nama Pengantar :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 40, 100, 23);

        NamaPengantar.setHighlighter(null);
        NamaPengantar.setName("NamaPengantar"); // NOI18N
        FormInput.add(NamaPengantar);
        NamaPengantar.setBounds(104, 40, 170, 23);

        jLabel16.setText("Evaluasi :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 200, 100, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        UntukKeperluan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        UntukKeperluan.setColumns(20);
        UntukKeperluan.setRows(5);
        UntukKeperluan.setName("UntukKeperluan"); // NOI18N
        scrollPane1.setViewportView(UntukKeperluan);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(104, 200, 618, 55);

        jLabel17.setText("Informasi :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 130, 100, 23);

        TanggungJawab.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Fasilitas yang di tempati", "Hak Pasien dan Keluarga", "Jam berkunjung pasien", "Penjelasan gelang Identitas", "Waktu Visite Dokter", "Petugas yang Merawat (Perawat atau Bidan)", "Informasi tentang asuhan perawawatan atau kebidanan", "Orientasi ruangan", "Persiapan pasien pulang", "Cuci tangan" }));
        TanggungJawab.setName("TanggungJawab"); // NOI18N
        TanggungJawab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TanggungJawabActionPerformed(evt);
            }
        });
        FormInput.add(TanggungJawab);
        TanggungJawab.setBounds(104, 130, 618, 23);

        jLabel18.setText("DPJP :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 165, 100, 23);

        KdDokter.setEditable(false);
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(104, 165, 90, 23);

        DokterPenanggungJawab.setHighlighter(null);
        DokterPenanggungJawab.setName("DokterPenanggungJawab"); // NOI18N
        FormInput.add(DokterPenanggungJawab);
        DokterPenanggungJawab.setBounds(198, 165, 494, 23);

        jLabel23.setText("Petugas :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(286, 40, 70, 23);

        NipPetugas.setEditable(false);
        NipPetugas.setHighlighter(null);
        NipPetugas.setName("NipPetugas"); // NOI18N
        FormInput.add(NipPetugas);
        NipPetugas.setBounds(360, 40, 90, 23);

        Petugas.setEditable(false);
        Petugas.setHighlighter(null);
        Petugas.setName("Petugas"); // NOI18N
        FormInput.add(Petugas);
        Petugas.setBounds(454, 40, 238, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(694, 40, 28, 23);

        NipPetugasPenerima.setEditable(false);
        NipPetugasPenerima.setHighlighter(null);
        NipPetugasPenerima.setName("NipPetugasPenerima"); // NOI18N
        FormInput.add(NipPetugasPenerima);
        NipPetugasPenerima.setBounds(104, 270, 100, 23);

        PetugasPenerima.setEditable(false);
        PetugasPenerima.setHighlighter(null);
        PetugasPenerima.setName("PetugasPenerima"); // NOI18N
        FormInput.add(PetugasPenerima);
        PetugasPenerima.setBounds(208, 270, 484, 23);

        BtnDPJP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDPJP.setMnemonic('2');
        BtnDPJP.setToolTipText("Alt+2");
        BtnDPJP.setName("BtnDPJP"); // NOI18N
        BtnDPJP.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDPJP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDPJPActionPerformed(evt);
            }
        });
        BtnDPJP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDPJPKeyPressed(evt);
            }
        });
        FormInput.add(BtnDPJP);
        BtnDPJP.setBounds(694, 165, 28, 23);

        jLabel20.setText("Petugas Penerima :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(0, 270, 100, 23);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel24.setText("LEMBAR PEMBERIAN INFORMASI");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(0, 100, 722, 23);

        jLabel22.setText("Tanggal/Jam :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 70, 100, 23);

        jLabel25.setText("Jam :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(230, 70, 50, 23);

        TanggalPemberianBerkas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2026" }));
        TanggalPemberianBerkas.setDisplayFormat("dd-MM-yyyy");
        TanggalPemberianBerkas.setName("TanggalPemberianBerkas"); // NOI18N
        FormInput.add(TanggalPemberianBerkas);
        TanggalPemberianBerkas.setBounds(104, 70, 120, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        FormInput.add(Jam);
        Jam.setBounds(265, 70, 60, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        FormInput.add(Menit);
        Menit.setBounds(328, 70, 60, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        FormInput.add(Detik);
        Detik.setBounds(391, 70, 60, 23);

        CkRealtimeTanggalJam.setBorder(null);
        CkRealtimeTanggalJam.setText("");
        CkRealtimeTanggalJam.setSelected(true);
        CkRealtimeTanggalJam.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CkRealtimeTanggalJam.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        CkRealtimeTanggalJam.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        CkRealtimeTanggalJam.setName("CkRealtimeTanggalJam"); // NOI18N
        CkRealtimeTanggalJam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CkRealtimeTanggalJamActionPerformed(evt);
            }
        });
        FormInput.add(CkRealtimeTanggalJam);
        CkRealtimeTanggalJam.setBounds(455, 70, 23, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
        internalFrame1.getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,NamaPengantar);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
}//GEN-LAST:event_TPasienKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(NamaPengantar.getText().trim().equals("")){
            Valid.textKosong(NamaPengantar,"Nama Pengantar");
        }else{
            if(Sequel.menyimpantf("rm_lembar_pemberian_informasi","?,?,?,?,?,?,?,?,?,?","No.Surat",10,new String[]{
                    autoNoSurat(),TNoRw.getText(),Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+""),
                    Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                    NamaPengantar.getText(),NipPetugas.getText(),Petugas.getText(),
                    TanggungJawab.getSelectedItem().toString(),DokterPenanggungJawab.getText(),UntukKeperluan.getText()
            })==true){
                tampil();
                emptTeks();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPrint,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        isForm(); 
        
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(null,"Pilih data yang akan dihapus dulu.");
            return;
        }
        if(Sequel.meghapustf("rm_lembar_pemberian_informasi","no_surat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())){
            if(tbObat.getSelectedRow()!= -1){
                tabMode.removeRow(tbObat.getSelectedRow());
                emptTeks();
                LCount.setText(""+tabMode.getRowCount());
            }
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");    
        }else{    
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.mengedittf("rm_lembar_pemberian_informasi","no_surat=?",
                        "no_surat=?,no_rawat=?,tanggalperiksa=?,tanggal_jam=?,nama_pengantar=?,nip_petugas=?,petugas=?,informasi_diberikan=?,evaluasi=?,keterangan_lain=?",11,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),TNoRw.getText(),Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+""),
                    Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                    NamaPengantar.getText(),NipPetugas.getText(),Petugas.getText(),
                    TanggungJawab.getSelectedItem().toString(),DokterPenanggungJawab.getText(),UntukKeperluan.getText(),
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                })==true){
                    tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),1);
                    tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),2);
                    tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),3);
                    tbObat.setValueAt(Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),tbObat.getSelectedRow(),4);
                    tbObat.setValueAt(NamaPengantar.getText(),tbObat.getSelectedRow(),5);
                    tbObat.setValueAt(TanggungJawab.getSelectedItem().toString(),tbObat.getSelectedRow(),6);
                    tbObat.setValueAt(KdDokter.getText(),tbObat.getSelectedRow(),7);
                    tbObat.setValueAt(DokterPenanggungJawab.getText(),tbObat.getSelectedRow(),8);
                    tbObat.setValueAt(UntukKeperluan.getText(),tbObat.getSelectedRow(),9);
                    tbObat.setValueAt(Petugas.getText(),tbObat.getSelectedRow(),10);
                    tbObat.setValueAt(NipPetugas.getText(),tbObat.getSelectedRow(),11);
                    tampil();
                    emptTeks();
                }
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        if(timerRealtimeTanggalJam!=null){
            timerRealtimeTanggalJam.stop();
        }
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            Map<String, Object> param = new HashMap<>(); 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            tgl=" rm_lembar_pemberian_informasi.tanggalperiksa between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' ";
            if(TCari.getText().trim().equals("")){
                Valid.MyReportqry("rptDataRMLembarPemberianInformasi.jasper","report","::[ Data Lembar pemberian Informasi ]::",
                     "select rm_lembar_pemberian_informasi.no_surat,rm_lembar_pemberian_informasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                     "rm_lembar_pemberian_informasi.tanggal_jam,rm_lembar_pemberian_informasi.nama_pengantar "+
                     "from rm_lembar_pemberian_informasi inner join reg_periksa on rm_lembar_pemberian_informasi.no_rawat=reg_periksa.no_rawat "+
                     "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                     "where "+tgl+" order by rm_lembar_pemberian_informasi.no_surat",param);
            }else{
                Valid.MyReportqry("rptDataRMLembarPemberianInformasi.jasper","report","::[ Data Lembar pemberian Informasi ]::",
                     "select rm_lembar_pemberian_informasi.no_surat,rm_lembar_pemberian_informasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                     "rm_lembar_pemberian_informasi.tanggal_jam,rm_lembar_pemberian_informasi.nama_pengantar "+
                     "from rm_lembar_pemberian_informasi inner join reg_periksa on rm_lembar_pemberian_informasi.no_rawat=reg_periksa.no_rawat "+
                     "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                     "where "+tgl+"and (no_surat like '%"+TCari.getText().trim()+"%' or rm_lembar_pemberian_informasi.no_rawat like '%"+TCari.getText().trim()+"%' or "+
                     "reg_periksa.no_rkm_medis like '%"+TCari.getText().trim()+"%' or pasien.nm_pasien like '%"+TCari.getText().trim()+"%' or "+
                     "rm_lembar_pemberian_informasi.tanggalperiksa like '%"+TCari.getText().trim()+"%') "+
                     "order by rm_lembar_pemberian_informasi.no_surat",param);
            }
            
        }
        this.setCursor(Cursor.getDefaultCursor());        
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
            TCari.setText("");
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed
   
                                  
    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
       
    }//GEN-LAST:event_TNoRMKeyPressed
    
    private void BtnDPJPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDPJPActionPerformed
        dokter.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    DokterPenanggungJawab.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    DokterPenanggungJawab.requestFocus();
                }
            }
        });
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDPJPActionPerformed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        DlgCariPetugas petugas=new DlgCariPetugas(null,false);
        petugas.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){
                    NipPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    Petugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    NipPetugas.requestFocus();
                }
            }
        });
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        Valid.pindah(evt,NamaPengantar,BtnSimpan);
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void BtnDPJPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDPJPKeyPressed
        Valid.pindah(evt,DokterPenanggungJawab,UntukKeperluan);
    }//GEN-LAST:event_BtnDPJPKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
       isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void MnCetakSuratSecondOpinionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakSuratSecondOpinionActionPerformed
       if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());    
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),11).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()));  
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRMLembarPemberianInformasi.jasper","report","::[ Lembar pemberian Informasi ]::",
                              "select rm_lembar_pemberian_informasi.no_surat,'' as dokter_DokterPenanggungJawab,rm_lembar_pemberian_informasi.nama_pengantar as rumah_sakit_DokterPenanggungJawab,'' as untuk_keperluan,'' as tanggung_jawab,'' as DokterPenanggungJawab,rm_lembar_pemberian_informasi.petugas as petugas_pemberi,rm_lembar_pemberian_informasi.petugas as petugas_penerima,DATE_FORMAT(rm_lembar_pemberian_informasi.tanggalperiksa,'%d-%m-%Y')as tanggalperiksa,perusahaan_pasien.nama_perusahaan," +
                              " pasien.nm_pasien,concat(reg_periksa.umurdaftar,' ',reg_periksa.sttsumur)as umur,pasien.pekerjaan,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat" +
                              " from reg_periksa inner join rm_lembar_pemberian_informasi inner join pasien inner join kelurahan inner join perusahaan_pasien inner join kecamatan inner join kabupaten" +
                              " on rm_lembar_pemberian_informasi.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis and pasien.kd_kel=kelurahan.kd_kel "+
                              "and pasien.perusahaan_pasien=perusahaan_pasien.kode_perusahaan and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab "+
                              "where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",param);
                this.setCursor(Cursor.getDefaultCursor());  
       }
    }//GEN-LAST:event_MnCetakSuratSecondOpinionActionPerformed

    private void DTPCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DTPCari1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari1ActionPerformed

    private void DTPCari2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DTPCari2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari2ActionPerformed

    private void TanggungJawabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TanggungJawabActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TanggungJawabActionPerformed

    private void CkRealtimeTanggalJamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CkRealtimeTanggalJamActionPerformed
        realtimeTanggalJam();
    }//GEN-LAST:event_CkRealtimeTanggalJamActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMLembarPemberianInformasi dialog = new RMLembarPemberianInformasi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugas;
    private widget.Button BtnDPJP;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox CkRealtimeTanggalJam;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox DokterDokterPenanggungJawab;
    private widget.PanelBiasa FormInput;
    private widget.TextBox KdDokter;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnCetakSuratSecondOpinion;
    private widget.TextBox NipPetugas;
    private widget.TextBox NipPetugasPenerima;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox DokterPenanggungJawab;
    private widget.TextBox Petugas;
    private widget.TextBox PetugasPenerima;
    private widget.TextBox NamaPengantar;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal TanggalPemberianBerkas;
    private widget.ComboBox TanggungJawab;
    private widget.TextArea UntukKeperluan;
    private widget.InternalFrame internalFrame1;
    private widget.ComboBox Jam;
    private widget.ComboBox Menit;
    private widget.ComboBox Detik;
    private javax.swing.JSpinner JamInput;
    private widget.Label jLabel13;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            tgl=" rm_lembar_pemberian_informasi.tanggalperiksa between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' ";
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                     "select rm_lembar_pemberian_informasi.no_surat,rm_lembar_pemberian_informasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                     "rm_lembar_pemberian_informasi.tanggal_jam,rm_lembar_pemberian_informasi.nama_pengantar,rm_lembar_pemberian_informasi.informasi_diberikan,ifnull(dokter.kd_dokter,''),"+
                     "rm_lembar_pemberian_informasi.evaluasi,rm_lembar_pemberian_informasi.keterangan_lain,rm_lembar_pemberian_informasi.petugas,rm_lembar_pemberian_informasi.nip_petugas "+
                     "from rm_lembar_pemberian_informasi inner join reg_periksa on rm_lembar_pemberian_informasi.no_rawat=reg_periksa.no_rawat "+
                     "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                     "left join dokter on dokter.nm_dokter=rm_lembar_pemberian_informasi.evaluasi "+
                     "where "+tgl+"order by rm_lembar_pemberian_informasi.no_surat");
            }else{
                ps=koneksi.prepareStatement(
                    "select rm_lembar_pemberian_informasi.no_surat,rm_lembar_pemberian_informasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                     "rm_lembar_pemberian_informasi.tanggal_jam,rm_lembar_pemberian_informasi.nama_pengantar,rm_lembar_pemberian_informasi.informasi_diberikan,ifnull(dokter.kd_dokter,''),"+
                     "rm_lembar_pemberian_informasi.evaluasi,rm_lembar_pemberian_informasi.keterangan_lain,rm_lembar_pemberian_informasi.petugas,rm_lembar_pemberian_informasi.nip_petugas "+
                     "from rm_lembar_pemberian_informasi inner join reg_periksa on rm_lembar_pemberian_informasi.no_rawat=reg_periksa.no_rawat "+
                     "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                     "left join dokter on dokter.nm_dokter=rm_lembar_pemberian_informasi.evaluasi "+
                     "where "+tgl+"and (no_surat like '%"+TCari.getText().trim()+"%' or rm_lembar_pemberian_informasi.no_rawat like '%"+TCari.getText().trim()+"%' or "+
                     "reg_periksa.no_rkm_medis like '%"+TCari.getText().trim()+"%' or  pasien.nm_pasien like '%"+TCari.getText().trim()+"%' or "+
                     "rm_lembar_pemberian_informasi.tanggalperiksa like '%"+TCari.getText().trim()+"%') "+
                     "order by rm_lembar_pemberian_informasi.no_surat");
            }
                
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),
                        rs.getString(4),rs.getString(5),rs.getString(6),
                        rs.getString(7),rs.getString(8),rs.getString(9),
                        rs.getString(10),rs.getString(11),rs.getString(12)                         
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        TNoRw.setText("");
        TNoRM.setText("");
        TPasien.setText("");
        NamaPengantar.setText("");
        KdDokter.setText("");
        DokterPenanggungJawab.setText("");
        UntukKeperluan.setText("");
        TanggungJawab.setSelectedIndex(0);
        CkRealtimeTanggalJam.setSelected(true);
        TanggalPemberianBerkas.setDate(new Date());
        Jam.setSelectedItem("00");
        Menit.setSelectedItem("00");
        Detik.setSelectedItem("00");
        realtimeTanggalJam();
        isPegawai();
        TNoRw.requestFocus();
    }

 
    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            CkRealtimeTanggalJam.setSelected(false);
            realtimeTanggalJam();
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            try{
                String tgljam=tbObat.getValueAt(tbObat.getSelectedRow(),4).toString();
                if(tgljam.length()>=10){
                    Valid.SetTgl(TanggalPemberianBerkas,tgljam.substring(0,10));
                }
                if(tgljam.length()>=19){
                    Jam.setSelectedItem(tgljam.substring(11,13));
                    Menit.setSelectedItem(tgljam.substring(14,16));
                    Detik.setSelectedItem(tgljam.substring(17,19));
                }
            }catch(Exception ex){
                TanggalPemberianBerkas.setDate(new Date());
                Jam.setSelectedItem("00");
                Menit.setSelectedItem("00");
                Detik.setSelectedItem("00");
            }
            try{
                ps=koneksi.prepareStatement("select nama_pengantar,nip_petugas,petugas,informasi_diberikan,evaluasi,keterangan_lain from rm_lembar_pemberian_informasi where no_surat=?");
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                rs=ps.executeQuery();
                if(rs.next()){
                    NamaPengantar.setText(rs.getString("nama_pengantar"));
                    NipPetugas.setText(rs.getString("nip_petugas"));
                    Petugas.setText(rs.getString("petugas"));
                    TanggungJawab.setSelectedItem(rs.getString("informasi_diberikan"));
                    DokterPenanggungJawab.setText(rs.getString("evaluasi"));
                    KdDokter.setText(Sequel.cariIsi("select kd_dokter from dokter where nm_dokter=?",DokterPenanggungJawab.getText()));
                    UntukKeperluan.setText(rs.getString("keterangan_lain"));
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally{
                try{
                    if(rs!=null){rs.close();}
                    if(ps!=null){ps.close();}
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                "select reg_periksa.no_rkm_medis,pasien.nm_pasien "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                "where reg_periksa.no_rawat=?");
            ps.setString(1,TNoRw.getText());
            rs=ps.executeQuery();
            if(rs.next()){
                TNoRM.setText(rs.getString("no_rkm_medis"));
                TPasien.setText(rs.getString("nm_pasien"));
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        } finally{
            try{
                if(rs!=null){rs.close();}
                if(ps!=null){ps.close();}
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
    }

    private String autoNoSurat(){
        int nomor=1;
        try{
            nomor=Integer.parseInt(Sequel.cariIsi("select ifnull(MAX(CONVERT(RIGHT(rm_lembar_pemberian_informasi.no_surat,3),signed)),0)+1 from rm_lembar_pemberian_informasi where rm_lembar_pemberian_informasi.tanggalperiksa=?",
            Valid.SetTgl(TanggalPemberianBerkas.getSelectedItem()+"")));
        }catch(Exception e){
            nomor=1;
        }
        return "SPSO"+
               TanggalPemberianBerkas.getSelectedItem().toString().substring(6,10)+
               TanggalPemberianBerkas.getSelectedItem().toString().substring(3,5)+
               TanggalPemberianBerkas.getSelectedItem().toString().substring(0,2)+
               String.format("%03d",nomor);
    }
    
    private void isPegawai() {
        NipPetugas.setText(akses.getkode());
        Petugas.setText(Sequel.cariIsi("select petugas.nama from petugas where petugas.nip=?",NipPetugas.getText()));
        NipPetugasPenerima.setText(NipPetugas.getText());
        PetugasPenerima.setText(Petugas.getText());
    }
    
    public void setNoRm(String norwt,String norm,String pasien, Date tgl1, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari1.setDate(tgl1);
        DTPCari2.setDate(tgl2);
        TNoRM.setText(norm);
        TPasien.setText(pasien);
        isRawat();
        isPegawai();
        ChkInput.setSelected(true);
        isForm();
    }

    private void realtimeTanggalJam(){
        if(CkRealtimeTanggalJam.isSelected()){
            TanggalPemberianBerkas.setEnabled(false);
            Jam.setEnabled(false);
            Menit.setEnabled(false);
            Detik.setEnabled(false);
            if(timerRealtimeTanggalJam==null){
                timerRealtimeTanggalJam=new javax.swing.Timer(1000, e -> {
                    Date now=new Date();
                    TanggalPemberianBerkas.setDate(now);
                    String jam=String.format("%02d", now.getHours());
                    String menit=String.format("%02d", now.getMinutes());
                    String detik=String.format("%02d", now.getSeconds());
                    Jam.setSelectedItem(jam);
                    Menit.setSelectedItem(menit);
                    Detik.setSelectedItem(detik);
                });
            }
            Date now=new Date();
            TanggalPemberianBerkas.setDate(now);
            Jam.setSelectedItem(String.format("%02d", now.getHours()));
            Menit.setSelectedItem(String.format("%02d", now.getMinutes()));
            Detik.setSelectedItem(String.format("%02d", now.getSeconds()));
            timerRealtimeTanggalJam.start();
        }else{
            TanggalPemberianBerkas.setEnabled(true);
            Jam.setEnabled(true);
            Menit.setEnabled(true);
            Detik.setEnabled(true);
            if(timerRealtimeTanggalJam!=null){
                timerRealtimeTanggalJam.stop();
            }
        }
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,320));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
       
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getsurat_hamil());
        BtnHapus.setEnabled(akses.getsurat_hamil());
        BtnEdit.setEnabled(akses.getsurat_hamil());
    }
}

















