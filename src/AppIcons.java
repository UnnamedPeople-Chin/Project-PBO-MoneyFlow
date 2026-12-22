import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.*;

/** Ikon antarmuka yang digambar dengan Java 2D, jadi tajam di semua ukuran dan skala layar. */
public class AppIcons {

    /** Ikon garis di grid 20x20. */
    public static Icon line(String name, int size, Color color) {
        return new Vector(size) {
            void draw(Graphics2D g) {
                g.scale(size / 20.0, size / 20.0);
                g.setColor(color);
                g.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                drawLine(g, name);
            }
        };
    }

    /** Lingkaran berisi inisial nama. */
    public static Icon avatar(String name, int size, Color color) {
        String[] words = name.trim().split("\\s+");
        String initials = words[0].substring(0, 1) + (words.length > 1 ? words[1].substring(0, 1) : "");
        return new Vector(size) {
            void draw(Graphics2D g) {
                g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 38));
                g.fill(new Ellipse2D.Double(0, 0, size, size));
                g.setColor(color);
                g.setFont(new Font("Segoe UI", Font.BOLD, Math.round(size * 0.36f)));
                FontMetrics fm = g.getFontMetrics();
                g.drawString(initials, (size - fm.stringWidth(initials)) / 2f, (size - fm.getHeight()) / 2f + fm.getAscent());
            }
        };
    }

    private static void drawLine(Graphics2D g, String name) {
        switch (name) {
            case "dashboard":
                g.draw(round(3, 3, 5.6, 7.6, 1.4)); g.draw(round(11.4, 3, 5.6, 4.4, 1.4));
                g.draw(round(11.4, 10.2, 5.6, 6.8, 1.4)); g.draw(round(3, 13.4, 5.6, 3.6, 1.4));
                break;
            case "transaksi":
                g.draw(path(6.5, 16.5, 6.5, 3.5)); g.draw(path(3.2, 6.8, 6.5, 3.5, 9.8, 6.8));
                g.draw(path(13.5, 3.5, 13.5, 16.5)); g.draw(path(10.2, 13.2, 13.5, 16.5, 16.8, 13.2));
                break;
            case "kategori": {
                Path2D tag = path(3.2, 3.2, 9.8, 3.2, 17, 10.4, 10.4, 17, 3.2, 9.8);
                tag.closePath();
                g.draw(tag);
                g.fill(dot(6.9, 6.9, 1.25));
                break;
            }
            case "laporan":
                g.draw(round(3.6, 2.6, 12.8, 14.8, 2));
                g.draw(path(7, 13.8, 7, 11)); g.draw(path(10, 13.8, 10, 6.4)); g.draw(path(13, 13.8, 13, 9));
                break;
            case "about":
                g.draw(dot(10, 10, 7.2));
                g.draw(path(10, 9.4, 10, 13.6));
                g.fill(dot(10, 6.5, 1.05));
                break;
            case "kalender":
                g.draw(round(3, 4.2, 14, 13, 2));
                g.draw(path(3, 8.4, 17, 8.4)); g.draw(path(6.8, 2.6, 6.8, 5.6)); g.draw(path(13.2, 2.6, 13.2, 5.6));
                break;
            case "gembok":
                g.draw(round(4, 8.8, 12, 8.4, 2));
                g.draw(new Arc2D.Double(6.4, 2.8, 7.2, 7.2, 0, 180, Arc2D.OPEN));
                g.draw(path(6.4, 6.4, 6.4, 8.8)); g.draw(path(13.6, 6.4, 13.6, 8.8));
                g.draw(path(10, 12.2, 10, 13.8));
                break;
            case "buku": {
                Path2D p = new Path2D.Double();
                p.moveTo(10, 5.4); p.curveTo(8, 3.8, 5.4, 3.6, 2.8, 3.8); p.lineTo(2.8, 14.8);
                p.curveTo(5.4, 14.6, 8, 14.8, 10, 16.4); p.curveTo(12, 14.8, 14.6, 14.6, 17.2, 14.8);
                p.lineTo(17.2, 3.8); p.curveTo(14.6, 3.6, 12, 3.8, 10, 5.4); p.lineTo(10, 16.4);
                g.draw(p);
                break;
            }
            case "orang":
                g.draw(dot(10, 6.6, 3.4));
                g.draw(new Arc2D.Double(3.6, 12, 12.8, 11, 8, 164, Arc2D.OPEN));
                break;
            case "kode":
                g.draw(path(6, 6, 2.4, 10, 6, 14)); g.draw(path(14, 6, 17.6, 10, 14, 14)); g.draw(path(11.4, 4.4, 8.6, 15.6));
                break;
            default: // pin
                g.rotate(Math.toRadians(35), 10, 10);
                g.draw(path(7, 2.8, 13, 2.8)); g.draw(path(10, 12.4, 10, 17.4));
                Path2D pin = path(7.8, 2.8, 7.8, 7.4, 5.4, 10.4, 5.4, 12.4, 14.6, 12.4, 14.6, 10.4, 12.2, 7.4, 12.2, 2.8);
                g.draw(pin);
        }
    }

    private static Shape round(double x, double y, double w, double h, double r) {
        return new RoundRectangle2D.Double(x, y, w, h, r * 2, r * 2);
    }

    private static Shape dot(double cx, double cy, double r) {
        return new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2);
    }

    private static Path2D path(double... xy) {
        Path2D p = new Path2D.Double();
        p.moveTo(xy[0], xy[1]);
        for (int i = 2; i < xy.length; i += 2) p.lineTo(xy[i], xy[i + 1]);
        return p;
    }

    private abstract static class Vector implements Icon {
        private final int size;
        Vector(int size) { this.size = size; }
        abstract void draw(Graphics2D g);
        public int getIconWidth()  { return size; }
        public int getIconHeight() { return size; }
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g2.translate(x, y);
            draw(g2);
            g2.dispose();
        }
    }
}
