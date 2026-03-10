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
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;


/**
 *
 * @author perpustakaan
 */
public final class RMRujukanPasienKeluarRumahSakit extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;    
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private String finger="";
    private StringBuilder htmlContent;
    private String TANGGALMUNDUR="yes",pilihan="";
    private widget.TextBox RuangPerujuk;
    private widget.TextBox RsTujuan;
    private widget.TextBox NamaPenerima;
    private widget.TextBox JabatanPenerima;
    private widget.TextArea RiwayatKesehatanCatatan;
    private javax.swing.JTable tbDiagnosaMedis;
    private DefaultTableModel tabDiagnosaMedis;
    private javax.swing.JTable tbMasalahKeperawatan;
    private DefaultTableModel tabMasalahKeperawatan;
    private javax.swing.JComboBox<String> cmbRiwayatAlergi;
    private widget.TextBox NamaObatAlergi;
    private widget.TextArea InformasiTerkiniKondisiPasien;
    private javax.swing.JCheckBox chkPrecautionContact;
    private javax.swing.JCheckBox chkPrecautionAirbone;
    private javax.swing.JCheckBox chkPrecautionDroplet;
    private widget.TextBox ObservasiTerakhir;
    private javax.swing.JCheckBox chkObservasiOtomatis;
    private Timer timerObservasiTerakhir;
    private javax.swing.JCheckBox chkKesadaranCM;
    private javax.swing.JCheckBox chkKesadaranApatis;
    private javax.swing.JCheckBox chkKesadaranSomnolen;
    private javax.swing.JCheckBox chkKesadaranDelirium;
    private widget.TextBox GcsEmv;
    private widget.TextBox PupilKanan;
    private widget.TextBox PupilKiri;
    private widget.TextBox TdPengkajian;
    private widget.TextBox NadiPengkajian;
    private widget.TextBox RrPengkajian;
    private widget.TextBox SuhuPengkajian;
    private widget.TextBox SkalaNyeriPengkajian;
    private javax.swing.JCheckBox chkDietOral;
    private javax.swing.JCheckBox chkDietNGT;
    private widget.TextBox DietNGTKeterangan;
    private widget.TextBox BatasanCairan;
    private javax.swing.JCheckBox chkDietKhusus;
    private widget.TextBox DietKhususKeterangan;
    private widget.TextBox Eliminasi;
    private javax.swing.JComboBox<String> cmbBAB;
    private javax.swing.JComboBox<String> cmbBAK;
    private widget.Tanggal TanggalPemasanganKateter;
    private javax.swing.JCheckBox chkMobilisasiJalan;
    private javax.swing.JCheckBox chkMobilisasiTirahBaring;
    private javax.swing.JCheckBox chkMobilisasiDuduk;
    private javax.swing.JCheckBox chkTransferMandiri;
    private javax.swing.JCheckBox chkTransferDibantuSebagian;
    private javax.swing.JCheckBox chkTransferDibantuPenuh;
    private javax.swing.JCheckBox chkAlatBantuTongkat;
    private javax.swing.JCheckBox chkAlatBantuGigiPalsu;
    private javax.swing.JCheckBox chkAlatBantuKacamata;
    private javax.swing.JCheckBox chkAlatBantuDengar;
    private javax.swing.JCheckBox chkLukaTidak;
    private javax.swing.JCheckBox chkLukaYa;
    private widget.TextBox LukaKondisi;
    private widget.TextBox LukaLokasi;
    private widget.TextBox LukaUkuran;
    private widget.Tanggal PemasanganInfusTanggalJam;
    private widget.TextBox JenisInfus;
    private widget.Button BtnKondisiPerjalanan;
    private javax.swing.JDialog dlgKondisiPerjalanan;
    private widget.TextBox KondisiPukul;
    private javax.swing.JCheckBox chkPukulOtomatis;
    private Timer timerPukulKondisi;
    private widget.TextBox KondisiTd;
    private widget.TextBox KondisiNadi;
    private widget.TextBox KondisiRr;
    private widget.TextBox KondisiSuhu;
    private javax.swing.JTable tbJenisTindakanPerjalanan;
    private DefaultTableModel tabJenisTindakanPerjalanan;
    private javax.swing.JTable tbTherapiPerjalanan;
    private DefaultTableModel tabTherapiPerjalanan;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMRujukanPasienKeluarRumahSakit(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","NIP Perujuk","Perujuk","Kd.DPJP","DPJP",
            "Ruang","RS Tujuan","Nama Penerima","Diagnosa Medis","Masalah Keperawatan","Kondisi Perjalanan"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 16; i++) {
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
                column.setPreferredWidth(120);
            }else if(i==7){
                column.setPreferredWidth(220);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(120);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(160);
            }else if(i==13){
                column.setPreferredWidth(250);
            }else if(i==14){
                column.setPreferredWidth(250);
            }else if(i==15){
                column.setPreferredWidth(230);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        NIP.setDocument(new batasInput((byte)20).getKata(NIP));
        KdDPJP.setDocument(new batasInput((byte)20).getKata(KdDPJP));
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

        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){
                    KdDPJP.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDPJP.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                }
                KdDPJP.requestFocus();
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
        initFormLanjutanRujukan();
        initPopupKondisiPerjalanan();
        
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
               komponen==jLabel108 || komponen==KdDPJP || komponen==NmDPJP || komponen==BtnDPJP){
                komponen.setVisible(true);
                continue;
            }
            komponen.setVisible(false);
        }
        FormInput.setPreferredSize(new Dimension(100,120));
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
        MnRujukanPasienKeluarRumahSakit = new javax.swing.JMenuItem();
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
        jLabel108 = new widget.Label();
        KdDPJP = new widget.TextBox();
        NmDPJP = new widget.TextBox();
        BtnDPJP = new widget.Button();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnRujukanPasienKeluarRumahSakit.setBackground(new java.awt.Color(255, 255, 254));
        MnRujukanPasienKeluarRumahSakit.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRujukanPasienKeluarRumahSakit.setForeground(new java.awt.Color(50, 50, 50));
        MnRujukanPasienKeluarRumahSakit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRujukanPasienKeluarRumahSakit.setText("Formulir Rujukan Pasien Keluar Rumah Sakit");
        MnRujukanPasienKeluarRumahSakit.setName("MnRujukanPasienKeluarRumahSakit"); // NOI18N
        MnRujukanPasienKeluarRumahSakit.setPreferredSize(new java.awt.Dimension(300, 26));
        MnRujukanPasienKeluarRumahSakit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRujukanPasienKeluarRumahSakitActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnRujukanPasienKeluarRumahSakit);

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        JK.setHighlighter(null);
        JK.setName("JK"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan Pasien Keluar Rumah Sakit ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        jLabel18.setText("Perujuk :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(360, 40, 110, 23);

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

        jLabel108.setText("DPJP :");
        jLabel108.setName("jLabel108"); // NOI18N
        FormInput.add(jLabel108);
        jLabel108.setBounds(0, 70, 80, 23);

        KdDPJP.setEditable(false);
        KdDPJP.setHighlighter(null);
        KdDPJP.setName("KdDPJP"); // NOI18N
        KdDPJP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdDPJPKeyPressed(evt);
            }
        });
        FormInput.add(KdDPJP);
        KdDPJP.setBounds(84, 70, 100, 23);

        NmDPJP.setEditable(false);
        NmDPJP.setName("NmDPJP"); // NOI18N
        FormInput.add(NmDPJP);
        NmDPJP.setBounds(186, 70, 380, 23);

        BtnDPJP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDPJP.setMnemonic('X');
        BtnDPJP.setToolTipText("Alt+X");
        BtnDPJP.setName("BtnDPJP"); // NOI18N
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
        BtnDPJP.setBounds(570, 70, 28, 23);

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
        jSeparator2.setBounds(0, 100, 810, 1);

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
            Valid.textKosong(NIP,"Perujuk");
        }else if(KdDPJP.getText().trim().equals("")||NmDPJP.getText().trim().equals("")){
            Valid.textKosong(KdDPJP,"DPJP");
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
                if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString())){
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
            Valid.textKosong(NIP,"Perujuk");
        }else if(KdDPJP.getText().trim().equals("")||NmDPJP.getText().trim().equals("")){
            Valid.textKosong(KdDPJP,"DPJP");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString())){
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
            String[] header={"No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","NIP Perujuk","Perujuk","Kd.DPJP","DPJP","Ruang","RS Tujuan","Nama Penerima","Diagnosa Medis","Masalah Keperawatan","Kondisi Perjalanan"};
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
                        for(int c=0;c<tabMode.getColumnCount();c++){
                            htmlContent.append("<td valign='top'>").append(tbObat.getValueAt(i,c).toString()).append("</td>");
                        }
                        htmlContent.append("</tr>");
                    }
                    LoadHTML.setText("<html><table width='1800px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+htmlContent.toString()+"</table></html>");
                    f = new File(pilihan.equals("Laporan 1 (HTML)") ? "DataRujukanPasienKeluarRumahSakit.html" : "DataRujukanPasienKeluarRumahSakit.wps");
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
                    for(int c=0;c<header.length;c++){
                        if(c>0){htmlContent.append(";");}
                        htmlContent.append("\"").append(header[c]).append("\"");
                    }
                    htmlContent.append("\n");
                    for (i = 0; i < tabMode.getRowCount(); i++) {
                        for(int c=0;c<tabMode.getColumnCount();c++){
                            if(c>0){htmlContent.append(";");}
                            htmlContent.append("\"").append(tbObat.getValueAt(i,c).toString()).append("\"");
                        }
                        htmlContent.append("\n");
                    }
                    f = new File("DataRujukanPasienKeluarRumahSakit.csv");            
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

    private void KdDPJPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDPJPKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            NmDPJP.setText(dokter.tampil3(KdDPJP.getText()));
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnDPJPActionPerformed(null);
        }
    }//GEN-LAST:event_KdDPJPKeyPressed

    private void BtnDPJPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDPJPActionPerformed
        dokter.emptTeks();
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDPJPActionPerformed

    private void BtnDPJPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDPJPKeyPressed
        //-
    }//GEN-LAST:event_BtnDPJPKeyPressed

    private void MnRujukanPasienKeluarRumahSakitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRujukanPasienKeluarRumahSakitActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Tanggal.getSelectedItem());
            Valid.MyReportqry("rptFormulirEdukasiPasienRJ.jasper","report","::[ Formulir Rujukan Pasien Keluar Rumah Sakit ]::",
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,rujukan_pasien_keluar_rumah_sakit.tanggal,"+
                    "'-' as bicara,'' as keterangan_bicara,ifnull(bahasa_pasien.nama_bahasa,'') as nama_bahasa,'' as bahasa_sehari,"+
                    "'-' as perlu_penerjemah,'' as keterangan_penerjemah,'-' as bahasa_isyarat,'-' as cara_belajar,'-' as hambatan_belajar,"+
                    "rujukan_pasien_keluar_rumah_sakit.hambatan as keterangan_hambatan_belajar,'-' as kemampuan_belajar,"+
                    "rujukan_pasien_keluar_rumah_sakit.intervensi_hambatan as keterangan_kemampuan_belajar,pasien.pnd,"+
                    "rujukan_pasien_keluar_rumah_sakit.edukator as penyakitnya_merupakan,rujukan_pasien_keluar_rumah_sakit.kebutuhan_edukasi as keterangan_penyakitnya_merupakan,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.metode_individual='Ya','Individual',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.metode_kelompok='Ya','Kelompok',null),if(rujukan_pasien_keluar_rumah_sakit.metode_demonstrasi='Ya','Demonstrasi',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.metode_diskusi_tanya_jawab='Ya','Diskusi/Tanya Jawab',null))) as keputusan_memilih_layanan,"+
                    "rujukan_pasien_keluar_rumah_sakit.hambatan as keterangan_keputusan_memilih_layanan,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.media_leaflet='Ya','Leafflet',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.media_auditif='Ya','Auditif',null),if(rujukan_pasien_keluar_rumah_sakit.media_visual='Ya','Visual',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.media_audiovisual='Ya','Audiovisual',null))) as keyakinan_terhadap_terapi,"+
                    "rujukan_pasien_keluar_rumah_sakit.intervensi_hambatan as keterangan_keyakinan_terhadap_terapi,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_mengerti='Ya','Sudah Mengerti',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_re_edukasi='Ya','Re-Edukasi',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_re_demonstrasi='Ya','Re-Demonstrasi',null))) as aspek_keyakinan_dipertimbangkan,"+
                    "'' as keterangan_aspek_keyakinan_dipertimbangkan,'' as kesediaan_menerima_informasi,"+
                    "rujukan_pasien_keluar_rumah_sakit.kebutuhan_edukasi as topik_edukasi_penyakit,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.metode_individual='Ya','Individual',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.metode_kelompok='Ya','Kelompok',null),if(rujukan_pasien_keluar_rumah_sakit.metode_demonstrasi='Ya','Demonstrasi',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.metode_diskusi_tanya_jawab='Ya','Diskusi/Tanya Jawab',null))) as topik_edukasi_rencana_tindakan,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.media_leaflet='Ya','Leafflet',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.media_auditif='Ya','Auditif',null),if(rujukan_pasien_keluar_rumah_sakit.media_visual='Ya','Visual',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.media_audiovisual='Ya','Audiovisual',null))) as topik_edukasi_pengobatan,"+
                    "trim(concat_ws(', ',if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_mengerti='Ya','Sudah Mengerti',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_re_edukasi='Ya','Re-Edukasi',null),"+
                    "if(rujukan_pasien_keluar_rumah_sakit.hasil_verifikasi_re_demonstrasi='Ya','Re-Demonstrasi',null))) as topik_edukasi_hasil_layanan,"+
                    "rujukan_pasien_keluar_rumah_sakit.nip,petugas.nama "+
                    "from rujukan_pasien_keluar_rumah_sakit inner join reg_periksa on rujukan_pasien_keluar_rumah_sakit.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "inner join petugas on rujukan_pasien_keluar_rumah_sakit.nip=petugas.nip where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnRujukanPasienKeluarRumahSakitActionPerformed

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
            RMRujukanPasienKeluarRumahSakit dialog = new RMRujukanPasienKeluarRumahSakit(new javax.swing.JFrame(), true);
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
    private widget.Button BtnDPJP;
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
    private widget.TextBox KdDPJP;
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
    private javax.swing.JMenuItem MnRujukanPasienKeluarRumahSakit;
    private widget.TextBox NmDPJP;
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
    private widget.Label jLabel108;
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
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,rujukan_pasien_keluar_rumah_sakit.tanggal,"+
                    "rujukan_pasien_keluar_rumah_sakit.nip,petugas.nama,reg_periksa.kd_dokter,dokter.nm_dokter,"+
                    "rujukan_pasien_keluar_rumah_sakit.ruang,rujukan_pasien_keluar_rumah_sakit.rs_tujuan,rujukan_pasien_keluar_rumah_sakit.nama_penerima,"+
                    "rujukan_pasien_keluar_rumah_sakit.diagnosa_medis,rujukan_pasien_keluar_rumah_sakit.masalah_keperawatan,rujukan_pasien_keluar_rumah_sakit.kondisi_perjalanan "+
                    "from rujukan_pasien_keluar_rumah_sakit inner join reg_periksa on rujukan_pasien_keluar_rumah_sakit.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "left join dokter on reg_periksa.kd_dokter=dokter.kd_dokter "+
                    "inner join petugas on rujukan_pasien_keluar_rumah_sakit.nip=petugas.nip where "+
                    "rujukan_pasien_keluar_rumah_sakit.tanggal between ? and ? order by rujukan_pasien_keluar_rumah_sakit.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,rujukan_pasien_keluar_rumah_sakit.tanggal,"+
                    "rujukan_pasien_keluar_rumah_sakit.nip,petugas.nama,reg_periksa.kd_dokter,dokter.nm_dokter,"+
                    "rujukan_pasien_keluar_rumah_sakit.ruang,rujukan_pasien_keluar_rumah_sakit.rs_tujuan,rujukan_pasien_keluar_rumah_sakit.nama_penerima,"+
                    "rujukan_pasien_keluar_rumah_sakit.diagnosa_medis,rujukan_pasien_keluar_rumah_sakit.masalah_keperawatan,rujukan_pasien_keluar_rumah_sakit.kondisi_perjalanan "+
                    "from rujukan_pasien_keluar_rumah_sakit inner join reg_periksa on rujukan_pasien_keluar_rumah_sakit.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "left join dokter on reg_periksa.kd_dokter=dokter.kd_dokter "+
                    "inner join petugas on rujukan_pasien_keluar_rumah_sakit.nip=petugas.nip where "+
                    "rujukan_pasien_keluar_rumah_sakit.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or rujukan_pasien_keluar_rumah_sakit.nip like ? or petugas.nama like ? or reg_periksa.kd_dokter like ? or dokter.nm_dokter like ? or rujukan_pasien_keluar_rumah_sakit.ruang like ? or rujukan_pasien_keluar_rumah_sakit.rs_tujuan like ? or rujukan_pasien_keluar_rumah_sakit.nama_penerima like ?) "+
                    "order by rujukan_pasien_keluar_rumah_sakit.tanggal ");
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
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                    ps.setString(11,"%"+TCari.getText()+"%");
                    ps.setString(12,"%"+TCari.getText()+"%");
                }
                
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getDate("tgl_lahir"),rs.getString("jk"),rs.getString("tanggal"),
                        rs.getString("nip"),rs.getString("nama"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),
                        rs.getString("ruang"),rs.getString("rs_tujuan"),rs.getString("nama_penerima"),
                        ringkasDiagnosaUntukTabel(rs.getString("diagnosa_medis")),
                        ringkasMasalahUntukTabel(rs.getString("masalah_keperawatan")),
                        ringkasPerjalananUntukTabel(rs.getString("kondisi_perjalanan"))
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
        RuangPerujuk.setText("");
        RsTujuan.setText("");
        NamaPenerima.setText("");
        JabatanPenerima.setText("");
        deserializeDiagnosaMedis("");
        deserializeMasalahKeperawatan("");
        RiwayatKesehatanCatatan.setText("");
        cmbRiwayatAlergi.setSelectedItem("Tidak");
        NamaObatAlergi.setText("");
        InformasiTerkiniKondisiPasien.setText("");
        chkPrecautionContact.setSelected(false);
        chkPrecautionAirbone.setSelected(false);
        chkPrecautionDroplet.setSelected(false);
        ObservasiTerakhir.setText("");
        if(chkObservasiOtomatis!=null){
            chkObservasiOtomatis.setSelected(true);
            setAutoObservasiTerakhir(true);
        }
        chkKesadaranCM.setSelected(false);
        chkKesadaranApatis.setSelected(false);
        chkKesadaranSomnolen.setSelected(false);
        chkKesadaranDelirium.setSelected(false);
        GcsEmv.setText("");
        PupilKanan.setText("");
        PupilKiri.setText("");
        TdPengkajian.setText("");
        NadiPengkajian.setText("");
        RrPengkajian.setText("");
        SuhuPengkajian.setText("");
        SkalaNyeriPengkajian.setText("");
        chkDietOral.setSelected(false);
        chkDietNGT.setSelected(false);
        DietNGTKeterangan.setText("");
        BatasanCairan.setText("");
        chkDietKhusus.setSelected(false);
        DietKhususKeterangan.setText("");
        Eliminasi.setText("");
        cmbBAB.setSelectedIndex(0);
        cmbBAK.setSelectedIndex(0);
        TanggalPemasanganKateter.setDate(new Date());
        chkMobilisasiJalan.setSelected(false);
        chkMobilisasiTirahBaring.setSelected(false);
        chkMobilisasiDuduk.setSelected(false);
        chkTransferMandiri.setSelected(false);
        chkTransferDibantuSebagian.setSelected(false);
        chkTransferDibantuPenuh.setSelected(false);
        chkAlatBantuTongkat.setSelected(false);
        chkAlatBantuGigiPalsu.setSelected(false);
        chkAlatBantuKacamata.setSelected(false);
        chkAlatBantuDengar.setSelected(false);
        chkLukaTidak.setSelected(true);
        chkLukaYa.setSelected(false);
        setLukaFieldsEnabled(false);
        LukaKondisi.setText("");
        LukaLokasi.setText("");
        LukaUkuran.setText("");
        PemasanganInfusTanggalJam.setDate(new Date());
        JenisInfus.setText("");
        deserializePerjalanan("");
        KdDPJP.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            JK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            NIP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            NamaPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            KdDPJP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            NmDPJP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Jam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(11,13));
            Menit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(14,16));
            Detik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(17,19));
            Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            loadDataLanjutanRujukan();
        }
    }

    private void loadEdukatorDanKebutuhan(){
        try{
            ps=koneksi.prepareStatement("select edukator,kebutuhan_edukasi,metode_individual,metode_kelompok,metode_demonstrasi,metode_diskusi_tanya_jawab,media_leaflet,media_auditif,media_visual,media_audiovisual,hasil_verifikasi_mengerti,hasil_verifikasi_re_edukasi,hasil_verifikasi_re_demonstrasi,hambatan,intervensi_hambatan from rujukan_pasien_keluar_rumah_sakit where no_rawat=?");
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

    private String ringkasSatuBaris(String nilai){
        if(nilai==null){
            return "";
        }
        return nilai.replace("\r"," ").replace("\n"," ").trim();
    }

    private String ringkasDiagnosaUntukTabel(String data){
        if(data==null || data.trim().isEmpty()){
            return "";
        }
        StringBuilder out=new StringBuilder();
        String[] rows=data.split("\\n");
        for(String row:rows){
            String[] p=row.split("\\|",-1);
            String diag=p.length>0?p[0].trim():"";
            if(diag.isEmpty()){
                continue;
            }
            if(out.length()>0){
                out.append("; ");
            }
            out.append(diag);
        }
        return out.toString();
    }

    private String ringkasMasalahUntukTabel(String data){
        if(data==null || data.trim().isEmpty()){
            return "";
        }
        return ringkasSatuBaris(data.replace("\n","; "));
    }

    private String ringkasPerjalananUntukTabel(String data){
        if(data==null || data.trim().isEmpty()){
            return "";
        }
        String pukul="",td="",nadi="",rr="",suhu="";
        String[] lines=data.split("\\n");
        for(String line:lines){
            if(line.startsWith("PUKUL=")){
                String[] p=line.split(";");
                for(String kv:p){
                    if(kv.startsWith("PUKUL=")){pukul=kv.substring(6);}
                    if(kv.startsWith("TD=")){td=kv.substring(3);}
                    if(kv.startsWith("NADI=")){nadi=kv.substring(5);}
                    if(kv.startsWith("RR=")){rr=kv.substring(3);}
                    if(kv.startsWith("SUHU=")){suhu=kv.substring(5);}
                }
                break;
            }
        }
        return ringkasSatuBaris("Pukul:"+pukul+", TD:"+td+", Nadi:"+nadi+", RR:"+rr+", Suhu:"+suhu+" C");
    }

    private void setCekboxDariDB(widget.CekBox cek, String nilai){
        cek.setSelected("Ya".equalsIgnoreCase(nilai));
    }
    
    private void initFormLanjutanRujukan(){
        int y=120;
        FormInput.setBackground(java.awt.Color.WHITE);

        javax.swing.JLabel lblRuang=new javax.swing.JLabel("Ruang :");
        lblRuang.setBounds(0,y,80,23);
        FormInput.add(lblRuang);
        RuangPerujuk=new widget.TextBox();
        RuangPerujuk.setBounds(84,y,230,23);
        FormInput.add(RuangPerujuk);

        javax.swing.JLabel lblRsTujuan=new javax.swing.JLabel("RS Tujuan :");
        lblRsTujuan.setBounds(330,y,80,23);
        FormInput.add(lblRsTujuan);
        RsTujuan=new widget.TextBox();
        RsTujuan.setBounds(415,y,260,23);
        FormInput.add(RsTujuan);
        y+=30;

        javax.swing.JLabel lblNamaPenerima=new javax.swing.JLabel("Nama Penerima :");
        lblNamaPenerima.setBounds(0,y,100,23);
        FormInput.add(lblNamaPenerima);
        NamaPenerima=new widget.TextBox();
        NamaPenerima.setBounds(104,y,210,23);
        FormInput.add(NamaPenerima);

        javax.swing.JLabel lblJabatanPenerima=new javax.swing.JLabel("Jabatan :");
        lblJabatanPenerima.setBounds(330,y,80,23);
        FormInput.add(lblJabatanPenerima);
        JabatanPenerima=new widget.TextBox();
        JabatanPenerima.setBounds(415,y,260,23);
        FormInput.add(JabatanPenerima);
        y+=35;
        
        javax.swing.JLabel lblDiagnosa=new javax.swing.JLabel("Diagnosa Medis :");
        lblDiagnosa.setBounds(0,y,120,23);
        FormInput.add(lblDiagnosa);
        tabDiagnosaMedis=new DefaultTableModel(new Object[]{"Diagnosa Medis","Pasien/Keluarga Sudah di Edukasi"},0);
        tbDiagnosaMedis=new javax.swing.JTable(tabDiagnosaMedis);
        tbDiagnosaMedis.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbDiagnosaMedis.setRowHeight(22);
        tbDiagnosaMedis.getColumnModel().getColumn(0).setPreferredWidth(280);
        tbDiagnosaMedis.getColumnModel().getColumn(1).setPreferredWidth(110);
        javax.swing.JComboBox<String> cmbEdukasiDiagnosa=new javax.swing.JComboBox<>(new String[]{"Ya","Tidak"});
        cmbEdukasiDiagnosa.setRenderer(new javax.swing.DefaultListCellRenderer(){
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus){
                java.awt.Component comp=super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if(comp instanceof javax.swing.JLabel){
                    ((javax.swing.JLabel)comp).setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                }
                return comp;
            }
        });
        tbDiagnosaMedis.getColumnModel().getColumn(1).setCellEditor(new javax.swing.DefaultCellEditor(cmbEdukasiDiagnosa));
        javax.swing.table.DefaultTableCellRenderer centerCellDiagnosa=new javax.swing.table.DefaultTableCellRenderer();
        centerCellDiagnosa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tbDiagnosaMedis.getColumnModel().getColumn(1).setCellRenderer(centerCellDiagnosa);
        javax.swing.JScrollPane spDiagnosa=new javax.swing.JScrollPane(tbDiagnosaMedis);
        spDiagnosa.setBounds(0,y+25,395,90);
        FormInput.add(spDiagnosa);
        widget.Button btnTambahDiagnosa=new widget.Button();
        btnTambahDiagnosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png")));
        btnTambahDiagnosa.setText("");
        btnTambahDiagnosa.setToolTipText("Tambah Diagnosa");
        btnTambahDiagnosa.setBounds(398,y+25,28,23);
        btnTambahDiagnosa.addActionListener((ActionEvent e) -> tabDiagnosaMedis.addRow(new Object[]{"","Tidak"}));
        FormInput.add(btnTambahDiagnosa);
        widget.Button btnHapusDiagnosa=new widget.Button();
        btnHapusDiagnosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/delete-16x16.png")));
        btnHapusDiagnosa.setText("");
        btnHapusDiagnosa.setToolTipText("Hapus Diagnosa");
        btnHapusDiagnosa.setBounds(398,y+55,28,23);
        btnHapusDiagnosa.addActionListener((ActionEvent e) -> {
            int row=tbDiagnosaMedis.getSelectedRow();
            if(row>-1){tabDiagnosaMedis.removeRow(row);}
        });
        FormInput.add(btnHapusDiagnosa);
        
        javax.swing.JLabel lblMasalah=new javax.swing.JLabel("Masalah Keperawatan Umum Saat Ini :");
        lblMasalah.setBounds(450,y,220,23);
        FormInput.add(lblMasalah);
        tabMasalahKeperawatan=new DefaultTableModel(new Object[]{"Masalah Keperawatan"},0);
        tbMasalahKeperawatan=new javax.swing.JTable(tabMasalahKeperawatan);
        tbMasalahKeperawatan.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbMasalahKeperawatan.setRowHeight(22);
        tbMasalahKeperawatan.getColumnModel().getColumn(0).setPreferredWidth(360);
        javax.swing.JScrollPane spMasalah=new javax.swing.JScrollPane(tbMasalahKeperawatan);
        spMasalah.setBounds(450,y+25,365,90);
        FormInput.add(spMasalah);
        widget.Button btnTambahMasalah=new widget.Button();
        btnTambahMasalah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png")));
        btnTambahMasalah.setText("");
        btnTambahMasalah.setToolTipText("Tambah Masalah");
        btnTambahMasalah.setBounds(818,y+25,28,23);
        btnTambahMasalah.addActionListener((ActionEvent e) -> tabMasalahKeperawatan.addRow(new Object[]{""}));
        FormInput.add(btnTambahMasalah);
        widget.Button btnHapusMasalah=new widget.Button();
        btnHapusMasalah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/delete-16x16.png")));
        btnHapusMasalah.setText("");
        btnHapusMasalah.setToolTipText("Hapus Masalah");
        btnHapusMasalah.setBounds(818,y+55,28,23);
        btnHapusMasalah.addActionListener((ActionEvent e) -> {
            int row=tbMasalahKeperawatan.getSelectedRow();
            if(row>-1){tabMasalahKeperawatan.removeRow(row);}
        });
        FormInput.add(btnHapusMasalah);
        y+=125;

        javax.swing.JLabel lblRiwayatKesehatan=new javax.swing.JLabel("Riwayat Kesehatan :");
        lblRiwayatKesehatan.setBounds(0,y,120,23);
        FormInput.add(lblRiwayatKesehatan);
        RiwayatKesehatanCatatan=new widget.TextArea();
        javax.swing.JScrollPane spRiwayatKesehatan=new javax.swing.JScrollPane(RiwayatKesehatanCatatan);
        spRiwayatKesehatan.setBounds(125,y,360,50);
        FormInput.add(spRiwayatKesehatan);
        javax.swing.JLabel lblPrecaution=new javax.swing.JLabel("Kewaspadaan/Precaution :");
        lblPrecaution.setBounds(510,y,170,23);
        FormInput.add(lblPrecaution);
        y+=25;
        chkPrecautionContact=new javax.swing.JCheckBox("Contact");
        chkPrecautionContact.setBounds(510,y,85,23);
        FormInput.add(chkPrecautionContact);
        chkPrecautionAirbone=new javax.swing.JCheckBox("Airbone");
        chkPrecautionAirbone.setBounds(600,y,85,23);
        FormInput.add(chkPrecautionAirbone);
        chkPrecautionDroplet=new javax.swing.JCheckBox("Droplet");
        chkPrecautionDroplet.setBounds(690,y,85,23);
        FormInput.add(chkPrecautionDroplet);
        y+=35;

        javax.swing.JLabel lblAlergi=new javax.swing.JLabel("Riwayat Alergi/Reaksi Obat :");
        lblAlergi.setBounds(0,y,180,23);
        FormInput.add(lblAlergi);
        cmbRiwayatAlergi=new javax.swing.JComboBox<>(new String[]{"Tidak","Ya"});
        cmbRiwayatAlergi.setBounds(185,y,80,23);
        FormInput.add(cmbRiwayatAlergi);
        javax.swing.JLabel lblNamaObat=new javax.swing.JLabel("Nama Obat :");
        lblNamaObat.setBounds(280,y,90,23);
        FormInput.add(lblNamaObat);
        NamaObatAlergi=new widget.TextBox();
        NamaObatAlergi.setBounds(350,y,250,23);
        FormInput.add(NamaObatAlergi);
        y+=30;
        
        javax.swing.JLabel lblInfoTerkini=new javax.swing.JLabel("Informasi Terkini Kondisi Pasien :");
        lblInfoTerkini.setBounds(0,y,190,23);
        FormInput.add(lblInfoTerkini);
        InformasiTerkiniKondisiPasien=new widget.TextArea();
        javax.swing.JScrollPane spInfo=new javax.swing.JScrollPane(InformasiTerkiniKondisiPasien);
        spInfo.setBounds(0,y+25,600,60);
        FormInput.add(spInfo);
        y+=90;

        
        javax.swing.JLabel judulPengkajian=new javax.swing.JLabel("PENGKAJIAN");
        judulPengkajian.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,11));
        judulPengkajian.setBounds(0,y,120,23);
        FormInput.add(judulPengkajian);
        y+=25;
        
        javax.swing.JLabel lblObs=new javax.swing.JLabel("Observasi terakhir :");
        lblObs.setBounds(0,y,120,23);
        FormInput.add(lblObs);
        ObservasiTerakhir=new widget.TextBox();
        ObservasiTerakhir.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ObservasiTerakhir.setBounds(125,y,70,23);
        FormInput.add(ObservasiTerakhir);
        chkObservasiOtomatis=new javax.swing.JCheckBox();
        chkObservasiOtomatis.setSelected(true);
        chkObservasiOtomatis.setToolTipText("Jam otomatis");
        chkObservasiOtomatis.setBounds(198,y,20,23);
        chkObservasiOtomatis.addActionListener((ActionEvent e) -> setAutoObservasiTerakhir(chkObservasiOtomatis.isSelected()));
        FormInput.add(chkObservasiOtomatis);

        javax.swing.JLabel lblKesadaran=new javax.swing.JLabel("Kesadaran :");
        lblKesadaran.setBounds(230,y,80,23);
        FormInput.add(lblKesadaran);
        chkKesadaranCM=new javax.swing.JCheckBox("CM");
        chkKesadaranCM.setBounds(315,y,45,23);
        FormInput.add(chkKesadaranCM);
        chkKesadaranApatis=new javax.swing.JCheckBox("Apatis");
        chkKesadaranApatis.setBounds(365,y,65,23);
        FormInput.add(chkKesadaranApatis);
        chkKesadaranSomnolen=new javax.swing.JCheckBox("Somnolen");
        chkKesadaranSomnolen.setBounds(435,y,90,23);
        FormInput.add(chkKesadaranSomnolen);
        chkKesadaranDelirium=new javax.swing.JCheckBox("Delirium");
        chkKesadaranDelirium.setBounds(530,y,80,23);
        FormInput.add(chkKesadaranDelirium);
        javax.swing.JLabel lblGcs=new javax.swing.JLabel("GCS :");
        lblGcs.setBounds(620,y,40,23);
        FormInput.add(lblGcs);
        GcsEmv=new widget.TextBox();
        GcsEmv.setBounds(660,y,50,23);
        FormInput.add(GcsEmv);
        javax.swing.JLabel lblGcsUnit=new javax.swing.JLabel("E/M/V");
        lblGcsUnit.setBounds(715,y,60,23);
        FormInput.add(lblGcsUnit);
        y+=30;
        
        javax.swing.JLabel lblPupil=new javax.swing.JLabel("Pupil & Reaksi Cahaya :");
        lblPupil.setBounds(0,y,140,23);
        FormInput.add(lblPupil);
        javax.swing.JLabel lblKanan=new javax.swing.JLabel("Kanan");
        lblKanan.setBounds(145,y,50,23);
        FormInput.add(lblKanan);
        PupilKanan=new widget.TextBox();
        PupilKanan.setBounds(195,y,80,23);
        FormInput.add(PupilKanan);
        javax.swing.JLabel lblKiri=new javax.swing.JLabel("Kiri");
        lblKiri.setBounds(285,y,40,23);
        FormInput.add(lblKiri);
        PupilKiri=new widget.TextBox();
        PupilKiri.setBounds(320,y,80,23);
        FormInput.add(PupilKiri);
        y+=30;
        
        javax.swing.JLabel lblVital=new javax.swing.JLabel("Vital Sign");
        lblVital.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,11));
        lblVital.setBounds(0,y,100,23);
        FormInput.add(lblVital);
        y+=25;
        
        TdPengkajian=new widget.TextBox();NadiPengkajian=new widget.TextBox();RrPengkajian=new widget.TextBox();SuhuPengkajian=new widget.TextBox();SkalaNyeriPengkajian=new widget.TextBox();
        FormInput.add(new javax.swing.JLabel("TD"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,20,23);
        TdPengkajian.setBounds(25,y,80,23);FormInput.add(TdPengkajian);FormInput.add(new javax.swing.JLabel("mmHG"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(110,y,40,23);
        FormInput.add(new javax.swing.JLabel("Nadi"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(155,y,30,23);
        NadiPengkajian.setBounds(190,y,60,23);FormInput.add(NadiPengkajian);FormInput.add(new javax.swing.JLabel("x/mnt"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(255,y,40,23);
        FormInput.add(new javax.swing.JLabel("RR"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(300,y,20,23);
        RrPengkajian.setBounds(325,y,60,23);FormInput.add(RrPengkajian);FormInput.add(new javax.swing.JLabel("x/mnt"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(390,y,40,23);
        FormInput.add(new javax.swing.JLabel("Suhu"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(435,y,35,23);
        SuhuPengkajian.setBounds(470,y,50,23);FormInput.add(SuhuPengkajian);FormInput.add(new javax.swing.JLabel("C"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(525,y,20,23);
        FormInput.add(new javax.swing.JLabel("Skala Nyeri"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(560,y,70,23);
        SkalaNyeriPengkajian.setBounds(635,y,60,23);FormInput.add(SkalaNyeriPengkajian);
        y+=35;
        
        javax.swing.JLabel lblDiet=new javax.swing.JLabel("Diet/Nutrisi :");
        lblDiet.setBounds(0,y,90,23);
        FormInput.add(lblDiet);
        chkDietOral=new javax.swing.JCheckBox("Oral");chkDietOral.setBounds(95,y,60,23);FormInput.add(chkDietOral);
        chkDietNGT=new javax.swing.JCheckBox("NGT");chkDietNGT.setBounds(160,y,60,23);FormInput.add(chkDietNGT);
        DietNGTKeterangan=new widget.TextBox();DietNGTKeterangan.setBounds(225,y,120,23);FormInput.add(DietNGTKeterangan);
        FormInput.add(new javax.swing.JLabel("Batasan Cairan"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(350,y,90,23);
        BatasanCairan=new widget.TextBox();BatasanCairan.setBounds(440,y,70,23);FormInput.add(BatasanCairan);
        FormInput.add(new javax.swing.JLabel("cc"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(515,y,20,23);
        chkDietKhusus=new javax.swing.JCheckBox("Diet Khusus");chkDietKhusus.setBounds(540,y,95,23);FormInput.add(chkDietKhusus);
        DietKhususKeterangan=new widget.TextBox();DietKhususKeterangan.setBounds(640,y,180,23);FormInput.add(DietKhususKeterangan);
        y+=30;
        
        FormInput.add(new javax.swing.JLabel("Eliminasi :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,80,23);
        Eliminasi=new widget.TextBox();Eliminasi.setBounds(80,y,140,23);FormInput.add(Eliminasi);
        FormInput.add(new javax.swing.JLabel("BAB"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(230,y,30,23);
        cmbBAB=new javax.swing.JComboBox<>(new String[]{"Normal","Ileustomy/Colostomy","Inkontinesia alvi"});cmbBAB.setBounds(260,y,150,23);FormInput.add(cmbBAB);
        FormInput.add(new javax.swing.JLabel("BAK"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(420,y,30,23);
        cmbBAK=new javax.swing.JComboBox<>(new String[]{"Normal","Kateter"});cmbBAK.setBounds(450,y,100,23);FormInput.add(cmbBAK);
        FormInput.add(new javax.swing.JLabel("Tanggal Pemasangan"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(560,y,120,23);
        TanggalPemasanganKateter=new widget.Tanggal();TanggalPemasanganKateter.setBounds(680,y,180,23);FormInput.add(TanggalPemasanganKateter);
        y+=30;
        
        FormInput.add(new javax.swing.JLabel("Mobilisasi :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,80,23);
        chkMobilisasiJalan=new javax.swing.JCheckBox("Jalan");chkMobilisasiJalan.setBounds(80,y,65,23);FormInput.add(chkMobilisasiJalan);
        chkMobilisasiTirahBaring=new javax.swing.JCheckBox("Tirah Baring");chkMobilisasiTirahBaring.setBounds(150,y,100,23);FormInput.add(chkMobilisasiTirahBaring);
        chkMobilisasiDuduk=new javax.swing.JCheckBox("Duduk");chkMobilisasiDuduk.setBounds(255,y,70,23);FormInput.add(chkMobilisasiDuduk);
        FormInput.add(new javax.swing.JLabel("Transfer/Mobilisasi :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(340,y,120,23);
        chkTransferMandiri=new javax.swing.JCheckBox("Mandiri");chkTransferMandiri.setBounds(460,y,80,23);FormInput.add(chkTransferMandiri);
        chkTransferDibantuSebagian=new javax.swing.JCheckBox("Dibantu sebagian");chkTransferDibantuSebagian.setBounds(545,y,130,23);FormInput.add(chkTransferDibantuSebagian);
        chkTransferDibantuPenuh=new javax.swing.JCheckBox("Dibantu penuh");chkTransferDibantuPenuh.setBounds(680,y,110,23);FormInput.add(chkTransferDibantuPenuh);
        y+=30;
        
        FormInput.add(new javax.swing.JLabel("Alat bantu digunakan :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,130,23);
        chkAlatBantuTongkat=new javax.swing.JCheckBox("Tongkat alat bantu");chkAlatBantuTongkat.setBounds(135,y,120,23);FormInput.add(chkAlatBantuTongkat);
        chkAlatBantuGigiPalsu=new javax.swing.JCheckBox("Gigi palsu");chkAlatBantuGigiPalsu.setBounds(260,y,90,23);FormInput.add(chkAlatBantuGigiPalsu);
        chkAlatBantuKacamata=new javax.swing.JCheckBox("Kaca mata");chkAlatBantuKacamata.setBounds(355,y,90,23);FormInput.add(chkAlatBantuKacamata);
        chkAlatBantuDengar=new javax.swing.JCheckBox("Alat bantu dengar");chkAlatBantuDengar.setBounds(450,y,130,23);FormInput.add(chkAlatBantuDengar);
        y+=30;
        
        FormInput.add(new javax.swing.JLabel("Luka/Perawat dikubitus :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,130,23);
        chkLukaTidak=new javax.swing.JCheckBox("Tidak");chkLukaTidak.setBounds(135,y,60,23);FormInput.add(chkLukaTidak);
        chkLukaYa=new javax.swing.JCheckBox("Ya");chkLukaYa.setBounds(200,y,40,23);FormInput.add(chkLukaYa);
        FormInput.add(new javax.swing.JLabel("Kondisi"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(250,y,50,23);
        LukaKondisi=new widget.TextBox();LukaKondisi.setBounds(300,y,120,23);FormInput.add(LukaKondisi);
        FormInput.add(new javax.swing.JLabel("Lokasi"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(430,y,40,23);
        LukaLokasi=new widget.TextBox();LukaLokasi.setBounds(470,y,120,23);FormInput.add(LukaLokasi);
        FormInput.add(new javax.swing.JLabel("Ukuran"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(600,y,50,23);
        LukaUkuran=new widget.TextBox();LukaUkuran.setBounds(650,y,100,23);FormInput.add(LukaUkuran);
        y+=30;
        
        FormInput.add(new javax.swing.JLabel("Pemasangan Infus :"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(0,y,110,23);
        PemasanganInfusTanggalJam=new widget.Tanggal();PemasanganInfusTanggalJam.setBounds(115,y,180,23);FormInput.add(PemasanganInfusTanggalJam);
        FormInput.add(new javax.swing.JLabel("Jenis Infus"));FormInput.getComponent(FormInput.getComponentCount()-1).setBounds(305,y,70,23);
        JenisInfus=new widget.TextBox();JenisInfus.setBounds(375,y,180,23);FormInput.add(JenisInfus);
        BtnKondisiPerjalanan=new widget.Button();
        BtnKondisiPerjalanan.setText("KONDISI PASIEN DALAM PERJALANAN/RUJUKAN");
        BtnKondisiPerjalanan.setBounds(0,y+35,330,23);
        BtnKondisiPerjalanan.addActionListener((ActionEvent e) -> {
            if(chkPukulOtomatis!=null && chkPukulOtomatis.isSelected()){
                isiJamKondisiPerjalananOtomatis();
            }
            dlgKondisiPerjalanan.setVisible(true);
        });
        FormInput.add(BtnKondisiPerjalanan);
        
        chkDietNGT.addActionListener((ActionEvent e) -> DietNGTKeterangan.setEnabled(chkDietNGT.isSelected()));
        chkDietKhusus.addActionListener((ActionEvent e) -> DietKhususKeterangan.setEnabled(chkDietKhusus.isSelected()));
        chkLukaYa.addActionListener((ActionEvent e) -> setLukaFieldsEnabled(chkLukaYa.isSelected()));
        chkLukaTidak.addActionListener((ActionEvent e) -> { if(chkLukaTidak.isSelected()){chkLukaYa.setSelected(false);setLukaFieldsEnabled(false);} });
        setBackgroundPutih(FormInput);
        
        FormInput.setPreferredSize(new Dimension(900,y+80));
        FormInput.revalidate();
        FormInput.repaint();
        tabDiagnosaMedis.addRow(new Object[]{"","Tidak"});
        tabMasalahKeperawatan.addRow(new Object[]{""});
        setAutoObservasiTerakhir(true);
    }
    
    private void setLukaFieldsEnabled(boolean enabled){
        LukaKondisi.setEnabled(enabled);
        LukaLokasi.setEnabled(enabled);
        LukaUkuran.setEnabled(enabled);
    }

    private void setBackgroundPutih(java.awt.Container container){
        if(container==null){
            return;
        }
        container.setBackground(java.awt.Color.WHITE);
        for(Component c : container.getComponents()){
            if(c instanceof javax.swing.JScrollPane){
                javax.swing.JScrollPane sp=(javax.swing.JScrollPane)c;
                sp.setBackground(java.awt.Color.WHITE);
                if(sp.getViewport()!=null){
                    sp.getViewport().setBackground(java.awt.Color.WHITE);
                    if(sp.getViewport().getView()!=null){
                        sp.getViewport().getView().setBackground(java.awt.Color.WHITE);
                    }
                }
            }else if(c instanceof javax.swing.JTextField || c instanceof javax.swing.JTextArea ||
                     c instanceof javax.swing.JComboBox || c instanceof javax.swing.JTable ||
                     c instanceof javax.swing.JCheckBox){
                c.setBackground(java.awt.Color.WHITE);
                if(c instanceof javax.swing.JCheckBox){
                    ((javax.swing.JCheckBox)c).setOpaque(true);
                }
            }
            if(c instanceof java.awt.Container){
                setBackgroundPutih((java.awt.Container)c);
            }
        }
    }
    
    private void initPopupKondisiPerjalanan(){
        dlgKondisiPerjalanan=new javax.swing.JDialog(this,true);
        dlgKondisiPerjalanan.setTitle("KONDISI PASIEN DALAM PERJALANAN/RUJUKAN");
        dlgKondisiPerjalanan.setSize(850,560);
        dlgKondisiPerjalanan.setLayout(null);
        
        javax.swing.JLabel judul=new javax.swing.JLabel("KONDISI PASIEN DALAM PERJALANAN/RUJUKAN",javax.swing.SwingConstants.CENTER);
        judul.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,12));
        judul.setBounds(0,10,840,23);
        dlgKondisiPerjalanan.add(judul);
        
        widget.Label lblPukulPopup=new widget.Label();
        lblPukulPopup.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblPukulPopup.setText("Pukul :");
        lblPukulPopup.setBounds(20,45,44,23);
        dlgKondisiPerjalanan.add(lblPukulPopup);
        KondisiPukul=new widget.TextBox();
        KondisiPukul.setEditable(true);
        KondisiPukul.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KondisiPukul.setBounds(66,45,55,23);
        dlgKondisiPerjalanan.add(KondisiPukul);
        chkPukulOtomatis=new javax.swing.JCheckBox("Otomatis");
        chkPukulOtomatis.setSelected(true);
        chkPukulOtomatis.setText("");
        chkPukulOtomatis.setToolTipText("Jam otomatis");
        chkPukulOtomatis.setBounds(124,45,20,23);
        chkPukulOtomatis.addActionListener((ActionEvent e) -> setAutoPukulKondisi(chkPukulOtomatis.isSelected()));
        dlgKondisiPerjalanan.add(chkPukulOtomatis);

        widget.Label lblTdPopup=new widget.Label();
        lblTdPopup.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTdPopup.setText("Tekanan Darah :");
        lblTdPopup.setBounds(150,45,93,23);
        dlgKondisiPerjalanan.add(lblTdPopup);
        KondisiTd=new widget.TextBox();
        KondisiTd.setBounds(246,45,80,23);
        dlgKondisiPerjalanan.add(KondisiTd);

        widget.Label lblNadiPopup=new widget.Label();
        lblNadiPopup.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblNadiPopup.setText("Nadi :");
        lblNadiPopup.setBounds(332,45,40,23);
        dlgKondisiPerjalanan.add(lblNadiPopup);
        KondisiNadi=new widget.TextBox();
        KondisiNadi.setBounds(375,45,60,23);
        dlgKondisiPerjalanan.add(KondisiNadi);

        widget.Label lblRrPopup=new widget.Label();
        lblRrPopup.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblRrPopup.setText("RR :");
        lblRrPopup.setBounds(442,45,28,23);
        dlgKondisiPerjalanan.add(lblRrPopup);
        KondisiRr=new widget.TextBox();
        KondisiRr.setBounds(473,45,60,23);
        dlgKondisiPerjalanan.add(KondisiRr);

        widget.Label lblSuhuPopup=new widget.Label();
        lblSuhuPopup.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSuhuPopup.setText("Suhu :");
        lblSuhuPopup.setBounds(540,45,40,23);
        dlgKondisiPerjalanan.add(lblSuhuPopup);
        KondisiSuhu=new widget.TextBox();
        KondisiSuhu.setBounds(583,45,60,23);
        dlgKondisiPerjalanan.add(KondisiSuhu);
        widget.Label lblSuhuUnitPopup=new widget.Label();
        lblSuhuUnitPopup.setText("\u00B0C");
        lblSuhuUnitPopup.setBounds(646,45,25,23);
        dlgKondisiPerjalanan.add(lblSuhuUnitPopup);
        
        javax.swing.JLabel judulTindakan=new javax.swing.JLabel("TINDAKAN KHUSUS DALAM PERJALANAN");
        judulTindakan.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,11));
        judulTindakan.setBounds(20,80,280,23);
        dlgKondisiPerjalanan.add(judulTindakan);
        javax.swing.JLabel judulA=new javax.swing.JLabel("A. JENIS TINDAKAN");
        judulA.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,11));
        judulA.setBounds(20,105,180,23);
        dlgKondisiPerjalanan.add(judulA);
        
        tabJenisTindakanPerjalanan=new DefaultTableModel(new Object[]{"Jam","Jenis Tindakan"},0);
        tbJenisTindakanPerjalanan=new javax.swing.JTable(tabJenisTindakanPerjalanan);
        tbJenisTindakanPerjalanan.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbJenisTindakanPerjalanan.getColumnModel().getColumn(0).setMinWidth(55);
        tbJenisTindakanPerjalanan.getColumnModel().getColumn(0).setMaxWidth(70);
        tbJenisTindakanPerjalanan.getColumnModel().getColumn(0).setPreferredWidth(60);
        tbJenisTindakanPerjalanan.getColumnModel().getColumn(1).setPreferredWidth(705);
        javax.swing.JScrollPane spTindakan=new javax.swing.JScrollPane(tbJenisTindakanPerjalanan);
        spTindakan.setBounds(20,130,790,120);
        dlgKondisiPerjalanan.add(spTindakan);
        widget.Button btnTambahJenisTindakan=new widget.Button();
        btnTambahJenisTindakan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png")));
        btnTambahJenisTindakan.setText("");
        btnTambahJenisTindakan.setToolTipText("Tambah Jenis Tindakan");
        btnTambahJenisTindakan.setBounds(20,255,80,23);
        btnTambahJenisTindakan.addActionListener((ActionEvent e) -> tabJenisTindakanPerjalanan.addRow(new Object[]{Jam.getSelectedItem()+":"+Menit.getSelectedItem(),""}));
        dlgKondisiPerjalanan.add(btnTambahJenisTindakan);
        
        javax.swing.JLabel judulB=new javax.swing.JLabel("B. THERAPI YANG DIBERIKAN");
        judulB.setFont(new java.awt.Font("Tahoma",java.awt.Font.BOLD,11));
        judulB.setBounds(20,285,220,23);
        dlgKondisiPerjalanan.add(judulB);
        tabTherapiPerjalanan=new DefaultTableModel(new Object[]{"No","Therapi","Jam"},0);
        tbTherapiPerjalanan=new javax.swing.JTable(tabTherapiPerjalanan);
        tbTherapiPerjalanan.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbTherapiPerjalanan.getColumnModel().getColumn(0).setMinWidth(30);
        tbTherapiPerjalanan.getColumnModel().getColumn(0).setMaxWidth(45);
        tbTherapiPerjalanan.getColumnModel().getColumn(0).setPreferredWidth(35);
        tbTherapiPerjalanan.getColumnModel().getColumn(1).setPreferredWidth(680);
        tbTherapiPerjalanan.getColumnModel().getColumn(2).setMinWidth(55);
        tbTherapiPerjalanan.getColumnModel().getColumn(2).setMaxWidth(70);
        tbTherapiPerjalanan.getColumnModel().getColumn(2).setPreferredWidth(60);
        javax.swing.JScrollPane spTherapi=new javax.swing.JScrollPane(tbTherapiPerjalanan);
        spTherapi.setBounds(20,310,790,140);
        dlgKondisiPerjalanan.add(spTherapi);
        widget.Button btnTambahTherapi=new widget.Button();
        btnTambahTherapi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png")));
        btnTambahTherapi.setText("");
        btnTambahTherapi.setToolTipText("Tambah Therapi");
        btnTambahTherapi.setBounds(20,455,80,23);
        btnTambahTherapi.addActionListener((ActionEvent e) -> tabTherapiPerjalanan.addRow(new Object[]{tabTherapiPerjalanan.getRowCount()+1,"",Jam.getSelectedItem()+":"+Menit.getSelectedItem()}));
        dlgKondisiPerjalanan.add(btnTambahTherapi);
        widget.Button btnTutupPopup=new widget.Button();
        btnTutupPopup.setText("Simpan/Tutup");
        btnTutupPopup.setBounds(700,485,110,23);
        btnTutupPopup.addActionListener((ActionEvent e) -> dlgKondisiPerjalanan.setVisible(false));
        dlgKondisiPerjalanan.add(btnTutupPopup);
        setBackgroundPutih((java.awt.Container)dlgKondisiPerjalanan.getContentPane());
        setAutoPukulKondisi(true);
    }

    private void isiJamKondisiPerjalananOtomatis(){
        Date now = Calendar.getInstance().getTime();
        String jam = String.format("%02d:%02d", now.getHours(), now.getMinutes());
        KondisiPukul.setText(jam);
    }

    private void isiJamObservasiTerakhirOtomatis(){
        Date now = Calendar.getInstance().getTime();
        String jam = String.format("%02d:%02d", now.getHours(), now.getMinutes());
        ObservasiTerakhir.setText(jam);
    }

    private void setAutoObservasiTerakhir(boolean aktif){
        if(ObservasiTerakhir==null){
            return;
        }
        ObservasiTerakhir.setEditable(!aktif);
        if(aktif){
            isiJamObservasiTerakhirOtomatis();
            mulaiTimerObservasiTerakhir();
        }else{
            hentikanTimerObservasiTerakhir();
        }
    }

    private void mulaiTimerObservasiTerakhir(){
        if(timerObservasiTerakhir==null){
            timerObservasiTerakhir=new Timer(1000, (ActionEvent e) -> {
                if(chkObservasiOtomatis!=null && chkObservasiOtomatis.isSelected()){
                    isiJamObservasiTerakhirOtomatis();
                }
            });
        }
        if(!timerObservasiTerakhir.isRunning()){
            timerObservasiTerakhir.start();
        }
    }

    private void hentikanTimerObservasiTerakhir(){
        if(timerObservasiTerakhir!=null && timerObservasiTerakhir.isRunning()){
            timerObservasiTerakhir.stop();
        }
    }

    private void setAutoPukulKondisi(boolean aktif){
        KondisiPukul.setEditable(true);
        if(aktif){
            isiJamKondisiPerjalananOtomatis();
        }
    }

    private void mulaiTimerPukulKondisi(){
        if(timerPukulKondisi==null){
            timerPukulKondisi=new Timer(1000, (ActionEvent e) -> {
                if(chkPukulOtomatis!=null && chkPukulOtomatis.isSelected() && dlgKondisiPerjalanan!=null && dlgKondisiPerjalanan.isVisible()){
                    isiJamKondisiPerjalananOtomatis();
                }
            });
        }
        if(!timerPukulKondisi.isRunning()){
            timerPukulKondisi.start();
        }
    }

    private void hentikanTimerPukulKondisi(){
        if(timerPukulKondisi!=null && timerPukulKondisi.isRunning()){
            timerPukulKondisi.stop();
        }
    }
    
    private String serializeDiagnosaMedis(){
        StringBuilder sb=new StringBuilder();
        for(int r=0;r<tabDiagnosaMedis.getRowCount();r++){
            String d=tabDiagnosaMedis.getValueAt(r,0)==null?"":tabDiagnosaMedis.getValueAt(r,0).toString().replace("|","/");
            String e=tabDiagnosaMedis.getValueAt(r,1)==null?"Tidak":tabDiagnosaMedis.getValueAt(r,1).toString();
            if(d.trim().isEmpty()&&e.trim().isEmpty()){continue;}
            if(sb.length()>0){sb.append("\n");}
            sb.append(d).append("|").append(e);
        }
        return sb.toString();
    }
    
    private void deserializeDiagnosaMedis(String data){
        tabDiagnosaMedis.setRowCount(0);
        if(data==null||data.trim().isEmpty()){
            tabDiagnosaMedis.addRow(new Object[]{"","Tidak"});
            return;
        }
        String[] rows=data.split("\\n");
        for(String row:rows){
            String[] p=row.split("\\|",-1);
            tabDiagnosaMedis.addRow(new Object[]{p.length>0?p[0]:"",p.length>1?p[1]:"Tidak"});
        }
    }
    
    private String serializeMasalahKeperawatan(){
        StringBuilder sb=new StringBuilder();
        for(int r=0;r<tabMasalahKeperawatan.getRowCount();r++){
            String d=tabMasalahKeperawatan.getValueAt(r,0)==null?"":tabMasalahKeperawatan.getValueAt(r,0).toString();
            if(d.trim().isEmpty()){continue;}
            if(sb.length()>0){sb.append("\n");}
            sb.append(d.replace("|","/"));
        }
        return sb.toString();
    }
    
    private void deserializeMasalahKeperawatan(String data){
        tabMasalahKeperawatan.setRowCount(0);
        if(data==null||data.trim().isEmpty()){
            tabMasalahKeperawatan.addRow(new Object[]{""});
            return;
        }
        String[] rows=data.split("\\n");
        for(String row:rows){
            tabMasalahKeperawatan.addRow(new Object[]{row});
        }
    }
    
    private String serializePerjalanan(){
        StringBuilder sb=new StringBuilder();
        sb.append("PUKUL=").append(KondisiPukul.getText()).append(";");
        sb.append("TD=").append(KondisiTd.getText()).append(";");
        sb.append("NADI=").append(KondisiNadi.getText()).append(";");
        sb.append("RR=").append(KondisiRr.getText()).append(";");
        sb.append("SUHU=").append(KondisiSuhu.getText()).append("\n");
        for(int i=0;i<tabJenisTindakanPerjalanan.getRowCount();i++){
            sb.append("A|").append(tabJenisTindakanPerjalanan.getValueAt(i,0)).append("|").append(tabJenisTindakanPerjalanan.getValueAt(i,1)).append("\n");
        }
        for(int i=0;i<tabTherapiPerjalanan.getRowCount();i++){
            sb.append("B|").append(tabTherapiPerjalanan.getValueAt(i,0)).append("|").append(tabTherapiPerjalanan.getValueAt(i,1)).append("|").append(tabTherapiPerjalanan.getValueAt(i,2)).append("\n");
        }
        return sb.toString();
    }
    
    private void deserializePerjalanan(String data){
        KondisiPukul.setText("");KondisiTd.setText("");KondisiNadi.setText("");KondisiRr.setText("");KondisiSuhu.setText("");
        tabJenisTindakanPerjalanan.setRowCount(0);
        tabTherapiPerjalanan.setRowCount(0);
        if(data==null||data.trim().isEmpty()){return;}
        String[] lines=data.split("\\n");
        for(String line:lines){
            if(line.startsWith("PUKUL=")){
                String[] p=line.split(";");
                for(String kv:p){
                    if(kv.startsWith("PUKUL=")){KondisiPukul.setText(kv.substring(6));}
                    if(kv.startsWith("TD=")){KondisiTd.setText(kv.substring(3));}
                    if(kv.startsWith("NADI=")){KondisiNadi.setText(kv.substring(5));}
                    if(kv.startsWith("RR=")){KondisiRr.setText(kv.substring(3));}
                    if(kv.startsWith("SUHU=")){KondisiSuhu.setText(kv.substring(5));}
                }
            }else if(line.startsWith("A|")){
                String[] p=line.split("\\|",-1);
                tabJenisTindakanPerjalanan.addRow(new Object[]{p.length>1?p[1]:"",p.length>2?p[2]:""});
            }else if(line.startsWith("B|")){
                String[] p=line.split("\\|",-1);
                tabTherapiPerjalanan.addRow(new Object[]{p.length>1?p[1]:"",p.length>2?p[2]:"",p.length>3?p[3]:""});
            }
        }
    }
    
    private void simpanDataLanjutanRujukan(){
        try{
            ps=koneksi.prepareStatement(
                    "update rujukan_pasien_keluar_rumah_sakit set ruang=?,rs_tujuan=?,nama_penerima=?,jabatan_penerima=?,diagnosa_medis=?,masalah_keperawatan=?,riwayat_kesehatan_keterangan=?,riwayat_alergi=?,nama_obat_alergi=?,"+
                    "informasi_terkini=?,precaution_contact=?,precaution_airbone=?,precaution_droplet=?,observasi_terakhir=?,kesadaran_cm=?,kesadaran_apatis=?,"+
                    "kesadaran_somnolen=?,kesadaran_delirium=?,gcs_emv=?,pupil_kanan=?,pupil_kiri=?,td_pengkajian=?,nadi_pengkajian=?,rr_pengkajian=?,suhu_pengkajian=?,"+
                    "skala_nyeri=?,diet_oral=?,diet_ngt=?,diet_ngt_keterangan=?,batasan_cairan_cc=?,diet_khusus=?,diet_khusus_keterangan=?,eliminasi=?,bab=?,bak=?,"+
                    "tanggal_pemasangan_kateter=?,mobilisasi_jalan=?,mobilisasi_tirah_baring=?,mobilisasi_duduk=?,transfer_mandiri=?,transfer_dibantu_sebagian=?,transfer_dibantu_penuh=?,"+
                    "alat_bantu_tongkat=?,alat_bantu_gigi_palsu=?,alat_bantu_kacamata=?,alat_bantu_dengar=?,luka_dekubitus=?,luka_kondisi=?,luka_lokasi=?,luka_ukuran=?,"+
                    "pemasangan_infus=?,jenis_infus=?,kondisi_perjalanan=? where no_rawat=?");
            int c=1;
            ps.setString(c++,RuangPerujuk.getText());
            ps.setString(c++,RsTujuan.getText());
            ps.setString(c++,NamaPenerima.getText());
            ps.setString(c++,JabatanPenerima.getText());
            ps.setString(c++,serializeDiagnosaMedis());
            ps.setString(c++,serializeMasalahKeperawatan());
            ps.setString(c++,RiwayatKesehatanCatatan.getText());
            ps.setString(c++,cmbRiwayatAlergi.getSelectedItem()==null?"Tidak":cmbRiwayatAlergi.getSelectedItem().toString());
            ps.setString(c++,NamaObatAlergi.getText());
            ps.setString(c++,InformasiTerkiniKondisiPasien.getText());
            ps.setString(c++,chkPrecautionContact.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkPrecautionAirbone.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkPrecautionDroplet.isSelected()?"Ya":"Tidak");
            ps.setString(c++,ObservasiTerakhir.getText());
            ps.setString(c++,chkKesadaranCM.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkKesadaranApatis.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkKesadaranSomnolen.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkKesadaranDelirium.isSelected()?"Ya":"Tidak");
            ps.setString(c++,GcsEmv.getText());
            ps.setString(c++,PupilKanan.getText());
            ps.setString(c++,PupilKiri.getText());
            ps.setString(c++,TdPengkajian.getText());
            ps.setString(c++,NadiPengkajian.getText());
            ps.setString(c++,RrPengkajian.getText());
            ps.setString(c++,SuhuPengkajian.getText());
            ps.setString(c++,SkalaNyeriPengkajian.getText());
            ps.setString(c++,chkDietOral.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkDietNGT.isSelected()?"Ya":"Tidak");
            ps.setString(c++,DietNGTKeterangan.getText());
            ps.setString(c++,BatasanCairan.getText());
            ps.setString(c++,chkDietKhusus.isSelected()?"Ya":"Tidak");
            ps.setString(c++,DietKhususKeterangan.getText());
            ps.setString(c++,Eliminasi.getText());
            ps.setString(c++,cmbBAB.getSelectedItem()==null?"":cmbBAB.getSelectedItem().toString());
            ps.setString(c++,cmbBAK.getSelectedItem()==null?"":cmbBAK.getSelectedItem().toString());
            ps.setString(c++,Valid.SetTgl(TanggalPemasanganKateter.getSelectedItem()+"")+" "+TanggalPemasanganKateter.getSelectedItem().toString().substring(11,19));
            ps.setString(c++,chkMobilisasiJalan.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkMobilisasiTirahBaring.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkMobilisasiDuduk.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkTransferMandiri.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkTransferDibantuSebagian.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkTransferDibantuPenuh.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkAlatBantuTongkat.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkAlatBantuGigiPalsu.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkAlatBantuKacamata.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkAlatBantuDengar.isSelected()?"Ya":"Tidak");
            ps.setString(c++,chkLukaYa.isSelected()?"Ya":"Tidak");
            ps.setString(c++,LukaKondisi.getText());
            ps.setString(c++,LukaLokasi.getText());
            ps.setString(c++,LukaUkuran.getText());
            ps.setString(c++,Valid.SetTgl(PemasanganInfusTanggalJam.getSelectedItem()+"")+" "+PemasanganInfusTanggalJam.getSelectedItem().toString().substring(11,19));
            ps.setString(c++,JenisInfus.getText());
            ps.setString(c++,serializePerjalanan());
            ps.setString(c++,TNoRw.getText());
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println("Notif simpan data lanjutan : "+e);
        }finally{
            try{
                if(ps!=null){ps.close();}
            }catch(Exception e){
                System.out.println("Notif : "+e);
            }
        }
    }
    
    private void loadDataLanjutanRujukan(){
        try{
            ps=koneksi.prepareStatement(
                    "select ruang,rs_tujuan,nama_penerima,jabatan_penerima,diagnosa_medis,masalah_keperawatan,riwayat_kesehatan_keterangan,riwayat_alergi,nama_obat_alergi,informasi_terkini,precaution_contact,precaution_airbone,precaution_droplet,"+
                    "observasi_terakhir,kesadaran_cm,kesadaran_apatis,kesadaran_somnolen,kesadaran_delirium,gcs_emv,pupil_kanan,pupil_kiri,td_pengkajian,nadi_pengkajian,rr_pengkajian,suhu_pengkajian,"+
                    "skala_nyeri,diet_oral,diet_ngt,diet_ngt_keterangan,batasan_cairan_cc,diet_khusus,diet_khusus_keterangan,eliminasi,bab,bak,tanggal_pemasangan_kateter,mobilisasi_jalan,mobilisasi_tirah_baring,mobilisasi_duduk,"+
                    "transfer_mandiri,transfer_dibantu_sebagian,transfer_dibantu_penuh,alat_bantu_tongkat,alat_bantu_gigi_palsu,alat_bantu_kacamata,alat_bantu_dengar,luka_dekubitus,luka_kondisi,luka_lokasi,luka_ukuran,pemasangan_infus,jenis_infus,kondisi_perjalanan "+
                    "from rujukan_pasien_keluar_rumah_sakit where no_rawat=?");
            ps.setString(1,TNoRw.getText());
            rs=ps.executeQuery();
            if(rs.next()){
                RuangPerujuk.setText(rs.getString("ruang"));
                RsTujuan.setText(rs.getString("rs_tujuan"));
                NamaPenerima.setText(rs.getString("nama_penerima"));
                JabatanPenerima.setText(rs.getString("jabatan_penerima"));
                deserializeDiagnosaMedis(rs.getString("diagnosa_medis"));
                deserializeMasalahKeperawatan(rs.getString("masalah_keperawatan"));
                RiwayatKesehatanCatatan.setText(rs.getString("riwayat_kesehatan_keterangan"));
                cmbRiwayatAlergi.setSelectedItem(rs.getString("riwayat_alergi"));
                NamaObatAlergi.setText(rs.getString("nama_obat_alergi"));
                InformasiTerkiniKondisiPasien.setText(rs.getString("informasi_terkini"));
                chkPrecautionContact.setSelected("Ya".equalsIgnoreCase(rs.getString("precaution_contact")));
                chkPrecautionAirbone.setSelected("Ya".equalsIgnoreCase(rs.getString("precaution_airbone")));
                chkPrecautionDroplet.setSelected("Ya".equalsIgnoreCase(rs.getString("precaution_droplet")));
                String observasiTersimpan=rs.getString("observasi_terakhir");
                ObservasiTerakhir.setText(observasiTersimpan);
                if(chkObservasiOtomatis!=null){
                    boolean otomatis=observasiTersimpan==null || observasiTersimpan.trim().isEmpty();
                    chkObservasiOtomatis.setSelected(otomatis);
                    setAutoObservasiTerakhir(otomatis);
                }
                chkKesadaranCM.setSelected("Ya".equalsIgnoreCase(rs.getString("kesadaran_cm")));
                chkKesadaranApatis.setSelected("Ya".equalsIgnoreCase(rs.getString("kesadaran_apatis")));
                chkKesadaranSomnolen.setSelected("Ya".equalsIgnoreCase(rs.getString("kesadaran_somnolen")));
                chkKesadaranDelirium.setSelected("Ya".equalsIgnoreCase(rs.getString("kesadaran_delirium")));
                GcsEmv.setText(rs.getString("gcs_emv"));
                PupilKanan.setText(rs.getString("pupil_kanan"));
                PupilKiri.setText(rs.getString("pupil_kiri"));
                TdPengkajian.setText(rs.getString("td_pengkajian"));
                NadiPengkajian.setText(rs.getString("nadi_pengkajian"));
                RrPengkajian.setText(rs.getString("rr_pengkajian"));
                SuhuPengkajian.setText(rs.getString("suhu_pengkajian"));
                SkalaNyeriPengkajian.setText(rs.getString("skala_nyeri"));
                chkDietOral.setSelected("Ya".equalsIgnoreCase(rs.getString("diet_oral")));
                chkDietNGT.setSelected("Ya".equalsIgnoreCase(rs.getString("diet_ngt")));
                DietNGTKeterangan.setText(rs.getString("diet_ngt_keterangan"));
                BatasanCairan.setText(rs.getString("batasan_cairan_cc"));
                chkDietKhusus.setSelected("Ya".equalsIgnoreCase(rs.getString("diet_khusus")));
                DietKhususKeterangan.setText(rs.getString("diet_khusus_keterangan"));
                Eliminasi.setText(rs.getString("eliminasi"));
                cmbBAB.setSelectedItem(rs.getString("bab"));
                cmbBAK.setSelectedItem(rs.getString("bak"));
                if(rs.getString("tanggal_pemasangan_kateter")!=null&&!rs.getString("tanggal_pemasangan_kateter").isEmpty()){
                    Valid.SetTgl(TanggalPemasanganKateter, rs.getString("tanggal_pemasangan_kateter"));
                }
                chkMobilisasiJalan.setSelected("Ya".equalsIgnoreCase(rs.getString("mobilisasi_jalan")));
                chkMobilisasiTirahBaring.setSelected("Ya".equalsIgnoreCase(rs.getString("mobilisasi_tirah_baring")));
                chkMobilisasiDuduk.setSelected("Ya".equalsIgnoreCase(rs.getString("mobilisasi_duduk")));
                chkTransferMandiri.setSelected("Ya".equalsIgnoreCase(rs.getString("transfer_mandiri")));
                chkTransferDibantuSebagian.setSelected("Ya".equalsIgnoreCase(rs.getString("transfer_dibantu_sebagian")));
                chkTransferDibantuPenuh.setSelected("Ya".equalsIgnoreCase(rs.getString("transfer_dibantu_penuh")));
                chkAlatBantuTongkat.setSelected("Ya".equalsIgnoreCase(rs.getString("alat_bantu_tongkat")));
                chkAlatBantuGigiPalsu.setSelected("Ya".equalsIgnoreCase(rs.getString("alat_bantu_gigi_palsu")));
                chkAlatBantuKacamata.setSelected("Ya".equalsIgnoreCase(rs.getString("alat_bantu_kacamata")));
                chkAlatBantuDengar.setSelected("Ya".equalsIgnoreCase(rs.getString("alat_bantu_dengar")));
                chkLukaYa.setSelected("Ya".equalsIgnoreCase(rs.getString("luka_dekubitus")));
                chkLukaTidak.setSelected(!chkLukaYa.isSelected());
                setLukaFieldsEnabled(chkLukaYa.isSelected());
                LukaKondisi.setText(rs.getString("luka_kondisi"));
                LukaLokasi.setText(rs.getString("luka_lokasi"));
                LukaUkuran.setText(rs.getString("luka_ukuran"));
                if(rs.getString("pemasangan_infus")!=null&&!rs.getString("pemasangan_infus").isEmpty()){
                    Valid.SetTgl(PemasanganInfusTanggalJam, rs.getString("pemasangan_infus"));
                }
                JenisInfus.setText(rs.getString("jenis_infus"));
                deserializePerjalanan(rs.getString("kondisi_perjalanan"));
            }
        }catch(Exception e){
            System.out.println("Notif load data lanjutan : "+e);
        }finally{
            try{
                if(rs!=null){rs.close();}
                if(ps!=null){ps.close();}
            }catch(Exception e){
                System.out.println("Notif : "+e);
            }
        }
    }
    
    private void isRawat() {
         try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                    "bahasa_pasien.nama_bahasa,pasien.pnd,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.kd_dokter,dokter.nm_dokter "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "left join dokter on reg_periksa.kd_dokter=dokter.kd_dokter "+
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
                    KdDPJP.setText(rs.getString("kd_dokter"));
                    NmDPJP.setText(rs.getString("nm_dokter"));
                    RuangPerujuk.setText(Sequel.cariIsi(
                        "select poliklinik.nm_poli from reg_periksa inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli where reg_periksa.no_rawat=?",
                        TNoRw.getText()
                    ));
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
        if(Sequel.mengedittf("rujukan_pasien_keluar_rumah_sakit","no_rawat=?","no_rawat=?,tanggal=?,nip=?,bicara=?,keterangan_bicara=?,bahasa_sehari=?,perlu_penerjemah=?,"+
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
            "Tidak","",
            "","Tidak","Tidak","Tidak","Tidak",
            "Tidak","Tidak","Tidak","Tidak",
            "Tidak","Tidak","Tidak",
            "","",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            simpanDataLanjutanRujukan();
            tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
            tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
            tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
            tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
            tbObat.setValueAt(JK.getText().substring(0,1),tbObat.getSelectedRow(),4);
            tbObat.setValueAt(Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),tbObat.getSelectedRow(),5);
            tbObat.setValueAt(NIP.getText(),tbObat.getSelectedRow(),6);
            tbObat.setValueAt(NamaPetugas.getText(),tbObat.getSelectedRow(),7);
            tbObat.setValueAt(KdDPJP.getText(),tbObat.getSelectedRow(),8);
            tbObat.setValueAt(NmDPJP.getText(),tbObat.getSelectedRow(),9);
            tbObat.setValueAt(RuangPerujuk.getText(),tbObat.getSelectedRow(),10);
            tbObat.setValueAt(RsTujuan.getText(),tbObat.getSelectedRow(),11);
            tbObat.setValueAt(NamaPenerima.getText(),tbObat.getSelectedRow(),12);
            tbObat.setValueAt(ringkasDiagnosaUntukTabel(serializeDiagnosaMedis()),tbObat.getSelectedRow(),13);
            tbObat.setValueAt(ringkasMasalahUntukTabel(serializeMasalahKeperawatan()),tbObat.getSelectedRow(),14);
            tbObat.setValueAt(ringkasPerjalananUntukTabel(serializePerjalanan()),tbObat.getSelectedRow(),15);
            emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from rujukan_pasien_keluar_rumah_sakit where no_rawat=?",1,new String[]{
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
        if(Sequel.queryu2tf(
            "insert into rujukan_pasien_keluar_rumah_sakit("+
            "no_rawat,tanggal,nip,bicara,keterangan_bicara,bahasa_sehari,perlu_penerjemah,"+
            "keterangan_penerjemah,bahasa_isyarat,cara_belajar,hambatan_belajar,keterangan_hambatan_belajar,kemampuan_belajar,keterangan_kemampuan_belajar,"+
            "penyakitnya_merupakan,keterangan_penyakitnya_merupakan,keputusan_memilih_layanan,keterangan_keputusan_memilih_layanan,keyakinan_terhadap_terapi,"+
            "keterangan_keyakinan_terhadap_terapi,aspek_keyakinan_dipertimbangkan,keterangan_aspek_keyakinan_dipertimbangkan,kesediaan_menerima_informasi,"+
            "topik_edukasi_penyakit,topik_edukasi_rencana_tindakan,topik_edukasi_pengobatan,topik_edukasi_hasil_layanan,edukator,kebutuhan_edukasi,"+
            "metode_individual,metode_kelompok,metode_demonstrasi,metode_diskusi_tanya_jawab,"+
            "media_leaflet,media_auditif,media_visual,media_audiovisual,hasil_verifikasi_mengerti,hasil_verifikasi_re_edukasi,hasil_verifikasi_re_demonstrasi,hambatan,intervensi_hambatan"+
            ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
            42,new String[]{
            TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
            NIP.getText(),"Normal","","","Tidak",
            "","Tidak","Menulis","Tidak Ada",
            "","Mampu Menerima Informasi","",
            "Ujian/Cobaan","","Sendiri",
            "","Pasrah","",
            "Tidak","","Tidak",
            "Tidak","Tidak","Tidak",
            "Tidak","",
            "","Tidak","Tidak","Tidak","Tidak",
            "Tidak","Tidak","Tidak","Tidak",
            "Tidak","Tidak","Tidak",
            "",""
        })==true){
            simpanDataLanjutanRujukan();
            tabMode.addRow(new Object[]{
                TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),JK.getText().substring(0,1),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                NIP.getText(),NamaPetugas.getText(),KdDPJP.getText(),NmDPJP.getText(),
                RuangPerujuk.getText(),RsTujuan.getText(),NamaPenerima.getText(),
                ringkasDiagnosaUntukTabel(serializeDiagnosaMedis()),
                ringkasMasalahUntukTabel(serializeMasalahKeperawatan()),
                ringkasPerjalananUntukTabel(serializePerjalanan())
            });
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        } 
    }

    private String getEdukatorTerpilih(){
        return Edukator.getSelectedItem()==null ? "" : Edukator.getSelectedItem().toString();
    }
    
}

