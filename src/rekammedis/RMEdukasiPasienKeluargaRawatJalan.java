/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariPetugas;


/**
 *
 * @author perpustakaan
 */
public final class RMEdukasiPasienKeluargaRawatJalan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;    
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private String finger="";
    private StringBuilder htmlContent;
    private String TANGGALMUNDUR="yes",pilihan="";
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMEdukasiPasienKeluargaRawatJalan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","Kebutuhan Edukasi","Metode","Hambatan","Media","Intervensi Terhadap Hambatan","Hasil Verifikasi","NIP","Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(25);
            }else if(i==5){
                column.setPreferredWidth(122);
            }else if(i==6){
                column.setPreferredWidth(300);
            }else if(i==7){
                column.setPreferredWidth(220);
            }else if(i==8){
                column.setPreferredWidth(220);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(260);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(90);
            }else if(i==13){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        NIP.setDocument(new batasInput((byte)20).getKata(NIP));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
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
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){                   
                    NIP.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NamaPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                }  
                NIP.requestFocus();
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        }); 
        
        ChkInput.setSelected(false);
        hapusBagianPengkajianDanPerencanaan();
        Edukator.setSelectedIndex(-1);
        KebutuhanEdukasi.setText("");
        MetodeIndividual.setSelected(false);
        MetodeKelompok.setSelected(false);
        MetodeDemonstrasi.setSelected(false);
        MetodeDiskusiTanyaJawab.setSelected(false);
        MediaLeafflet.setSelected(false);
        MediaAuditif.setSelected(false);
        MediaVisual.setSelected(false);
        MediaAudiovisual.setSelected(false);
        HasilVerifikasiSudahMengerti.setSelected(false);
        HasilVerifikasiReEdukasi.setSelected(false);
        HasilVerifikasiReDemonstrasi.setSelected(false);
        HambatanManual.setText("");
        IntervensiHambatan.setText("");
        isForm();
        jam();
        
        try {
            TANGGALMUNDUR=koneksiDB.TANGGALMUNDUR();
        } catch (Exception e) {
            TANGGALMUNDUR="yes";
        }
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);
    }

    private void hapusBagianPengkajianDanPerencanaan(){
        for(Component komponen : FormInput.getComponents()){
            if(komponen==jLabel4 || komponen==TNoRw || komponen==TNoRM || komponen==TPasien ||
               komponen==jLabel16 || komponen==Tanggal || komponen==Jam || komponen==Menit || komponen==Detik ||
               komponen==ChkKejadian || komponen==jLabel18 || komponen==NIP || komponen==NamaPetugas ||
               komponen==btnPetugas || komponen==jLabel8 || komponen==TglLahir || komponen==jSeparator2 ||
               komponen==jLabel101 || komponen==Edukator || komponen==jLabel102 || komponen==scrollPaneKebutuhanEdukasi ||
               komponen==jLabel103 || komponen==MetodeIndividual || komponen==MetodeKelompok ||
               komponen==MetodeDemonstrasi || komponen==MetodeDiskusiTanyaJawab ||
               komponen==jLabel104 || komponen==MediaLeafflet || komponen==MediaAuditif ||
               komponen==MediaVisual || komponen==MediaAudiovisual || komponen==jLabel105 ||
               komponen==HasilVerifikasiSudahMengerti || komponen==HasilVerifikasiReEdukasi ||
               komponen==HasilVerifikasiReDemonstrasi || komponen==jLabel106 || komponen==scrollPaneHambatan ||
               komponen==jLabel107 || komponen==scrollPaneIntervensiHambatan){
                komponen.setVisible(true);
                continue;
            }
            komponen.setVisible(false);
        }
        FormInput.setPreferredSize(new Dimension(100,460));
        FormInput.revalidate();
        FormInput.repaint();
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
        MnEdukasiPasienKeluarga = new javax.swing.JMenuItem();
        LoadHTML = new widget.editorpane();
        JK = new widget.TextBox();
        TanggalRegistrasi = new widget.TextBox();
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
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        Tanggal = new widget.Tanggal();
        TNoRM = new widget.TextBox();
        jLabel16 = new widget.Label();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel18 = new widget.Label();
        NIP = new widget.TextBox();
        NamaPetugas = new widget.TextBox();
        btnPetugas = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel101 = new widget.Label();
        Edukator = new widget.ComboBox();
        jLabel102 = new widget.Label();
        scrollPaneKebutuhanEdukasi = new widget.ScrollPane();
        KebutuhanEdukasi = new widget.TextArea();
        jLabel103 = new widget.Label();
        MetodeIndividual = new widget.CekBox();
        MetodeKelompok = new widget.CekBox();
        MetodeDemonstrasi = new widget.CekBox();
        MetodeDiskusiTanyaJawab = new widget.CekBox();
        jLabel104 = new widget.Label();
        MediaLeafflet = new widget.CekBox();
        MediaAuditif = new widget.CekBox();
        MediaVisual = new widget.CekBox();
        MediaAudiovisual = new widget.CekBox();
        jLabel105 = new widget.Label();
        HasilVerifikasiSudahMengerti = new widget.CekBox();
        HasilVerifikasiReEdukasi = new widget.CekBox();
        HasilVerifikasiReDemonstrasi = new widget.CekBox();
        jLabel106 = new widget.Label();
        scrollPaneHambatan = new widget.ScrollPane();
        HambatanManual = new widget.TextArea();
        jLabel107 = new widget.Label();
        scrollPaneIntervensiHambatan = new widget.ScrollPane();
        IntervensiHambatan = new widget.TextArea();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnEdukasiPasienKeluarga.setBackground(new java.awt.Color(255, 255, 254));
        MnEdukasiPasienKeluarga.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnEdukasiPasienKeluarga.setForeground(new java.awt.Color(50, 50, 50));
        MnEdukasiPasienKeluarga.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnEdukasiPasienKeluarga.setText("Formulir Edukasi Pasien & Keluarga Terintegrasi");
        MnEdukasiPasienKeluarga.setName("MnEdukasiPasienKeluarga"); // NOI18N
        MnEdukasiPasienKeluarga.setPreferredSize(new java.awt.Dimension(300, 26));
        MnEdukasiPasienKeluarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnEdukasiPasienKeluargaActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnEdukasiPasienKeluarga);

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        JK.setHighlighter(null);
        JK.setName("JK"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Edukasi Pasien & Keluarga Terintegrasi Rawat Jalan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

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

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-03-2025" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-03-2025" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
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

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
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
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 506));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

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

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 483));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 80, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(84, 10, 136, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(336, 10, 285, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-03-2025" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(84, 40, 90, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(222, 10, 112, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 80, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(178, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(243, 40, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(308, 40, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(373, 40, 23, 23);

        jLabel18.setText("Petugas :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(400, 40, 70, 23);

        NIP.setEditable(false);
        NIP.setHighlighter(null);
        NIP.setName("NIP"); // NOI18N
        NIP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NIPKeyPressed(evt);
            }
        });
        FormInput.add(NIP);
        NIP.setBounds(474, 40, 94, 23);

        NamaPetugas.setEditable(false);
        NamaPetugas.setName("NamaPetugas"); // NOI18N
        FormInput.add(NamaPetugas);
        NamaPetugas.setBounds(570, 40, 187, 23);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("ALt+2");
        btnPetugas.setName("btnPetugas"); // NOI18N
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        btnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(btnPetugas);
        btnPetugas.setBounds(761, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(625, 10, 60, 23);

        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(689, 10, 100, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 70, 810, 1);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 380, 810, 1);

        jLabel101.setText("Edukator :");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(0, 70, 80, 23);

        Edukator.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Admisi PPA", "Dokter/DPJP", "PPJA", "DPJP/PPJA/MPP", "Apoteker", "PPJA/Tim PPI", "Dietisien" }));
        Edukator.setName("Edukator"); // NOI18N
        Edukator.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EdukatorActionPerformed(evt);
            }
        });
        FormInput.add(Edukator);
        Edukator.setBounds(84, 70, 220, 23);

        jLabel102.setText("Kebutuhan Edukasi :");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(0, 100, 120, 23);

        scrollPaneKebutuhanEdukasi.setName("scrollPaneKebutuhanEdukasi"); // NOI18N
        KebutuhanEdukasi.setColumns(20);
        KebutuhanEdukasi.setRows(5);
        KebutuhanEdukasi.setName("KebutuhanEdukasi"); // NOI18N
        scrollPaneKebutuhanEdukasi.setViewportView(KebutuhanEdukasi);
        FormInput.add(scrollPaneKebutuhanEdukasi);
        scrollPaneKebutuhanEdukasi.setBounds(120, 100, 430, 150);

        jLabel103.setText("Metode :");
        jLabel103.setName("jLabel103"); // NOI18N
        FormInput.add(jLabel103);
        jLabel103.setBounds(560, 100, 90, 23);

        MetodeIndividual.setText("Individual");
        MetodeIndividual.setName("MetodeIndividual"); // NOI18N
        FormInput.add(MetodeIndividual);
        MetodeIndividual.setBounds(560, 125, 140, 23);

        MetodeKelompok.setText("Kelompok");
        MetodeKelompok.setName("MetodeKelompok"); // NOI18N
        FormInput.add(MetodeKelompok);
        MetodeKelompok.setBounds(560, 148, 140, 23);

        MetodeDemonstrasi.setText("Demonstrasi");
        MetodeDemonstrasi.setName("MetodeDemonstrasi"); // NOI18N
        FormInput.add(MetodeDemonstrasi);
        MetodeDemonstrasi.setBounds(560, 171, 140, 23);

        MetodeDiskusiTanyaJawab.setText("Diskusi/Tanya Jawab");
        MetodeDiskusiTanyaJawab.setName("MetodeDiskusiTanyaJawab"); // NOI18N
        FormInput.add(MetodeDiskusiTanyaJawab);
        MetodeDiskusiTanyaJawab.setBounds(560, 194, 180, 23);

        jLabel104.setText("Media :");
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(560, 220, 90, 23);

        MediaLeafflet.setText("Leafflet");
        MediaLeafflet.setName("MediaLeafflet"); // NOI18N
        FormInput.add(MediaLeafflet);
        MediaLeafflet.setBounds(560, 245, 120, 23);

        MediaAuditif.setText("Auditif");
        MediaAuditif.setName("MediaAuditif"); // NOI18N
        FormInput.add(MediaAuditif);
        MediaAuditif.setBounds(560, 268, 120, 23);

        MediaVisual.setText("Visual");
        MediaVisual.setName("MediaVisual"); // NOI18N
        FormInput.add(MediaVisual);
        MediaVisual.setBounds(560, 291, 120, 23);

        MediaAudiovisual.setText("Audiovisual");
        MediaAudiovisual.setName("MediaAudiovisual"); // NOI18N
        FormInput.add(MediaAudiovisual);
        MediaAudiovisual.setBounds(560, 314, 140, 23);

        jLabel105.setText("Hasil Verifikasi :");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(560, 340, 120, 23);

        HasilVerifikasiSudahMengerti.setText("Sudah mengerti");
        HasilVerifikasiSudahMengerti.setName("HasilVerifikasiSudahMengerti"); // NOI18N
        FormInput.add(HasilVerifikasiSudahMengerti);
        HasilVerifikasiSudahMengerti.setBounds(560, 365, 170, 23);

        HasilVerifikasiReEdukasi.setText("Re-Edukasi");
        HasilVerifikasiReEdukasi.setName("HasilVerifikasiReEdukasi"); // NOI18N
        FormInput.add(HasilVerifikasiReEdukasi);
        HasilVerifikasiReEdukasi.setBounds(560, 388, 150, 23);

        HasilVerifikasiReDemonstrasi.setText("Re-Demonstrasi");
        HasilVerifikasiReDemonstrasi.setName("HasilVerifikasiReDemonstrasi"); // NOI18N
        FormInput.add(HasilVerifikasiReDemonstrasi);
        HasilVerifikasiReDemonstrasi.setBounds(560, 411, 170, 23);

        jLabel106.setText("Hambatan :");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(0, 260, 120, 23);

        scrollPaneHambatan.setName("scrollPaneHambatan"); // NOI18N

        HambatanManual.setColumns(20);
        HambatanManual.setRows(5);
        HambatanManual.setName("HambatanManual"); // NOI18N
        scrollPaneHambatan.setViewportView(HambatanManual);

        FormInput.add(scrollPaneHambatan);
        scrollPaneHambatan.setBounds(120, 260, 430, 80);

        jLabel107.setText("Intervensi Terhadap Hambatan :");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(0, 345, 180, 23);

        scrollPaneIntervensiHambatan.setName("scrollPaneIntervensiHambatan"); // NOI18N

        IntervensiHambatan.setColumns(20);
        IntervensiHambatan.setRows(5);
        IntervensiHambatan.setName("IntervensiHambatan"); // NOI18N
        scrollPaneIntervensiHambatan.setViewportView(IntervensiHambatan);

        FormInput.add(scrollPaneIntervensiHambatan);
        scrollPaneIntervensiHambatan.setBounds(180, 345, 370, 90);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,Tanggal);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
}//GEN-LAST:event_TPasienKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(NIP.getText().trim().equals("")||NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(NIP,"Petugas");
        }else{
            if(akses.getkode().equals("Admin Utama")){
                simpan();
            }else{
                if(TanggalRegistrasi.getText().equals("")){
                    TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                }
                if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                    simpan();
                }
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Edukator,BtnBatal);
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
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
        }else if(NIP.getText().trim().equals("")||NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(NIP,"Petugas");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                            if(TanggalRegistrasi.getText().equals("")){
                                TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                            }
                            if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                                ganti();
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
        petugas.dispose();
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
            this.setCursor(Cursor.getDefaultCursor());
            return;
        }
        try{
            File g = new File("file2.css");            
            BufferedWriter bg = new BufferedWriter(new FileWriter(g));
            bg.write(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
            );
            bg.close();

            File f;            
            BufferedWriter bw;
            pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (CSV)"},"Laporan 1 (HTML)");
            String[] header={"No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","Kebutuhan Edukasi","Metode","Hambatan","Media","Intervensi Terhadap Hambatan","Hasil Verifikasi","NIP","Petugas"};
            switch (pilihan) {
                case "Laporan 1 (HTML)":
                case "Laporan 2 (WPS)":
                    htmlContent = new StringBuilder("<tr class='isi'>");
                    for(String h:header){
                        htmlContent.append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>").append(h).append("</b></td>");
                    }
                    htmlContent.append("</tr>");
                    for (i = 0; i < tabMode.getRowCount(); i++) {
                        htmlContent.append("<tr class='isi'>");
                        for(int c=0;c<14;c++){
                            htmlContent.append("<td valign='top'>").append(tbObat.getValueAt(i,c).toString()).append("</td>");
                        }
                        htmlContent.append("</tr>");
                    }
                    LoadHTML.setText("<html><table width='1800px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+htmlContent.toString()+"</table></html>");
                    f = new File(pilihan.equals("Laporan 1 (HTML)") ? "DataEdukasiPasienKeluargaRawatJalan.html" : "DataEdukasiPasienKeluargaRawatJalan.wps");
                    bw = new BufferedWriter(new FileWriter(f));            
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='1800px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA EDUKASI PASIEN DAN KELUARGA TERINTEGRASI RAWAT JALAN<br><br></font>"+        
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();                         
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 3 (CSV)":
                    htmlContent = new StringBuilder();
                    htmlContent.append("\"No.Rawat\";\"No.R.M.\";\"Nama Pasien\";\"Tgl.Lahir\";\"JK\";\"Tanggal\";\"Kebutuhan Edukasi\";\"Metode\";\"Hambatan\";\"Media\";\"Intervensi Terhadap Hambatan\";\"Hasil Verifikasi\";\"NIP\";\"Petugas\"\n");
                    for (i = 0; i < tabMode.getRowCount(); i++) {
                        htmlContent.append(
                            "\""+tbObat.getValueAt(i,0).toString()+"\";\""+tbObat.getValueAt(i,1).toString()+"\";\""+tbObat.getValueAt(i,2).toString()+"\";\""+tbObat.getValueAt(i,3).toString()+"\";\""+tbObat.getValueAt(i,4).toString()+"\";\""+tbObat.getValueAt(i,5).toString()+"\";\""+tbObat.getValueAt(i,6).toString()+"\";\""+tbObat.getValueAt(i,7).toString()+"\";\""+tbObat.getValueAt(i,8).toString()+"\";\""+tbObat.getValueAt(i,9).toString()+"\";\""+tbObat.getValueAt(i,10).toString()+"\";\""+tbObat.getValueAt(i,11).toString()+"\";\""+tbObat.getValueAt(i,12).toString()+"\";\""+tbObat.getValueAt(i,13).toString()+"\"\n"
                        );
                    }
                    f = new File("DataEdukasiPasienKeluargaRawatJalan.csv");            
                    bw = new BufferedWriter(new FileWriter(f));            
                    bw.write(htmlContent.toString());
                    bw.close();                         
                    Desktop.getDesktop().browse(f.toURI());
                    break;
            }   
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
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

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,TCari,Jam);
}//GEN-LAST:event_TanggalKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
}//GEN-LAST:event_TNoRMKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,Tanggal,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
        Valid.pindah(evt,Menit,btnPetugas);
    }//GEN-LAST:event_DetikKeyPressed

    private void NIPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NIPKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            NamaPetugas.setText(petugas.tampil3(NIP.getText()));
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Detik.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            //GCS.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
    }//GEN-LAST:event_NIPKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setVisible(true);
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void btnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPetugasKeyPressed
        //Valid.pindah(evt,Detik,RPS);
    }//GEN-LAST:event_btnPetugasKeyPressed

    private void MnEdukasiPasienKeluargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnEdukasiPasienKeluargaActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),13).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),12).toString():finger)+"\n"+Tanggal.getSelectedItem());
            Valid.MyReportqry("rptFormulirEdukasiPasienRJ.jasper","report","::[ Formulir Edukasi Pasien & Keluarga Terintegrasi Rawat Jalan ]::",
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,edukasi_pasien_keluarga_rj.tanggal,"+
                    "'-' as bicara,'' as keterangan_bicara,ifnull(bahasa_pasien.nama_bahasa,'') as nama_bahasa,'' as bahasa_sehari,"+
                    "'-' as perlu_penerjemah,'' as keterangan_penerjemah,'-' as bahasa_isyarat,'-' as cara_belajar,'-' as hambatan_belajar,"+
                    "edukasi_pasien_keluarga_rj.hambatan as keterangan_hambatan_belajar,'-' as kemampuan_belajar,"+
                    "edukasi_pasien_keluarga_rj.intervensi_hambatan as keterangan_kemampuan_belajar,pasien.pnd,"+
                    "edukasi_pasien_keluarga_rj.edukator as penyakitnya_merupakan,edukasi_pasien_keluarga_rj.kebutuhan_edukasi as keterangan_penyakitnya_merupakan,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.metode_individual='Ya','Individual',null),"+
                    "if(edukasi_pasien_keluarga_rj.metode_kelompok='Ya','Kelompok',null),if(edukasi_pasien_keluarga_rj.metode_demonstrasi='Ya','Demonstrasi',null),"+
                    "if(edukasi_pasien_keluarga_rj.metode_diskusi_tanya_jawab='Ya','Diskusi/Tanya Jawab',null))) as keputusan_memilih_layanan,"+
                    "edukasi_pasien_keluarga_rj.hambatan as keterangan_keputusan_memilih_layanan,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.media_leaflet='Ya','Leafflet',null),"+
                    "if(edukasi_pasien_keluarga_rj.media_auditif='Ya','Auditif',null),if(edukasi_pasien_keluarga_rj.media_visual='Ya','Visual',null),"+
                    "if(edukasi_pasien_keluarga_rj.media_audiovisual='Ya','Audiovisual',null))) as keyakinan_terhadap_terapi,"+
                    "edukasi_pasien_keluarga_rj.intervensi_hambatan as keterangan_keyakinan_terhadap_terapi,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.hasil_verifikasi_mengerti='Ya','Sudah Mengerti',null),"+
                    "if(edukasi_pasien_keluarga_rj.hasil_verifikasi_re_edukasi='Ya','Re-Edukasi',null),"+
                    "if(edukasi_pasien_keluarga_rj.hasil_verifikasi_re_demonstrasi='Ya','Re-Demonstrasi',null))) as aspek_keyakinan_dipertimbangkan,"+
                    "'' as keterangan_aspek_keyakinan_dipertimbangkan,'' as kesediaan_menerima_informasi,"+
                    "edukasi_pasien_keluarga_rj.kebutuhan_edukasi as topik_edukasi_penyakit,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.metode_individual='Ya','Individual',null),"+
                    "if(edukasi_pasien_keluarga_rj.metode_kelompok='Ya','Kelompok',null),if(edukasi_pasien_keluarga_rj.metode_demonstrasi='Ya','Demonstrasi',null),"+
                    "if(edukasi_pasien_keluarga_rj.metode_diskusi_tanya_jawab='Ya','Diskusi/Tanya Jawab',null))) as topik_edukasi_rencana_tindakan,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.media_leaflet='Ya','Leafflet',null),"+
                    "if(edukasi_pasien_keluarga_rj.media_auditif='Ya','Auditif',null),if(edukasi_pasien_keluarga_rj.media_visual='Ya','Visual',null),"+
                    "if(edukasi_pasien_keluarga_rj.media_audiovisual='Ya','Audiovisual',null))) as topik_edukasi_pengobatan,"+
                    "trim(concat_ws(', ',if(edukasi_pasien_keluarga_rj.hasil_verifikasi_mengerti='Ya','Sudah Mengerti',null),"+
                    "if(edukasi_pasien_keluarga_rj.hasil_verifikasi_re_edukasi='Ya','Re-Edukasi',null),"+
                    "if(edukasi_pasien_keluarga_rj.hasil_verifikasi_re_demonstrasi='Ya','Re-Demonstrasi',null))) as topik_edukasi_hasil_layanan,"+
                    "edukasi_pasien_keluarga_rj.nip,petugas.nama "+
                    "from edukasi_pasien_keluarga_rj inner join reg_periksa on edukasi_pasien_keluarga_rj.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "inner join petugas on edukasi_pasien_keluarga_rj.nip=petugas.nip where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnEdukasiPasienKeluargaActionPerformed

    private void EdukatorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EdukatorActionPerformed
        if(Edukator.getSelectedItem()==null){
            return;
        }
        String pilihanEdukator=Edukator.getSelectedItem().toString();
        if(pilihanEdukator.equals("Admisi PPA")){
            KebutuhanEdukasi.setText(
                "1. General Consent: Hak dan kewajiban pasien\n"+
                "2. Peraturan dan tata tertib RS\n"+
                "3. Informasi rawat inap\n"+
                "4. Perkiraan pertama"
            );
        }else if(pilihanEdukator.equals("Dokter/DPJP")){
            KebutuhanEdukasi.setText(
                "1. Kebutuhan pelayan/asuhan pasein (Preventif, Kuratif, Paliatif, Rehabilitatif)\n"+
                "2. Penjelasan tentang hasil Asesmen, diagnosa termasuk penatalaksanaan dan rencana asuhan yang diberikan\n"+
                "3. Hasil asuhan dan pengobatan yang diharapkan dan tidak diharapkan\n"+
                "4. Risiko dan komplikasi tindakan medik yang akan dilakukan\n"+
                "5. Keamanan dan efektifitas penggunaan peralatan medis."
            );
        }else if(pilihanEdukator.equals("PPJA")){
            KebutuhanEdukasi.setText(
                "1. Perawatan diri\n"+
                "2. Prosedur tindakan yang dilakukan\n"+
                "3. Transfer pasien\n"+
                "4. Asesmen nyeri dan manajemen nyeri\n"+
                "5. Mobilisasi dan ambu."
            );
        }else if(pilihanEdukator.equals("DPJP/PPJA/MPP")){
            KebutuhanEdukasi.setText(
                "1. Asuhan lanjutan dirumah\n"+
                "2. Pelaksanaan rujukan\n"+
                "3. perencanaan pemulangan pasien (rencana pemulangan kompleks, Discharge Planning)."
            );
        }else if(pilihanEdukator.equals("Apoteker")){
            KebutuhanEdukasi.setText(
                "1. Penggunaan obat-obatan secara efektif dan aman\n"+
                "2. Potensi efek samping obat\n"+
                "3. Potensi interaksi obat antar obat konvensional, obat bebas, serta suplemen atau makanan."
            );
        }else if(pilihanEdukator.equals("PPJA/Tim PPI")){
            KebutuhanEdukasi.setText(
                "1. Cara cuci tangan\n"+
                "2. Peragaan cuci tangan\n"+
                "3. Cara pencegahan infeksi."
            );
        }else if(pilihanEdukator.equals("Dietisien")){
            KebutuhanEdukasi.setText(
                "1. Diet dan nutrisi yang memadai\n"+
                "2. Alergi makanan\n"+
                "3. Program Diet\n"+
                "4. makanan yang harus dihindari\n"+
                "5. Kebutuhan kalori\n"+
                "6. Jenis makanan yang dibutuhkan pasien\n"+
                "7. Ajarkan cara melaksanakan diet sesuai program."
            );
        }else{
            KebutuhanEdukasi.setText("");
        }
    }//GEN-LAST:event_EdukatorActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMEdukasiPasienKeluargaRawatJalan dialog = new RMEdukasiPasienKeluargaRawatJalan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox Detik;
    private widget.ComboBox Edukator;
    private widget.PanelBiasa FormInput;
    private widget.TextArea KebutuhanEdukasi;
    private widget.TextArea HambatanManual;
    private widget.CekBox HasilVerifikasiReDemonstrasi;
    private widget.CekBox HasilVerifikasiReEdukasi;
    private widget.CekBox HasilVerifikasiSudahMengerti;
    private widget.TextArea IntervensiHambatan;
    private widget.TextBox JK;
    private widget.ComboBox Jam;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.CekBox MediaAudiovisual;
    private widget.CekBox MediaAuditif;
    private widget.CekBox MediaLeafflet;
    private widget.CekBox MediaVisual;
    private widget.ComboBox Menit;
    private widget.CekBox MetodeDemonstrasi;
    private widget.CekBox MetodeDiskusiTanyaJawab;
    private widget.CekBox MetodeIndividual;
    private widget.CekBox MetodeKelompok;
    private javax.swing.JMenuItem MnEdukasiPasienKeluarga;
    private widget.TextBox NIP;
    private widget.TextBox NamaPetugas;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox TanggalRegistrasi;
    private widget.TextBox TglLahir;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel103;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel107;
    private widget.Label jLabel16;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel4;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPaneHambatan;
    private widget.ScrollPane scrollPaneIntervensiHambatan;
    private widget.ScrollPane scrollPaneKebutuhanEdukasi;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables
    
    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().toString().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,edukasi_pasien_keluarga_rj.tanggal,"+
                    "edukasi_pasien_keluarga_rj.kebutuhan_edukasi,edukasi_pasien_keluarga_rj.metode_individual,edukasi_pasien_keluarga_rj.metode_kelompok,"+
                    "edukasi_pasien_keluarga_rj.metode_demonstrasi,edukasi_pasien_keluarga_rj.metode_diskusi_tanya_jawab,edukasi_pasien_keluarga_rj.hambatan,"+
                    "edukasi_pasien_keluarga_rj.media_leaflet,edukasi_pasien_keluarga_rj.media_auditif,edukasi_pasien_keluarga_rj.media_visual,edukasi_pasien_keluarga_rj.media_audiovisual,"+
                    "edukasi_pasien_keluarga_rj.intervensi_hambatan,edukasi_pasien_keluarga_rj.hasil_verifikasi_mengerti,edukasi_pasien_keluarga_rj.hasil_verifikasi_re_edukasi,edukasi_pasien_keluarga_rj.hasil_verifikasi_re_demonstrasi,"+
                    "edukasi_pasien_keluarga_rj.nip,petugas.nama "+
                    "from edukasi_pasien_keluarga_rj inner join reg_periksa on edukasi_pasien_keluarga_rj.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on edukasi_pasien_keluarga_rj.nip=petugas.nip where "+
                    "edukasi_pasien_keluarga_rj.tanggal between ? and ? order by edukasi_pasien_keluarga_rj.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,edukasi_pasien_keluarga_rj.tanggal,"+
                    "edukasi_pasien_keluarga_rj.kebutuhan_edukasi,edukasi_pasien_keluarga_rj.metode_individual,edukasi_pasien_keluarga_rj.metode_kelompok,"+
                    "edukasi_pasien_keluarga_rj.metode_demonstrasi,edukasi_pasien_keluarga_rj.metode_diskusi_tanya_jawab,edukasi_pasien_keluarga_rj.hambatan,"+
                    "edukasi_pasien_keluarga_rj.media_leaflet,edukasi_pasien_keluarga_rj.media_auditif,edukasi_pasien_keluarga_rj.media_visual,edukasi_pasien_keluarga_rj.media_audiovisual,"+
                    "edukasi_pasien_keluarga_rj.intervensi_hambatan,edukasi_pasien_keluarga_rj.hasil_verifikasi_mengerti,edukasi_pasien_keluarga_rj.hasil_verifikasi_re_edukasi,edukasi_pasien_keluarga_rj.hasil_verifikasi_re_demonstrasi,"+
                    "edukasi_pasien_keluarga_rj.nip,petugas.nama "+
                    "from edukasi_pasien_keluarga_rj inner join reg_periksa on edukasi_pasien_keluarga_rj.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on edukasi_pasien_keluarga_rj.nip=petugas.nip where "+
                    "edukasi_pasien_keluarga_rj.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or edukasi_pasien_keluarga_rj.nip like ? or petugas.nama like ?) "+
                    "order by edukasi_pasien_keluarga_rj.tanggal ");
            }
                
            try {
                if(TCari.getText().toString().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getDate("tgl_lahir"),rs.getString("jk"),rs.getString("tanggal"),
                        rs.getString("kebutuhan_edukasi"),
                        ringkasPilihan("Ya".equalsIgnoreCase(rs.getString("metode_individual"))?"Individual":"","Ya".equalsIgnoreCase(rs.getString("metode_kelompok"))?"Kelompok":"","Ya".equalsIgnoreCase(rs.getString("metode_demonstrasi"))?"Demonstrasi":"","Ya".equalsIgnoreCase(rs.getString("metode_diskusi_tanya_jawab"))?"Diskusi/Tanya Jawab":""),
                        rs.getString("hambatan"),
                        ringkasPilihan("Ya".equalsIgnoreCase(rs.getString("media_leaflet"))?"Leafflet":"", "Ya".equalsIgnoreCase(rs.getString("media_auditif"))?"Auditif":"", "Ya".equalsIgnoreCase(rs.getString("media_visual"))?"Visual":"", "Ya".equalsIgnoreCase(rs.getString("media_audiovisual"))?"Audiovisual":""),
                        rs.getString("intervensi_hambatan"),
                        ringkasPilihan("Ya".equalsIgnoreCase(rs.getString("hasil_verifikasi_mengerti"))?"Sudah mengerti":"", "Ya".equalsIgnoreCase(rs.getString("hasil_verifikasi_re_edukasi"))?"Re-Edukasi":"", "Ya".equalsIgnoreCase(rs.getString("hasil_verifikasi_re_demonstrasi"))?"Re-Demonstrasi":""),
                        rs.getString("nip"),rs.getString("nama")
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
        Tanggal.setDate(new Date());
        Edukator.setSelectedIndex(-1);
        KebutuhanEdukasi.setText("");
        MetodeIndividual.setSelected(false);
        MetodeKelompok.setSelected(false);
        MetodeDemonstrasi.setSelected(false);
        MetodeDiskusiTanyaJawab.setSelected(false);
        MediaLeafflet.setSelected(false);
        MediaAuditif.setSelected(false);
        MediaVisual.setSelected(false);
        MediaAudiovisual.setSelected(false);
        HasilVerifikasiSudahMengerti.setSelected(false);
        HasilVerifikasiReEdukasi.setSelected(false);
        HasilVerifikasiReDemonstrasi.setSelected(false);
        HambatanManual.setText("");
        IntervensiHambatan.setText("");
        Edukator.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            JK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            NIP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            NamaPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Jam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(11,13));
            Menit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(14,16));
            Detik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(17,19));
            Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            loadEdukatorDanKebutuhan();
        }
    }

    private void loadEdukatorDanKebutuhan(){
        try{
            ps=koneksi.prepareStatement("select edukator,kebutuhan_edukasi,metode_individual,metode_kelompok,metode_demonstrasi,metode_diskusi_tanya_jawab,media_leaflet,media_auditif,media_visual,media_audiovisual,hasil_verifikasi_mengerti,hasil_verifikasi_re_edukasi,hasil_verifikasi_re_demonstrasi,hambatan,intervensi_hambatan from edukasi_pasien_keluarga_rj where no_rawat=?");
            ps.setString(1,TNoRw.getText());
            rs=ps.executeQuery();
            if(rs.next()){
                Edukator.setSelectedItem(rs.getString("edukator"));
                KebutuhanEdukasi.setText(rs.getString("kebutuhan_edukasi"));
                setCekboxDariDB(MetodeIndividual, rs.getString("metode_individual"));
                setCekboxDariDB(MetodeKelompok, rs.getString("metode_kelompok"));
                setCekboxDariDB(MetodeDemonstrasi, rs.getString("metode_demonstrasi"));
                setCekboxDariDB(MetodeDiskusiTanyaJawab, rs.getString("metode_diskusi_tanya_jawab"));
                setCekboxDariDB(MediaLeafflet, rs.getString("media_leaflet"));
                setCekboxDariDB(MediaAuditif, rs.getString("media_auditif"));
                setCekboxDariDB(MediaVisual, rs.getString("media_visual"));
                setCekboxDariDB(MediaAudiovisual, rs.getString("media_audiovisual"));
                setCekboxDariDB(HasilVerifikasiSudahMengerti, rs.getString("hasil_verifikasi_mengerti"));
                setCekboxDariDB(HasilVerifikasiReEdukasi, rs.getString("hasil_verifikasi_re_edukasi"));
                setCekboxDariDB(HasilVerifikasiReDemonstrasi, rs.getString("hasil_verifikasi_re_demonstrasi"));
                HambatanManual.setText(rs.getString("hambatan"));
                IntervensiHambatan.setText(rs.getString("intervensi_hambatan"));
            }
        }catch(Exception e){
            System.out.println("Notif : "+e);
        }finally{
            try{
                if(rs!=null){rs.close();}
                if(ps!=null){ps.close();}
            }catch(Exception e){
                System.out.println("Notif : "+e);
            }
        }
    }

    private String nilaiCekbox(widget.CekBox cek){
        return cek.isSelected() ? "Ya" : "Tidak";
    }

    private String ringkasPilihan(String... nilai){
        StringBuilder hasil = new StringBuilder();
        for(String item : nilai){
            if(item==null || item.trim().isEmpty() || "Tidak".equalsIgnoreCase(item.trim())){
                continue;
            }
            if(hasil.length()>0){
                hasil.append(", ");
            }
            hasil.append(item.trim());
        }
        return hasil.toString();
    }

    private void setCekboxDariDB(widget.CekBox cek, String nilai){
        cek.setSelected("Ya".equalsIgnoreCase(nilai));
    }
    
    private void isRawat() {
         try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                    "bahasa_pasien.nama_bahasa,pasien.pnd,reg_periksa.tgl_registrasi,reg_periksa.jam_reg "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    JK.setText(rs.getString("jk"));
                    TanggalRegistrasi.setText(rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"));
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    public void setNoRm(String norwt, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
        ChkInput.setSelected(true);
        isForm();
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            if(internalFrame1.getHeight()>678){
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,506));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }else{
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-175));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getedukasi_pasien_keluarga_rj());
        BtnHapus.setEnabled(akses.getedukasi_pasien_keluarga_rj());
        BtnEdit.setEnabled(akses.getedukasi_pasien_keluarga_rj());
        BtnPrint.setEnabled(akses.getedukasi_pasien_keluarga_rj()); 
        if(akses.getjml2()>=1){
            NIP.setEditable(false);
            btnPetugas.setEnabled(false);
            NIP.setText(akses.getkode());
            NamaPetugas.setText(petugas.tampil3(NIP.getText()));
            if(NamaPetugas.getText().equals("")){
                NIP.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        } 
        
        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                Tanggal.setEditable(false);
                Tanggal.setEnabled(false);
                ChkKejadian.setEnabled(false);
                Jam.setEnabled(false);
                Menit.setEnabled(false);
                Detik.setEnabled(false);
            }
        }
    }

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1240, taskPerformer).start();
    }

    private void ganti() {
        if(Sequel.mengedittf("edukasi_pasien_keluarga_rj","no_rawat=?","no_rawat=?,tanggal=?,nip=?,bicara=?,keterangan_bicara=?,bahasa_sehari=?,perlu_penerjemah=?,"+
            "keterangan_penerjemah=?,bahasa_isyarat=?,cara_belajar=?,hambatan_belajar=?,keterangan_hambatan_belajar=?,kemampuan_belajar=?,keterangan_kemampuan_belajar=?,"+
            "penyakitnya_merupakan=?,keterangan_penyakitnya_merupakan=?,keputusan_memilih_layanan=?,keterangan_keputusan_memilih_layanan=?,keyakinan_terhadap_terapi=?,"+
            "keterangan_keyakinan_terhadap_terapi=?,aspek_keyakinan_dipertimbangkan=?,keterangan_aspek_keyakinan_dipertimbangkan=?,kesediaan_menerima_informasi=?,"+
            "topik_edukasi_penyakit=?,topik_edukasi_rencana_tindakan=?,topik_edukasi_pengobatan=?,topik_edukasi_hasil_layanan=?,edukator=?,kebutuhan_edukasi=?,"+
            "metode_individual=?,metode_kelompok=?,metode_demonstrasi=?,metode_diskusi_tanya_jawab=?,"+
            "media_leaflet=?,media_auditif=?,media_visual=?,media_audiovisual=?,hasil_verifikasi_mengerti=?,hasil_verifikasi_re_edukasi=?,hasil_verifikasi_re_demonstrasi=?,hambatan=?,intervensi_hambatan=?",43,new String[]{
            TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
            NIP.getText(),"Normal","","","Tidak",
            "","Tidak","Menulis","Tidak Ada",
            "","Mampu Menerima Informasi","",
            "Ujian/Cobaan","","Sendiri",
            "","Pasrah","",
            "Tidak","","Tidak",
            "Tidak","Tidak","Tidak",
            "Tidak",getEdukatorTerpilih(),KebutuhanEdukasi.getText(),
            nilaiCekbox(MetodeIndividual),nilaiCekbox(MetodeKelompok),nilaiCekbox(MetodeDemonstrasi),nilaiCekbox(MetodeDiskusiTanyaJawab),
            nilaiCekbox(MediaLeafflet),nilaiCekbox(MediaAuditif),nilaiCekbox(MediaVisual),nilaiCekbox(MediaAudiovisual),
            nilaiCekbox(HasilVerifikasiSudahMengerti),nilaiCekbox(HasilVerifikasiReEdukasi),nilaiCekbox(HasilVerifikasiReDemonstrasi),
            HambatanManual.getText(),IntervensiHambatan.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
            tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
            tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
            tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
            tbObat.setValueAt(JK.getText().substring(0,1),tbObat.getSelectedRow(),4);
            tbObat.setValueAt(Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),tbObat.getSelectedRow(),5);
            tbObat.setValueAt(KebutuhanEdukasi.getText(),tbObat.getSelectedRow(),6);
            tbObat.setValueAt(ringkasPilihan(MetodeIndividual.isSelected()?"Individual":"",MetodeKelompok.isSelected()?"Kelompok":"",MetodeDemonstrasi.isSelected()?"Demonstrasi":"",MetodeDiskusiTanyaJawab.isSelected()?"Diskusi/Tanya Jawab":""),tbObat.getSelectedRow(),7);
            tbObat.setValueAt(HambatanManual.getText(),tbObat.getSelectedRow(),8);
            tbObat.setValueAt(ringkasPilihan(MediaLeafflet.isSelected()?"Leafflet":"",MediaAuditif.isSelected()?"Auditif":"",MediaVisual.isSelected()?"Visual":"",MediaAudiovisual.isSelected()?"Audiovisual":""),tbObat.getSelectedRow(),9);
            tbObat.setValueAt(IntervensiHambatan.getText(),tbObat.getSelectedRow(),10);
            tbObat.setValueAt(ringkasPilihan(HasilVerifikasiSudahMengerti.isSelected()?"Sudah mengerti":"",HasilVerifikasiReEdukasi.isSelected()?"Re-Edukasi":"",HasilVerifikasiReDemonstrasi.isSelected()?"Re-Demonstrasi":""),tbObat.getSelectedRow(),11);
            tbObat.setValueAt(NIP.getText(),tbObat.getSelectedRow(),12);
            tbObat.setValueAt(NamaPetugas.getText(),tbObat.getSelectedRow(),13);
            emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from edukasi_pasien_keluarga_rj where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void simpan() {
        if(Sequel.menyimpantf("edukasi_pasien_keluarga_rj","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Data",42,new String[]{
            TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
            NIP.getText(),"Normal","","","Tidak",
            "","Tidak","Menulis","Tidak Ada",
            "","Mampu Menerima Informasi","",
            "Ujian/Cobaan","","Sendiri",
            "","Pasrah","",
            "Tidak","","Tidak",
            "Tidak","Tidak","Tidak",
            "Tidak",getEdukatorTerpilih(),KebutuhanEdukasi.getText(),
            nilaiCekbox(MetodeIndividual),nilaiCekbox(MetodeKelompok),nilaiCekbox(MetodeDemonstrasi),nilaiCekbox(MetodeDiskusiTanyaJawab),
            nilaiCekbox(MediaLeafflet),nilaiCekbox(MediaAuditif),nilaiCekbox(MediaVisual),nilaiCekbox(MediaAudiovisual),
            nilaiCekbox(HasilVerifikasiSudahMengerti),nilaiCekbox(HasilVerifikasiReEdukasi),nilaiCekbox(HasilVerifikasiReDemonstrasi),
            HambatanManual.getText(),IntervensiHambatan.getText()
        })==true){
            tabMode.addRow(new Object[]{
                TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),JK.getText().substring(0,1),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                KebutuhanEdukasi.getText(),ringkasPilihan(MetodeIndividual.isSelected()?"Individual":"",MetodeKelompok.isSelected()?"Kelompok":"",MetodeDemonstrasi.isSelected()?"Demonstrasi":"",MetodeDiskusiTanyaJawab.isSelected()?"Diskusi/Tanya Jawab":""),
                HambatanManual.getText(),ringkasPilihan(MediaLeafflet.isSelected()?"Leafflet":"",MediaAuditif.isSelected()?"Auditif":"",MediaVisual.isSelected()?"Visual":"",MediaAudiovisual.isSelected()?"Audiovisual":""),
                IntervensiHambatan.getText(),ringkasPilihan(HasilVerifikasiSudahMengerti.isSelected()?"Sudah mengerti":"",HasilVerifikasiReEdukasi.isSelected()?"Re-Edukasi":"",HasilVerifikasiReDemonstrasi.isSelected()?"Re-Demonstrasi":""),
                NIP.getText(),NamaPetugas.getText()
            });
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        } 
    }

    private String getEdukatorTerpilih(){
        return Edukator.getSelectedItem()==null ? "" : Edukator.getSelectedItem().toString();
    }
    
}
