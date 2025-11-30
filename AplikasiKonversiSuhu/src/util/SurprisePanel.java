package util;

import javax.swing.*;
import java.awt.*;
import java.util.Random;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SurprisePanel extends JPanel {
    
    private final Random rand = new Random();
    private String teks;
    private Timer ambientTimer; // Mengganti stroboTimer
    
    // --- Warna Kalem (Skema Warna Bumi/Pastel) ---
    private final Color COLOR_CALM_START = new Color(173, 216, 230); // Light Blue
    private final Color COLOR_CALM_END = new Color(240, 248, 255); // Alice Blue
    private Color currentBackgroundColor = Color.BLACK;
    private final Color TEXT_COLOR = new Color(47, 79, 79); // Dark Slate Gray
    
    private float hue = 0.0f; // Untuk transisi warna menggunakan HSB
    private final int TIMER_DELAY = 100; // Interval lebih lambat (100ms)

    public SurprisePanel() {
        this.teks = "Tunggu data suhu...";
        setPreferredSize(new Dimension(1500, 600));
        setBackground(Color.BLACK);
        currentBackgroundColor = getBackground();
    }

    // Method untuk mengatur suhu dan menampilkan pesan yang sesuai
    public void setSuhu(double suhuCelcius) {
        if (suhuCelcius <= -50) {
            this.teks = "❄ SUHU NOL ABSOLUT! Hampir Mustahil! ❄";
        } else if (suhuCelcius <= -20) {
            this.teks = "❄ MEMBEKULAH! Hindari es batu! ❄";
        } else if (suhuCelcius <= 0) {
            this.teks = "❄ BRRR BRRR, DINGIN! Tetapi Tidak Kejam! ❄";
        } else if (suhuCelcius <= 10) {
            this.teks = "🌡 SUHU MASIH RENDAH, HATI-HATI! Mari lanjutkan! 🌡";
        } else if (suhuCelcius <= 25) {
            this.teks = "🌡 SUHU NORMAL! Mari lanjutkan! DEMI KEMULIAAN ! 🌡";
        } else if (suhuCelcius <= 35) {
            this.teks = "🔥 HANGAT! Stay cool! Menuju Tak Terbatas dan Melampauinya 🔥";
        } else if (suhuCelcius <= 60) {
            this.teks = "⚠️ PERHATIAN! Suhu Meningkat! ⚠️"; // Pesan lebih kalem
        } else if (suhuCelcius <= 100) {
            this.teks = "🚨 SUHU EKSTRIM! Waspada! 🚨"; // Pesan lebih kalem
        } else {
            this.teks = "🔥 SUHU TAK TERBENDUNG! 🔥"; // Pesan lebih kalem
        }
        
        // Mulai efek ambient setiap kali suhu diupdate
        startAmbientEffect();
    }

    private void startAmbientEffect() {
        if (ambientTimer != null && ambientTimer.isRunning()) {
            ambientTimer.stop();
        }
        
        // Atur warna awal untuk transisi
        hue = 0.0f; 
        
        ambientTimer = new Timer(TIMER_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Transisi warna HSB lambat
                hue += 0.005f; 
                if (hue > 1.0f) {
                    hue = 0.0f;
                }
                
                // Ciptakan warna yang lembut dan terus berubah
                currentBackgroundColor = Color.getHSBColor(hue, 0.2f, 0.9f); 
                setBackground(currentBackgroundColor);
                
                repaint();
            }
        });
        
        ambientTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        
        drawAmbientBackground(g2d); // Mengganti drawStroboEffects
        drawTextWithCalmEffects(g2d); // Mengganti drawTextWithEffects
    }
    
    private void drawAmbientBackground(Graphics2D g2d) {
        // Hapus efek bar dan lingkaran strobo
        // Biarkan background (currentBackgroundColor) yang melakukan transisi.
        
        // Tambahkan sedikit efek visual yang tenang (misalnya, gradasi halus)
        // Dapatkan warna yang sedikit lebih gelap dari warna latar belakang saat ini
        Color darkerColor = currentBackgroundColor.darker(); 
        
        // Buat gradasi vertikal dari warna saat ini ke warna yang lebih gelap
        GradientPaint gp = new GradientPaint(
            0, 0, currentBackgroundColor, 
            0, getHeight(), darkerColor);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
    
    private void drawTextWithCalmEffects(Graphics2D g2d) {
        // Font lebih kalem
        Font calmFont = new Font("SansSerif", Font.PLAIN, 28); 
        g2d.setFont(calmFont);
        
        Color textColor = TEXT_COLOR; // Warna teks yang tenang
        g2d.setColor(textColor);
        
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(teks);
        
        // Posisi teks di tengah
        int x = (getWidth() - textWidth) / 2;
        int y = getHeight() / 2 + fm.getAscent() / 2;
        
        // Shadow/Outline halus untuk teks
        g2d.setColor(currentBackgroundColor.darker().darker()); // Shadow
        g2d.drawString(teks, x + 2, y + 2);
        
        g2d.setColor(textColor); // Teks utama
        g2d.drawString(teks, x, y);
        
        // Hapus bingkai mencolok, ganti dengan garis tepi yang sangat halus atau hilangkan sama sekali
        // Tidak perlu bingkai mencolok, biarkan background yang berbicara.
    }
}