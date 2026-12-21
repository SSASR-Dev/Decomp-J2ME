import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_t {
    private static int u_i_a = DeviceConfig.screenWidth;
    private static int u_i_b = DeviceConfig.screenHeight;
    static boolean u_z_a = true;
    private static int u_i_c = u_i_a;
    private static int u_i_d = u_i_b;
    static Image u_image_a;
    static Graphics u_graphics_a = (u_image_a = Image.createImage(u_i_c, u_i_d)).getGraphics();

    public static void um_a_168(Graphics g, Image image) {
        if (!u_z_a) {
            g.drawRegion(image, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            int var2 = u_i_c >> 3;
            int var3 = u_i_d >> 3;

            for (int var4 = 0; var4 < 8; var4++) {
                for (int var5 = 0; var5 < 8; var5++) {
                    g.drawRegion(image, var4 * var2, var5 * var3, var2, var3, 5, u_i_d - var3 * (var5 + 1), var4 * var2, 20);
                }
            }
        }
    }
}
