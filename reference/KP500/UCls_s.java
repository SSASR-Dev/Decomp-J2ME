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
    private static Image u_image_b;
    private static Graphics u_graphics_b = (u_image_b = Image.createImage(u_i_d / 4, u_i_c / 8)).getGraphics();

    public static void um_a_168(Graphics g, Image image) {
        if (!u_z_a) {
            g.drawRegion(image, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            int var2 = u_i_c / 8;
            int var3 = u_i_d / 4;

            for (int var4 = 0; var4 < 8; var4++) {
                for (int var5 = 0; var5 < 4; var5++) {
                    u_graphics_b.drawRegion(image, var2 * var4, var3 * var5, var2, var3, 5, 0, 0, 0);
                    RacingGame.u_graphics_a.drawImage(u_image_b, (3 - var5) * var3, var4 * var2, 0);
                }
            }
        }
    }
}
