import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
public class T {
    static int h(Image i) { if (i == null) return 0; int w = i.getWidth(), hh = i.getHeight(); int[] px = new int[w * hh]; i.getRGB(px, 0, w, 0, 0, w, hh); int r = 17; for (int k = 0; k < px.length; k++) r = r * 31 + px[k]; return r; }
    static void p(String s) { System.err.println(s); }
    public static void setColor(Graphics g, int c) { p("setColor " + Integer.toHexString(c)); g.setColor(c); }
    public static void fillRect(Graphics g, int a, int b, int c, int d) { p("fillRect " + a + " " + b + " " + c + " " + d); g.fillRect(a, b, c, d); }
    public static void drawRect(Graphics g, int a, int b, int c, int d) { p("drawRect " + a + " " + b + " " + c + " " + d); g.drawRect(a, b, c, d); }
    public static void drawLine(Graphics g, int a, int b, int c, int d) { p("drawLine " + a + " " + b + " " + c + " " + d); g.drawLine(a, b, c, d); }
    public static void fillTriangle(Graphics g, int a, int b, int c, int d, int e, int f) { p("fillTriangle " + a + " " + b + " " + c + " " + d + " " + e + " " + f); g.fillTriangle(a, b, c, d, e, f); }
    public static void drawArc(Graphics g, int a, int b, int c, int d, int e, int f) { p("drawArc " + a + " " + b + " " + c + " " + d + " " + e + " " + f); g.drawArc(a, b, c, d, e, f); }
    public static void fillArc(Graphics g, int a, int b, int c, int d, int e, int f) { p("fillArc " + a + " " + b + " " + c + " " + d + " " + e + " " + f); g.fillArc(a, b, c, d, e, f); }
    public static void drawImage(Graphics g, Image i, int x, int y, int a) { p("drawImage " + (i == null ? 0 : i.getWidth()) + "x" + (i == null ? 0 : i.getHeight()) + " h" + h(i) + " @" + x + "," + y + " a" + a); g.drawImage(i, x, y, a); }
    public static void drawRegion(Graphics g, Image i, int a, int b, int c, int d, int e, int f, int h, int k) { p("drawRegion h" + h(i) + " " + a + " " + b + " " + c + " " + d + " t" + e + " @" + f + "," + h + " a" + k); g.drawRegion(i, a, b, c, d, e, f, h, k); }
    public static void drawRGB(Graphics g, int[] a, int o, int s, int x, int y, int w, int h, boolean al) { p("drawRGB " + o + " " + s + " @" + x + "," + y + " " + w + "x" + h + " " + al); g.drawRGB(a, o, s, x, y, w, h, al); }
}
