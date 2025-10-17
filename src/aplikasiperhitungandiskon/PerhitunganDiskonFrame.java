package aplikasiperhitungandiskon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class PerhitunganDiskonFrame extends JFrame {
    private JTextField tfHarga;
    private JComboBox<String> cbDiskon;
    private JSlider sliderDiskon;
    private JTextField tfKupon;
    private JLabel lblHasil, lblHemat;
    private DefaultListModel<String> historyModel;
    private JList<String> historyList;

    private Map<String, Integer> kuponMap = new HashMap<>();
    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    public PerhitunganDiskonFrame() {
       
        kuponMap.put("SAVE10", 10);
        kuponMap.put("DISC5", 5);
        kuponMap.put("HALF", 50);

       
        setTitle("Tugas 3 - Aplikasi Perhitungan Diskon");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bgColor = new Color(245, 248, 255);
        Font fontLabel = new Font("Segoe UI", Font.BOLD, 13);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(bgColor);
        main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(bgColor);
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Data"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Harga Asli (Rp):"), gbc);
        gbc.gridx = 1;
        tfHarga = new JTextField();
        inputPanel.add(tfHarga, gbc);

    
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Pilih Diskon (%):"), gbc);
        gbc.gridx = 1;
        cbDiskon = new JComboBox<>(new String[]{"0", "5", "10", "15", "20", "25", "30", "40", "50"});
        inputPanel.add(cbDiskon, gbc);

    
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Atau Geser Slider (%):"), gbc);
        gbc.gridx = 1;
        sliderDiskon = new JSlider(0, 100, 0);
        sliderDiskon.setMajorTickSpacing(10);
        sliderDiskon.setPaintTicks(true);
        sliderDiskon.setPaintLabels(true);
        inputPanel.add(sliderDiskon, gbc);

   
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Kode Kupon (opsional):"), gbc);
        gbc.gridx = 1;
        tfKupon = new JTextField();
        inputPanel.add(tfKupon, gbc);

      
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(bgColor);

   
        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        tombolPanel.setBackground(bgColor);
        JButton btnHitung = new JButton("Hitung");
        JButton btnReset = new JButton("Reset");
        JButton btnKeluar = new JButton("Keluar");

        btnHitung.setBackground(new Color(72, 191, 145));
        btnHitung.setForeground(Color.WHITE);
        btnReset.setBackground(new Color(230, 230, 230));
        btnKeluar.setBackground(new Color(255, 105, 97));

        tombolPanel.add(btnHitung);
        tombolPanel.add(btnReset);
        tombolPanel.add(btnKeluar);

   
        JPanel hasilPanel = new JPanel(new GridLayout(2, 1, 6, 6));
        hasilPanel.setBackground(bgColor);
        hasilPanel.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));

        lblHasil = new JLabel("Harga Akhir: -");
        lblHasil.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblHemat = new JLabel("Jumlah Penghematan: -");
        lblHemat.setFont(new Font("Segoe UI", Font.BOLD, 14));

        hasilPanel.add(lblHasil);
        hasilPanel.add(lblHemat);

        centerPanel.add(tombolPanel, BorderLayout.NORTH);
        centerPanel.add(hasilPanel, BorderLayout.CENTER);

  
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(bgColor);
        rightPanel.setBorder(BorderFactory.createTitledBorder("Riwayat Perhitungan"));

        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);
        rightPanel.add(new JScrollPane(historyList), BorderLayout.CENTER);

     
        JLabel lblIdentitas = new JLabel("M. Syahreza Bakhtiar - 2410010663", SwingConstants.CENTER);
        lblIdentitas.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblIdentitas.setForeground(Color.BLUE);

      
        main.add(inputPanel, BorderLayout.WEST);
        main.add(centerPanel, BorderLayout.CENTER);
        main.add(rightPanel, BorderLayout.EAST);
        main.add(lblIdentitas, BorderLayout.SOUTH);

        inputPanel.setPreferredSize(new Dimension(300, 230));
        rightPanel.setPreferredSize(new Dimension(280, 250));
        add(main);



    
        cbDiskon.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                try {
                    int val = Integer.parseInt((String) cbDiskon.getSelectedItem());
                    sliderDiskon.setValue(val);
                } catch (NumberFormatException ex) {}
            }
        });

    
        sliderDiskon.addChangeListener(e -> {
            int val = sliderDiskon.getValue();
            cbDiskon.setSelectedItem(String.valueOf(val));
        });


        btnHitung.addActionListener(e -> hitungDiskon());

   
        btnReset.addActionListener(e -> {
            tfHarga.setText("");
            cbDiskon.setSelectedItem("0");
            sliderDiskon.setValue(0);
            tfKupon.setText("");
            lblHasil.setText("Harga Akhir: -");
            lblHemat.setText("Jumlah Penghematan: -");
            historyModel.clear();
            tfHarga.requestFocus();
        });


        btnKeluar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

  
        tfHarga.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != '\b') {
                    e.consume();
                }
            }
        });
    }

    // ===== LOGIKA PERHITUNGAN DISKON =====
    private void hitungDiskon() {
        String hargaStr = tfHarga.getText().trim();
        if (hargaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan harga terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double harga = Double.parseDouble(hargaStr);
            int diskon = Integer.parseInt((String) cbDiskon.getSelectedItem());
            int sliderValue = sliderDiskon.getValue();
            if (sliderValue != 0) diskon = sliderValue;

            String kode = tfKupon.getText().trim().toUpperCase();
            int diskonKupon = kuponMap.getOrDefault(kode, 0);
            double totalPersen = Math.min(diskon + diskonKupon, 100);

            double penghematan = harga * (totalPersen / 100);
            double hargaAkhir = harga - penghematan;

            lblHasil.setText("Harga Akhir: Rp " + df.format(hargaAkhir));
            lblHemat.setText("Jumlah Penghematan: Rp " + df.format(penghematan) + " (" + (int)totalPersen + "%)");

     
            historyModel.add(0, String.format("Harga Rp %.2f | Diskon %d%% (+%d%% Kupon) → Rp %.2f",
                    harga, diskon, diskonKupon, hargaAkhir));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Input harga tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PerhitunganDiskonFrame().setVisible(true));
    }
}
