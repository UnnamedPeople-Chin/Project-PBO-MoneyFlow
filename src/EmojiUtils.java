import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.*;
import java.util.*;

/**
 * Ikon emoji berwarna (Twemoji). Gambar di folder emojis/ dibaca langsung, yang belum
 * ada diunduh di latar belakang. Selama menunggu, atau kalau gagal, tampil ikon pin.
 */
public class EmojiUtils {
    public static final String DEFAULT_EMOJI = "\uD83D\uDCCC"; // 📌

    private static final Path CACHE_DIR = Paths.get("emojis");
    private static final Map<String, Source> sources = new HashMap<>();

    /** Satu gambar emoji yang dipakai bersama oleh semua ukuran dan komponen. */
    private static class Source {
        BufferedImage image; // null = pakai ikon pin
        final Set<Component> waiting = Collections.newSetFromMap(new WeakHashMap<>());
    }

    private static class EmojiIcon extends ImageIcon {
        private final Source source;
        private final int size;
        private BufferedImage scaled;
        private BufferedImage scaledFrom;

        EmojiIcon(Source source, int size) {
            this.source = source;
            this.size = size;
        }

        @Override public int getIconWidth()  { return size; }
        @Override public int getIconHeight() { return size; }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            if (source.image == null) {
                AppIcons.line("pin", size, new Color(115, 72, 195)).paintIcon(c, g, x, y);
                return;
            }
            // Perkecil sesuai skala layar supaya tetap tajam di 125%, 150%, dan 200%
            AffineTransform tx = ((Graphics2D) g).getTransform();
            int px = Math.max(1, (int) Math.round(size * Math.hypot(tx.getScaleX(), tx.getShearY())));
            if (scaled == null || scaled.getWidth() != px || scaledFrom != source.image) {
                scaled = resize(source.image, px);
                scaledFrom = source.image;
            }
            g.drawImage(scaled, x, y, size, size, null);
        }
    }

    public static ImageIcon getIcon(String emoji, int size) {
        return getIcon(emoji, size, null);
    }

    /** Dipanggil dari EDT. repaintTarget digambar ulang begitu unduhannya selesai. */
    public static ImageIcon getIcon(String emoji, int size, Component repaintTarget) {
        String hex = getHex(isEmoji(emoji) ? emoji.trim() : DEFAULT_EMOJI);
        Source source = sources.get(hex);
        if (source == null) {
            source = new Source();
            sources.put(hex, source);
            source.image = read(CACHE_DIR.resolve(hex + ".png"));
            if (source.image == null) download(hex, source);
        }
        if (source.image == null && repaintTarget != null) source.waiting.add(repaintTarget);
        return new EmojiIcon(source, size);
    }

    /** Emoji di awal keterangan ("🍔 Makanan - ..."), atau "" kalau diawali kata biasa. */
    public static String leadingEmoji(String text) {
        if (text == null) return "";
        int space = text.indexOf(' ');
        String first = space > 0 ? text.substring(0, space) : "";
        return isEmoji(first) ? first : "";
    }

    /** Keterangan tanpa emoji di depannya. */
    public static String withoutEmoji(String text) {
        return text == null ? "" : text.substring(leadingEmoji(text).length()).trim();
    }

    public static boolean isEmoji(String s) {
        if (s == null || s.trim().isEmpty()) return false;
        int cp = s.trim().codePointAt(0);
        return cp >= 0x2190 && !Character.isLetterOrDigit(cp);
    }

    private static BufferedImage read(Path file) {
        try {
            return Files.exists(file) ? ImageIO.read(file.toFile()) : null;
        } catch (Exception e) {
            return null; // berkas rusak, unduh ulang
        }
    }

    private static void download(String hex, Source source) {
        Thread worker = new Thread(() -> {
            Path tmp = null;
            try {
                Files.createDirectories(CACHE_DIR);
                tmp = Files.createTempFile(CACHE_DIR, hex, ".tmp");
                URL url = new URL("https://cdn.jsdelivr.net/gh/twitter/twemoji@14.0.2/assets/72x72/" + hex + ".png");
                try (InputStream in = url.openStream()) {
                    Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
                }
                BufferedImage image = read(tmp);
                if (image == null) return;
                Files.move(tmp, CACHE_DIR.resolve(hex + ".png"), StandardCopyOption.REPLACE_EXISTING);
                SwingUtilities.invokeLater(() -> {
                    source.image = image;
                    for (Component c : source.waiting) c.repaint();
                    source.waiting.clear();
                });
            } catch (Exception e) {
                System.err.println("Gagal mengunduh emoji: " + hex);
            } finally {
                try { if (tmp != null) Files.deleteIfExists(tmp); } catch (Exception ignored) { }
            }
        });
        worker.setDaemon(true);
        worker.start();
    }

    /** Mengecil bertahap (maksimal setengah per langkah) supaya detail kecil tidak pecah. */
    private static BufferedImage resize(BufferedImage src, int px) {
        BufferedImage out = src;
        int w = src.getWidth();
        do {
            w = Math.max(px, w / 2);
            if (src.getWidth() < px) w = px;
            BufferedImage step = new BufferedImage(w, w, BufferedImage.TYPE_INT_ARGB_PRE);
            Graphics2D g = step.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(out, 0, 0, w, w, null);
            g.dispose();
            out = step;
        } while (w != px);
        return out;
    }

    private static String getHex(String emoji) {
        StringBuilder sb = new StringBuilder();
        emoji.codePoints().filter(cp -> cp != 0xFE0F).forEach(cp -> { // lewati variation selector
            if (sb.length() > 0) sb.append("-");
            sb.append(Integer.toHexString(cp));
        });
        return sb.toString();
    }
}
