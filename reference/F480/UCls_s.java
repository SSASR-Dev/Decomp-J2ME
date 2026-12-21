import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_s {
    private static int u_i_a = DeviceConfig.screenWidth;
    private static int u_i_b = DeviceConfig.screenHeight;
    static boolean u_z_a = true;
    private static int u_i_c = u_i_a;
    private static int u_i_d = u_i_b;
    static Image u_image_a;
    static Graphics u_graphics_a = (u_image_a = Image.createImage(u_i_c, u_i_d)).getGraphics();

    public static void um_a_172(Graphics g, Image image) {
        if (!u_z_a) {
            g.drawRegion(image, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            g.drawRegion(image, 0, 0, u_i_c, u_i_d, 5, 0, 0, 20);
        }
    }
}
