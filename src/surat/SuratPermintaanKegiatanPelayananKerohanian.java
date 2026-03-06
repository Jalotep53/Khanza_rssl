/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * kontribusi dari dokter Salim Mulyana
 */

package surat;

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
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPetugas;


/**
 * 
 * @author salimmulyana
 */
public final class SuratPermintaanKegiatanPelayananKerohanian extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private String tgl="";
    private widget.Label LblNoRawat,LblNoRkmMedis,LblNamaPasien,LblRuangUnit,LblTglLahirUmur,LblAgama;
    private widget.Label LblTanggalPelayanan,LblJamPelayanan,LblNamaPetugasKerohanianInput,LblNoTelpPetugasKerohanian;
    private widget.TextBox NoRawat,NoRkmMedis,NamaPasien,RuangUnit,TglLahirUmur,Agama,NamaPetugasKerohanianInput,NoTelpPetugasKerohanian;
    private widget.Tanggal TanggalPelayanan,JamPelayanan;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SuratPermintaanKegiatanPelayananKerohanian(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Surat","No.Rawat","No.RM","Nama Pasien","Ruang/Unit","Tgl.Lahir/Umur","Agama",
            "Tgl Pelayanan","Jam Pelayanan","Nama Petugas Kerohanian","NIP Perawat/Staf Kerohanian","Perawat/Staf Kerohanian","No.Telp Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 13; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(180);
            }else if(i==4){
                column.setPreferredWidth(140);
            }else if(i==5){
                column.setPreferredWidth(130);
            }else if(i==6){
                column.setPreferredWidth(90);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(85);
            }else if(i==9){
                column.setPreferredWidth(160);
            }else if(i==10){
                column.setPreferredWidth(140);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(120);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        initKerohanianForm();
        NamaPetugasKerohanianInput.setDocument(new batasInput((int)100).getKata(NamaPetugasKerohanianInput));
        NoTelpPetugasKerohanian.setDocument(new batasInput((int)20).getKata(NoTelpPetugasKerohanian));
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
        jLabel23 = new widget.Label();
        NipPetugasKerohanian = new widget.TextBox();
        NamaPetugasKerohanian = new widget.TextBox();
        BtnPetugasKerohanian = new widget.Button();
        ChkInput = new widget.CekBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakSuratSecondOpinion.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakSuratSecondOpinion.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakSuratSecondOpinion.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakSuratSecondOpinion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakSuratSecondOpinion.setText("Cetak Surat Permintaan Kegiatan Pelayanan Kerohanian");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Surat Permintaan Kegiatan Pelayanan Kerohanian ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "04-03-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "04-03-2026" }));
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
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 350));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 350));
        FormInput.setLayout(null);

        jLabel23.setText("Nama Petugas Kerohanian :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(0, 40, 180, 23);

        NipPetugasKerohanian.setEditable(false);
        NipPetugasKerohanian.setHighlighter(null);
        NipPetugasKerohanian.setName("NipPetugasKerohanian"); // NOI18N
        FormInput.add(NipPetugasKerohanian);
        NipPetugasKerohanian.setBounds(184, 40, 100, 23);

        NamaPetugasKerohanian.setEditable(false);
        NamaPetugasKerohanian.setHighlighter(null);
        NamaPetugasKerohanian.setName("NamaPetugasKerohanian"); // NOI18N
        FormInput.add(NamaPetugasKerohanian);
        NamaPetugasKerohanian.setBounds(288, 40, 324, 23);

        BtnPetugasKerohanian.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasKerohanian.setMnemonic('2');
        BtnPetugasKerohanian.setToolTipText("Alt+2");
        BtnPetugasKerohanian.setName("BtnPetugasKerohanian"); // NOI18N
        BtnPetugasKerohanian.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasKerohanian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasKerohanianActionPerformed(evt);
            }
        });
        BtnPetugasKerohanian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKerohanianKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasKerohanian);
        BtnPetugasKerohanian.setBounds(614, 40, 28, 23);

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
    
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(NoRawat.getText().trim().equals("")){
            Valid.textKosong(NoRawat,"No.Rawat");
        }else if(NoRkmMedis.getText().trim().equals("")){
            Valid.textKosong(NoRkmMedis,"No.RM");
        }else if(NamaPasien.getText().trim().equals("")){
            Valid.textKosong(NamaPasien,"Nama Pasien");
        }else if(NipPetugasKerohanian.getText().trim().equals("")){
            Valid.textKosong(NipPetugasKerohanian,"Petugas Kerohanian");
        }else{
            if(Sequel.menyimpantf("surat_permintaan_kegiatan_pelayanan_kerohanian","?,?,?,?,?,?,?,?,?,?,?,?,?","No.Surat",13,new String[]{
                    autoNoSurat(),NoRawat.getText(),NoRkmMedis.getText(),NamaPasien.getText(),RuangUnit.getText(),
                    TglLahirUmur.getText(),Agama.getText(),Valid.SetTgl(TanggalPelayanan.getSelectedItem()+""),
                    JamPelayanan.getSelectedItem()+"",NamaPetugasKerohanianInput.getText(),NipPetugasKerohanian.getText(),NamaPetugasKerohanian.getText(),
                    NoTelpPetugasKerohanian.getText()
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
        if(Sequel.meghapustf("surat_permintaan_kegiatan_pelayanan_kerohanian","no_surat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())){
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
        if(NoRawat.getText().trim().equals("")){
            Valid.textKosong(NoRawat,"No.Rawat");
        }else if(NipPetugasKerohanian.getText().trim().equals("")){
            Valid.textKosong(NipPetugasKerohanian,"Petugas Kerohanian");
        }else{
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.mengedittf("surat_permintaan_kegiatan_pelayanan_kerohanian","no_surat=?",
                        "no_surat=?,no_rawat=?,no_rkm_medis=?,nama_pasien=?,ruang_unit=?,tgl_lahir_umur=?,agama=?,tanggal_pelayanan=?,jam_pelayanan=?,nama_petugas_kerohanian_input=?,nip_petugas_kerohanian=?,nama_petugas_kerohanian=?,no_telp_petugas_kerohanian=?",14,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),NoRawat.getText(),NoRkmMedis.getText(),NamaPasien.getText(),
                    RuangUnit.getText(),TglLahirUmur.getText(),Agama.getText(),Valid.SetTgl(TanggalPelayanan.getSelectedItem()+""),
                    JamPelayanan.getSelectedItem()+"",NamaPetugasKerohanianInput.getText(),NipPetugasKerohanian.getText(),NamaPetugasKerohanian.getText(),NoTelpPetugasKerohanian.getText(),
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                })==true){
                    tbObat.setValueAt(NoRawat.getText(),tbObat.getSelectedRow(),1);
                    tbObat.setValueAt(NoRkmMedis.getText(),tbObat.getSelectedRow(),2);
                    tbObat.setValueAt(NamaPasien.getText(),tbObat.getSelectedRow(),3);
                    tbObat.setValueAt(RuangUnit.getText(),tbObat.getSelectedRow(),4);
                    tbObat.setValueAt(TglLahirUmur.getText(),tbObat.getSelectedRow(),5);
                    tbObat.setValueAt(Agama.getText(),tbObat.getSelectedRow(),6);
                    tbObat.setValueAt(Valid.SetTgl(TanggalPelayanan.getSelectedItem()+""),tbObat.getSelectedRow(),7);
                    tbObat.setValueAt(JamPelayanan.getSelectedItem()+"",tbObat.getSelectedRow(),8);
                    tbObat.setValueAt(NamaPetugasKerohanianInput.getText(),tbObat.getSelectedRow(),9);
                    tbObat.setValueAt(NipPetugasKerohanian.getText(),tbObat.getSelectedRow(),10);
                    tbObat.setValueAt(NamaPetugasKerohanian.getText(),tbObat.getSelectedRow(),11);
                    tbObat.setValueAt(NoTelpPetugasKerohanian.getText(),tbObat.getSelectedRow(),12);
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
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        JOptionPane.showMessageDialog(null,"Cetak data belum disediakan untuk Surat Permintaan Kegiatan Pelayanan Kerohanian.");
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
            Valid.pindah(evt, BtnCari, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed
   
                                  
    private void BtnPetugasKerohanianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasKerohanianActionPerformed
        DlgCariPetugas petugas=new DlgCariPetugas(null,false);
        petugas.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){
                    NipPetugasKerohanian.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NamaPetugasKerohanian.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    NoTelpPetugasKerohanian.setText(Sequel.cariIsi("select ifnull(petugas.no_telp,'') from petugas where petugas.nip=?",NipPetugasKerohanian.getText()));
                    NipPetugasKerohanian.requestFocus();
                }
            }
        });
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasKerohanianActionPerformed

    private void BtnPetugasKerohanianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKerohanianKeyPressed
        Valid.pindah(evt,NamaPetugasKerohanian,BtnSimpan);
    }//GEN-LAST:event_BtnPetugasKerohanianKeyPressed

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
       JOptionPane.showMessageDialog(null,"Cetak formulir belum disediakan.");
    }//GEN-LAST:event_MnCetakSuratSecondOpinionActionPerformed

    private void DTPCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DTPCari1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari1ActionPerformed

    private void DTPCari2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DTPCari2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari2ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SuratPermintaanKegiatanPelayananKerohanian dialog = new SuratPermintaanKegiatanPelayananKerohanian(new javax.swing.JFrame(), true);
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
    private widget.Button BtnPetugasKerohanian;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnCetakSuratSecondOpinion;
    private widget.TextBox NipPetugasKerohanian;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox NamaPetugasKerohanian;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel19;
    private widget.Label jLabel23;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            tgl=" surat_permintaan_kegiatan_pelayanan_kerohanian.tanggal_pelayanan between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' ";
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                     "select no_surat,no_rawat,no_rkm_medis,nama_pasien,ruang_unit,tgl_lahir_umur,agama,tanggal_pelayanan,jam_pelayanan,nama_petugas_kerohanian_input,nip_petugas_kerohanian,nama_petugas_kerohanian,no_telp_petugas_kerohanian "+
                     "from surat_permintaan_kegiatan_pelayanan_kerohanian "+
                     "where "+tgl+" order by no_surat");
            }else{
                ps=koneksi.prepareStatement(
                     "select no_surat,no_rawat,no_rkm_medis,nama_pasien,ruang_unit,tgl_lahir_umur,agama,tanggal_pelayanan,jam_pelayanan,nama_petugas_kerohanian_input,nip_petugas_kerohanian,nama_petugas_kerohanian,no_telp_petugas_kerohanian "+
                     "from surat_permintaan_kegiatan_pelayanan_kerohanian "+
                     "where "+tgl+" and (no_surat like '%"+TCari.getText().trim()+"%' or no_rawat like '%"+TCari.getText().trim()+"%' or "+
                     "no_rkm_medis like '%"+TCari.getText().trim()+"%' or nama_pasien like '%"+TCari.getText().trim()+"%' or "+
                     "ruang_unit like '%"+TCari.getText().trim()+"%' or agama like '%"+TCari.getText().trim()+"%' or "+
                     "nama_petugas_kerohanian_input like '%"+TCari.getText().trim()+"%' or nama_petugas_kerohanian like '%"+TCari.getText().trim()+"%') order by no_surat");
            }
                
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),
                        rs.getString(4),rs.getString(5),rs.getString(6),
                        rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10),rs.getString(11),rs.getString(12),rs.getString(13)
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
        NoRawat.setText("");
        NoRkmMedis.setText("");
        NamaPasien.setText("");
        RuangUnit.setText("");
        TglLahirUmur.setText("");
        Agama.setText("");
        TanggalPelayanan.setDate(new Date());
        JamPelayanan.setDisplayFormat("HH:mm:ss");
        NamaPetugasKerohanianInput.setText("");
        NoTelpPetugasKerohanian.setText("");
        isPegawai();
        NamaPetugasKerohanianInput.requestFocus();
    }

 
    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            NoRawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            NoRkmMedis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            NamaPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            RuangUnit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            TglLahirUmur.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Agama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Valid.SetTgl(TanggalPelayanan,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            JamPelayanan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            NamaPetugasKerohanianInput.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            NipPetugasKerohanian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            NamaPetugasKerohanian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            NoTelpPetugasKerohanian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            try{
                ps=koneksi.prepareStatement("select no_rawat,no_rkm_medis,nama_pasien,ruang_unit,tgl_lahir_umur,agama,tanggal_pelayanan,jam_pelayanan,nama_petugas_kerohanian_input,nip_petugas_kerohanian,nama_petugas_kerohanian,no_telp_petugas_kerohanian from surat_permintaan_kegiatan_pelayanan_kerohanian where no_surat=?");
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                rs=ps.executeQuery();
                if(rs.next()){
                    NoRawat.setText(rs.getString("no_rawat"));
                    NoRkmMedis.setText(rs.getString("no_rkm_medis"));
                    NamaPasien.setText(rs.getString("nama_pasien"));
                    RuangUnit.setText(rs.getString("ruang_unit"));
                    TglLahirUmur.setText(rs.getString("tgl_lahir_umur"));
                    Agama.setText(rs.getString("agama"));
                    Valid.SetTgl(TanggalPelayanan,rs.getString("tanggal_pelayanan"));
                    JamPelayanan.setSelectedItem(rs.getString("jam_pelayanan"));
                    NamaPetugasKerohanianInput.setText(rs.getString("nama_petugas_kerohanian_input"));
                    NipPetugasKerohanian.setText(rs.getString("nip_petugas_kerohanian"));
                    NamaPetugasKerohanian.setText(rs.getString("nama_petugas_kerohanian"));
                    NoTelpPetugasKerohanian.setText(rs.getString("no_telp_petugas_kerohanian"));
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

    private void initKerohanianForm(){
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 380));
        FormInput.setPreferredSize(new java.awt.Dimension(100, 380));

        LblNoRawat = new widget.Label();
        LblNoRawat.setText("No.Rawat :");
        FormInput.add(LblNoRawat);
        LblNoRawat.setBounds(0, 10, 90, 23);

        NoRawat = new widget.TextBox();
        NoRawat.setEditable(false);
        NoRawat.setHighlighter(null);
        FormInput.add(NoRawat);
        NoRawat.setBounds(94, 10, 160, 23);

        LblNoRkmMedis = new widget.Label();
        LblNoRkmMedis.setText("No.RM :");
        FormInput.add(LblNoRkmMedis);
        LblNoRkmMedis.setBounds(260, 10, 60, 23);

        NoRkmMedis = new widget.TextBox();
        NoRkmMedis.setEditable(false);
        NoRkmMedis.setHighlighter(null);
        FormInput.add(NoRkmMedis);
        NoRkmMedis.setBounds(324, 10, 140, 23);

        LblNamaPasien = new widget.Label();
        LblNamaPasien.setText("Nama Pasien :");
        FormInput.add(LblNamaPasien);
        LblNamaPasien.setBounds(0, 40, 90, 23);

        NamaPasien = new widget.TextBox();
        NamaPasien.setEditable(false);
        NamaPasien.setHighlighter(null);
        FormInput.add(NamaPasien);
        NamaPasien.setBounds(94, 40, 518, 23);

        LblRuangUnit = new widget.Label();
        LblRuangUnit.setText("Ruang/Unit :");
        FormInput.add(LblRuangUnit);
        LblRuangUnit.setBounds(0, 70, 90, 23);

        RuangUnit = new widget.TextBox();
        RuangUnit.setEditable(false);
        RuangUnit.setHighlighter(null);
        FormInput.add(RuangUnit);
        RuangUnit.setBounds(94, 70, 518, 23);

        LblTglLahirUmur = new widget.Label();
        LblTglLahirUmur.setText("Tgl.Lahir/Umur :");
        FormInput.add(LblTglLahirUmur);
        LblTglLahirUmur.setBounds(0, 100, 90, 23);

        TglLahirUmur = new widget.TextBox();
        TglLahirUmur.setEditable(false);
        TglLahirUmur.setHighlighter(null);
        FormInput.add(TglLahirUmur);
        TglLahirUmur.setBounds(94, 100, 220, 23);

        LblAgama = new widget.Label();
        LblAgama.setText("Agama :");
        FormInput.add(LblAgama);
        LblAgama.setBounds(330, 100, 50, 23);

        Agama = new widget.TextBox();
        Agama.setEditable(false);
        Agama.setHighlighter(null);
        FormInput.add(Agama);
        Agama.setBounds(384, 100, 228, 23);

        LblTanggalPelayanan = new widget.Label();
        LblTanggalPelayanan.setText("Tanggal Pelayanan :");
        FormInput.add(LblTanggalPelayanan);
        LblTanggalPelayanan.setBounds(0, 130, 120, 23);

        TanggalPelayanan = new widget.Tanggal();
        TanggalPelayanan.setDisplayFormat("dd-MM-yyyy");
        FormInput.add(TanggalPelayanan);
        TanggalPelayanan.setBounds(124, 130, 120, 23);

        LblJamPelayanan = new widget.Label();
        LblJamPelayanan.setText("Jam Pelayanan :");
        FormInput.add(LblJamPelayanan);
        LblJamPelayanan.setBounds(260, 130, 90, 23);

        JamPelayanan = new widget.Tanggal();
        JamPelayanan.setDisplayFormat("HH:mm:ss");
        FormInput.add(JamPelayanan);
        JamPelayanan.setBounds(354, 130, 110, 23);

        LblNamaPetugasKerohanianInput = new widget.Label();
        LblNamaPetugasKerohanianInput.setText("Nama Petugas Kerohanian :");
        FormInput.add(LblNamaPetugasKerohanianInput);
        LblNamaPetugasKerohanianInput.setBounds(0, 160, 120, 23);

        NamaPetugasKerohanianInput = new widget.TextBox();
        NamaPetugasKerohanianInput.setHighlighter(null);
        FormInput.add(NamaPetugasKerohanianInput);
        NamaPetugasKerohanianInput.setBounds(124, 160, 340, 23);

        LblNoTelpPetugasKerohanian = new widget.Label();
        LblNoTelpPetugasKerohanian.setText("No.Telp Petugas :");
        FormInput.add(LblNoTelpPetugasKerohanian);
        LblNoTelpPetugasKerohanian.setBounds(0, 190, 120, 23);

        NoTelpPetugasKerohanian = new widget.TextBox();
        NoTelpPetugasKerohanian.setHighlighter(null);
        FormInput.add(NoTelpPetugasKerohanian);
        NoTelpPetugasKerohanian.setBounds(124, 190, 220, 23);

        jLabel23.setText("Perawat/Staf Kerohanian :");
        jLabel23.setBounds(0, 220, 180, 23);
        NipPetugasKerohanian.setBounds(184, 220, 100, 23);
        NamaPetugasKerohanian.setBounds(288, 220, 324, 23);
        BtnPetugasKerohanian.setBounds(614, 220, 28, 23);
        FormInput.revalidate();
        FormInput.repaint();
    }

    private String autoNoSurat(){
        int nomor=1;
        try{
            nomor=Integer.parseInt(Sequel.cariIsi("select ifnull(MAX(CONVERT(RIGHT(no_surat,3),signed)),0)+1 from surat_permintaan_kegiatan_pelayanan_kerohanian where tanggal_pelayanan=?",
            Valid.SetTgl(TanggalPelayanan.getSelectedItem()+"")));
        }catch(Exception e){
            nomor=1;
        }
        return "SPKPK"+
               TanggalPelayanan.getSelectedItem().toString().substring(6,10)+
               TanggalPelayanan.getSelectedItem().toString().substring(3,5)+
               TanggalPelayanan.getSelectedItem().toString().substring(0,2)+
               String.format("%03d",nomor);
    }
    
    private void isPegawai() {
        NipPetugasKerohanian.setText(akses.getkode());
        NamaPetugasKerohanian.setText(Sequel.cariIsi("select petugas.nama from petugas where petugas.nip=?",NipPetugasKerohanian.getText()));
        NoTelpPetugasKerohanian.setText(Sequel.cariIsi("select ifnull(petugas.no_telp,'') from petugas where petugas.nip=?",NipPetugasKerohanian.getText()));
    }
    
    public void setNoRm(String norwt,String norm,String pasien, Date tgl1, Date tgl2) {
        TCari.setText("");
        DTPCari1.setDate(tgl1);
        DTPCari2.setDate(tgl2);
        NoRawat.setText(norwt);
        NoRkmMedis.setText(norm);
        NamaPasien.setText(pasien);
        TanggalPelayanan.setDate(tgl2==null?new Date():tgl2);
        JamPelayanan.setDisplayFormat("HH:mm:ss");
        RuangUnit.setText("-");
        TglLahirUmur.setText("-");
        Agama.setText("-");
        NamaPetugasKerohanianInput.setText("");
        try{
            ps=koneksi.prepareStatement(
                "select ifnull(concat(kamar_inap.kd_kamar,' / ',bangsal.nm_bangsal),ifnull(poliklinik.nm_poli,'-')) as ruang_unit,"+
                "concat(date_format(pasien.tgl_lahir,'%d-%m-%Y'),' / ',pasien.umur) as tgl_lahir_umur,"+
                "ifnull(pasien.agama,'-') as agama "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                "left join kamar_inap on kamar_inap.no_rawat=reg_periksa.no_rawat and kamar_inap.stts_pulang='-' "+
                "left join kamar on kamar.kd_kamar=kamar_inap.kd_kamar "+
                "left join bangsal on bangsal.kd_bangsal=kamar.kd_bangsal "+
                "left join poliklinik on poliklinik.kd_poli=reg_periksa.kd_poli "+
                "where reg_periksa.no_rawat=?");
            ps.setString(1,norwt);
            rs=ps.executeQuery();
            if(rs.next()){
                RuangUnit.setText(rs.getString("ruang_unit"));
                TglLahirUmur.setText(rs.getString("tgl_lahir_umur"));
                Agama.setText(rs.getString("agama"));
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
        isPegawai();
        ChkInput.setSelected(true);
        isForm();
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,380));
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
















