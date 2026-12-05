import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class KamusMini extends JFrame {

    // Exception khusus untuk kata yang tidak ditemukan
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String message) {
            super(message);
        }
    }

    private final HashMap<String, String> kamus = new HashMap<>();

    private final JTextField inputField = new JTextField(20);
    private final JButton cariButton = new JButton("Cari");
    private final JLabel hasilLabel = new JLabel("Hasil akan tampil di sini", SwingConstants.CENTER);

    public KamusMini() {
        isiKamus();
        buatGUI();
    }

    // ===================== DATA KAMUS (>100 kata) =====================
    private void tambah(String inggris, String indonesia) {
        kamus.put(inggris.toLowerCase(), indonesia);
    }

    private void isiKamus() {
        // Sapaan
        tambah("hello", "halo");
        tambah("goodbye", "selamat tinggal");
        tambah("thank you", "terima kasih");
        tambah("please", "tolong");
        tambah("sorry", "maaf");
        tambah("yes", "ya");
        tambah("no", "tidak");

        // Alam
        tambah("water", "air");
        tambah("fire", "api");
        tambah("earth", "tanah");
        tambah("wind", "angin");
        tambah("sun", "matahari");
        tambah("moon", "bulan");
        tambah("star", "bintang");
        tambah("sky", "langit");
        tambah("sea", "laut");
        tambah("river", "sungai");
        tambah("mountain", "gunung");
        tambah("forest", "hutan");
        tambah("tree", "pohon");
        tambah("flower", "bunga");
        tambah("grass", "rumput");
        tambah("stone", "batu");
        tambah("rain", "hujan");
        tambah("snow", "salju");
        tambah("cloud", "awan");

        // Rumah & sekolah
        tambah("house", "rumah");
        tambah("door", "pintu");
        tambah("window", "jendela");
        tambah("table", "meja");
        tambah("chair", "kursi");
        tambah("bed", "tempat tidur");
        tambah("book", "buku");
        tambah("pen", "pena");
        tambah("paper", "kertas");
        tambah("school", "sekolah");
        tambah("teacher", "guru");
        tambah("student", "murid");

        // Orang
        tambah("friend", "teman");
        tambah("family", "keluarga");
        tambah("mother", "ibu");
        tambah("father", "ayah");
        tambah("brother", "saudara laki-laki");
        tambah("sister", "saudara perempuan");
        tambah("child", "anak");
        tambah("man", "pria");
        tambah("woman", "wanita");

        // Fantasi
        tambah("king", "raja");
        tambah("queen", "ratu");
        tambah("sword", "pedang");
        tambah("shield", "perisai");
        tambah("dragon", "naga");
        tambah("knight", "ksatria");
        tambah("castle", "kastil");
        tambah("magic", "sihir");
        tambah("wizard", "penyihir");
        tambah("hero", "pahlawan");
        tambah("enemy", "musuh");
        tambah("battle", "pertempuran");
        tambah("war", "perang");
        tambah("peace", "damai");

        // Perasaan
        tambah("love", "cinta");
        tambah("hate", "benci");
        tambah("happy", "bahagia");
        tambah("sad", "sedih");
        tambah("angry", "marah");
        tambah("fear", "takut");
        tambah("brave", "berani");

        // Sifat
        tambah("strong", "kuat");
        tambah("weak", "lemah");
        tambah("big", "besar");
        tambah("small", "kecil");
        tambah("long", "panjang");
        tambah("short", "pendek");
        tambah("hot", "panas");
        tambah("cold", "dingin");
        tambah("new", "baru");
        tambah("old", "tua");
        tambah("good", "baik");
        tambah("bad", "buruk");
        tambah("fast", "cepat");
        tambah("slow", "lambat");

        // Warna
        tambah("red", "merah");
        tambah("blue", "biru");
        tambah("green", "hijau");
        tambah("yellow", "kuning");
        tambah("black", "hitam");
        tambah("white", "putih");

        // Kata kerja
        tambah("eat", "makan");
        tambah("drink", "minum");
        tambah("sleep", "tidur");
        tambah("run", "lari");
        tambah("walk", "berjalan");
        tambah("read", "membaca");
        tambah("write", "menulis");
        tambah("speak", "berbicara");
        tambah("listen", "mendengarkan");
        tambah("see", "melihat");
        tambah("think", "berpikir");
        tambah("buy", "membeli");
        tambah("sell", "menjual");
        tambah("open", "membuka");
        tambah("close", "menutup");

        // Makanan
        tambah("rice", "nasi");
        tambah("bread", "roti");
        tambah("fish", "ikan");
        tambah("meat", "daging");
        tambah("fruit", "buah");
        tambah("apple", "apel");
        tambah("egg", "telur");
        tambah("milk", "susu");

        // Waktu & tempat
        tambah("day", "hari");
        tambah("night", "malam");
        tambah("morning", "pagi");
        tambah("time", "waktu");
        tambah("money", "uang");
        tambah("city", "kota");
        tambah("road", "jalan raya");
        tambah("car", "mobil");
        tambah("ship", "kapal");

        // Hewan & lainnya
        tambah("bird", "burung");
        tambah("dog", "anjing");
        tambah("cat", "kucing");
        tambah("horse", "kuda");
        tambah("computer", "komputer");
    }

    // ===================== LOGIKA PENCARIAN =====================
    private String cariArti(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata); // get(k)
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    private void prosesPencarian() {
        String kata = inputField.getText().trim().toLowerCase();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String arti = cariArti(kata);
            hasilLabel.setText(kata + "  →  " + arti);
            hasilLabel.setForeground(new Color(0, 120, 0));
        } catch (KataTidakDitemukanException e) {
            hasilLabel.setText("-");
            hasilLabel.setForeground(Color.RED);
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    // ===================== GUI =====================
    private void buatGUI() {
        setTitle("Kamus Mini (Inggris - Indonesia)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("Kamus Mini Inggris → Indonesia", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(judul, BorderLayout.NORTH);

        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("Kata:"));
        panelInput.add(inputField);
        panelInput.add(cariButton);

        hasilLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));

        JPanel tengah = new JPanel(new GridLayout(2, 1));
        tengah.add(panelInput);
        tengah.add(hasilLabel);
        add(tengah, BorderLayout.CENTER);

        JLabel info = new JLabel("Jumlah kosakata: " + kamus.size(), SwingConstants.CENTER);
        info.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(info, BorderLayout.SOUTH);

        // Klik tombol atau tekan Enter
        cariButton.addActionListener(e -> prosesPencarian());
        inputField.addActionListener(e -> prosesPencarian());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}