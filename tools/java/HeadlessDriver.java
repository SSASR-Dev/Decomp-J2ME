import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.util.List;
import javax.imageio.ImageIO;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;

/**
 * Runs a MIDlet JAR in FreeJ2ME-Plus without any window and drives it from a script.
 *
 *   java -Djava.awt.headless=true -cp freej2me_plus.jar:<this> HeadlessDriver jar width height script outDir
 *
 * Script lines:  wait <ms> | key <name> [holdMs] | tap x y [holdMs] | drag x1 y1 x2 y2 [steps] | shot <name>
 * Key names: Return Up Down Left Right SoftLeft SoftRight 0-9 Star Hash (MIDP key codes).
 * Screenshots are the LCD front buffer as PNG (no window decorations, independent of the desktop).
 */
public class HeadlessDriver {
    static int code(String n) {
        switch (n) {
            case "Return": return -5;
            case "Up": return -1;
            case "Down": return -2;
            case "Left": return -3;
            case "Right": return -4;
            case "SoftLeft": return -6;
            case "SoftRight": return -7;
            case "Star": return 42;
            case "Hash": return 35;
            default:
                if (n.length() == 1 && n.charAt(0) >= '0' && n.charAt(0) <= '9') return n.charAt(0);
                throw new IllegalArgumentException("unknown key " + n);
        }
    }

    public static void main(String[] a) throws Exception {
        String jar = new File(a[0]).getAbsoluteFile().toURI().toString().replace("file:/", "file:///");
        int w = Integer.parseInt(a[1]), h = Integer.parseInt(a[2]);
        List<String> script = Files.readAllLines(new File(a[3]).toPath());
        File out = new File(a[4]);
        out.mkdirs();

        MobilePlatform.isLibretro = true;   // required: without it the loader exits at once
        Mobile.renderLCDMask = false;
        MobilePlatform platform = new MobilePlatform(w, h);
        Mobile.setPlatform(platform, new Runnable() { public void run() { } });
        platform.setPainter(new Runnable() { public void run() { } });
        if (!platform.load(jar)) {
            System.err.println("cannot load " + jar);
            System.exit(2);
        }
        platform.runJar();

        for (String line : script) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] p = line.split("\\s+");
            switch (p[0]) {
                case "wait":
                    Thread.sleep(Long.parseLong(p[1]));
                    break;
                case "key": {
                    int c = code(p[1]);
                    MobilePlatform.keyPressed(c);
                    Thread.sleep(p.length > 2 ? Long.parseLong(p[2]) : 150);
                    MobilePlatform.keyReleased(c);
                    Thread.sleep(300);
                    break;
                }
                case "tap": {            // tap x y [holdMs]
                    int x = Integer.parseInt(p[1]), y = Integer.parseInt(p[2]);
                    MobilePlatform.pointerPressed(x, y);
                    Thread.sleep(p.length > 3 ? Long.parseLong(p[3]) : 120);
                    MobilePlatform.pointerReleased(x, y);
                    Thread.sleep(300);
                    break;
                }
                case "drag": {           // drag x1 y1 x2 y2 [steps]
                    int x1 = Integer.parseInt(p[1]), y1 = Integer.parseInt(p[2]);
                    int x2 = Integer.parseInt(p[3]), y2 = Integer.parseInt(p[4]);
                    int steps = p.length > 5 ? Integer.parseInt(p[5]) : 10;
                    MobilePlatform.pointerPressed(x1, y1);
                    for (int i = 1; i <= steps; i++) {
                        Thread.sleep(40);
                        MobilePlatform.pointerDragged(x1 + (x2 - x1) * i / steps, y1 + (y2 - y1) * i / steps);
                    }
                    MobilePlatform.pointerReleased(x2, y2);
                    Thread.sleep(300);
                    break;
                }
                case "shot": {
                    int[] px = platform.getLcdFrontbuffer().getDataBuffer();   // 0xAARRGGBB
                    BufferedImage copy = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
                    copy.setRGB(0, 0, w, h, px, 0, w);
                    ImageIO.write(copy, "png", new File(out, p[1] + ".png"));
                    break;
                }
                default:
                    throw new IllegalArgumentException("bad script line: " + line);
            }
        }
        System.exit(0);
    }
}
