//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class KamusApp extends JFrame {
    private final HashMap<String, String[]> kamus = new HashMap();
    private JComboBox<String> comboSumber;
    private JComboBox<String> comboTarget;
    private JTextArea areaInput;
    private JTextArea areaOutput;
    private boolean isSwapping = false;
    private final Color BG_UTAMA = new Color(0, 0, 0);
    private final Color BG_KARTU = new Color(28, 28, 30);
    private final Color BG_TOMBOL_SWAP = new Color(44, 44, 46);
    private final Color AKSEN_CYAN = new Color(48, 176, 199);
    private final Color TEKS_PUTIH = new Color(242, 242, 247);
    private final Color TEKS_ABU = new Color(142, 142, 147);
    private final Color GARIS_PEMISAH = new Color(56, 56, 58);

    public KamusApp() {
        this.inisialisasiDataKamus();
        this.setupUI();
    }

    private void setupUI() {
        this.setTitle("Terjemahkan");
        this.setSize(420, 560);
        this.setDefaultCloseOperation(3);
        this.setLocationRelativeTo((Component)null);
        this.getContentPane().setBackground(this.BG_UTAMA);
        this.setLayout(new BorderLayout());
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(this.BG_UTAMA);
        mainPanel.setLayout(new BoxLayout(mainPanel, 1));
        mainPanel.setBorder(new EmptyBorder(24, 20, 24, 20));
        JLabel lblJudul = new JLabel("Terjemahkan");
        lblJudul.setFont(new Font("SansSerif", 1, 32));
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setAlignmentX(0.0F);
        mainPanel.add(lblJudul);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));
        RoundedPanel cardPanel = new RoundedPanel(24, this.BG_KARTU);
        cardPanel.setLayout(new BoxLayout(cardPanel, 1));
        cardPanel.setBorder(new EmptyBorder(18, 20, 22, 20));
        cardPanel.setAlignmentX(0.0F);
        String[] pilihanBahasa = new String[]{"Indonesia", "Inggris", "Tionghoa (Mandarin, Sederhana)"};
        this.comboSumber = this.buatDropdown(pilihanBahasa, this.TEKS_PUTIH);
        this.comboSumber.setSelectedIndex(0);
        cardPanel.add(this.comboSumber);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        this.areaInput = this.buatTextArea("Masukkan teks", this.TEKS_PUTIH);
        cardPanel.add(this.areaInput);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        JPanel dividerPanel = new JPanel(new GridBagLayout());
        dividerPanel.setOpaque(false);
        dividerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        dividerPanel.setAlignmentX(0.0F);
        JSeparator sepKiri = new JSeparator();
        sepKiri.setForeground(this.GARIS_PEMISAH);
        sepKiri.setBackground(this.GARIS_PEMISAH);
        JSeparator sepKanan = new JSeparator();
        sepKanan.setForeground(this.GARIS_PEMISAH);
        sepKanan.setBackground(this.GARIS_PEMISAH);
        JButton btnSwap = this.buatTombolSwap();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = 2;
        gbc.weightx = (double)1.0F;
        dividerPanel.add(sepKiri, gbc);
        gbc.fill = 0;
        gbc.weightx = (double)0.0F;
        gbc.insets = new Insets(0, 10, 0, 10);
        dividerPanel.add(btnSwap, gbc);
        gbc.fill = 2;
        gbc.weightx = (double)1.0F;
        gbc.insets = new Insets(0, 0, 0, 0);
        dividerPanel.add(sepKanan, gbc);
        cardPanel.add(dividerPanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        this.comboTarget = this.buatDropdown(pilihanBahasa, this.AKSEN_CYAN);
        this.comboTarget.setSelectedIndex(2);
        cardPanel.add(this.comboTarget);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        this.areaOutput = this.buatTextArea("输入文本", this.AKSEN_CYAN);
        this.areaOutput.setEditable(false);
        cardPanel.add(this.areaOutput);
        mainPanel.add(cardPanel);
        this.add(mainPanel, "Center");
        this.pasangListeners(btnSwap);
    }

    private JComboBox<String> buatDropdown(String[] items, Color warnaTeks) {
        JComboBox<String> combo = new JComboBox(items);
        combo.setFont(new Font("SansSerif", 1, 14));
        combo.setForeground(warnaTeks);
        combo.setBackground(this.BG_KARTU);
        combo.setBorder(BorderFactory.createEmptyBorder());
        combo.setFocusable(false);
        combo.setMaximumSize(new Dimension(300, 30));
        combo.setAlignmentX(0.0F);
        return combo;
    }

    private JTextArea buatTextArea(final String placeholder, final Color warnaTeks) {
        final JTextArea area = new JTextArea(3, 20);
        area.setFont(new Font("Microsoft YaHei", 1, 24));
        area.setBackground(this.BG_KARTU);
        area.setForeground(this.TEKS_ABU);
        area.setCaretColor(this.AKSEN_CYAN);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setText(placeholder);
        area.setAlignmentX(0.0F);
        area.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (area.getText().equals(placeholder) && area.isEditable()) {
                    area.setText("");
                    area.setForeground(warnaTeks);
                }

            }

            public void focusLost(FocusEvent e) {
                if (area.getText().trim().isEmpty() && area.isEditable()) {
                    area.setForeground(KamusApp.this.TEKS_ABU);
                    area.setText(placeholder);
                }

            }
        });
        return area;
    }

    private JButton buatTombolSwap() {
        JButton btn = new JButton("⇅") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(this.getModel().isRollover() ? new Color(60, 60, 64) : KamusApp.this.BG_TOMBOL_SWAP);
                g2.fillOval(0, 0, this.getWidth(), this.getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setPreferredSize(new Dimension(40, 40));
        btn.setFont(new Font("SansSerif", 1, 18));
        btn.setForeground(this.AKSEN_CYAN);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(12));
        return btn;
    }

    private void pasangListeners(JButton btnSwap) {
        this.areaInput.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                KamusApp.this.prosesTerjemahan();
            }

            public void removeUpdate(DocumentEvent e) {
                KamusApp.this.prosesTerjemahan();
            }

            public void changedUpdate(DocumentEvent e) {
                KamusApp.this.prosesTerjemahan();
            }
        });
        this.comboSumber.addActionListener((e) -> this.prosesTerjemahan());
        this.comboTarget.addActionListener((e) -> {
            this.updatePlaceholderOutput();
            this.prosesTerjemahan();
        });
        btnSwap.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                KamusApp.this.isSwapping = true;
                int idxSumber = KamusApp.this.comboSumber.getSelectedIndex();
                int idxTarget = KamusApp.this.comboTarget.getSelectedIndex();
                KamusApp.this.comboSumber.setSelectedIndex(idxTarget);
                KamusApp.this.comboTarget.setSelectedIndex(idxSumber);
                String teksInput = KamusApp.this.areaInput.getText();
                String teksOutput = KamusApp.this.areaOutput.getText();
                if (!teksInput.equals("Masukkan teks") && !teksOutput.equals("输入文本") && !teksOutput.equals("Enter text") && !teksOutput.equals("Kata tidak ditemukan")) {
                    String bersih = teksOutput.contains(" (") ? teksOutput.split(" \\(")[0] : teksOutput;
                    KamusApp.this.areaInput.setForeground(KamusApp.this.TEKS_PUTIH);
                    KamusApp.this.areaInput.setText(bersih);
                } else {
                    KamusApp.this.updatePlaceholderOutput();
                }

                KamusApp.this.isSwapping = false;
                KamusApp.this.prosesTerjemahan();
            }
        });
    }

    private void updatePlaceholderOutput() {
        int targetIdx = this.comboTarget.getSelectedIndex();
        String placeholder = targetIdx == 2 ? "输入文本" : (targetIdx == 1 ? "Enter text" : "Masukkan teks");
        if (this.areaInput.getText().trim().isEmpty() || this.areaInput.getText().equals("Masukkan teks")) {
            this.areaOutput.setForeground(new Color(48, 176, 199, 110));
            this.areaOutput.setText(placeholder);
        }

    }

    private void prosesTerjemahan() {
        if (!this.isSwapping) {
            String teks = this.areaInput.getText().trim().toLowerCase();
            if (!teks.isEmpty() && !teks.equals("masukkan teks")) {
                int idxTarget = this.comboTarget.getSelectedIndex();
                if (this.kamus.containsKey(teks)) {
                    String[] data = (String[])this.kamus.get(teks);
                    this.areaOutput.setForeground(this.AKSEN_CYAN);
                    this.areaOutput.setText(data[idxTarget]);
                } else {
                    this.areaOutput.setForeground(this.TEKS_ABU);
                    this.areaOutput.setText("Kata tidak ditemukan");
                }

            } else {
                this.updatePlaceholderOutput();
            }
        }
    }

    private void tambahKata(String id, String en, String zhHanzi, String pinyin) {
        String zhLengkap = zhHanzi + " (" + pinyin + ")";
        String[] entry = new String[]{id, en, zhLengkap};
        this.kamus.put(id.toLowerCase(), entry);
        this.kamus.put(en.toLowerCase(), entry);
        this.kamus.put(zhHanzi.toLowerCase(), entry);
    }

    private void inisialisasiDataKamus() {
        this.tambahKata("Saya", "I", "我", "wǒ");
        this.tambahKata("Kamu", "You", "你", "nǐ");
        this.tambahKata("Dia", "He", "他", "tā");
        this.tambahKata("Kami", "We", "我们", "wǒmen");
        this.tambahKata("Mereka", "They", "他们", "tāmen");
        this.tambahKata("Halo", "Hello", "你好", "nǐ hǎo");
        this.tambahKata("Terima kasih", "Thank you", "谢谢", "xièxie");
        this.tambahKata("Sama-sama", "You are welcome", "不客气", "bù kèqi");
        this.tambahKata("Maaf", "Sorry", "对不起", "duìbuqǐ");
        this.tambahKata("Tolong", "Please", "请", "qǐng");
        this.tambahKata("Ya", "Yes", "是", "shì");
        this.tambahKata("Tidak", "No", "不是", "bù shì");
        this.tambahKata("Selamat pagi", "Good morning", "早上好", "zǎoshang hǎo");
        this.tambahKata("Selamat malam", "Good night", "晚安", "wǎn'ān");
        this.tambahKata("Sampai jumpa", "Goodbye", "再见", "zàijiàn");
        this.tambahKata("Makan", "Eat", "吃", "chī");
        this.tambahKata("Minum", "Drink", "喝", "hē");
        this.tambahKata("Tidur", "Sleep", "睡觉", "shuìjiào");
        this.tambahKata("Pergi", "Go", "去", "qù");
        this.tambahKata("Datang", "Come", "来", "lái");
        this.tambahKata("Melihat", "See", "看", "kàn");
        this.tambahKata("Mendengar", "Hear", "听", "tīng");
        this.tambahKata("Berbicara", "Speak", "说", "shuō");
        this.tambahKata("Membaca", "Read", "读", "dú");
        this.tambahKata("Menulis", "Write", "写", "xiě");
        this.tambahKata("Belajar", "Study", "学习", "xuéxí");
        this.tambahKata("Bekerja", "Work", "工作", "gōngzuò");
        this.tambahKata("Membeli", "Buy", "买", "mǎi");
        this.tambahKata("Menjual", "Sell", "卖", "mài");
        this.tambahKata("Memberi", "Give", "给", "gěi");
        this.tambahKata("Mengambil", "Take", "拿", "ná");
        this.tambahKata("Membuka", "Open", "开", "kāi");
        this.tambahKata("Menutup", "Close", "关", "guān");
        this.tambahKata("Berjalan", "Walk", "走", "zǒu");
        this.tambahKata("Berlari", "Run", "跑", "pǎo");
        this.tambahKata("Duduk", "Sit", "坐", "zuò");
        this.tambahKata("Berdiri", "Stand", "站", "zhàn");
        this.tambahKata("Tahu", "Know", "知道", "zhīdào");
        this.tambahKata("Suka", "Like", "喜欢", "xǐhuan");
        this.tambahKata("Cinta", "Love", "爱", "ài");
        this.tambahKata("Air", "Water", "水", "shuǐ");
        this.tambahKata("Nasi", "Rice", "米饭", "mǐfàn");
        this.tambahKata("Roti", "Bread", "面包", "miànbāo");
        this.tambahKata("Kopi", "Coffee", "咖啡", "kāfēi");
        this.tambahKata("Teh", "Tea", "茶", "chá");
        this.tambahKata("Buku", "Book", "书", "shū");
        this.tambahKata("Pena", "Pen", "笔", "bǐ");
        this.tambahKata("Meja", "Table", "桌子", "zhuōzi");
        this.tambahKata("Kursi", "Chair", "椅子", "yǐzi");
        this.tambahKata("Pintu", "Door", "门", "mén");
        this.tambahKata("Jendela", "Window", "窗户", "chuānghu");
        this.tambahKata("Rumah", "House", "家", "jiā");
        this.tambahKata("Sekolah", "School", "学校", "xuéxiào");
        this.tambahKata("Kantor", "Office", "办公室", "bàngōngshì");
        this.tambahKata("Rumah sakit", "Hospital", "医院", "yīyuàn");
        this.tambahKata("Toko", "Shop", "商店", "shāngdiàn");
        this.tambahKata("Jalan", "Road", "路", "lù");
        this.tambahKata("Mobil", "Car", "汽车", "qìchē");
        this.tambahKata("Uang", "Money", "钱", "qián");
        this.tambahKata("Telepon", "Phone", "电话", "diànhuà");
        this.tambahKata("Komputer", "Computer", "电脑", "diànnǎo");
        this.tambahKata("Baju", "Clothes", "衣服", "yīfu");
        this.tambahKata("Sepatu", "Shoes", "鞋子", "xiézi");
        this.tambahKata("Orang", "Person", "人", "rén");
        this.tambahKata("Teman", "Friend", "朋友", "péngyou");
        this.tambahKata("Keluarga", "Family", "家人", "jiārén");
        this.tambahKata("Ayah", "Father", "爸爸", "bàba");
        this.tambahKata("Ibu", "Mother", "妈妈", "māma");
        this.tambahKata("Guru", "Teacher", "老师", "lǎoshī");
        this.tambahKata("Siswa", "Student", "学生", "xuésheng");
        this.tambahKata("Besar", "Big", "大", "dà");
        this.tambahKata("Kecil", "Small", "小", "xiǎo");
        this.tambahKata("Panjang", "Long", "长", "cháng");
        this.tambahKata("Pendek", "Short", "短", "duǎn");
        this.tambahKata("Tinggi", "Tall", "高", "gāo");
        this.tambahKata("Baik", "Good", "好", "hǎo");
        this.tambahKata("Buruk", "Bad", "坏", "huài");
        this.tambahKata("Baru", "New", "新", "xīn");
        this.tambahKata("Lama", "Old", "旧", "jiù");
        this.tambahKata("Panas", "Hot", "热", "rè");
        this.tambahKata("Dingin", "Cold", "冷", "lěng");
        this.tambahKata("Cepat", "Fast", "快", "kuài");
        this.tambahKata("Lambat", "Slow", "慢", "màn");
        this.tambahKata("Mahal", "Expensive", "贵", "guì");
        this.tambahKata("Murah", "Cheap", "便宜", "piányi");
        this.tambahKata("Cantik", "Beautiful", "漂亮", "piàoliang");
        this.tambahKata("Senang", "Happy", "高兴", "gāoxìng");
        this.tambahKata("Sedih", "Sad", "难过", "nánguò");
        this.tambahKata("Lapar", "Hungry", "饿", "è");
        this.tambahKata("Haus", "Thirsty", "渴", "kě");
        this.tambahKata("Hari ini", "Today", "今天", "jīntiān");
        this.tambahKata("Besok", "Tomorrow", "明天", "míngtiān");
        this.tambahKata("Kemarin", "Yesterday", "昨天", "zuótiān");
        this.tambahKata("Sekarang", "Now", "现在", "xiànzài");
        this.tambahKata("Pagi", "Morning", "早上", "zǎoshang");
        this.tambahKata("Siang", "Afternoon", "下午", "xiàwǔ");
        this.tambahKata("Malam", "Night", "晚上", "wǎnshang");
        this.tambahKata("Hari", "Day", "天", "tiān");
        this.tambahKata("Bulan", "Month", "月", "yuè");
        this.tambahKata("Tahun", "Year", "年", "nián");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> (new KamusApp()).setVisible(true));
    }

    static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bgColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            this.setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D)g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(this.bgColor);
            g2.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), this.radius, this.radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
