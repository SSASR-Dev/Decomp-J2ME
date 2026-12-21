import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class InGamePromotion implements Runnable, CommandListener {
//#if DEV_S40V3A || DEV_V8
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_op_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aD = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_oq_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aD = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_S40V6C300
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_oq_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static String u_str_k;
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aD = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_KU990
    public static String k_str_a = "2.1";
    public static String k_str_b = "IGP-Signature=" + k_str_a;
    private static String k_str_d = "";
    private static int k_i_c = 0;
    public static String k_str_c;
    private static Font k_font_a;
    private static int k_i_d = 13568256;
    private static int k_i_e = 2;
    private static int k_i_f = 2;
    private static int k_i_g;
    private static int k_i_h;
    private static int k_i_i;
    private static int k_i_j = 0;
    private static boolean[] k_az_a = new boolean[1];
    private static int[] k_ai_a = new int[1];
    private static int k_i_k;
    public static int k_i_a = -1;
    public static int k_i_b = 8;
    private static int k_i_l;
    private static int k_i_m;
    private static int k_i_n;
    private static int k_i_o;
    private static int k_i_p;
    private static int k_i_q;
    private static int k_i_r;
    private static int k_i_s;
    private static int k_i_t;
    private static int k_i_u;
    private static int k_i_v;
    private static int k_i_w;
    private static int k_i_x;
    private static int k_i_y;
    private static int k_i_z;
    private static int k_i_A;
    private static int k_i_B;
    private static int k_i_C;
    private static int k_i_D;
    private static int k_i_E;
    private static int k_i_F;
    private static int k_i_G;
    private static int k_i_H;
    private static int k_i_I;
    private static int k_i_J = 14;
    private static int k_i_K;
    private static int[] k_ai_b;
    private static byte[][] k_aab_a;
    private static int k_i_L;
    private static byte[] k_ab_a;
    private static int k_i_M;
    private static int k_i_N = 0;
    private static int k_i_O = 1;
    private static int k_i_P = 2;
    private static int k_i_Q = 3;
    private static Image[] k_aimage_a;
    private static int k_i_R;
    private static int[] k_ai_c;
    private static int k_i_S;
    private static int k_i_T;
    private static boolean k_z_a;
    private static final String[] k_astr_b = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String k_str_e;
    private static boolean k_z_b;
    private static boolean k_z_c;
    public static String[] k_astr_a = new String[0];
    private static String[] k_astr_c;
    private static String[] k_astr_d;
    private static String[] k_astr_e;
    private static int k_i_U;
    private static int k_i_V;
    private static String[] k_astr_f;
    private static short[] k_as_a;
    private static int k_i_W;
    private static boolean k_z_d;
    private static boolean k_z_e;
    static MIDlet k_mIDlet_a;
    private static Canvas k_canvas_a;
    private static String k_str_f;
    private static boolean k_z_f = false;
    private static CommandListener k_commandListener_a = null;
    public static InGamePromotion k_ot_a = null;
    private static boolean k_z_g = false;
    private static String k_str_g = null;
    private static boolean k_z_h = false;
    private static boolean k_z_i = false;
    private static int k_i_X;
    private static int k_i_Y;
    private static int k_i_Z;
    private static int k_i_aa;
    private static int k_i_ab;
    private static int k_i_ac;
    private static Image[] k_aimage_b;
    private static Image[] k_aimage_c;
    private static Image k_image_a;
    private static Image k_image_b;
    private static Image k_image_c;
    private static Image k_image_d;
    private static Image k_image_e;
    private static Image k_image_f;
    private static Image k_image_g;
    private static Image k_image_h;
    private static Image k_image_i;
    private static Image k_image_j;
    private static Image[] k_aimage_d;
    private static Image k_image_k;
    private static Image k_image_l;
    private static Image[][] k_aaimage_a;
    private static String[][] k_aastr_a;
    private static int[][] k_aai_a;
    private static int[][] k_aai_b;
    private static int[] k_ai_d;
    private static int k_i_ad;
    private static int k_i_ae;
    private static int k_i_af;
    private static int k_i_ag;
    private static int k_i_ah;
    private static int k_i_ai;
    private static int k_i_aj;
    private static int k_i_ak;
    private static int k_i_al;
    private static int k_i_am;
    private static int k_i_an = -1;
    private static String[] k_astr_g;
    private static int[] k_ai_e;
    private static boolean[] k_az_b;
    private static int k_i_ao = 0;
    private static int k_i_ap;
    private static boolean k_z_j;
    private static byte k_b_a;
    private static byte k_b_b;
    private static boolean k_z_k;
    private static int k_i_aq;
    private static int k_i_ar;
    private static int k_i_as;
    private static int k_i_at;
    private static int k_i_au;
    private static int k_i_av;
    private static String k_str_h;
    private static String k_str_i;
    private static String k_str_j = "";
    private static int k_i_aw;
    private static int k_i_ax;
    private static int k_i_ay;
    private static int k_i_az;
    private static Command k_command_a;
    private static Command k_command_b;
    private static int k_i_aA = 0;
    private static boolean k_z_l = false;
    private static boolean k_z_m = false;
    private static int k_i_aB = -1;
    private static int k_i_aC = -1;
    private static int k_i_aD = -1;
    private static int k_i_aE = -1;
    private static int k_i_aF;
    private static int k_i_aG;
    private static int k_i_aH;
    private static Hashtable k_hashtable_a = new Hashtable();
    private static boolean k_z_n = false;
    private static int k_i_aI = 0;
    private static short[] k_as_b = new short[50];
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_X1
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_ot_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static int u_i_aD = -1;
    private static int u_i_aE = -1;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aI = 0;
    private static short[] u_as_b = new short[50];
//#elif CFG_screenHeight_304
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_or_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aD = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_KM900 || DEV_SGHI900
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_os_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static int u_i_aD = -1;
    private static int u_i_aE = -1;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aI = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_S8000
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_ou_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static int u_i_aD = -1;
    private static int u_i_aE = -1;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aI = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_F480 || DEV_KURARA || DEV_P100
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_or_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static int u_i_aD = -1;
    private static int u_i_aE = -1;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aI = 0;
    private static short[] u_as_b = new short[50];
//#elif DEV_Z140V || DEV_ZV10
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_oab_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aD = 0;
    private static short[] u_as_b = new short[50];
//#else
    public static String classVersion = "2.1";
    public static String signatureString = "IGP-Signature=" + classVersion;
    private static String dataFileVersion = "";
    private static int unusedInt = 0;
    public static String pendingUrl;
    private static Font loadingFont;
    private static int buttonFillColor = 13568256;
    private static int softKeyMarginLeft = 2;
    private static int softKeyMarginRight = 2;
    private static int topMargin;
    private static int buttonCenterYMiddle;
    private static int buttonCenterYBottom;
    private static int letterSpacing = 0;
    private static boolean[] maybeOperatorOnlyFlags = new boolean[1];
    private static int[] maybeOperatorOnlyEntryIds = new int[1];
    private static int releaseDataStepId;
    public static int negativeEntryIdCounter = -1;
    public static int lastEntryIdCounter = 8;
    private static int promoPageIndex;
    private static int whatsNewPageIndex;
    private static int bestSellersPageIndex;
    private static int operatorPageIndex;
    private static int landingPageIndex;
    private static int landingHeadingTextId;
    private static int landingBodyTextId;
    private static int defaultButtonTextId;
    private static int promoButtonTextId;
    private static int maybeWrappedTextIdU;
    private static int unusedTextIdV;
    private static int okCommandTextId;
    private static int backCommandTextId;
    private static int maybeWrappedTextIdY;
    private static int unusedTextIdZ;
    private static int unusedTextIdA;
    private static int unusedTextIdB;
    private static int confirmDialogTextId;
    private static int whatsNewFirstTextId;
    private static int whatsNewLastTextId;
    private static int bestSellersFirstTextId;
    private static int bestSellersLastTextId;
    private static int unusedTextIdH;
    private static int loadingTextId;
    private static int uiImageCount = 14;
    private static int dataEntryCount;
    private static int[] dataOffsets;
    private static byte[][] maybeCachedEntries;
    private static int readPosition;
    private static byte[] glyphTable;
    private static int fontLineHeight;
    private static int glyphFieldX = 0;
    private static int glyphFieldY = 1;
    private static int glyphFieldWidth = 2;
    private static int glyphFieldHeight = 3;
    private static Image[] fontImages;
    private static int fontColorIndex;
    private static int[] lineWidths;
    private static int textBlockHeight;
    private static int textBlockWidth;
    private static boolean measureOnly;
    private static final String[] LIST_URL_PROPERTY_KEYS = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String urlTemplate;
    private static boolean isRedirectTemplate;
    private static boolean hasUrlTemplate;
    public static String[] languageCodes = new String[0];
    private static String[] whatsNewKeys;
    private static String[] bestSellerKeys;
    private static String[] categoryKeys;
    private static int promoCount;
    private static int pageCount;
    private static String[] texts;
    private static short[] textOffsets;
    private static int arrowFlashTicks;
    private static boolean isLeftArrowFlashing;
    private static boolean isRightArrowFlashing;
    static MIDlet midlet;
    private static Canvas canvas;
    private static String maybePendingConfirmUrl;
    private static boolean useCommandSoftKeys = false;
    private static CommandListener hostCommandListener = null;
    public static InGamePromotion instance = null;
    private static boolean isActive = false;
    private static String unusedString = null;
    private static boolean isIgpAvailable = false;
    private static boolean maybeFinishOnDone = false;
    private static int state;
    private static int currentKey;
    private static int currentPage;
    private static int savedState;
    private static int loadStep;
    private static int loadStepCount;
    private static Image[] uiImages;
    private static Image[] pageImages;
    private static Image promoBadgeImage;
    private static Image operatorTextImage;
    private static Image overrideUiImage9;
    private static Image overrideUiImage8;
    private static Image overrideUiImage12;
    private static Image overrideUiImage13;
    private static Image overrideUiImage4;
    private static Image overrideUiImage6;
    private static Image overrideUiImage5;
    private static Image overrideUiImage7;
    private static Image[] unusedPromoImages;
    private static Image overrideUiImage10;
    private static Image backgroundImage;
    private static Image[][] listIcons;
    private static String[][] listUrls;
    private static int[][] listItemIndices;
    private static int[][] listItemTextIds;
    private static int[] listItemCounts;
    private static int currentList;
    private static int listItemCount;
    private static int visibleRowCount;
    private static int firstVisibleRow;
    private static int selectedItem;
    private static int selectedRow;
    private static int listX;
    private static int selectionY;
    private static int listWidth;
    private static int rowHeight;
    private static int availablePageCount = -1;
    private static String[] pageUrls;
    private static int[] pageKinds;
    private static boolean[] isPageAvailable;
    private static int promoLinkCounter = 0;
    private static int captionTextId;
    private static boolean hasButton;
    private static byte softKeyVisibleMask;
    private static byte unusedByte;
    private static boolean isListPage;
    private static int currentButtonTextId;
    private static int buttonWidth;
    private static int buttonHeight;
    private static int buttonX;
    private static int buttonY;
    private static int languageIndex;
    private static String promoText;
    private static String loadingMessage;
    private static String operatorUrl = "";
    private static int screenWidth;
    private static int screenHeight;
    private static int screenCenterX;
    private static int screenCenterY;
    private static Command okCommand;
    private static Command backCommand;
    private static int heldKey = 0;
    private static boolean unusedFlagL = false;
    private static boolean maybeIsFireReleased = false;
    private static int unusedIntB = -1;
    private static int unusedIntC = -1;
    private static Hashtable unusedTable = new Hashtable();
    private static boolean maybeIsHeadlessMode = false;
    private static int glyphRecordExtraBytes = 0;
    private static short[] lineBreakBuffer = new short[50];
//#endif

    private static boolean openDataTable() {
        releaseDataTable();

        try {
//#if CFG_skipNotifyDestroyedOnExit
            InputStream var0;
            u_ai_b = new int[u_i_K = (u_i_K = (var0 = openResource("/dataIGP")).read() & 0xFF) + ((var0.read() & 0xFF) << 8)];
//#elif DEV_KU990
            InputStream var0 = null;
            k_i_K = (var0 = openResource("/dataIGP")).read() & 0xFF;
            k_i_K = k_i_K + ((var0.read() & 0xFF) << 8);
            k_ai_b = new int[k_i_K];
//#else
            InputStream var0 = null;
            dataEntryCount = (var0 = openResource("/dataIGP")).read() & 0xFF;
            dataEntryCount = dataEntryCount + ((var0.read() & 0xFF) << 8);
            dataOffsets = new int[dataEntryCount];
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var1 = 0; var1 < u_i_K; var1++) {
                u_ai_b[var1] = var0.read() & 0xFF;
                u_ai_b[var1] = u_ai_b[var1] + ((var0.read() & 0xFF) << 8);
                u_ai_b[var1] = u_ai_b[var1] + ((var0.read() & 0xFF) << 16);
                u_ai_b[var1] = u_ai_b[var1] + ((var0.read() & 0xFF) << 24);
//#elif DEV_KU990
            for (int var1 = 0; var1 < k_i_K; var1++) {
                k_ai_b[var1] = var0.read() & 0xFF;
                k_ai_b[var1] = k_ai_b[var1] + ((var0.read() & 0xFF) << 8);
                k_ai_b[var1] = k_ai_b[var1] + ((var0.read() & 0xFF) << 16);
                k_ai_b[var1] = k_ai_b[var1] + ((var0.read() & 0xFF) << 24);
//#else
            for (int var1 = 0; var1 < dataEntryCount; var1++) {
                dataOffsets[var1] = var0.read() & 0xFF;
                dataOffsets[var1] = dataOffsets[var1] + ((var0.read() & 0xFF) << 8);
                dataOffsets[var1] = dataOffsets[var1] + ((var0.read() & 0xFF) << 16);
                dataOffsets[var1] = dataOffsets[var1] + ((var0.read() & 0xFF) << 24);
//#endif
            }

            var0.close();
            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    private static void releaseDataTable() {
//#if CFG_skipNotifyDestroyedOnExit
        u_ai_b = null;
        u_aab_a = null;
        u_i_K = 0;
//#elif DEV_KU990
        k_ai_b = null;
        k_aab_a = (byte[][])null;
        k_i_K = 0;
//#else
        dataOffsets = null;
        maybeCachedEntries = (byte[][])null;
        dataEntryCount = 0;
//#endif
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
        if (var0 >= 0 && var0 < u_i_K - 1) {
//#elif DEV_KU990
        if (var0 >= 0 && var0 < k_i_K - 1) {
//#else
        if (var0 >= 0 && var0 < dataEntryCount - 1) {
//#endif
            int var1;
//#if CFG_skipNotifyDestroyedOnExit
            if ((var1 = u_ai_b[var0 + 1] - u_ai_b[var0]) == 0) {
//#elif DEV_KU990
            if ((var1 = k_ai_b[var0 + 1] - k_ai_b[var0]) == 0) {
//#else
            if ((var1 = dataOffsets[var0 + 1] - dataOffsets[var0]) == 0) {
//#endif
                return null;
//#if CFG_skipNotifyDestroyedOnExit
//#elif DEV_KU990
            }

            if (k_aab_a != null) {
                return k_aab_a[var0];
//#else
            }

            if (maybeCachedEntries != null) {
                return maybeCachedEntries[var0];
//#endif
            }

            byte[] var2 = null;

            try {
//#if CFG_skipNotifyDestroyedOnExit
                InputStream var3;
                (var3 = openResource("/dataIGP")).skip(2 + 4 * u_i_K + u_ai_b[var0]);
                var0 = (var2 = new byte[var1]).length;
//#elif DEV_KU990
                InputStream var3 = null;
                (var3 = openResource("/dataIGP")).skip(2 + 4 * k_i_K + k_ai_b[var0]);
                int var4 = (var2 = new byte[var1]).length;
//#else
                InputStream var3 = null;
                (var3 = openResource("/dataIGP")).skip(2 + 4 * dataEntryCount + dataOffsets[var0]);
                int var4 = (var2 = new byte[var1]).length;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                while (var0 > 0) {
                    var0 -= var3.read(var2);
//#else
                while (var4 > 0) {
                    var4 -= var3.read(var2);
//#endif
                }

                var3.close();
//#if CFG_skipNotifyDestroyedOnExit
            } catch (Exception var4) {
//#else
            } catch (Exception var5) {
//#endif
            }

            return var2;
        } else {
            return null;
        }
    }

    private static int readU16(byte[] var0) {
//#if CFG_skipNotifyDestroyedOnExit
        return (var0[u_i_L++] & 0xFF) + ((var0[u_i_L++] & 0xFF) << 8);
//#elif DEV_KU990
        return (var0[k_i_L++] & 0xFF) + ((var0[k_i_L++] & 0xFF) << 8);
//#else
        return (var0[readPosition++] & 0xFF) + ((var0[readPosition++] & 0xFF) << 8);
//#endif
    }

    private static byte[] readBlock(byte[] var0) {
        int var1;
        byte[] var2 = new byte[var1 = readU16(var0)];
//#if CFG_skipNotifyDestroyedOnExit
        System.arraycopy(var0, u_i_L, var2, 0, var1);
        u_i_L += var1;
//#elif DEV_KU990
        System.arraycopy(var0, k_i_L, var2, 0, var1);
        k_i_L += var1;
//#else
        System.arraycopy(var0, readPosition, var2, 0, var1);
        readPosition += var1;
//#endif
        return var2;
    }

    private static Image readImage(byte[] var0) {
        byte[] var1;
        return Image.createImage(var1 = readBlock(var0), 0, var1.length);
    }

//#if CFG_skipNotifyDestroyedOnExit
//#else
    private static Image createImage(byte[] var0, int var1, int var2) {
        return Image.createImage(var0, var1, var2);
    }

//#endif
    private static String getText(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
        return "" + u_astr_f[var0];
//#elif DEV_KU990
        return "" + k_astr_f[var0];
//#else
        return "" + texts[var0];
//#endif
    }

    private static int getGlyphField(int var0, int var1) {
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        if (u_i_aD != 0) {
            if (var1 != 0 && var1 != u_i_O) {
                return u_ab_a[var0 * 6 + var1] & 0xFF;
//#elif DEV_KU990
        if (k_i_aI != 0) {
            if (var1 != k_i_N && var1 != k_i_O) {
                return k_ab_a[var0 * 6 + var1] & 0xFF;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        if (u_i_aI != 0) {
            if (var1 != 0 && var1 != u_i_O) {
                return u_ab_a[var0 * 6 + var1] & 0xFF;
//#else
        if (glyphRecordExtraBytes != 0) {
            if (var1 != glyphFieldX && var1 != glyphFieldY) {
                return glyphTable[var0 * 6 + var1] & 0xFF;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            int var2 = u_ab_a[var0 * 6 + var1] & 255;
            var0 = u_ab_a[var0 * 6 + var1 + 1] & 255;
            int var3;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
//#elif DEV_KU990
            int var2 = k_ab_a[var0 * 6 + var1] & 255;
            int var3 = k_ab_a[var0 * 6 + var1 + 1] & 255;
            int var4 = 0;
            return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
//#else
            int var2 = glyphTable[var0 * 6 + var1] & 255;
            int var3 = glyphTable[var0 * 6 + var1 + 1] & 255;
            int var4 = 0;
            return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
//#endif
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            return u_ab_a[(var0 << 2) + var1] & 0xFF;
//#elif DEV_KU990
            return k_ab_a[(var0 << 2) + var1] & 0xFF;
//#else
            return glyphTable[(var0 << 2) + var1] & 0xFF;
//#endif
        }
    }

    private static void drawTextById(int var0, Graphics var1, int var2, int var3, int var4) {
//#if CFG_skipNotifyDestroyedOnExit
        drawString(getText(var0), var1, u_i_aw, var2, var3, var4);
//#elif DEV_KU990
        drawString(getText(var0), var1, k_i_aw, var2, var3, var4);
//#else
        drawString(getText(var0), var1, screenWidth, var2, var3, var4);
//#endif
    }

    private static void drawString(String var0, Graphics var1, int var2, int var3, int var4, int var5) {
        drawBitmapText(var0, var1, var3, var4, var5);
    }

    private static void drawBitmapText(String var0, Graphics var1, int var2, int var3, int var4) {
//#if CFG_skipNotifyDestroyedOnExit
        var0 = var0;
        u_ai_c[0] = 0;
        u_i_T = 0;
        int var5 = 0;
        int var6 = var0.length();
        int var7 = 0;
        if (u_i_aw <= 176 && u_ai_e[u_i_Z] == 4) {
            var7 += 2;
//#elif DEV_KU990
        String var5 = var0;
        k_ai_c[0] = 0;
        k_i_T = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        int var9 = var5.length();
        byte var10 = 0;
        if (k_i_aw <= 176 && k_ai_e[k_i_Z] == 4) {
            var10 = (byte)(var10 + 2);
//#else
        String var5 = var0;
        lineWidths[0] = 0;
        textBlockWidth = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        int var9 = var5.length();
        byte var10 = 0;
        if (screenWidth <= 176 && pageKinds[currentPage] == 4) {
            var10 = (byte)(var10 + 2);
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        for (int var8 = 0; var8 < var6; var8++) {
            char var9;
            if ((var9 = var0.charAt(var8)) != '\n' || var5 >= 10) {
                if (var9 != '\\' || var0.charAt(++var8) != 'N') {
                    if (var9 != 0 && var9 != 1) {
                        u_ai_c[var5] = u_ai_c[var5] + getGlyphField(var9, u_i_P) + u_i_h;
//#else
        for (int var11 = 0; var11 < var9; var11++) {
            char var12;
            label101:
            if ((var12 = var5.charAt(var11)) != '\n' || var6 >= 10) {
                if (var12 == '\\') {
                    if (var5.charAt(++var11) == 'N') {
                        break label101;
//#endif
                    }
//#if CFG_skipNotifyDestroyedOnExit
                    continue;
//#else
//#endif
                }
//#if CFG_skipNotifyDestroyedOnExit
//#elif DEV_KU990

                if (var12 != 0 && var12 != 1) {
                    k_ai_c[var6] = k_ai_c[var6] + getGlyphField(var12, k_i_P) + k_i_j;
                }
                continue;
//#else

                if (var12 != 0 && var12 != 1) {
                    lineWidths[var6] = lineWidths[var6] + getGlyphField(var12, glyphFieldWidth) + letterSpacing;
                }
                continue;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            u_ai_c[var5] = u_ai_c[var5] - u_i_h;
            if (u_ai_c[var5] > u_i_T) {
                u_i_T = u_ai_c[var5];
//#elif DEV_KU990
            k_ai_c[var6] = k_ai_c[var6] - k_i_j;
            if (k_ai_c[var6] > k_i_T) {
                k_i_T = k_ai_c[var6];
//#else
            lineWidths[var6] = lineWidths[var6] - letterSpacing;
            if (lineWidths[var6] > textBlockWidth) {
                textBlockWidth = lineWidths[var6];
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            u_ai_c[++var5] = 0;
//#elif DEV_KU990
            k_ai_c[++var6] = 0;
//#else
            lineWidths[++var6] = 0;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_ai_c[var5] = u_ai_c[var5] - u_i_h;
        if (u_ai_c[var5] > u_i_T) {
            u_i_T = u_ai_c[var5];
//#elif DEV_KU990
        k_ai_c[var6] = k_ai_c[var6] - k_i_j;
        if (k_ai_c[var6] > k_i_T) {
            k_i_T = k_ai_c[var6];
//#else
        lineWidths[var6] = lineWidths[var6] - letterSpacing;
        if (lineWidths[var6] > textBlockWidth) {
            textBlockWidth = lineWidths[var6];
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_i_S = (var5 + 1) * u_i_M + var5 * (var7 + 0);
        if (u_z_a) {
            u_z_a = false;
//#elif DEV_KU990
        k_i_S = (var6 + 1) * k_i_M + var6 * (0 + var10);
        if (k_z_a) {
            k_z_a = false;
//#else
        textBlockHeight = (var6 + 1) * fontLineHeight + var6 * (0 + var10);
        if (measureOnly) {
            measureOnly = false;
//#endif
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            var3 += (var7 + 0) * var5 / 2;
            var5 = 0;
//#else
            var3 += (0 + var10) * var6 / 2;
            var6 = 0;
//#endif
            if ((var4 & 32) != 0) {
//#if CFG_skipNotifyDestroyedOnExit
                var3 -= u_i_S;
//#elif DEV_KU990
                var3 -= k_i_S;
//#else
                var3 -= textBlockHeight;
//#endif
            } else if ((var4 & 2) != 0) {
//#if CFG_skipNotifyDestroyedOnExit
                var3 -= u_i_S >> 1;
//#elif DEV_KU990
                var3 -= k_i_S >> 1;
//#else
                var3 -= textBlockHeight >> 1;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            int var10 = var2;
            boolean var11 = true;
            boolean var12 = false;
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
//#elif DEV_KU990
            int var13 = var2;
            var7 = true;
            var8 = false;
            setClipClamped(var1, 0, 0, k_i_aw, k_i_ax);
//#else
            int var13 = var2;
            var7 = true;
            var8 = false;
            setClipClamped(var1, 0, 0, screenWidth, screenHeight);
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var13 = 0; var13 < var6; var13++) {
                char var14 = var0.charAt(var13);
                if (var11) {
                    var10 = var2;
//#else
            for (int var14 = 0; var14 < var9; var14++) {
                char var15 = var5.charAt(var14);
                if (var7) {
                    var13 = var2;
//#endif
                    if ((var4 & 8) != 0) {
//#if CFG_skipNotifyDestroyedOnExit
                        var10 = var2 - u_ai_c[var5];
//#elif DEV_KU990
                        var13 -= k_ai_c[var6];
//#else
                        var13 -= lineWidths[var6];
//#endif
                    } else if ((var4 & 1) != 0) {
//#if CFG_skipNotifyDestroyedOnExit
                        var10 = var2 - (u_ai_c[var5] >> 1);
//#elif DEV_KU990
                        var13 -= k_ai_c[var6] >> 1;
//#else
                        var13 -= lineWidths[var6] >> 1;
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var11 = false;
//#else
                    var7 = false;
//#endif
                }

                label82:
//#if CFG_skipNotifyDestroyedOnExit
                if (var14 != '\n' || var5 >= 10) {
                    if (var14 == '\\') {
                        if (var0.charAt(++var13) == 'N') {
//#else
                if (var15 != '\n' || var6 >= 10) {
                    if (var15 == '\\') {
                        if (var5.charAt(++var14) == 'N') {
//#endif
                            break label82;
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    if (var12) {
                        var12 = false;
                        char var15;
                        if ((var15 = var0.charAt(var13 - 2)) == ' ') {
                            var10 -= getGlyphField(var15, u_i_P) + u_i_h >> 1;
//#elif DEV_KU990
                    if (var8) {
                        var8 = false;
                        char var16;
                        if ((var16 = var5.charAt(var14 - 2)) == ' ') {
                            var13 -= getGlyphField(var16, k_i_P) + k_i_j >> 1;
//#else
                    if (var8) {
                        var8 = false;
                        char var16;
                        if ((var16 = var5.charAt(var14 - 2)) == ' ') {
                            var13 -= getGlyphField(var16, glyphFieldWidth) + letterSpacing >> 1;
//#endif
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        if (var14 == ' ') {
                            var10 += getGlyphField(var14, u_i_P) + u_i_h >> 1;
//#elif DEV_KU990
                        if (var15 == ' ') {
                            var13 += getGlyphField(var15, k_i_P) + k_i_j >> 1;
//#else
                        if (var15 == ' ') {
                            var13 += getGlyphField(var15, glyphFieldWidth) + letterSpacing >> 1;
//#endif
                            continue;
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    setClipClamped(var1, var10, var3, getGlyphField(var14, u_i_P), getGlyphField(var14, u_i_Q));
                    Image var16 = u_aimage_a[u_i_R];
                    int var17 = getGlyphField(var14, 0);
                    int var18 = getGlyphField(var14, u_i_O);
                    int var19 = getGlyphField(var14, u_i_P);
                    int var20 = getGlyphField(var14, u_i_Q);
                    int var21 = var3;
                    int var22 = var10;
                    int var23 = var20;
                    int var24 = var19;
                    int var25 = var18;
                    int var26 = var17;
                    Image var27 = var16;
                    var1.drawRegion(var27, var26, var25, var24, var23, 0, var22, var21, 20);
                    var10 += getGlyphField(var14, u_i_P) + u_i_h;
//#elif DEV_KU990
                    setClipClamped(var1, var13, var3, getGlyphField(var15, k_i_P), getGlyphField(var15, k_i_Q));
                    drawGlyph(
                        var1,
                        k_aimage_a[k_i_R],
                        getGlyphField(var15, k_i_N),
                        getGlyphField(var15, k_i_O),
                        getGlyphField(var15, k_i_P),
                        getGlyphField(var15, k_i_Q),
                        var13,
                        var3
                    );
                    var13 += getGlyphField(var15, k_i_P) + k_i_j;
//#else
                    setClipClamped(var1, var13, var3, getGlyphField(var15, glyphFieldWidth), getGlyphField(var15, glyphFieldHeight));
                    drawGlyph(
                        var1,
                        fontImages[fontColorIndex],
                        getGlyphField(var15, glyphFieldX),
                        getGlyphField(var15, glyphFieldY),
                        getGlyphField(var15, glyphFieldWidth),
                        getGlyphField(var15, glyphFieldHeight),
                        var13,
                        var3
                    );
                    var13 += getGlyphField(var15, glyphFieldWidth) + letterSpacing;
//#endif
                    continue;
                }

//#if CFG_skipNotifyDestroyedOnExit
                var3 += u_i_M + var7 - 1;
                var5++;
                var11 = true;
                var12 = true;
//#elif DEV_KU990
                var3 += k_i_M + 0 + var10 - 1;
                var6++;
                var7 = true;
                var8 = true;
//#else
                var3 += fontLineHeight + 0 + var10 - 1;
                var6++;
                var7 = true;
                var8 = true;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            u_i_R = 1;
//#elif DEV_KU990
            setClipClamped(var1, 0, 0, k_i_aw, k_i_ax);
            k_i_R = 1;
//#else
            setClipClamped(var1, 0, 0, screenWidth, screenHeight);
            fontColorIndex = 1;
//#endif
        }
    }

//#if DEV_GTM8800 || DEV_S40V3A || DEV_S40V6C300
    public static void um_a_179(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_KURARA || DEV_S40V51MB || DEV_S40V5600KB
    public static void um_a_178(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
    public static void um_a_175(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif CFG_screenHeight_304
    public static void um_a_174(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_V8
    public static void um_a_173(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_C702 || DEV_SGHI900
    public static void um_a_176(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_S8000
    public static void um_a_177(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_F480
    public static void um_a_181(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_P100 || DEV_X1 || DEV_Z140V || DEV_ZV10
    public static void um_a_180(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#else
    public static void initialize(MIDlet var0, Canvas var1, int var2, int var3) {
        initializeWithListener(var0, var1, var2, var3, null);
    }

    private static void initializeWithListener(MIDlet var0, Canvas var1, int var2, int var3, CommandListener var4) {
//#endif
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(var1)
            .append(", screenWidth = ")
            .append(var2)
            .append(", screenHeight = ")
            .append(var3)
            .append(", cmdListener = ")
//#if CFG_skipNotifyDestroyedOnExit
            .append((Object)null)
//#else
            .append(var4)
//#endif
            .append(")");
//#if CFG_skipNotifyDestroyedOnExit
        u_i_aw = var2;
        u_i_ax = var3;
        u_i_ay = u_i_aw >> 1;
        u_i_az = u_i_ax >> 1;
        u_i_e = u_i_ax * 5 / 100;
        u_i_f = u_i_ax / 2;
        u_i_g = u_i_ax * 93 / 100;
        if (2 > u_i_aw) {
            u_i_c = 2;
//#elif DEV_KU990
        k_i_aw = var2;
        k_i_ax = var3;
        k_i_ay = k_i_aw >> 1;
        k_i_az = k_i_ax >> 1;
        k_i_g = k_i_ax * 5 / 100;
        k_i_h = k_i_ax / 2;
        k_i_i = k_i_ax * 93 / 100;
        if (2 > k_i_aw) {
            k_i_e = 2;
//#else
        screenWidth = var2;
        screenHeight = var3;
        screenCenterX = screenWidth >> 1;
        screenCenterY = screenHeight >> 1;
        topMargin = screenHeight * 5 / 100;
        buttonCenterYMiddle = screenHeight / 2;
        buttonCenterYBottom = screenHeight * 93 / 100;
        if (2 > screenWidth) {
            softKeyMarginLeft = 2;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (2 > u_i_aw) {
            u_i_d = 2;
//#elif DEV_KU990
        if (2 > k_i_aw) {
            k_i_f = 2;
//#else
        if (2 > screenWidth) {
            softKeyMarginRight = 2;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (u_mIDlet_a == null && var1 != null) {
            u_mIDlet_a = var0;
            u_canvas_a = var1;
//#elif DEV_KU990
        if (k_mIDlet_a == null && var1 != null) {
            if (var4 != null) {
                k_z_f = true;
                if (k_ot_a == null) {
                    k_ot_a = new InGamePromotion();
                }

                k_commandListener_a = var4;
            }

            k_mIDlet_a = var0;
            k_canvas_a = var1;
//#else
        if (midlet == null && var1 != null) {
            if (var4 != null) {
                useCommandSoftKeys = true;
                if (instance == null) {
                    instance = new InGamePromotion();
                }

                hostCommandListener = var4;
            }

            midlet = var0;
            canvas = var1;
//#endif
            loadConfiguration();
//#if CFG_skipNotifyDestroyedOnExit
            String var5 = u_str_b;
//#elif DEV_KU990
            String var5 = k_str_b;
//#else
            String var5 = signatureString;
//#endif
            new StringBuffer().append(var5).append("");
        }
    }

    private static boolean isValueUsable(String var0, int var1) {
        if (var0 == null) {
            return (var1 & 1) == 0;
        }

        var0 = var0.trim();
        return ((var1 & 1) == 0 || var0.length() != 0)
            && ((var1 & 2) == 0 || var0.toUpperCase().compareTo("DEL") != 0)
            && ((var1 & 4) == 0 || var0.toUpperCase().compareTo("NO") != 0 && var0.toUpperCase().compareTo("0") != 0);
    }

    private static String resolveTemplateUrl(String var0, String var1, String var2) {
        String var3 = "";

        try {
            if (var2 != null && var0 != null && var1 != null) {
                int var4 = var0.indexOf(var1 + "=");
                var2 = var2.trim();
                if (var4 >= 0 && var2.length() > 0) {
                    var4 += var1.length() + 1;
                    int var5;
                    if ((var5 = var0.indexOf(";", var4)) < 0) {
                        var5 = var0.length();
                    }

                    if ((var3 = var0.substring(var4, var5).trim()).length() == 0 || var3.compareTo("0") == 0 || var3.toUpperCase().compareTo("NO") == 0) {
                        var3 = "";
                    } else if (var3.toUpperCase().compareTo("DEL") != 0 && var1.compareTo("OP") != 0) {
                        int var6;
                        if ((var6 = var2.indexOf("XXXX")) >= 0) {
                            var3 = var2.substring(0, var6) + var3 + var2.substring(var6 + "XXXX".length());
                        } else {
                            var3 = var2;
                        }
                    }
                }
            }
        } catch (Exception var7) {
            var3 = "";
        }

        return var3;
    }

    private static void registerPage(int var0, String var1, int var2, String var3, String var4) {
        try {
//#if CFG_skipNotifyDestroyedOnExit
            if (u_z_c) {
                String var5 = var3;
                var1 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var5), var1, var4);
//#elif DEV_KU990
            String var5 = null;
            if (k_z_c) {
                var5 = resolveTemplateUrl(getAppProperty(var3), var1, var4);
//#else
            String var5 = null;
            if (hasUrlTemplate) {
                var5 = resolveTemplateUrl(getAppProperty(var3), var1, var4);
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                String var6 = "URL-" + var1;
                var1 = u_mIDlet_a.getAppProperty(var6);
//#else
                var5 = getAppProperty("URL-" + var1);
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            if (isValueUsable(var1, 7) && (var1.toUpperCase().compareTo("NO") != 0 || var1.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = var1;
                if (u_az_b[var0] && var0 != u_i_l) {
                    u_i_ao++;
                    u_ai_e[var0] = 4;
                    if (u_z_b) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao < 10 ? "0" : "") + u_i_ao;
//#elif DEV_KU990
            if (isValueUsable(var5, var2) && (var5.toUpperCase().compareTo("NO") != 0 || var5.toUpperCase().compareTo("0") != 0)) {
                k_az_b[var0] = true;
                k_astr_g[var0] = var5;
                if (k_az_b[var0] && var0 != k_i_l) {
                    k_i_ao++;
                    k_ai_e[var0] = 4;
                    if (k_z_b) {
                        k_astr_g[var0] = k_astr_g[var0] + "&ctg=SC" + (k_i_ao < 10 ? "0" : "") + k_i_ao;
//#else
            if (isValueUsable(var5, var2) && (var5.toUpperCase().compareTo("NO") != 0 || var5.toUpperCase().compareTo("0") != 0)) {
                isPageAvailable[var0] = true;
                pageUrls[var0] = var5;
                if (isPageAvailable[var0] && var0 != promoPageIndex) {
                    promoLinkCounter++;
                    pageKinds[var0] = 4;
                    if (isRedirectTemplate) {
                        pageUrls[var0] = pageUrls[var0] + "&ctg=SC" + (promoLinkCounter < 10 ? "0" : "") + promoLinkCounter;
//#endif
                    }
                }
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var7) {
//#else
        } catch (Exception var6) {
//#endif
        }
    }

    private static void registerItemList(int var0, String[] var1, int var2, String var3) {
        int var4 = var1.length;
//#if CFG_skipNotifyDestroyedOnExit
        u_aastr_a[var0] = new String[var4];
        u_aai_a[var0] = new int[var4];
        u_aai_b[var0] = new int[var4];
//#elif DEV_KU990
        k_aastr_a[var0] = new String[var4];
        k_aai_a[var0] = new int[var4];
        k_aai_b[var0] = new int[var4];
//#else
        listUrls[var0] = new String[var4];
        listItemIndices[var0] = new int[var4];
        listItemTextIds[var0] = new int[var4];
//#endif
        int var5 = 0;
//#if CFG_skipNotifyDestroyedOnExit
        if (!u_az_a[0]) {
//#elif DEV_KU990
        if (!k_az_a[0]) {
//#else
        if (!maybeOperatorOnlyFlags[0]) {
//#endif
            String var6 = "";
//#if CFG_skipNotifyDestroyedOnExit
            if (u_z_c) {
//#elif DEV_KU990
            if (k_z_c) {
//#else
            if (hasUrlTemplate) {
//#endif
                try {
//#if CFG_skipNotifyDestroyedOnExit
                    String var7 = var3;
                    var3 = u_mIDlet_a.getAppProperty(var7);
//#else
                    var3 = getAppProperty(var3);
//#endif
                    if (var0 != 2) {
//#if CFG_skipNotifyDestroyedOnExit
                        var6 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b) {
                        var6 = u_str_j + "&ctg=XXXX";
                    } else if (u_str_j.length() > 0) {
                        var6 = u_str_j;
//#elif DEV_KU990
                        var6 = k_str_e;
                    } else if (k_str_j.length() > 0 && k_z_b) {
                        var6 = k_str_j + "&ctg=XXXX";
                    } else if (k_str_j.length() > 0) {
                        var6 = k_str_j;
//#else
                        var6 = urlTemplate;
                    } else if (operatorUrl.length() > 0 && isRedirectTemplate) {
                        var6 = operatorUrl + "&ctg=XXXX";
                    } else if (operatorUrl.length() > 0) {
                        var6 = operatorUrl;
//#endif
                    }
//#if CFG_skipNotifyDestroyedOnExit
                } catch (Exception var8) {
//#else
                } catch (Exception var7) {
//#endif
                }
            }

//#if CFG_skipNotifyDestroyedOnExit
            for (int var9 = 0; var9 < var1.length; var9++) {
//#else
            for (int var8 = 0; var8 < var1.length; var8++) {
//#endif
                try {
//#if CFG_skipNotifyDestroyedOnExit
                    String var10 = "";
                    if (var0 != 2 && var9 == var4 - 1) {
                        if (!u_z_c) {
                            var10 = u_astr_a[var0];
                            var10 = u_mIDlet_a.getAppProperty(var10);
                        } else if (u_str_j.length() > 0) {
                            var10 = "IGP-CATEGORIES";
                            var10 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var10), var1[var9], u_str_j + (u_z_b ? "&ctg=XXXX" : ""));
//#elif DEV_KU990
                    String var9 = "";
                    if (var0 != 2 && var8 == var4 - 1) {
                        if (!k_z_c) {
                            var9 = getAppProperty(k_astr_b[var0]);
                        } else if (k_str_j.length() > 0) {
                            Object var10 = null;
                            var9 = resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), var1[var8], k_str_j + (k_z_b ? "&ctg=XXXX" : ""));
//#else
                    String var9 = "";
                    if (var0 != 2 && var8 == var4 - 1) {
                        if (!hasUrlTemplate) {
                            var9 = getAppProperty(LIST_URL_PROPERTY_KEYS[var0]);
                        } else if (operatorUrl.length() > 0) {
                            Object var10 = null;
                            var9 = resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), var1[var8], operatorUrl + (isRedirectTemplate ? "&ctg=XXXX" : ""));
//#endif
                        }
//#if CFG_skipNotifyDestroyedOnExit
                    } else if (u_z_c) {
                        if (var1[var9].compareTo("GLDT") == 0) {
                            var10 = resolveTemplateUrl(var3, var1[var9], u_str_e);
                        } else if (var1[var9].compareTo("CATALOG") == 0) {
                            var10 = u_str_j;
//#elif DEV_KU990
                    } else if (k_z_c) {
                        if (var1[var8].compareTo("GLDT") == 0) {
                            var9 = resolveTemplateUrl(var3, var1[var8], k_str_e);
                        } else if (var1[var8].compareTo("CATALOG") == 0) {
                            var9 = k_str_j;
//#else
                    } else if (hasUrlTemplate) {
                        if (var1[var8].compareTo("GLDT") == 0) {
                            var9 = resolveTemplateUrl(var3, var1[var8], urlTemplate);
                        } else if (var1[var8].compareTo("CATALOG") == 0) {
                            var9 = operatorUrl;
//#endif
                        } else {
//#if CFG_skipNotifyDestroyedOnExit
                            var10 = resolveTemplateUrl(var3, var1[var9], var6);
//#else
                            var9 = resolveTemplateUrl(var3, var1[var8], var6);
//#endif
                        }
                    } else {
//#if CFG_skipNotifyDestroyedOnExit
                        var10 = u_astr_a[var0] + "-" + var1[var9];
                        var10 = u_mIDlet_a.getAppProperty(var10);
//#elif DEV_KU990
                        var9 = getAppProperty(k_astr_b[var0] + "-" + var1[var8]);
//#else
                        var9 = getAppProperty(LIST_URL_PROPERTY_KEYS[var0] + "-" + var1[var8]);
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    if (isValueUsable(var10, 7)) {
                        u_aastr_a[var0][var5] = var10;
                        u_aai_a[var0][var5++] = var9;
                        int var11 = var2 - (var1.length - 1) + var9;
                        u_aai_b[var0][var9] = var11;
//#elif DEV_KU990
                    if (isValueUsable(var9, 7)) {
                        k_aastr_a[var0][var5] = var9;
                        k_aai_a[var0][var5++] = var8;
                        int var11 = var2 - (var1.length - 1) + var8;
                        k_aai_b[var0][var8] = var11;
//#else
                    if (isValueUsable(var9, 7)) {
                        listUrls[var0][var5] = var9;
                        listItemIndices[var0][var5++] = var8;
                        int var11 = var2 - (var1.length - 1) + var8;
                        listItemTextIds[var0][var8] = var11;
//#endif
                    }
                } catch (Exception var12) {
                }
            }

            if (var5 > 0) {
//#if CFG_skipNotifyDestroyedOnExit
                u_az_b[u_i_m + var0] = true;
                u_ai_d[var0] = var5;
//#elif DEV_KU990
                k_az_b[k_i_m + var0] = true;
                k_ai_d[var0] = var5;
//#else
                isPageAvailable[whatsNewPageIndex + var0] = true;
                listItemCounts[var0] = var5;
//#endif
            }
        }
    }

    private static String[] readStringArray(byte[] var0) {
        String[] var1 = new String[readU16(var0)];

        for (int var2 = 0; var2 < var1.length; var2++) {
            int var3 = readU16(var0);
//#if CFG_skipNotifyDestroyedOnExit
            var1[var2] = new String(var0, u_i_L, var3);
            u_i_L += var3;
//#elif DEV_KU990
            var1[var2] = new String(var0, k_i_L, var3);
            k_i_L += var3;
//#else
            var1[var2] = new String(var0, readPosition, var3);
            readPosition += var3;
//#endif
        }

        return var1;
//#if CFG_skipNotifyDestroyedOnExit
//#elif DEV_KU990
    }

    private static void assignTextIds(String[] var0) {
        int var1 = (var0.length - 1 > 0 ? var0.length - 1 : 0) + 4;
        k_i_q = ++var1;
        k_i_r = k_i_q + 1;
        k_i_s = k_i_r + 1;
        k_i_t = k_i_s + 1;
        k_i_u = k_i_t + 1;
        k_i_v = k_i_u + 1;
        k_i_w = k_i_v + 1;
        k_i_x = k_i_w + 1;
        k_i_y = k_i_x + 1;
        k_i_z = k_i_y + 1;
        k_i_A = k_i_z + 1;
        k_i_B = k_i_A + 1;
        k_i_C = k_i_B + 1;
        int var2 = k_i_C;
        if (k_astr_c.length > 1) {
            k_i_D = var2 + 1;
            k_i_E = k_i_D + (k_astr_c.length - 1);
        } else {
            k_i_E = var2 + 1;
        }

        var2 = k_i_E;
        if (k_astr_d.length > 1) {
            k_i_F = var2 + 1;
            k_i_G = k_i_F + (k_astr_d.length - 1);
        } else {
            k_i_G = var2 + 1;
        }

        var2 = k_i_G;
        k_i_H = k_i_G + 1;
        var2 = k_i_H;
        k_i_I = k_i_H + 1;
//#else
    }

    private static void assignTextIds(String[] var0) {
        int var1 = (var0.length - 1 > 0 ? var0.length - 1 : 0) + 4;
        landingHeadingTextId = ++var1;
        landingBodyTextId = landingHeadingTextId + 1;
        defaultButtonTextId = landingBodyTextId + 1;
        promoButtonTextId = defaultButtonTextId + 1;
        maybeWrappedTextIdU = promoButtonTextId + 1;
        unusedTextIdV = maybeWrappedTextIdU + 1;
        okCommandTextId = unusedTextIdV + 1;
        backCommandTextId = okCommandTextId + 1;
        maybeWrappedTextIdY = backCommandTextId + 1;
        unusedTextIdZ = maybeWrappedTextIdY + 1;
        unusedTextIdA = unusedTextIdZ + 1;
        unusedTextIdB = unusedTextIdA + 1;
        confirmDialogTextId = unusedTextIdB + 1;
        int var2 = confirmDialogTextId;
        if (whatsNewKeys.length > 1) {
            whatsNewFirstTextId = var2 + 1;
            whatsNewLastTextId = whatsNewFirstTextId + (whatsNewKeys.length - 1);
        } else {
            whatsNewLastTextId = var2 + 1;
        }

        var2 = whatsNewLastTextId;
        if (bestSellerKeys.length > 1) {
            bestSellersFirstTextId = var2 + 1;
            bestSellersLastTextId = bestSellersFirstTextId + (bestSellerKeys.length - 1);
        } else {
            bestSellersLastTextId = var2 + 1;
        }

        var2 = bestSellersLastTextId;
        unusedTextIdH = bestSellersLastTextId + 1;
        var2 = unusedTextIdH;
        loadingTextId = unusedTextIdH + 1;
//#endif
    }

    private static void loadConfiguration() {
        String[] var0;
        try {
            if (!openDataTable()) {
//#if CFG_skipNotifyDestroyedOnExit
                u_z_h = false;
//#elif DEV_KU990
                k_z_h = false;
//#else
                isIgpAvailable = false;
//#endif
                return;
            }

            byte[] var1;
            readU16(var1 = readDataEntry(0));
            int var2 = readU16(var1);
//#if CFG_skipNotifyDestroyedOnExit
            u_i_L += var2;
            u_astr_b = readStringArray(var1);
//#elif DEV_KU990
            k_i_L += var2;
            k_astr_a = readStringArray(var1);
//#else
            readPosition += var2;
            languageCodes = readStringArray(var1);
//#endif
            var0 = readStringArray(var1);
//#if CFG_skipNotifyDestroyedOnExit
            u_astr_c = readStringArray(var1);
            u_astr_d = readStringArray(var1);
            u_astr_e = readStringArray(var1);
//#elif DEV_KU990
            k_astr_c = readStringArray(var1);
            k_astr_d = readStringArray(var1);
            k_astr_e = readStringArray(var1);
//#else
            whatsNewKeys = readStringArray(var1);
            bestSellerKeys = readStringArray(var1);
            categoryKeys = readStringArray(var1);
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var3 = 0; var3 < u_az_a.length; var3++) {
                u_az_a[var3] = readU16(var1) == 1;
//#elif DEV_KU990
            for (int var3 = 0; var3 < k_az_a.length; var3++) {
                k_az_a[var3] = readU16(var1) == 1;
//#else
            for (int var3 = 0; var3 < maybeOperatorOnlyFlags.length; var3++) {
                maybeOperatorOnlyFlags[var3] = readU16(var1) == 1;
//#endif
            }

            try {
                int var4 = readU16(var1);
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
                if ((u_str_c = new String(var1, u_i_L, var4)).equals("2.1z")) {
                    u_i_aD = 2;
                    u_i_O = 2;
                    u_i_P = 4;
                    u_i_Q = 5;
//#elif DEV_KU990
                k_str_d = new String(var1, k_i_L, var4);
                if (k_str_d.equals("2.1z")) {
                    k_i_aI = 2;
                    k_i_O = 2;
                    k_i_P = 4;
                    k_i_Q = 5;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                if ((u_str_c = new String(var1, u_i_L, var4)).equals("2.1z")) {
                    u_i_aI = 2;
                    u_i_O = 2;
                    u_i_P = 4;
                    u_i_Q = 5;
//#else
                dataFileVersion = new String(var1, readPosition, var4);
                if (dataFileVersion.equals("2.1z")) {
                    glyphRecordExtraBytes = 2;
                    glyphFieldY = 2;
                    glyphFieldWidth = 4;
                    glyphFieldHeight = 5;
//#endif
                }

//#if CFG_skipNotifyDestroyedOnExit
                if (!u_str_c.startsWith(u_str_a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a);
//#elif DEV_KU990
                if (!k_str_d.startsWith(k_str_a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(k_str_d);
                    new StringBuffer().append("IGP Class version : ").append(k_str_a);
//#else
                if (!dataFileVersion.startsWith(classVersion)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(dataFileVersion);
                    new StringBuffer().append("IGP Class version : ").append(classVersion);
//#endif
                }
            } catch (Exception var5) {
//#if CFG_skipNotifyDestroyedOnExit
                u_z_h = false;
//#elif DEV_KU990
                k_z_h = false;
//#else
                isIgpAvailable = false;
//#endif
            }

            releaseDataTable();
        } catch (Exception var6) {
//#if CFG_skipNotifyDestroyedOnExit
            u_z_h = false;
//#elif DEV_KU990
            k_z_h = false;
//#else
            isIgpAvailable = false;
//#endif
            return;
        }

//#if CFG_skipNotifyDestroyedOnExit
        String[] var7 = var0;
        int var8 = (var0.length - 1 > 0 ? var7.length - 1 : 0) + 4;
        u_i_q = ++var8;
        int var9 = u_i_C = (
                u_i_B = (
                        u_i_A = (
                                u_i_z = (u_i_y = (u_i_x = (u_i_w = (u_i_v = (u_i_u = (u_i_t = (u_i_s = (u_i_r = var8 + 1) + 1) + 1) + 1) + 1) + 1) + 1) + 1)
                                    + 1
                            )
                            + 1
                    )
                    + 1
            )
            + 1;
        if (u_astr_c.length > 1) {
            u_i_E = (u_i_D = var9 + 1) + (u_astr_c.length - 1);
        } else {
            u_i_E = var9 + 1;
        }
//#elif DEV_KU990
        assignTextIds(var0);
        k_i_U = var0.length;
        k_aimage_d = new Image[k_i_U];
        k_i_V = k_i_U + 1 + 1 + 1 + 1 + (k_az_a[0] ? 1 : 0);
//#else
        assignTextIds(var0);
        promoCount = var0.length;
        unusedPromoImages = new Image[promoCount];
        pageCount = promoCount + 1 + 1 + 1 + 1 + (maybeOperatorOnlyFlags[0] ? 1 : 0);
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        int var10 = u_i_E;
        if (u_astr_d.length > 1) {
            u_i_G = (u_i_F = var10 + 1) + (u_astr_d.length - 1);
        } else {
            u_i_G = var10 + 1;
        }

        int var11 = u_i_G;
        u_i_I = (u_i_H = u_i_G + 1) + 1;
        u_aimage_d = new Image[u_i_U = var0.length];
        u_i_V = u_i_U + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);

        for (int var12 = 0; var12 < u_az_a.length; var12++) {
            if (u_az_a[var12]) {
                u_ai_a[var12] = ++u_i_k;
//#elif DEV_KU990
        for (int var7 = 0; var7 < k_az_a.length; var7++) {
            if (k_az_a[var7]) {
                k_ai_a[var7] = ++k_i_b;
//#else
        for (int var7 = 0; var7 < maybeOperatorOnlyFlags.length; var7++) {
            if (maybeOperatorOnlyFlags[var7]) {
                maybeOperatorOnlyEntryIds[var7] = ++lastEntryIdCounter;
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                u_ai_a[var12] = --u_i_j;
//#elif DEV_KU990
                k_ai_a[var7] = --k_i_a;
//#else
                maybeOperatorOnlyEntryIds[var7] = --negativeEntryIdCounter;
//#endif
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_i_i = ++u_i_k;
        u_astr_g = new String[u_i_V];
        u_az_b = new boolean[u_i_V];
        u_ai_e = new int[u_i_V];
//#elif DEV_KU990
        k_i_k = ++k_i_b;
        k_astr_g = new String[k_i_V];
        k_az_b = new boolean[k_i_V];
        k_ai_e = new int[k_i_V];
//#else
        releaseDataStepId = ++lastEntryIdCounter;
        pageUrls = new String[pageCount];
        isPageAvailable = new boolean[pageCount];
        pageKinds = new int[pageCount];
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var13 = 0; var13 < u_az_b.length; var13++) {
            u_az_b[var13] = false;
//#elif DEV_KU990
        for (int var8 = 0; var8 < k_az_b.length; var8++) {
            k_az_b[var8] = false;
//#else
        for (int var8 = 0; var8 < isPageAvailable.length; var8++) {
            isPageAvailable[var8] = false;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_i_p = (u_i_o = (u_i_n = (u_i_m = (u_i_l = u_i_U) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d = new int[3];
//#elif DEV_KU990
        k_i_l = k_i_U;
        k_i_m = k_i_l + 1;
        k_i_n = k_i_m + 1;
        k_i_o = k_i_n + 1;
        k_i_p = k_i_o + 1;
        k_aastr_a = new String[3][];
        k_aai_a = new int[3][];
        k_aai_b = new int[3][];
        k_ai_d = new int[3];
//#else
        promoPageIndex = promoCount;
        whatsNewPageIndex = promoPageIndex + 1;
        bestSellersPageIndex = whatsNewPageIndex + 1;
        operatorPageIndex = bestSellersPageIndex + 1;
        landingPageIndex = operatorPageIndex + 1;
        listUrls = new String[3][];
        listItemIndices = new int[3][];
        listItemTextIds = new int[3][];
        listItemCounts = new int[3];
//#endif

        try {
//#if CFG_skipNotifyDestroyedOnExit
            String var14 = "URL-TEMPLATE-GAME";
            u_str_e = u_mIDlet_a.getAppProperty(var14).trim();
            u_z_c = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b = true;
//#elif DEV_KU990
            k_str_e = getAppProperty("URL-TEMPLATE-GAME").trim();
            k_z_c = true;
            if (k_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                k_z_b = true;
//#else
            urlTemplate = getAppProperty("URL-TEMPLATE-GAME").trim();
            hasUrlTemplate = true;
            if (urlTemplate.indexOf("ingameads.gameloft.com/redir") != -1) {
                isRedirectTemplate = true;
//#endif
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var15) {
//#else
        } catch (Exception var9) {
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        for (int var16 = 0; var16 < u_i_U; var16++) {
            registerPage(var16, var0[var16], 7, "IGP-PROMOS", u_str_e);
//#elif DEV_KU990
        for (int var10 = 0; var10 < k_i_U; var10++) {
            registerPage(var10, var0[var10], 7, "IGP-PROMOS", k_str_e);
//#else
        for (int var10 = 0; var10 < promoCount; var10++) {
            registerPage(var10, var0[var10], 7, "IGP-PROMOS", urlTemplate);
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
//#else
        String var11 = null;

//#endif
        try {
//#if CFG_skipNotifyDestroyedOnExit
            String var17 = "URL-OPERATOR";
            String var18;
            if (isValueUsable(var18 = u_mIDlet_a.getAppProperty(var17).trim(), 7)) {
                u_str_j = var18;
//#elif DEV_KU990
            if (isValueUsable(var11 = getAppProperty("URL-OPERATOR").trim(), 7)) {
                k_str_j = var11;
//#else
            if (isValueUsable(var11 = getAppProperty("URL-OPERATOR").trim(), 7)) {
                operatorUrl = var11;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            var17 = "URL-PT";
            u_str_h = u_mIDlet_a.getAppProperty(var17);
        } catch (Exception var19) {
//#elif DEV_KU990
            k_str_h = getAppProperty("URL-PT");
        } catch (Exception var12) {
//#else
            promoText = getAppProperty("URL-PT");
        } catch (Exception var12) {
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (!u_az_a[0]) {
            if (u_z_c) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b ? "&ctg=XXXX" : ""));
//#elif DEV_KU990
        if (!k_az_a[0]) {
            if (k_z_c) {
                if (isValueUsable(k_str_j, 7)) {
                    registerPage(k_i_U, "PROMO", 7, "IGP-CATEGORIES", k_str_j + (k_z_b ? "&ctg=XXXX" : ""));
//#else
        if (!maybeOperatorOnlyFlags[0]) {
            if (hasUrlTemplate) {
                if (isValueUsable(operatorUrl, 7)) {
                    registerPage(promoCount, "PROMO", 7, "IGP-CATEGORIES", operatorUrl + (isRedirectTemplate ? "&ctg=XXXX" : ""));
//#endif
                }
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                String var20 = "URL-PROMO";
                String var21;
                if ((var21 = u_mIDlet_a.getAppProperty(var20)) != null) {
                    var20 = "URL-PROMO";
                    if (isValueUsable(u_mIDlet_a.getAppProperty(var20), 7)) {
                        u_astr_g[u_i_l] = var21;
                        u_az_b[u_i_l] = true;
                        u_ai_e[u_i_l] = 5;
                    }
//#elif DEV_KU990
                String var13;
                if ((var13 = getAppProperty("URL-PROMO")) != null && isValueUsable(getAppProperty("URL-PROMO"), 7)) {
                    k_astr_g[k_i_l] = var13;
                    k_az_b[k_i_l] = true;
                    k_ai_e[k_i_l] = 5;
//#else
                String var13;
                if ((var13 = getAppProperty("URL-PROMO")) != null && isValueUsable(getAppProperty("URL-PROMO"), 7)) {
                    pageUrls[promoPageIndex] = var13;
                    isPageAvailable[promoPageIndex] = true;
                    pageKinds[promoPageIndex] = 5;
//#endif
                }
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        registerItemList(0, u_astr_c, u_i_E, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_G, "IGP-BS");
        if (!u_az_a[0]) {
            if (u_z_c) {
                String var22 = "IGP-CATEGORIES";
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a.getAppProperty(var22), "OP", u_str_j), 7)) {
                    if (isValueUsable(u_str_j, 7)) {
                        u_az_b[u_i_o] = true;
//#elif DEV_KU990
        registerItemList(0, k_astr_c, k_i_E, "IGP-WN");
        registerItemList(1, k_astr_d, k_i_G, "IGP-BS");
        if (!k_az_a[0]) {
            if (k_z_c) {
                if (isValueUsable(resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), "OP", k_str_j), 7)) {
                    if (isValueUsable(k_str_j, 7)) {
                        k_az_b[k_i_o] = true;
//#else
        registerItemList(0, whatsNewKeys, whatsNewLastTextId, "IGP-WN");
        registerItemList(1, bestSellerKeys, bestSellersLastTextId, "IGP-BS");
        if (!maybeOperatorOnlyFlags[0]) {
            if (hasUrlTemplate) {
                if (isValueUsable(resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), "OP", operatorUrl), 7)) {
                    if (isValueUsable(operatorUrl, 7)) {
                        isPageAvailable[operatorPageIndex] = true;
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    u_astr_g[u_i_o] = u_str_j;
//#elif DEV_KU990
                    k_astr_g[k_i_o] = k_str_j;
//#else
                    pageUrls[operatorPageIndex] = operatorUrl;
//#endif
                }
//#if CFG_skipNotifyDestroyedOnExit
            } else if (isValueUsable(u_str_j, 7)) {
                u_astr_g[u_i_o] = u_str_j;
                u_az_b[u_i_o] = true;
//#elif DEV_KU990
            } else if (isValueUsable(k_str_j, 7)) {
                k_astr_g[k_i_o] = k_str_j;
                k_az_b[k_i_o] = true;
//#else
            } else if (isValueUsable(operatorUrl, 7)) {
                pageUrls[operatorPageIndex] = operatorUrl;
                isPageAvailable[operatorPageIndex] = true;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            if (u_az_b[u_i_o] && u_z_b) {
                u_astr_g[u_i_o] = u_astr_g[u_i_o] + "&ctg=CCTL";
//#elif DEV_KU990
            if (k_az_b[k_i_o] && k_z_b) {
                k_astr_g[k_i_o] = k_astr_g[k_i_o] + "&ctg=CCTL";
//#else
            if (isPageAvailable[operatorPageIndex] && isRedirectTemplate) {
                pageUrls[operatorPageIndex] = pageUrls[operatorPageIndex] + "&ctg=CCTL";
//#endif
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (u_az_a[0]) {
//#elif DEV_KU990
        if (k_az_a[0]) {
//#else
        if (maybeOperatorOnlyFlags[0]) {
//#endif
            try {
//#if CFG_skipNotifyDestroyedOnExit
                if (isValueUsable(u_str_j, 7)) {
                    u_astr_g[u_i_p] = u_str_j;
                    u_az_b[u_i_p] = true;
//#elif DEV_KU990
                if (isValueUsable(k_str_j, 7)) {
                    k_astr_g[k_i_p] = k_str_j;
                    k_az_b[k_i_p] = true;
//#else
                if (isValueUsable(operatorUrl, 7)) {
                    pageUrls[landingPageIndex] = operatorUrl;
                    isPageAvailable[landingPageIndex] = true;
//#endif
                }
//#if CFG_skipNotifyDestroyedOnExit
            } catch (Exception var23) {
//#else
            } catch (Exception var14) {
//#endif
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        if ((u_i_an = countAvailablePages()) > 0) {
            u_z_h = true;
//#elif DEV_KU990
        k_i_an = countAvailablePages();
        if (k_i_an > 0) {
            k_z_h = true;
//#else
        availablePageCount = countAvailablePages();
        if (availablePageCount > 0) {
            isIgpAvailable = true;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        new StringBuffer().append("isAvailable = ").append(u_z_h);
//#elif DEV_KU990
        new StringBuffer().append("isAvailable = ").append(k_z_h);
//#else
        new StringBuffer().append("isAvailable = ").append(isIgpAvailable);
//#endif
    }

//#if DEV_S40V3A || DEV_Z140V || DEV_ZV10
    public static boolean um_a_66() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#elif DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB
    public static boolean um_a_65() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#elif DEV_S40V6C300
    public static boolean um_a_66() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
    }

    public static void um_a_151(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
        }

        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_oq_a);
        }
//#elif DEV_KU990
    private static int getAvailabilityStatus() {
        if (!k_z_h) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
    public static boolean um_a_63() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#elif DEV_KS360 || DEV_KURARA || DEV_V8
    public static boolean um_a_62() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#elif DEV_C702 || DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
    public static boolean um_a_64() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#elif DEV_X1
    public static boolean um_a_69() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#else
    private static int getAvailabilityStatus() {
        if (!isIgpAvailable) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
//#endif
    }

//#if DEV_S40V3A
    public static void um_a_151(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_S40V51MB || DEV_S40V5600KB
    public static void um_a_150(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_S40V6C300
    public static void um_a_65() {
        u_z_n = true;
        if (um_b_226()) {
            u_i_X = 7;
            u_z_g = true;
            new Thread(new InGamePromotion()).start();
            u_str_g = u_str_k;
//#elif DEV_KU990
    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void enterIGP(String var0, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(var0)
            .append(", appLanguage = ")
            .append(var1)
            .append(" (")
            .append(k_astr_a[var1])
            .append(")");
        km_d_546();
        k_z_n = false;
        resetSession(var0, var1);
        k_i_ac = 4 + k_i_V;
        touchRecordStore();
        k_i_Z = findFirstAvailablePage();
        if (k_z_f) {
            k_canvas_a.setCommandListener(k_ot_a);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_S8000
    public static void um_a_147(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif CFG_screenHeight_304
    public static void um_a_147(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_V8
    public static void um_a_145(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_GTM8800
    public static void um_a_150(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_KURARA || DEV_SGHI900
    public static void um_a_149(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_F480 || DEV_P100
    public static void um_a_151(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_Z140V || DEV_ZV10
    public static void um_a_152(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_C702
    public static void um_a_148(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#elif DEV_X1
    public static void um_a_152(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
//#else
    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void enterIGP(String var0, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(var0)
            .append(", appLanguage = ")
            .append(var1)
            .append(" (")
            .append(languageCodes[var1])
            .append(")");
        maybeIsHeadlessMode = false;
        resetSession(var0, var1);
        loadStepCount = 4 + pageCount;
        touchRecordStore();
        currentPage = findFirstAvailablePage();
        if (useCommandSoftKeys) {
            canvas.setCommandListener(instance);
//#endif
        }
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
//#else
    }
//#endif

//#if DEV_S40V3A || DEV_V8
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_op_a);
//#elif DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_oq_a);
//#elif DEV_S40V6C300
    public static boolean um_b_226() {
        int var0 = 0;

        for (int var1 = 0; var1 < u_astr_b.length; var1++) {
            if (u_astr_b[var1].equals("SP")) {
                var0 = 1;
            }
//#elif DEV_KU990
    private static void resetSession(String var0, int var1) {
        if (var1 >= 0 && var1 < k_astr_a.length) {
            k_i_av = var1 <= k_astr_a.length ? var1 : 0;
            k_str_i = var0;
            k_i_ab = -1;
            k_i_X = 0;
            k_i_aa = -1;
            k_i_Z = 0;
            k_i_ag = 0;
            k_i_ah = 0;
            k_ai_c = new int[10];
            k_z_g = true;
            k_font_a = Font.getFont(0, 0, 8);
            k_b_a = 0;
            k_b_b = 0;
            new Thread(new InGamePromotion()).start();
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_X1
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_ot_a);
//#elif DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_or_a);
//#elif DEV_KM900 || DEV_SGHI900
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_os_a);
//#elif DEV_S8000
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_ou_a);
//#elif DEV_Z140V || DEV_ZV10
        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_oab_a);
//#else
    private static void resetSession(String var0, int var1) {
        if (var1 >= 0 && var1 < languageCodes.length) {
            languageIndex = var1 <= languageCodes.length ? var1 : 0;
            loadingMessage = var0;
            loadStep = -1;
            state = 0;
            savedState = -1;
            currentPage = 0;
            firstVisibleRow = 0;
            selectedItem = 0;
            lineWidths = new int[10];
            isActive = true;
            loadingFont = Font.getFont(0, 0, 8);
            softKeyVisibleMask = 0;
            unusedByte = 0;
//#endif
        }
//#if DEV_S40V6C300

        if ((var0 == 0)) {
            return false;
        }

        try {
            String var2 = "IGP-CATEGORIES";
            String var3;
            if ((var3 = u_mIDlet_a.getAppProperty(var2)) == null || var3.indexOf("ZVIP") == -1) {
                String var4 = "URL-ZVIP";
                if ((u_str_k = u_mIDlet_a.getAppProperty(var4)) == null) {
                    return false;
                }

                u_z_i = true;
                return true;
            }

            int var5;
            if ((var5 = (var0 = var3.indexOf("ZVIP") + "ZVIP".length() + 1) + "ZVIP".length()) >= var3.length()) {
                return false;
            }

            if (!var3.substring(var0, var5).equals("ZVIP")) {
                return false;
            }

            u_str_k = u_str_j;
            if (u_z_b) {
                if ((var0 = (u_str_k = u_str_k + "&ctg=XXXX").indexOf("XXXX")) >= 0) {
                    u_str_k = u_str_k.substring(0, var0) + "ZVIP" + u_str_k.substring(var0 + "XXXX".length());
                }

                if (u_str_k.length() == 0) {
                    return false;
                }
            }
        } catch (Exception var6) {
            return false;
        }

        u_z_i = true;
        return true;
//#else
//#endif
    }

    private static int countAvailablePages() {
        int var0 = 0;

//#if CFG_skipNotifyDestroyedOnExit
        for (int var1 = 0; var1 < u_az_b.length; var1++) {
            if (u_az_b[var1]) {
//#elif DEV_KU990
        for (int var1 = 0; var1 < k_az_b.length; var1++) {
            if (k_az_b[var1]) {
//#else
        for (int var1 = 0; var1 < isPageAvailable.length; var1++) {
            if (isPageAvailable[var1]) {
//#endif
                var0++;
            }
        }

        return var0;
    }

//#if CFG_skipNotifyDestroyedOnExit
//#elif DEV_KU990
    private static int getDataEntryForPage(int var0) {
        if (k_ai_e[var0] == 4) {
            return k_ai_e[var0];
        } else if (var0 == k_i_l) {
            return 5;
        } else if (var0 == k_i_m) {
            return 6;
        } else if (var0 == k_i_n) {
            return 7;
        } else if (var0 == k_i_o) {
            return 8;
        } else {
            return var0 == k_i_p ? k_ai_a[0] : -1;
        }
    }

//#else
    private static int getDataEntryForPage(int var0) {
        if (pageKinds[var0] == 4) {
            return pageKinds[var0];
        } else if (var0 == promoPageIndex) {
            return 5;
        } else if (var0 == whatsNewPageIndex) {
            return 6;
        } else if (var0 == bestSellersPageIndex) {
            return 7;
        } else if (var0 == operatorPageIndex) {
            return 8;
        } else {
            return var0 == landingPageIndex ? maybeOperatorOnlyEntryIds[0] : -1;
        }
    }

//#endif
    private static int findFirstAvailablePage() {
//#if CFG_skipNotifyDestroyedOnExit
        for (int var0 = 0; var0 < u_az_b.length; var0++) {
            if (u_az_b[var0]) {
//#elif DEV_KU990
        for (int var0 = 0; var0 < k_az_b.length; var0++) {
            if (k_az_b[var0]) {
//#else
        for (int var0 = 0; var0 < isPageAvailable.length; var0++) {
            if (isPageAvailable[var0]) {
//#endif
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
//#if CFG_skipNotifyDestroyedOnExit
        if (u_str_h != null) {
//#elif DEV_KU990
        if (k_str_h != null) {
//#else
        if (promoText != null) {
//#endif
            int var0;
//#if CFG_skipNotifyDestroyedOnExit
            if ((var0 = u_str_h.length()) <= 0) {
                u_str_h = null;
//#elif DEV_KU990
            if ((var0 = k_str_h.length()) <= 0) {
                k_str_h = null;
//#else
            if ((var0 = promoText.length()) <= 0) {
                promoText = null;
//#endif
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String var6 = "";
//#if CFG_skipNotifyDestroyedOnExit
                u_str_h = u_str_h.toUpperCase();
//#elif DEV_KU990
                k_str_h = k_str_h.toUpperCase();
//#else
                promoText = promoText.toUpperCase();
//#endif

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
//#if CFG_skipNotifyDestroyedOnExit
                    if (((var8 = u_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
//#elif DEV_KU990
                    if (((var8 = k_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
//#else
                    if (((var8 = promoText.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
//#endif
                        var6 = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
//#if CFG_skipNotifyDestroyedOnExit
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h.charAt(var7 + 1) == 'n' || u_str_h.charAt(var7 + 1) == 'N')) {
//#elif DEV_KU990
                    } else if (var7 < var0 - 1 && var8 == '\\' && (k_str_h.charAt(var7 + 1) == 'n' || k_str_h.charAt(var7 + 1) == 'N')) {
//#else
                    } else if (var7 < var0 - 1 && var8 == '\\' && (promoText.charAt(var7 + 1) == 'n' || promoText.charAt(var7 + 1) == 'N')) {
//#endif
                        var1 = true;
                        var7++;
                    }

                    if (var1) {
                        if (var6.length() > 0) {
                            if (++var5 == 3) {
                                var6 = null;
                                break;
                            }

                            var6 = var6 + '\n';
                            var3 = 0;
                        } else {
                            var6 = var6 + "";
                        }

                        var1 = false;
                    } else {
                        var6 = var6 + var8;
//#if CFG_skipNotifyDestroyedOnExit
                        var3 += getGlyphField(var8, u_i_P);
//#elif DEV_KU990
                        var3 += getGlyphField(var8, k_i_P);
//#else
                        var3 += getGlyphField(var8, glyphFieldWidth);
//#endif
                        if (var8 == ' ') {
                            var2 = var6.length() - 1;
                            var4 = var3;
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    if (var3 >= u_i_aw) {
//#elif DEV_KU990
                    if (var3 >= k_i_aw) {
//#else
                    if (var3 >= screenWidth) {
//#endif
                        if (var5 >= 3) {
                            var6 = null;
                            break;
                        }

                        if (var2 == var7) {
                            var6 = var6 + "\n";
                            var3 = 0;
                        } else {
                            if (var2 == 0) {
                                var6 = null;
                                break;
                            }

                            var6 = var6.substring(0, var2) + "\n" + var6.substring(var2 + 1, var6.length());
                            var3 -= var4;
                        }

                        var5++;
                    }
                }

                if (var6 != null && !isValueUsable(var6, 7)) {
                    var6 = null;
                }

//#if CFG_skipNotifyDestroyedOnExit
                u_str_h = var6;
//#elif DEV_KU990
                k_str_h = var6;
//#else
                promoText = var6;
//#endif
            }
        }
    }

//#if DEV_S40V3A || DEV_S40V6C300
    private static void um_a_73(int var0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
    private static void um_a_72(int var0) {
//#elif DEV_KE970
    private static void um_a_70(int var0) {
//#elif DEV_KS360
    private static void um_a_69(int var0) {
//#elif DEV_C702
    private static void um_a_71(int var0) {
//#else
    private static void loadStep(int var0) {
//#endif
        byte[] var1 = null;
//#if CFG_skipNotifyDestroyedOnExit
        u_i_L = 0;
//#elif DEV_KU990
        k_i_L = 0;
//#else
        readPosition = 0;
//#endif
        switch (var0) {
            case -1:
//#if CFG_skipNotifyDestroyedOnExit
                u_aimage_b = new Image[u_i_J];
                u_aimage_c = new Image[u_i_V];
                (u_aaimage_a = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a[1] = new Image[u_astr_d.length];
                u_aaimage_a[2] = new Image[u_astr_e.length];
//#elif DEV_KU990
                k_aimage_b = new Image[k_i_J];
                k_aimage_c = new Image[k_i_V];
                k_aaimage_a = new Image[3][];
                k_aaimage_a[0] = new Image[k_astr_c.length];
                k_aaimage_a[1] = new Image[k_astr_d.length];
                k_aaimage_a[2] = new Image[k_astr_e.length];
//#else
                uiImages = new Image[uiImageCount];
                pageImages = new Image[pageCount];
                listIcons = new Image[3][];
                listIcons[0] = new Image[whatsNewKeys.length];
                listIcons[1] = new Image[bestSellerKeys.length];
                listIcons[2] = new Image[categoryKeys.length];
//#endif
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                var1 = readDataEntry(var0);

//#if CFG_skipNotifyDestroyedOnExit
                for (int var2 = 0; var2 < u_i_av; var2++) {
                    var0 = readU16(var1);
                    u_i_L += var0;
//#elif DEV_KU990
                for (int var2 = 0; var2 < k_i_av; var2++) {
                    int var3 = readU16(var1);
                    k_i_L += var3;
//#else
                for (int var2 = 0; var2 < languageIndex; var2++) {
                    int var3 = readU16(var1);
                    readPosition += var3;
//#endif
                }

                readU16(var1);
//#if CFG_skipNotifyDestroyedOnExit
                u_astr_f = new String[var0 = readU16(var1)];
                byte[] var3 = new byte[var0];
                System.arraycopy(var1, u_i_L, var3, 0, var0);
                u_i_L += var0;
                readU16(var1);
//#else
//#endif
                int var4;
//#if CFG_skipNotifyDestroyedOnExit
                u_as_a = new short[var4 = var1[u_i_L++] & 0xFF | (var1[u_i_L++] & 255) << 8];
//#elif DEV_KU990
                k_astr_f = new String[var4 = readU16(var1)];
                byte[] var5 = new byte[var4];
                System.arraycopy(var1, k_i_L, var5, 0, var4);
                k_i_L += var4;
                readU16(var1);
                int var6;
                k_as_a = new short[var6 = var1[k_i_L++] & 0xFF | (var1[k_i_L++] & 255) << 8];
//#else
                texts = new String[var4 = readU16(var1)];
                byte[] var5 = new byte[var4];
                System.arraycopy(var1, readPosition, var5, 0, var4);
                readPosition += var4;
                readU16(var1);
                int var6;
                textOffsets = new short[var6 = var1[readPosition++] & 0xFF | (var1[readPosition++] & 255) << 8];
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a[var5] = (short)((var1[u_i_L++] & 255) + ((var1[u_i_L++] & 255) << 8));
//#elif DEV_KU990
                for (int var7 = 0; var7 < var6 - 1; var7++) {
                    k_as_a[var7] = (short)((var1[k_i_L++] & 255) + ((var1[k_i_L++] & 255) << 8));
//#else
                for (int var7 = 0; var7 < var6 - 1; var7++) {
                    textOffsets[var7] = (short)((var1[readPosition++] & 255) + ((var1[readPosition++] & 255) << 8));
//#endif
                }

//#if CFG_skipNotifyDestroyedOnExit
                u_as_a[var4 - 1] = (short)var0;
//#elif DEV_KU990
                k_as_a[var6 - 1] = (short)var4;
//#else
                textOffsets[var6 - 1] = (short)var4;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a[var6] & '\uffff') - var0) != 0) {
//#elif DEV_KU990
                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = var8 == 0 ? 0 : k_as_a[var8 - 1] & 65535;
                    int var10;
                    if ((var10 = (k_as_a[var8] & '\uffff') - var9) != 0) {
//#else
                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = var8 == 0 ? 0 : textOffsets[var8 - 1] & 65535;
                    int var10;
                    if ((var10 = (textOffsets[var8] & '\uffff') - var9) != 0) {
//#endif
                        try {
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                            u_astr_f[var6] = new String(var3, var0, var7, "UTF-8");
                        } catch (Exception var8) {
//#elif DEV_KU990
                            StringBuffer var11 = new StringBuffer(var10 / 2 + 2);

                            for (int var12 = var9; var12 < var9 + var10; k_astr_f[var8] = var11.toString().toUpperCase()) {
                                if ((var5[var12] & 128) == 0) {
                                    var11.append((char)(var5[var12++] & 0xFF));
                                } else if ((var5[var12] & 224) == 192) {
                                    if (var12 + 1 >= var9 + var10 || (var5[var12 + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var11.append((char)((var5[var12++] & 31) << 6 | var5[var12++] & 63));
                                } else {
                                    if ((var5[var12] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (var12 + 2 >= var9 + var10 || (var5[var12 + 1] & 192) != 128 || (var5[var12 + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var11.append((char)((var5[var12++] & 15) << 12 | (var5[var12++] & 63) << 6 | var5[var12++] & 63));
                                }
                            }
                        } catch (Exception var13) {
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                            StringBuffer var8 = new StringBuffer(var7 / 2 + 2);

                            for (int var9 = var0; var9 < var0 + var7; u_astr_f[var6] = var8.toString().toUpperCase()) {
                                if ((var3[var9] & 128) == 0) {
                                    var8.append((char)(var3[var9++] & 0xFF));
                                } else if ((var3[var9] & 224) == 192) {
                                    if (var9 + 1 >= var0 + var7 || (var3[var9 + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var8.append((char)((var3[var9++] & 31) << 6 | var3[var9++] & 63));
                                } else {
                                    if ((var3[var9] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (var9 + 2 >= var0 + var7 || (var3[var9 + 1] & 192) != 128 || (var3[var9 + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var8.append((char)((var3[var9++] & 15) << 12 | (var3[var9++] & 63) << 6 | var3[var9++] & 63));
                                }
                            }
                        } catch (Exception var10) {
//#else
                            StringBuffer var11 = new StringBuffer(var10 / 2 + 2);

                            for (int var12 = var9; var12 < var9 + var10; texts[var8] = var11.toString().toUpperCase()) {
                                if ((var5[var12] & 128) == 0) {
                                    var11.append((char)(var5[var12++] & 0xFF));
                                } else if ((var5[var12] & 224) == 192) {
                                    if (var12 + 1 >= var9 + var10 || (var5[var12 + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var11.append((char)((var5[var12++] & 31) << 6 | var5[var12++] & 63));
                                } else {
                                    if ((var5[var12] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (var12 + 2 >= var9 + var10 || (var5[var12 + 1] & 192) != 128 || (var5[var12 + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var11.append((char)((var5[var12++] & 15) << 12 | (var5[var12++] & 63) << 6 | var5[var12++] & 63));
                                }
                            }
                        } catch (Exception var13) {
//#endif
                        }
                    }
                }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                if (u_z_f) {
                    u_command_a = new Command(getText(u_i_w), 4, 1);
                    u_command_b = new Command(getText(u_i_x), 2, 1);
                    boolean var9 = true;
                    var9 = true;
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                    }

                    u_canvas_a.addCommand(u_command_a);
                    u_canvas_a.addCommand(u_command_b);
//#elif DEV_KU990
                if (k_z_f) {
                    k_command_a = new Command(getText(k_i_w), 4, 1);
                    k_command_b = new Command(getText(k_i_x), 2, 1);
                    setCommands(true, true);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                if (u_z_f) {
                    u_command_a = new Command(getText(u_i_w), 4, 1);
                    u_command_b = new Command(getText(u_i_x), 2, 1);
                    boolean var11 = true;
                    var11 = true;
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                    }

                    u_canvas_a.addCommand(u_command_a);
                    u_canvas_a.addCommand(u_command_b);
//#else
                if (useCommandSoftKeys) {
                    okCommand = new Command(getText(okCommandTextId), 4, 1);
                    backCommand = new Command(getText(backCommandTextId), 2, 1);
                    setCommands(true, true);
//#endif
                    return;
                }
                break;
            case 2:
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                u_aimage_a = new Image[3];
                byte[] var10 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var10, 0, var1.length);
                var0 = readU16(var1);
                u_i_L = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var10, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(var10, 2, var0, 1, 16711680);
                int var11 = readU16(var1);
                u_ab_a = new byte[(readU16(var1) + 1) * (4 + u_i_aD)];
                var0 = var11 / (6 + u_i_aD);
//#elif DEV_KU990
                k_aimage_a = new Image[3];
                byte[] var14 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var14, 0, var1.length);
                int var15 = readU16(var1);
                k_i_L = 0;
                k_aimage_a[0] = readImage(var1);
                k_aimage_a[1] = recolorPngPalette(var14, 2, var15, 1, 46319);
                k_aimage_a[2] = recolorPngPalette(var14, 2, var15, 1, 16711680);
                int var16 = readU16(var1);
                k_ab_a = new byte[(readU16(var1) + 1) * (4 + k_i_aI)];
                int var17 = var16 / (6 + k_i_aI);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                u_aimage_a = new Image[3];
                byte[] var12 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var12, 0, var1.length);
                var0 = readU16(var1);
                u_i_L = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var12, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(var12, 2, var0, 1, 16711680);
                int var13 = readU16(var1);
                u_ab_a = new byte[(readU16(var1) + 1) * (4 + u_i_aI)];
                int var14 = var13 / (6 + u_i_aI);
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
                u_aimage_a = new Image[3];
                byte[] var12 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var12, 0, var1.length);
                var0 = readU16(var1);
                u_i_L = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var12, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(var12, 2, var0, 1, 16711680);
                int var13 = readU16(var1);
                u_ab_a = new byte[(readU16(var1) + 1) * (4 + u_i_aD)];
                int var14 = var13 / (6 + u_i_aD);
//#else
                fontImages = new Image[3];
                byte[] var14 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var14, 0, var1.length);
                int var15 = readU16(var1);
                readPosition = 0;
                fontImages[0] = readImage(var1);
                fontImages[1] = recolorPngPalette(var14, 2, var15, 1, 46319);
                fontImages[2] = recolorPngPalette(var14, 2, var15, 1, 16711680);
                int var16 = readU16(var1);
                glyphTable = new byte[(readU16(var1) + 1) * (4 + glyphRecordExtraBytes)];
                int var17 = var16 / (6 + glyphRecordExtraBytes);
//#endif

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                for (int var12 = 0; var12 < var0; var12++) {
                    int var13 = readU16(var1) * (4 + u_i_aD);
                    System.arraycopy(var1, u_i_L, u_ab_a, var13, 4 + u_i_aD);
                    u_i_L = u_i_L + 4 + u_i_aD;
//#elif DEV_KU990
                for (int var18 = 0; var18 < var17; var18++) {
                    int var19 = readU16(var1) * (4 + k_i_aI);
                    System.arraycopy(var1, k_i_L, k_ab_a, var19, 4 + k_i_aI);
                    k_i_L = k_i_L + 4 + k_i_aI;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                for (int var15 = 0; var15 < var14; var15++) {
                    var0 = readU16(var1) * (4 + u_i_aI);
                    System.arraycopy(var1, u_i_L, u_ab_a, var0, 4 + u_i_aI);
                    u_i_L = u_i_L + 4 + u_i_aI;
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
                for (int var15 = 0; var15 < var14; var15++) {
                    var0 = readU16(var1) * (4 + u_i_aD);
                    System.arraycopy(var1, u_i_L, u_ab_a, var0, 4 + u_i_aD);
                    u_i_L = u_i_L + 4 + u_i_aD;
//#else
                for (int var18 = 0; var18 < var17; var18++) {
                    int var19 = readU16(var1) * (4 + glyphRecordExtraBytes);
                    System.arraycopy(var1, readPosition, glyphTable, var19, 4 + glyphRecordExtraBytes);
                    readPosition = readPosition + 4 + glyphRecordExtraBytes;
//#endif
                }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
                u_i_h = (u_i_M = u_ab_a[32 * (4 + u_i_aD) + u_i_Q]) == 13 ? 0 : -1;
//#elif DEV_KU990
                k_i_M = k_ab_a[32 * (4 + k_i_aI) + k_i_Q];
                k_i_j = k_i_M == 13 ? 0 : -1;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                u_i_h = (u_i_M = u_ab_a[32 * (4 + u_i_aI) + u_i_Q]) == 13 ? 0 : -1;
//#else
                fontLineHeight = glyphTable[32 * (4 + glyphRecordExtraBytes) + glyphFieldHeight];
                letterSpacing = fontLineHeight == 13 ? 0 : -1;
//#endif
                formatPromoText();
                return;
            case 3:
                var1 = readDataEntry(var0);

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                for (int var14 = 0; var14 < u_i_J; var14++) {
                    if (var14 != 13 && var14 != 12) {
                        u_aimage_b[var14] = readImage(var1);
                    }
//#elif DEV_KU990
                for (int var20 = 0; var20 < k_i_J; var20++) {
                    k_aimage_b[var20] = readImage(var1);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                for (int var16 = 0; var16 < u_i_J; var16++) {
                    u_aimage_b[var16] = readImage(var1);
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
                for (int var16 = 0; var16 < u_i_J; var16++) {
                    if (var16 != 13 && var16 != 12) {
                        u_aimage_b[var16] = readImage(var1);
                    }
//#else
                for (int var20 = 0; var20 < uiImageCount; var20++) {
                    if (var20 != 13 && var20 != 12) {
                        uiImages[var20] = readImage(var1);
                    }
//#endif
                }

//#if CFG_skipNotifyDestroyedOnExit
                return;
//#elif DEV_KU990
                if (k_image_d != null) {
                    k_aimage_b[8] = k_image_d;
                    k_aimage_b[9] = k_image_c;
                }

                if (k_image_i != null) {
                    k_aimage_b[4] = k_image_g;
                    k_aimage_b[5] = k_image_i;
                    k_aimage_b[6] = k_image_h;
                    k_aimage_b[7] = k_image_j;
                }

                if (k_image_e != null) {
                    k_aimage_b[13] = k_image_f;
                    k_aimage_b[12] = k_image_e;
                }

                if (k_image_k != null) {
                    k_aimage_b[10] = k_image_k;
                }

                if (k_image_k != null) {
                    k_aimage_b[10] = k_image_k;
                    return;
                }
                break;
//#else
                if (overrideUiImage8 != null) {
                    uiImages[8] = overrideUiImage8;
                    uiImages[9] = overrideUiImage9;
                }

                if (overrideUiImage5 != null) {
                    uiImages[4] = overrideUiImage4;
                    uiImages[5] = overrideUiImage5;
                    uiImages[6] = overrideUiImage6;
                    uiImages[7] = overrideUiImage7;
                }

                if (overrideUiImage12 != null) {
                    uiImages[13] = overrideUiImage13;
                    uiImages[12] = overrideUiImage12;
                }

                if (overrideUiImage10 != null) {
                    uiImages[10] = overrideUiImage10;
                }

                if (overrideUiImage10 != null) {
                    uiImages[10] = overrideUiImage10;
                    return;
                }
                break;
//#endif
            case 4:
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                for (int var15 = 0; var15 < u_i_U; var15++) {
                    u_aimage_c[var15] = readImage(readDataEntry(var0));
//#elif DEV_KU990
                for (int var21 = 0; var21 < k_i_U; var21++) {
                    k_aimage_c[var21] = readImage(readDataEntry(var0));
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                for (int var17 = 0; var17 < u_i_U; var17++) {
                    u_aimage_c[var17] = readImage(readDataEntry(var0));
//#else
                for (int var21 = 0; var21 < promoCount; var21++) {
                    pageImages[var21] = readImage(readDataEntry(var0));
//#endif
                }

                return;
            case 5:
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                byte[] var16 = readBlock(var1 = readDataEntry(var0));
                int var17 = var16.length;
                byte var18 = 0;
                u_aimage_c[u_i_l] = Image.createImage(var16, var18, var17);
//#elif DEV_KU990
                byte[] var22 = readBlock(var1 = readDataEntry(var0));
                k_aimage_c[k_i_l] = createImage(var22, 0, var22.length);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                byte[] var18 = readBlock(var1 = readDataEntry(var0));
                int var19 = var18.length;
                byte var20 = 0;
                u_aimage_c[u_i_l] = Image.createImage(var18, var20, var19);
//#else
                byte[] var22 = readBlock(var1 = readDataEntry(var0));
                pageImages[promoPageIndex] = createImage(var22, 0, var22.length);
//#endif

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                for (int var19 = 0; var19 < u_i_av; var19++) {
//#elif DEV_KU990
                for (int var23 = 0; var23 < k_i_av; var23++) {
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                for (int var21 = 0; var21 < u_i_av; var21++) {
//#else
                for (int var23 = 0; var23 < languageIndex; var23++) {
//#endif
                    readImage(var1);
                }

//#if CFG_skipNotifyDestroyedOnExit
                u_image_a = readImage(var1);
//#elif DEV_KU990
                k_image_a = readImage(var1);
//#else
                promoBadgeImage = readImage(var1);
//#endif
                return;
            case 6:
            case 7:
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                int var20 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var21 = var0 == 6 ? 0 : 1;
//#elif DEV_KU990
                int var24 = (var0 == 6 ? k_astr_c.length : k_astr_d.length) - 1;
                int var25 = var0 == 6 ? 0 : 1;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                int var22 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var23 = var0 == 6 ? 0 : 1;
//#else
                int var24 = (var0 == 6 ? whatsNewKeys.length : bestSellerKeys.length) - 1;
                int var25 = var0 == 6 ? 0 : 1;
//#endif
                var1 = readDataEntry(var0);

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                int var22;
                for (var22 = 0; var22 < var20; var22++) {
                    u_aaimage_a[var21][var22] = readImage(var1);
//#elif DEV_KU990
                int var26;
                for (var26 = 0; var26 < var24; var26++) {
                    k_aaimage_a[var25][var26] = readImage(var1);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                int var24;
                for (var24 = 0; var24 < var22; var24++) {
                    u_aaimage_a[var23][var24] = readImage(var1);
//#else
                int var26;
                for (var26 = 0; var26 < var24; var26++) {
                    listIcons[var25][var26] = readImage(var1);
//#endif
                }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                u_aaimage_a[var21][var22] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m : u_i_n] = u_aimage_b[10];
//#elif DEV_KU990
                k_aaimage_a[var25][var26] = k_aimage_b[11];
                k_aimage_c[var0 == 6 ? k_i_m : k_i_n] = k_aimage_b[10];
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                u_aaimage_a[var23][var24] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m : u_i_n] = u_aimage_b[10];
//#else
                listIcons[var25][var26] = uiImages[11];
                pageImages[var0 == 6 ? whatsNewPageIndex : bestSellersPageIndex] = uiImages[10];
//#endif
                return;
            case 8:
                var1 = readDataEntry(var0);
//#if CFG_skipNotifyDestroyedOnExit
                u_aimage_c[u_i_o] = readImage(var1);
                if ((u_astr_b[u_i_av].equals("JP") || u_astr_b[u_i_av].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(var1);
//#elif DEV_KU990
                k_aimage_c[k_i_o] = readImage(var1);
                if ((k_astr_a[k_i_av].equals("JP") || k_astr_a[k_i_av].equals("DOCOMO")) && k_image_b == null) {
                    k_image_b = readImage(var1);
//#else
                pageImages[operatorPageIndex] = readImage(var1);
                if ((languageCodes[languageIndex].equals("JP") || languageCodes[languageIndex].equals("DOCOMO")) && operatorTextImage == null) {
                    operatorTextImage = readImage(var1);
//#endif
                    return;
                }
                break;
            default:
//#if CFG_skipNotifyDestroyedOnExit
                if (var0 == u_ai_a[0]) {
//#elif DEV_KU990
                if (var0 == k_ai_a[0]) {
//#else
                if (var0 == maybeOperatorOnlyEntryIds[0]) {
//#endif
                    var1 = readDataEntry(var0);
//#if CFG_skipNotifyDestroyedOnExit
                    u_aimage_c[u_i_p] = readImage(var1);
//#elif DEV_KU990
                    k_aimage_c[k_i_p] = readImage(var1);
//#else
                    pageImages[landingPageIndex] = readImage(var1);
//#endif
                    return;
                }

//#if CFG_skipNotifyDestroyedOnExit
                if (var0 == u_i_i) {
//#elif DEV_KU990
                if (var0 == k_i_k) {
//#else
                if (var0 == releaseDataStepId) {
//#endif
                    releaseDataTable();
                }
        }
    }

    private static void releaseResources(boolean var0) {
//#if CFG_skipNotifyDestroyedOnExit
        for (int var1 = 0; var1 < u_aaimage_a.length; var1++) {
            if (u_aaimage_a[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a[var1].length; var2++) {
                    u_aaimage_a[var1][var2] = null;
//#elif DEV_KU990
        for (int var1 = 0; var1 < k_aaimage_a.length; var1++) {
            if (k_aaimage_a[var1] != null) {
                for (int var2 = 0; var2 < k_aaimage_a[var1].length; var2++) {
                    k_aaimage_a[var1][var2] = null;
//#else
        for (int var1 = 0; var1 < listIcons.length; var1++) {
            if (listIcons[var1] != null) {
                for (int var2 = 0; var2 < listIcons[var1].length; var2++) {
                    listIcons[var1][var2] = null;
//#endif
                }
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
//#elif DEV_KU990
        for (int var3 = 0; var3 < k_aimage_c.length; var3++) {
            k_aimage_c[var3] = null;
//#else
        for (int var3 = 0; var3 < pageImages.length; var3++) {
            pageImages[var3] = null;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_image_a = null;
        u_image_b = null;
//#elif DEV_KU990
        k_image_a = null;
        k_image_b = null;
//#else
        promoBadgeImage = null;
        operatorTextImage = null;
//#endif
        if (var0) {
            releaseDataTable();
//#if CFG_skipNotifyDestroyedOnExit
            u_ab_a = null;
            u_aimage_a = null;
//#elif DEV_KU990
            k_ab_a = null;
            k_aimage_a = null;
//#else
            glyphTable = null;
            fontImages = null;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var4 = 0; var4 < u_i_J; var4++) {
                u_aimage_b[var4] = null;
//#elif DEV_KU990
            for (int var4 = 0; var4 < k_i_J; var4++) {
                k_aimage_b[var4] = null;
//#else
            for (int var4 = 0; var4 < uiImageCount; var4++) {
                uiImages[var4] = null;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            u_aimage_b = null;
            u_as_a = null;
            u_astr_f = null;
            u_ai_c = null;
            u_str_i = null;
            u_aimage_c = null;
            u_aaimage_a = null;
            u_image_c = null;
            u_image_d = null;
            u_image_e = null;
            u_image_f = null;
            u_image_g = null;
            u_image_h = null;
            u_image_i = null;
            u_image_j = null;
            u_image_k = null;
//#elif DEV_KU990
            k_aimage_b = null;
            k_as_a = null;
            k_astr_f = null;
            k_ai_c = null;
            k_str_i = null;
            k_aimage_c = null;
            k_aaimage_a = (Image[][])null;
            k_image_c = null;
            k_image_d = null;
            k_image_e = null;
            k_image_f = null;
            k_image_g = null;
            k_image_h = null;
            k_image_i = null;
            k_image_j = null;
            k_image_k = null;
//#else
            uiImages = null;
            textOffsets = null;
            texts = null;
            lineWidths = null;
            loadingMessage = null;
            pageImages = null;
            listIcons = (Image[][])null;
            overrideUiImage9 = null;
            overrideUiImage8 = null;
            overrideUiImage12 = null;
            overrideUiImage13 = null;
            overrideUiImage4 = null;
            overrideUiImage6 = null;
            overrideUiImage5 = null;
            overrideUiImage7 = null;
            overrideUiImage10 = null;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var5 = 0; var5 < u_aimage_d.length; var5++) {
                u_aimage_d[var5] = null;
//#elif DEV_KU990
            for (int var5 = 0; var5 < k_aimage_d.length; var5++) {
                k_aimage_d[var5] = null;
//#else
            for (int var5 = 0; var5 < unusedPromoImages.length; var5++) {
                unusedPromoImages[var5] = null;
//#endif
            }
        }

        System.gc();
    }

    public static void setSuspended(boolean var0) {
        if (!var0) {
//#if CFG_skipNotifyDestroyedOnExit
            if (u_i_X == 5) {
                u_i_X = u_i_aa;
                u_i_ab = -1;
//#elif DEV_KU990
            if (k_i_X == 5) {
                k_i_X = k_i_aa;
                k_i_ab = -1;
//#else
            if (state == 5) {
                state = savedState;
                loadStep = -1;
//#endif
            }
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        } else {
            if (u_i_X == 0 || u_i_X == 2) {
                u_i_aa = u_i_X;
                u_i_X = 5;
            }
//#elif DEV_KU990
        } else {
            if (k_i_X == 0 || k_i_X == 2) {
                k_i_aa = k_i_X;
                k_i_X = 5;
            }

            km_d_546();
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        } else {
            if (u_i_X == 0 || u_i_X == 2) {
                u_i_aa = u_i_X;
                u_i_X = 5;
            }

            km_d_546();
//#else
        } else if (state == 0 || state == 2) {
            savedState = state;
            state = 5;
//#endif
        }
    }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_V8 || DEV_Z140V || DEV_ZV10
    public static boolean updateAndHandleKey(int var0) {
        if (!u_z_h) {
//#elif DEV_S40V6C300
    public static boolean updateAndHandleKey(int var0) {
        if (u_z_n) {
            return !u_z_i ? true : u_i_X == 4;
        }

        if (!u_z_h) {
//#elif DEV_KU990
    public static boolean updateAndHandleKey(int var0) {
        if (k_z_n) {
            return !k_z_i ? true : k_i_X == 4;
        }

        if (!k_z_h) {
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    public static boolean km_a_97(int var0) {
        if (!u_z_h) {
//#else
    public static boolean updateAndHandleKey(int var0) {
        if (maybeIsHeadlessMode) {
            return !maybeFinishOnDone ? true : state == 4;
        }

        if (!isIgpAvailable) {
//#endif
            return true;
        }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        u_i_Y = var0;
        switch (u_i_X) {
//#elif DEV_KU990
        if (k_z_l) {
            k_z_l = false;
        } else {
            k_i_Y = var0;
        }

        switch (k_i_X) {
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        if (u_z_l) {
            u_z_l = false;
        } else {
            u_i_Y = var0;
        }

        switch (u_i_X) {
//#else
        currentKey = var0;
        switch (state) {
//#endif
            case 0:
//#if CFG_useCallSerially
                if (u_i_ab >= u_i_ac) {
                    um_e_296();
                    u_i_X = 1;
//#elif DEV_S40V6C300
                if (u_i_ab >= u_i_ac) {
                    um_f_307();
                    u_i_X = 1;
//#elif DEV_KU990
                if (k_i_ab >= k_i_ac) {
                    wrapAllTexts();
                    k_i_X = 1;
//#elif DEV_GS290 || DEV_KP500
                if (u_i_ab >= u_i_ac) {
                    um_f_323();
                    u_i_X = 1;
//#elif DEV_KE970
                if (u_i_ab >= u_i_ac) {
                    um_e_292();
                    u_i_X = 1;
//#elif DEV_KM900
                if (u_i_ab >= u_i_ac) {
                    um_f_326();
                    u_i_X = 1;
//#elif DEV_KS360
                if (u_i_ab >= u_i_ac) {
                    um_e_293();
                    u_i_X = 1;
//#elif DEV_V8
                if (u_i_ab >= u_i_ac) {
                    um_e_290();
                    u_i_X = 1;
//#elif DEV_GTM8800
                if (u_i_ab >= u_i_ac) {
                    um_f_327();
                    u_i_X = 1;
//#elif DEV_SGHI900
                if (u_i_ab >= u_i_ac) {
                    um_f_322();
                    u_i_X = 1;
//#elif CFG_screenHeight_480
                if (u_i_ab >= u_i_ac) {
                    um_f_328();
                    u_i_X = 1;
//#elif DEV_F480
                if (u_i_ab >= u_i_ac) {
                    um_f_325();
                    u_i_X = 1;
//#elif DEV_Z140V || DEV_ZV10
                if (u_i_ab >= u_i_ac) {
                    um_e_299();
                    u_i_X = 1;
//#elif DEV_C702
                if (u_i_ab >= u_i_ac) {
                    um_e_294();
                    u_i_X = 1;
//#elif CFG_screenHeight_360
                if (u_i_ab >= u_i_ac) {
                    um_f_324();
                    u_i_X = 1;
//#else
                if (loadStep >= loadStepCount) {
                    wrapAllTexts();
                    state = 1;
//#endif
                    onPageSelected();
                } else {
//#if DEV_S40V3A || DEV_S40V6C300
                    um_a_73(u_i_ab);
//#elif DEV_S40V51MB || DEV_S40V5600KB
                    um_a_72(u_i_ab);
//#elif DEV_KU990
                    loadStep(k_i_ab);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                    loadStep(u_i_ab);
//#elif DEV_KE970
                    um_a_70(u_i_ab);
//#elif DEV_KS360
                    um_a_69(u_i_ab);
//#elif DEV_C702
                    um_a_71(u_i_ab);
//#else
                    loadStep(loadStep);
//#endif
                }

//#if CFG_skipNotifyDestroyedOnExit
                u_i_ab++;
//#elif DEV_KU990
                k_i_ab++;
//#else
                loadStep++;
//#endif
                break;
            case 1:
//#if CFG_skipNotifyDestroyedOnExit
                switch (u_i_Y) {
//#elif DEV_KU990
                switch (k_i_Y) {
//#else
                switch (currentKey) {
//#endif
                    case 21:
//#if CFG_skipNotifyDestroyedOnExit
                        if (u_z_k && u_i_ah > 0 && --u_i_ah - u_i_ag < 0) {
                            u_i_ag--;
//#elif DEV_KU990
                        if (k_z_k && k_i_ah > 0) {
                            k_i_ah--;
                            if (k_i_ah - k_i_ag < 0) {
                                k_i_ag--;
                                return false;
                            }
//#else
                        if (isListPage && selectedItem > 0) {
                            selectedItem--;
                            if (selectedItem - firstVisibleRow < 0) {
                                firstVisibleRow--;
                                return false;
                            }
//#endif
                        }

                        return false;
                    case 22:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    default:
                        return false;
                    case 23:
//#if CFG_skipNotifyDestroyedOnExit
                        if (u_i_an <= 1) {
//#elif DEV_KU990
                        if (k_i_an <= 1) {
//#else
                        if (availablePageCount <= 1) {
//#endif
                            return false;
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        if (u_i_Z == 0) {
                            u_i_Z = u_i_V - 1;
//#elif DEV_KU990
                        if (k_i_Z == 0) {
                            k_i_Z = k_i_V - 1;
//#else
                        if (currentPage == 0) {
                            currentPage = pageCount - 1;
//#endif
                        } else {
//#if CFG_skipNotifyDestroyedOnExit
                            u_i_Z--;
//#elif DEV_KU990
                            k_i_Z--;
//#else
                            currentPage--;
//#endif
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        while (!u_az_b[u_i_Z]) {
                            if (u_i_Z == 0) {
                                u_i_Z = u_i_V - 1;
//#elif DEV_KU990
                        while (!k_az_b[k_i_Z]) {
                            if (k_i_Z == 0) {
                                k_i_Z = k_i_V - 1;
//#else
                        while (!isPageAvailable[currentPage]) {
                            if (currentPage == 0) {
                                currentPage = pageCount - 1;
//#endif
                            } else {
//#if CFG_skipNotifyDestroyedOnExit
                                u_i_Z--;
//#elif DEV_KU990
                                k_i_Z--;
//#else
                                currentPage--;
//#endif
                            }
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        u_z_d = true;
//#elif DEV_KU990
                        k_z_d = true;
//#else
                        isLeftArrowFlashing = true;
//#endif
                    case 24:
//#if CFG_skipNotifyDestroyedOnExit
                        if (u_i_an > 1) {
                            if (!u_z_d) {
                                if (u_i_Z == u_i_V - 1) {
                                    u_i_Z = 0;
//#elif DEV_KU990
                        if (k_i_an > 1) {
                            if (!k_z_d) {
                                if (k_i_Z == k_i_V - 1) {
                                    k_i_Z = 0;
//#else
                        if (availablePageCount > 1) {
                            if (!isLeftArrowFlashing) {
                                if (currentPage == pageCount - 1) {
                                    currentPage = 0;
//#endif
                                } else {
//#if CFG_skipNotifyDestroyedOnExit
                                    u_i_Z++;
//#elif DEV_KU990
                                    k_i_Z++;
//#else
                                    currentPage++;
//#endif
                                }

//#if CFG_skipNotifyDestroyedOnExit
                                while (!u_az_b[u_i_Z]) {
                                    if (u_i_Z == u_i_V - 1) {
                                        u_i_Z = 0;
//#elif DEV_KU990
                                while (!k_az_b[k_i_Z]) {
                                    if (k_i_Z == k_i_V - 1) {
                                        k_i_Z = 0;
//#else
                                while (!isPageAvailable[currentPage]) {
                                    if (currentPage == pageCount - 1) {
                                        currentPage = 0;
//#endif
                                    } else {
//#if CFG_skipNotifyDestroyedOnExit
                                        u_i_Z++;
//#elif DEV_KU990
                                        k_i_Z++;
//#else
                                        currentPage++;
//#endif
                                    }
                                }

//#if CFG_skipNotifyDestroyedOnExit
                                u_z_e = true;
//#elif DEV_KU990
                                k_z_e = true;
//#else
                                isRightArrowFlashing = true;
//#endif
                            }

//#if CFG_skipNotifyDestroyedOnExit
                            u_i_ag = 0;
                            u_i_ah = 0;
//#elif DEV_KU990
                            k_i_ag = 0;
                            k_i_ah = 0;
//#else
                            firstVisibleRow = 0;
                            selectedItem = 0;
//#endif
                            onPageSelected();
                        }

                        return false;
                    case 25:
                    case 27:
//#if CFG_skipNotifyDestroyedOnExit
                        u_i_X = 6;
//#elif DEV_KU990
                        k_i_X = 6;
//#else
                        state = 6;
//#endif
                        return false;
                    case 26:
//#if CFG_skipNotifyDestroyedOnExit
                        u_i_X = 4;
//#elif DEV_KU990
                        k_i_X = 4;
//#else
                        state = 4;
//#endif
                        return false;
                    case 32:
//#if CFG_skipNotifyDestroyedOnExit
                        if (u_z_k && u_i_ah < u_i_ae - 1 && ++u_i_ah - u_i_ag >= u_i_af) {
                            u_i_ag++;
//#elif DEV_KU990
                        if (k_z_k && k_i_ah < k_i_ae - 1) {
                            k_i_ah++;
                            if (k_i_ah - k_i_ag >= k_i_af) {
                                k_i_ag++;
                                return false;
                            }
//#else
                        if (isListPage && selectedItem < listItemCount - 1) {
                            selectedItem++;
                            if (selectedItem - firstVisibleRow >= visibleRowCount) {
                                firstVisibleRow++;
                                return false;
                            }
//#endif
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
//#if DEV_S40V3A
                var0 = u_i_Z;
                um_a_73(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_296();
                u_i_X = 1;
//#elif DEV_S40V51MB || DEV_S40V5600KB
                var0 = u_i_Z;
                um_a_72(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_296();
                u_i_X = 1;
//#elif DEV_S40V6C300
                var0 = u_i_Z;
                um_a_73(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_307();
                u_i_X = 1;
//#elif DEV_KU990
                k_i_ab = getDataEntryForPage(k_i_Z);
                loadStep(k_i_ab);
                wrapAllTexts();
                k_i_X = 1;
//#elif DEV_GS290 || DEV_KP500
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_323();
                u_i_X = 1;
//#elif DEV_KE970
                var0 = u_i_Z;
                um_a_70(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_292();
                u_i_X = 1;
//#elif DEV_KM900
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_326();
                u_i_X = 1;
//#elif DEV_KS360
                var0 = u_i_Z;
                um_a_69(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_293();
                u_i_X = 1;
//#elif DEV_V8
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_290();
                u_i_X = 1;
//#elif DEV_GTM8800
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_327();
                u_i_X = 1;
//#elif DEV_SGHI900
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_322();
                u_i_X = 1;
//#elif CFG_screenHeight_480
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_328();
                u_i_X = 1;
//#elif DEV_F480
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_325();
                u_i_X = 1;
//#elif DEV_Z140V || DEV_ZV10
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_299();
                u_i_X = 1;
//#elif DEV_C702
                var0 = u_i_Z;
                um_a_71(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_e_294();
                u_i_X = 1;
//#elif CFG_screenHeight_360
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_324();
                u_i_X = 1;
//#else
                loadStep = getDataEntryForPage(currentPage);
                loadStep(loadStep);
                wrapAllTexts();
                state = 1;
//#endif
                break;
            case 3:
//#if CFG_skipNotifyDestroyedOnExit
                switch (u_i_Y) {
//#elif DEV_KU990
                switch (k_i_Y) {
//#else
                switch (currentKey) {
//#endif
                    case 25:
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                        u_str_g = null;
//#elif DEV_KU990
                        k_str_g = k_str_f;
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
                        u_str_d = null;
//#else
                        pendingUrl = maybePendingConfirmUrl;
//#endif
                        return false;
                    case 26:
//#if CFG_skipNotifyDestroyedOnExit
                        u_i_X = 1;
                        u_str_f = null;
//#elif DEV_KU990
                        k_i_X = 1;
                        k_str_f = null;
//#else
                        state = 1;
                        maybePendingConfirmUrl = null;
//#endif
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
//#if CFG_skipNotifyDestroyedOnExit
                if (u_z_f) {
                    u_canvas_a.setCommandListener(u_commandListener_a);
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                        u_command_b = null;
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                        u_command_a = null;
                    }
//#elif DEV_KU990
                if (k_z_f) {
                    k_canvas_a.setCommandListener(k_commandListener_a);
                    removeCommands();
//#else
                if (useCommandSoftKeys) {
                    canvas.setCommandListener(hostCommandListener);
                    removeCommands();
//#endif
                }

//#if CFG_skipNotifyDestroyedOnExit
                u_z_g = false;
//#elif DEV_KU990
                k_z_g = false;
//#else
                isActive = false;
//#endif
                return true;
            case 5:
            default:
                break;
            case 6:
//#if CFG_skipNotifyDestroyedOnExit
                String var1 = u_astr_g[u_i_Z];
                if (u_z_k) {
                    var1 = u_aastr_a[u_i_ad][u_i_ah];
//#elif DEV_KU990
                String var1 = null;
                var1 = k_astr_g[k_i_Z];
                if (k_z_k) {
                    var1 = k_aastr_a[k_i_ad][k_i_ah];
//#else
                String var1 = null;
                var1 = pageUrls[currentPage];
                if (isListPage) {
                    var1 = listUrls[currentList][selectedItem];
//#endif
                }

                if (var1 != null && var1.length() > 0) {
//#if CFG_skipNotifyDestroyedOnExit
                    if (u_z_b) {
//#elif DEV_KU990
                    if (k_z_b) {
//#else
                    if (isRedirectTemplate) {
//#endif
                        int var2;
                        if ((var2 = var1.indexOf("&lg=")) == -1) {
//#if CFG_skipNotifyDestroyedOnExit
                            var1 = var1 + "&lg=" + u_astr_b[u_i_av];
//#elif DEV_KU990
                            var1 = var1 + "&lg=" + k_astr_a[k_i_av];
//#else
                            var1 = var1 + "&lg=" + languageCodes[languageIndex];
//#endif
                        } else {
//#if CFG_skipNotifyDestroyedOnExit
                            var1 = var1.substring(0, var2) + "&lg=" + u_astr_b[u_i_av] + var1.substring(var2 + "&lg=".length() + 2);
//#elif DEV_KU990
                            var1 = var1.substring(0, var2) + "&lg=" + k_astr_a[k_i_av] + var1.substring(var2 + "&lg=".length() + 2);
//#else
                            var1 = var1.substring(0, var2) + "&lg=" + languageCodes[languageIndex] + var1.substring(var2 + "&lg=".length() + 2);
//#endif
                        }
                    }

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                    u_str_g = var1;
//#elif DEV_KU990
                    k_str_g = var1;
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
                    u_str_d = var1;
//#else
                    pendingUrl = var1;
//#endif
                }
        }

        return false;
    }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
//#elif DEV_KU990
    public static void km_a_105(int var0, int var1) {
        int var2;
        if ((var2 = km_b_417(var0, var1)) != 0) {
            k_i_Y = var2;
            k_z_l = true;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    public static void km_a_105(int var0, int var1) {
        if ((var0 = km_b_417(var0, var1)) != 0) {
            u_i_Y = var0;
            u_z_l = true;
//#else
    private static void onPageSelected() {
        captionTextId = currentPage;
        selectedItem = 0;
        listItemCount = 0;
        firstVisibleRow = 0;
        isListPage = false;
        hasButton = pageUrls[currentPage] != null && pageUrls[currentPage].length() > 0 && pageUrls[currentPage].compareTo("DEL") != 0;
        if (currentPage == whatsNewPageIndex) {
            currentList = 0;
            isListPage = true;
            hasButton = false;
//#endif
        }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }
//#elif DEV_KU990
        k_i_aA = 0;
        k_z_m = false;
    }

    public static void km_b_419(int var0, int var1) {
        int var2;
        if ((var2 = km_b_417(var0, var1)) != 0) {
            k_i_aA = var2;
        }
    }

    public static void km_c_522(int var0, int var1) {
        k_i_Y = 0;
        k_i_aA = 0;
        k_z_m = false;
        km_b_419(var0, var1);
    }

    private static int km_b_417(int var0, int var1) {
        if (var0 < 1 || var1 < 1) {
            return 0;
        }
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        u_i_aA = 0;
        u_z_m = false;
    }
//#else
        if (currentPage == bestSellersPageIndex) {
            currentList = 1;
            isListPage = true;
            hasButton = false;
        }
//#endif

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_s;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_t;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
//#elif DEV_KU990
        if (k_i_X != 0 && k_z_g) {
            if (k_z_k) {
                int var2 = k_i_ax * 5 / 100;
                int var3 = 1 + var2 + k_aimage_b[5].getWidth();
                int var4 = k_i_aw * 1 / 100;
                int var5 = var3 + k_aaimage_a[k_i_ad][0].getWidth() + var4;
                var4 *= 3;
                boolean var6 = var0 > k_i_aj + var4 && var0 < k_i_aj + k_i_al - var4;

                for (int var7 = k_i_ag; var7 < k_i_ag + k_i_af; var7++) {
                    if (var6 && var1 > k_i_aF + k_i_am * (var7 - k_i_ag) && var1 < k_i_aF + k_i_am * (var7 - k_i_ag) + k_i_am) {
                        if (k_i_ah == var7) {
                            return 25;
                        }

                        k_i_ah = var7;
                        return 0;
                    }
                }

                if (var6) {
                    var6 = var0 > k_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < k_i_aw - (k_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (k_i_af < k_i_ae && var6) {
                    if (k_i_ah > 0 && var1 > k_i_aG - (var5 - 2) / 2 && var1 < k_i_aG + (var5 - 2)) {
                        return 21;
                    }

                    if (k_i_ah < k_i_ae - 1 && var1 > k_i_aH - (var5 - 2) / 2 && var1 < k_i_aH + (var5 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > k_i_at && var0 < k_i_at + k_i_ar && var1 > k_i_au && var1 < k_i_au + k_i_as) {
                return 27;
            }

            int var8 = k_i_aw - k_aimage_b[7].getWidth();
            int var9 = (k_i_ax >> 1) - k_aimage_b[7].getHeight();
            int var10 = k_aimage_b[7].getHeight() * 2;
            int var11 = k_aimage_b[7].getWidth() * 2;
            if (var1 > var9 && var1 < var9 + var10) {
                if (var0 > 0 && var0 < 0 + var11) {
                    return 23;
                }

                if (var0 > var8 - var11 / 2 && var0 < var8 + var11) {
                    return 24;
                }
            }

            if (k_z_f) {
                return 0;
            }

            if (var1 >= k_i_ax - k_aimage_b[13].getHeight() * 2 && var1 <= k_i_ax) {
                if (var0 > k_i_e && var0 < k_aimage_b[13].getWidth() * 2 + k_i_e) {
                    k_z_m = true;
                    return 25;
                }

                if (var0 > k_i_aw - k_i_f - k_aimage_b[13].getWidth() * 2 && var0 < k_i_aw - k_i_f) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        k_i_Y = 0;
        k_i_aA = 0;
        k_z_l = true;
        k_z_m = false;
    }

    private static void onPageSelected() {
        k_i_ap = k_i_Z;
        k_i_ah = 0;
        k_i_ae = 0;
        k_i_ag = 0;
        k_z_k = false;
        k_z_j = k_astr_g[k_i_Z] != null && k_astr_g[k_i_Z].length() > 0 && k_astr_g[k_i_Z].compareTo("DEL") != 0;
        if (k_i_Z == k_i_m) {
            k_i_ad = 0;
            k_z_k = true;
            k_z_j = false;
        }

        if (k_i_Z == k_i_n) {
            k_i_ad = 1;
            k_z_k = true;
            k_z_j = false;
        }

        if (k_i_Z == k_i_o || k_i_Z == k_i_p) {
            k_z_j = true;
        }

        k_i_aq = k_i_y;
        if (k_ai_e[k_i_Z] == 4) {
            k_i_aq = k_i_z;
        }

        if (k_z_k) {
            k_i_ae = k_ai_d[k_i_ad];
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    public static void km_b_419(int var0, int var1) {
        if ((var0 = km_b_417(var0, var1)) != 0) {
            u_i_aA = var0;
//#else
        if (currentPage == operatorPageIndex || currentPage == landingPageIndex) {
            hasButton = true;
        }

        currentButtonTextId = defaultButtonTextId;
        if (pageKinds[currentPage] == 4) {
            currentButtonTextId = promoButtonTextId;
        }

        if (isListPage) {
            listItemCount = listItemCounts[currentList];
//#endif
        }
    }

//#if DEV_S40V3A
    public static void um_a_165(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_252(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R = 0;
                            var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                            drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
//#elif DEV_S40V51MB || DEV_S40V5600KB
    public static void um_a_164(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_252(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R = 0;
                            var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                            drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
//#elif DEV_S40V6C300
    public static void um_a_164(Graphics var0) {
        if (u_z_h || u_z_n) {
            if (!u_z_n) {
                Graphics var1 = var0;
                setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
                setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
                switch (u_i_X) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_aw, u_i_ax);
                        int var2 = u_i_aw * 3 / 4;
                        int var3 = u_i_ac;
                        int var4 = u_i_ab;
                        int var5 = var2;
                        int var6 = u_i_az;
                        Graphics var7 = var0;
                        if (var4 > var3) {
                            var4 = var3;
                        }

                        int var8 = (u_i_aw - var5) / 2;
                        var7.setColor(16777215);
                        var7.drawRect(var8, var6, var5, 6);
                        int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                        var7.setColor(16711680);
                        var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                        if (u_str_i != null && !u_str_i.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                            return;
//#elif DEV_KU990
    public static void paint(Graphics var0) {
        if ((k_z_h || k_z_n) && !k_z_n) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, k_i_aw, k_i_ax);
            setClipClamped(var1, 0, 0, k_i_aw, k_i_ax);
            switch (k_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, k_i_aw, k_i_ax);
                    drawProgressBar(var0, k_i_az, k_i_aw * 3 / 4, k_i_ab, k_i_ac);
                    if (k_str_i != null) {
                        if (k_str_i.trim().equals("")) {
                            return;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    public static void km_c_522(int var0, int var1) {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_m = false;
        km_b_419(var0, var1);
    }

    private static int km_b_417(int var0, int var1) {
        if (var0 < 1 || var1 < 1) {
            return 0;
        }

        if (u_i_X != 0 && u_z_g) {
            if (u_z_k) {
                int var2 = u_i_ax * 5 / 100;
                var2 = var2 + 1 + u_aimage_b[5].getWidth();
                int var3 = u_i_aw / 100;
                int var4 = var2 + u_aaimage_a[u_i_ad][0].getWidth() + var3;
                var3 *= 3;
                boolean var5 = var0 > u_i_aj + var3 && var0 < u_i_aj + u_i_al - var3;

                for (int var6 = u_i_ag; var6 < u_i_ag + u_i_af; var6++) {
                    if (var5 && var1 > u_i_aF + u_i_am * (var6 - u_i_ag) && var1 < u_i_aF + u_i_am * (var6 - u_i_ag) + u_i_am) {
                        if (u_i_ah == var6) {
                            return 25;
//#elif DEV_KE970
    public static void um_a_160(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_248(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R = 0;
                            var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                            drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
//#elif DEV_KS360
    public static void um_a_160(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_249(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R = 0;
                            var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                            drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
//#elif DEV_V8
    public static void um_a_158(Graphics var0) {
        if (u_z_h) {
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    u_str_d = null;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1);

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(200L);
                    } catch (Exception var3) {
                    }

                    u_i_X = 1;
                    u_mIDlet_a.notifyDestroyed();
                }
            } else {
                Graphics var4 = var0;
                setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
                setClipClamped(var4, 0, 0, u_i_aw, u_i_ax);
                switch (u_i_X) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_aw, u_i_ax);
                        int var5 = u_i_aw * 3 / 4;
                        int var6 = u_i_ac;
                        int var7 = u_i_ab;
                        int var8 = var5;
                        int var9 = u_i_az;
                        var4 = var0;
                        if (var7 > var6) {
                            var7 = var6;
                        }

                        int var10 = (u_i_aw - var8) / 2;
                        var4.setColor(16777215);
                        var4.drawRect(var10, var9, var8, 6);
                        var8 = (var8 - 2 - 2) * var7 / var6 + 1;
                        var4.setColor(16711680);
                        var4.fillRect(var10 + 1 + 1, var9 + 1 + 1, var8, 3);
                        if (u_str_i != null && !u_str_i.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                            return;
//#elif DEV_Z140V || DEV_ZV10
    public static void um_a_165(Graphics var0) {
        if (u_z_h) {
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    u_str_d = null;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1);

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(200L);
                    } catch (Exception var3) {
                    }

                    u_i_X = 1;
                    u_mIDlet_a.notifyDestroyed();
                }
            } else {
                Graphics var4 = var0;
                setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
                setClipClamped(var4, 0, 0, u_i_aw, u_i_ax);
                switch (u_i_X) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_aw, u_i_ax);
                        int var5 = u_i_aw * 3 / 4;
                        int var6 = u_i_ac;
                        int var7 = u_i_ab;
                        int var8 = var5;
                        int var9 = u_i_az;
                        var4 = var0;
                        if (var7 > var6) {
                            var7 = var6;
                        }

                        int var10 = (u_i_aw - var8) / 2;
                        var4.setColor(16777215);
                        var4.drawRect(var10, var9, var8, 6);
                        var8 = (var8 - 2 - 2) * var7 / var6 + 1;
                        var4.setColor(16711680);
                        var4.fillRect(var10 + 1 + 1, var9 + 1 + 1, var8, 3);
                        if (u_str_i != null && !u_str_i.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                            return;
//#elif DEV_C702
    public static void um_a_161(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_250(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R = 0;
                            var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                            drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
//#else
    public static void paint(Graphics var0) {
        if (isIgpAvailable || maybeIsHeadlessMode) {
            if (pendingUrl != null) {
                openPendingUrl();
            } else if (!maybeIsHeadlessMode) {
                Graphics var1 = var0;
                setClipClamped(var0, 0, 0, screenWidth, screenHeight);
                setClipClamped(var1, 0, 0, screenWidth, screenHeight);
                switch (state) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, screenWidth, screenHeight);
                        drawProgressBar(var0, screenCenterY, screenWidth * 3 / 4, loadStep, loadStepCount);
                        if (loadingMessage != null) {
                            if (loadingMessage.trim().equals("")) {
                                return;
                            }

                            var0.setColor(16777215);
                            var0.setFont(loadingFont);
                            var0.drawString(loadingMessage, screenCenterX, screenCenterY - 5, 33);
                            return;
//#endif
                        }
//#if CFG_useCallSerially

                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_252(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    drawSoftKeyIcons(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_S40V6C300
                        break;
                    case 1:
                        um_b_254(var1);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            Graphics var10 = var0;
                            if (u_z_j) {
                                var10.setColor(u_i_b);
                                if (u_az_a[0]) {
                                    var10.setColor(16744192);
                                }

                                u_i_R = 0;
                                var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                                drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                        int var12 = u_i_R;
                        u_i_R = 0;
                        drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                        u_i_R = var12;
                        return;
                    case 3:
                        um_b_254(var1);
                        int var13 = u_i_ax * 40 / 100;
                        int var14 = u_i_aw;
                        int var15 = u_i_ax - (var13 << 1);
                        int var16 = -220209185;
                        int var17 = var15;
                        int var18 = var14;
                        int var19 = var13;
                        boolean var20 = false;
                        Graphics var21 = var0;
                        int[] var22 = new int[var18 * var17];

                        for (int var23 = 0; var23 < var22.length; var23++) {
                            var22[var23] = var16;
                        }

                        var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                        drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                        drawSoftKeyIcons(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#elif DEV_KU990

                        var0.setColor(16777215);
                        var0.setFont(k_font_a);
                        var0.drawString(k_str_i, k_i_ay, k_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    drawPage(var1);
                    if (System.currentTimeMillis() % 1000L > 500L || k_i_aA == 27 && !k_z_m) {
                        drawButton(var0);
                        return;
                    }
                    break;
                case 2:
                    int var2 = k_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, k_i_az - var2 - 5, k_i_aw, var2 * 2);
                    int var3 = k_i_R;
                    k_i_R = 0;
                    drawTextById(k_i_I, var0, k_i_ay, k_i_az - var2, 65);
                    k_i_R = var3;
                    return;
                case 3:
                    drawPage(var1);
                    int var4 = k_i_ax * 40 / 100;
                    int var5 = k_i_aw;
                    fillAlphaRect(var0, 0, var4, var5, k_i_ax - var4 * 2, -220209185);
                    var0.setColor(39423);
                    var0.drawRect(0, var4, var5 - 1, k_i_ax - var4 * 2 - 1);
                    var0.drawRect(1, var4 + 1, var5 - 3, k_i_ax - var4 * 2 - 3);
                    drawTextById(k_i_C, var0, k_i_ay, k_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_GS290

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    return 0;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_160(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_267(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && u_i_aA != 27) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_267(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_KE970

                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_248(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    drawSoftKeyIcons(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_KM900 || DEV_S8000

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_160(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_270(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_270(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_KP500

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_160(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_267(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_267(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_KS360

                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_249(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    drawSoftKeyIcons(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_V8
                        break;
                    case 1:
                        um_b_246(var4);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            var4 = var0;
                            if (u_z_j) {
                                var4.setColor(u_i_b);
                                if (u_az_a[0]) {
                                    var4.setColor(16744192);
                                }

                                u_i_R = 0;
                                var4.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                                drawTextById(u_i_aq, var4, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                        int var12 = u_i_R;
                        u_i_R = 0;
                        drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                        u_i_R = var12;
                        return;
                    case 3:
                        um_b_246(var4);
                        int var13 = u_i_ax * 40 / 100;
                        int var14 = u_i_aw;
                        fillAlphaRect(var0, 0, var13, var14, u_i_ax - (var13 << 1), -220209185);
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                        drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                        drawSoftKeyIcons(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#elif DEV_GTM8800

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_163(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_272(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_272(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_SGHI900

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_162(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_266(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_266(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_F480

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_164(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_269(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_269(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_Z140V || DEV_ZV10
                        break;
                    case 1:
                        um_b_254(var4);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            var4 = var0;
                            if (u_z_j) {
                                var4.setColor(u_i_b);
                                if (u_az_a[0]) {
                                    var4.setColor(16744192);
                                }

                                u_i_R = 0;
                                var4.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                                drawTextById(u_i_aq, var4, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                        int var12 = u_i_R;
                        u_i_R = 0;
                        drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                        u_i_R = var12;
                        return;
                    case 3:
                        um_b_254(var4);
                        int var13 = u_i_ax * 40 / 100;
                        int var14 = u_i_aw;
                        fillAlphaRect(var0, 0, var13, var14, u_i_ax - (var13 << 1), -220209185);
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                        drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                        drawSoftKeyIcons(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#elif DEV_C702

                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_250(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    drawSoftKeyIcons(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_KURARA

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_162(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_267(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_267(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_P100

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_164(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_268(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_268(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_X1

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_166(Graphics var0) {
        if (u_z_h) {
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(var1, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_270(var1);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics var10 = var0;
                    if (u_z_j) {
                        var10.setColor(u_i_b);
                        if (u_az_a[0]) {
                            var10.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            var10.setColor(14588928);
                            var10.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            var10.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            var10.setColor(5767410);
                        }

                        u_i_R = 0;
                        var10.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, var10, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_az - var11 - 5, u_i_aw, var11 << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, var0, u_i_ay, u_i_az - var11, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_270(var1);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, var0, u_i_ay, u_i_az, 3);
                    km_e_583(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#else
                        break;
                    case 1:
                        drawPage(var1);
                        if (System.currentTimeMillis() % 1000L > 500L || heldKey == 27 && !maybeIsFireReleased) {
                            drawButton(var0);
                            return;
                        }
                        break;
                    case 2:
                        int var2 = loadingFont.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, screenCenterY - var2 - 5, screenWidth, var2 * 2);
                        int var3 = fontColorIndex;
                        fontColorIndex = 0;
                        drawTextById(loadingTextId, var0, screenCenterX, screenCenterY - var2, 65);
                        fontColorIndex = var3;
                        return;
                    case 3:
                        drawPage(var1);
                        int var4 = screenHeight * 40 / 100;
                        int var5 = screenWidth;
                        fillAlphaRect(var0, 0, var4, var5, screenHeight - var4 * 2, -220209185);
                        var0.setColor(39423);
                        var0.drawRect(0, var4, var5 - 1, screenHeight - var4 * 2 - 1);
                        var0.drawRect(1, var4 + 1, var5 - 3, screenHeight - var4 * 2 - 3);
                        drawTextById(confirmDialogTextId, var0, screenCenterX, screenCenterY, 3);
                        drawSoftKeyIcons(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#endif
            }
        }
    }

//#if CFG_useCallSerially
    private static void um_b_252(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_S40V6C300
    private static void um_b_254(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    private static void um_b_267(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_KE970
    private static void um_b_248(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    private static void um_b_270(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_KS360
    private static void um_b_249(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_GTM8800
    private static void um_b_272(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_SGHI900
    private static void um_b_266(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_F480
    private static void um_b_269(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_C702
    private static void um_b_250(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#elif DEV_P100
    private static void um_b_268(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
//#else
    private static void fillAlphaRect(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        int[] var6 = new int[var3 * var4];

        for (int var7 = 0; var7 < var6.length; var7++) {
            var6[var7] = var5;
//#endif
        }

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        u_i_at = u_i_ay - u_i_ar / 2;
        if (u_ai_e[u_i_Z] == 4 || u_i_Z == u_i_p) {
            u_i_au = u_i_f - u_i_as / 2;
        } else if (u_i_Z == u_i_l || u_i_Z == u_i_o) {
            u_i_au = u_i_g - u_i_as / 2;
        }
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
        var0.drawRGB(var6, 0, var3, 0, var2, var3, var4, true);
    }
//#else
        var0.drawRGB(var6, 0, var3, var1, var2, var3, var4, true);
    }
//#endif

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        if (u_az_a[0] && u_i_Z == u_i_p) {
            u_i_au = u_i_ax * 80 / 100;
        }

//#elif DEV_V8
    private static void um_b_246(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
        }

        u_i_at = u_i_ay - u_i_ar / 2;
        if (u_ai_e[u_i_Z] == 4 || u_i_Z == u_i_p) {
            u_i_au = u_i_f - u_i_as / 2;
        } else if (u_i_Z == u_i_l || u_i_Z == u_i_o) {
            u_i_au = u_i_g - u_i_as / 2;
        }

        if (u_az_a[0] && u_i_Z == u_i_p) {
            u_i_au = u_i_ax * 80 / 100;
        }

//#elif DEV_Z140V || DEV_ZV10
    private static void um_b_254(Graphics var0) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P) / 2;
        int var2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + var1;
        u_i_as = u_i_S + var2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
        }

        u_i_at = u_i_ay - u_i_ar / 2;
        if (u_ai_e[u_i_Z] == 4 || u_i_Z == u_i_p) {
            u_i_au = u_i_f - u_i_as / 2;
        } else if (u_i_Z == u_i_l || u_i_Z == u_i_o) {
            u_i_au = u_i_g - u_i_as / 2;
        }

        if (u_az_a[0] && u_i_Z == u_i_p) {
            u_i_au = u_i_ax * 80 / 100;
        }

//#else
    private static void drawPage(Graphics var0) {
        layoutButton();
//#endif
        var0.setColor(16777215);
//#if CFG_skipNotifyDestroyedOnExit
        if (u_az_a[0]) {
//#elif DEV_KU990
        if (k_az_a[0]) {
//#else
        if (maybeOperatorOnlyFlags[0]) {
//#endif
            var0.setColor(0);
        }

//#if CFG_skipNotifyDestroyedOnExit
        var0.fillRect(0, 0, u_i_aw, u_i_ax);
        if (u_z_k) {
            Graphics var3 = var0;
            var2 = u_i_e;
            if (u_i_ax > 128) {
                drawImage(var3, u_aimage_c[u_i_Z], u_i_ay, u_i_e, 17);
                var2 += u_aimage_c[u_i_Z].getHeight();
//#elif DEV_KU990
        if (k_image_l != null) {
            var0.drawImage(k_image_l, 0, 0, 0);
        } else {
            var0.fillRect(0, 0, k_i_aw, k_i_ax);
        }

        if (k_z_k) {
            drawItemList(var0);
        } else if (k_i_Z == k_i_p) {
            int var1 = k_i_aw / 2;
            int var2 = k_i_ax * 8 / 100;
            drawImage(var0, k_aimage_c[k_i_p], var1, var2, 17);
            k_z_a = true;
            drawTextById(k_i_q, null, 0, 0, 0);
            boolean var3 = false;
            k_aimage_c[k_i_Z].getHeight();
            boolean var4 = false;
            boolean var5 = false;
            if (k_az_a[0]) {
                k_i_R = 0;
//#else
        if (backgroundImage != null) {
            var0.drawImage(backgroundImage, 0, 0, 0);
        } else {
            var0.fillRect(0, 0, screenWidth, screenHeight);
        }

        if (isListPage) {
            drawItemList(var0);
        } else if (currentPage == landingPageIndex) {
            int var1 = screenWidth / 2;
            int var2 = screenHeight * 8 / 100;
            drawImage(var0, pageImages[landingPageIndex], var1, var2, 17);
            measureOnly = true;
            drawTextById(landingHeadingTextId, null, 0, 0, 0);
            boolean var3 = false;
            pageImages[currentPage].getHeight();
            boolean var4 = false;
            boolean var5 = false;
            if (maybeOperatorOnlyFlags[0]) {
                fontColorIndex = 0;
//#endif
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            int var4 = var2;
            u_i_R = 2;
            drawTextById(u_i_ap, var3, u_i_ay, var4, 17);
            int var5 = Math.max(2 * u_i_M, u_aaimage_a[u_i_ad][u_aai_a[u_i_ad][0]].getHeight());
            u_z_a = true;
            drawTextById(u_i_ap, null, 0, 0, 0);
            int var6 = var4 + u_i_S;
            var4 = var2 = u_i_ax * 7 / 100;
            int var7 = u_i_ax / 2 - var6 << 1;
            int var8 = u_i_ax - u_aimage_b[8].getHeight() - 2 - var6;
            u_i_af = u_i_ae;
            if (var7 / var5 >= u_i_ae) {
                var6 = var6 + var7 / 2 - u_i_af * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ae) {
                    u_i_af = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_af * var5 / 2;
//#elif DEV_KU990
            drawString(getText(k_i_r), var0, k_i_aw - (k_aimage_b[4].getWidth() + 8) * 2, k_i_aw / 2, k_i_ax * 60 / 100, 3);
        } else if (k_i_Z == k_i_l) {
            boolean var6 = k_i_ax >= 128;
            boolean var7 = k_str_h != null && k_str_h.length() > 0;
            int var8 = var6 ? k_aimage_b[10].getHeight() : 0;
            int var9 = k_i_g + 3 * var8 / 5;
            if (k_aimage_c[k_i_l].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(k_i_ay + 20, var9, 3, 54);
                var9 += 54;
            } else if (k_aimage_c[k_i_l].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(k_i_ay + 14, var9, 2, 37);
                var9 += 37;
            } else if (k_aimage_c[k_i_l].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(k_i_ay + 11, var9, 1, 26);
                var9 += 26;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            int var4 = var2;
            u_i_R = 2;
            drawTextById(u_i_ap, var3, u_i_ay, var4, 17);
            int var5 = Math.max(2 * u_i_M, u_aaimage_a[u_i_ad][u_aai_a[u_i_ad][0]].getHeight());
            u_z_a = true;
            drawTextById(u_i_ap, null, 0, 0, 0);
            int var6 = var4 + u_i_S;
            var4 = var2 = u_i_ax * 7 / 100;
            int var7 = u_i_ax / 2 - var6 << 1;
            int var8 = u_i_ax - u_aimage_b[12].getHeight() - 2 - var6;
            u_i_af = u_i_ae;
            if (var7 / var5 >= u_i_ae) {
                var6 = var6 + var7 / 2 - u_i_af * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ae) {
                    u_i_af = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_af * var5 / 2;
//#else
            drawString(getText(landingBodyTextId), var0, screenWidth - (uiImages[4].getWidth() + 8) * 2, screenWidth / 2, screenHeight * 60 / 100, 3);
        } else if (currentPage == promoPageIndex) {
            boolean var6 = screenHeight >= 128;
            boolean var7 = promoText != null && promoText.length() > 0;
            int var8 = var6 ? uiImages[10].getHeight() : 0;
            int var9 = topMargin + 3 * var8 / 5;
            if (pageImages[promoPageIndex].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(screenCenterX + 20, var9, 3, 54);
                var9 += 54;
            } else if (pageImages[promoPageIndex].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(screenCenterX + 14, var9, 2, 37);
                var9 += 37;
            } else if (pageImages[promoPageIndex].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(screenCenterX + 11, var9, 1, 26);
                var9 += 26;
//#endif
            }

//#if DEV_S40V3A
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_170(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_169(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_KU990
            var9 += k_aimage_c[k_i_l].getHeight();
            drawImage(var0, k_aimage_c[k_i_l], k_i_ay, var9, 33);
            drawImage(var0, k_image_a, k_i_ay + (k_aimage_c[k_i_l].getWidth() >> 1) + 1, var9, 40);
            if (var6) {
                drawImage(var0, k_aimage_b[10], k_i_ay, k_i_g, 17);
            }

            if (var7) {
                k_i_R = 2;
                int var10 = k_i_au - var9;
                byte var11 = 3;
                if (k_i_M * 2 > var10) {
                    var9 += k_i_M / 3;
                    var11 = 17;
                } else {
                    var9 += var10 / 2;
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_S8000
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_165(var3, u_i_ay, var8 - var4, var2, var7, true, false);
                    u_i_aG = var8 - var4;
//#elif CFG_screenHeight_304
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_165(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_V8
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_164(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_GTM8800
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_168(var3, u_i_ay, var8 - var4, var2, var7, true, false);
                    u_i_aG = var8 - var4;
//#elif DEV_KURARA || DEV_SGHI900
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_167(var3, u_i_ay, var8 - var4, var2, var7, true, false);
                    u_i_aG = var8 - var4;
//#elif DEV_F480 || DEV_P100
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_169(var3, u_i_ay, var8 - var4, var2, var7, true, false);
                    u_i_aG = var8 - var4;
//#elif DEV_Z140V || DEV_ZV10
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_171(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_C702
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    um_a_166(var3, u_i_ay, var8 - var4, var2, var7, true, false);
//#elif DEV_X1
            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_171(var3, u_i_ay, var8 - var4, var2, var7, true, false);
                    u_i_aG = var8 - var4;
//#else
            var9 += pageImages[promoPageIndex].getHeight();
            drawImage(var0, pageImages[promoPageIndex], screenCenterX, var9, 33);
            drawImage(var0, promoBadgeImage, screenCenterX + (pageImages[promoPageIndex].getWidth() >> 1) + 1, var9, 40);
            if (var6) {
                drawImage(var0, uiImages[10], screenCenterX, topMargin, 17);
            }

            if (var7) {
                fontColorIndex = 2;
                int var10 = buttonY - var9;
                byte var11 = 3;
                if (fontLineHeight * 2 > var10) {
                    var9 += fontLineHeight / 3;
                    var11 = 17;
                } else {
                    var9 += var10 / 2;
//#endif
                }

//#if DEV_S40V3A
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_170(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_169(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_KU990
                drawString(k_str_h, var0, k_i_aw, k_i_ay, var9, var11);
            }
        } else if (k_i_Z == k_i_o) {
            boolean var12 = k_i_ax >= 128;
            int var13 = k_aimage_c[k_i_Z].getWidth() * 70 / 100;
            int var14 = k_aimage_c[k_i_Z].getHeight() >> 1;
            int var15 = (k_i_aw >> 1) - (var13 >> 1);
            int var16 = (k_i_ax >> 1) - (var14 >> 1);
            int var17 = var13;
            int var18 = var14;
            fillGradient(var0, var15, var16, var17, var18, 16437549, 15812117, false);
            int var19 = k_i_ax / 2;
            drawImage(var0, k_aimage_c[k_i_Z], k_i_ay, var19, 3);
            if (var12) {
                drawImage(var0, k_aimage_b[10], k_i_ay, k_i_g, 17);
            }

            if (k_image_b == null) {
                k_z_a = true;
                drawString(getText(k_i_ap), null, 0, 0, 0, 0);
                var19 -= k_i_S / 2;
                int var20 = k_i_R;
                k_i_R = 0;
                drawString(getText(k_i_ap), var0, k_aimage_c[k_i_Z].getWidth() / 2, k_i_ay, var19, 17);
                k_i_R = var20;
            } else {
                drawImage(var0, k_image_b, k_i_ay, k_i_ax / 2, 3);
            }
        } else {
            k_z_a = true;
            drawString(getText(k_i_ap), var0, 0, 0, 0, 0);
            int var21 = k_aimage_c[k_i_Z].getHeight();
            int var22 = 0;
            int var23 = 0;
            boolean var24 = false;
            if (k_i_T > k_i_aw - k_aimage_b[12].getWidth() * 2) {
                var22 = k_aimage_b[12].getHeight();
            } else if (k_i_T > k_i_aw - k_aimage_b[9].getWidth() * 2) {
                var22 = k_aimage_b[9].getHeight();
            }

            int var25 = var21 + k_i_S + var22;
            int var26 = Math.max(0, k_i_ax - var25);
            int var27 = k_i_aw <= 176 ? 2 : 0;
            if (k_i_S > k_i_M * 2 + var27 && var26 / 3 > (k_i_M + var27) / 2) {
                var25 = var21 + k_i_M * 2 + var22;
                var26 = Math.max(0, k_i_ax - var25);
                var24 = true;
            }

            int var28 = var26 / 3;
            if (var22 > 0) {
                int var29 = k_i_ax - k_aimage_b[12].getHeight();
                var25 = var21 + k_i_S;
                var26 = Math.max(0, k_i_ax - var25);
                if (k_i_S > k_i_M * 2 + var27 && var26 / 3 > k_i_S - (k_i_M + var27) * 2) {
                    var25 = var21 + k_i_M * 2;
                    var26 = Math.max(0, k_i_ax - var25);
                    var24 = true;
                }

                int var30 = var26 / 3;
                if (2 * var30 + k_i_S + k_aimage_c[k_i_Z].getHeight() < var29) {
                    var28 = var30;
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_S8000
                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_165(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
//#elif CFG_screenHeight_304
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_165(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_V8
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_164(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_GTM8800
                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_168(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
//#elif DEV_KURARA || DEV_SGHI900
                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_167(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
//#elif DEV_F480 || DEV_P100
                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_169(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
//#elif DEV_Z140V || DEV_ZV10
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_171(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_C702
                if (u_i_ag + u_i_af < u_i_ae) {
                    um_a_166(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
//#elif DEV_X1
                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_171(var3, u_i_ay, var8 + u_i_af * var5 + var4, var2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
//#else
                drawString(promoText, var0, screenWidth, screenCenterX, var9, var11);
            }
        } else if (currentPage == operatorPageIndex) {
            boolean var12 = screenHeight >= 128;
            int var13 = pageImages[currentPage].getWidth() * 70 / 100;
            int var14 = pageImages[currentPage].getHeight() >> 1;
            int var15 = (screenWidth >> 1) - (var13 >> 1);
            int var16 = (screenHeight >> 1) - (var14 >> 1);
            int var17 = var13;
            int var18 = var14;
            fillGradient(var0, var15, var16, var17, var18, 16437549, 15812117, false);
            int var19 = screenHeight / 2;
            drawImage(var0, pageImages[currentPage], screenCenterX, var19, 3);
            if (var12) {
                drawImage(var0, uiImages[10], screenCenterX, topMargin, 17);
            }

            if (operatorTextImage == null) {
                measureOnly = true;
                drawString(getText(captionTextId), null, 0, 0, 0, 0);
                var19 -= textBlockHeight / 2;
                int var20 = fontColorIndex;
                fontColorIndex = 0;
                drawString(getText(captionTextId), var0, pageImages[currentPage].getWidth() / 2, screenCenterX, var19, 17);
                fontColorIndex = var20;
            } else {
                drawImage(var0, operatorTextImage, screenCenterX, screenHeight / 2, 3);
            }
        } else {
            measureOnly = true;
            drawString(getText(captionTextId), var0, 0, 0, 0, 0);
            int var21 = pageImages[currentPage].getHeight();
            int var22 = 0;
            int var23 = 0;
            boolean var24 = false;
            if (textBlockWidth > screenWidth - uiImages[9].getWidth() * 2) {
                var22 = uiImages[9].getHeight();
            }

            int var25 = var21 + textBlockHeight + var22;
            int var26 = Math.max(0, screenHeight - var25);
            int var27 = screenWidth <= 176 ? 2 : 0;
            if (textBlockHeight > fontLineHeight * 2 + var27 && var26 / 3 > (fontLineHeight + var27) / 2) {
                var25 = var21 + fontLineHeight * 2 + var22;
                var26 = Math.max(0, screenHeight - var25);
                var24 = true;
            }

            int var28 = var26 / 3;
            if (var22 > 0) {
                int var29 = screenHeight - uiImages[9].getHeight();
                var25 = var21 + textBlockHeight;
                var26 = Math.max(0, screenHeight - var25);
                if (textBlockHeight > fontLineHeight * 2 + var27 && var26 / 3 > textBlockHeight - (fontLineHeight + var27) * 2) {
                    var25 = var21 + fontLineHeight * 2;
                    var26 = Math.max(0, screenHeight - var25);
                    var24 = true;
                }

                int var30 = var26 / 3;
                if (2 * var30 + textBlockHeight + pageImages[currentPage].getHeight() < var29) {
                    var28 = var30;
//#endif
                }
            }

//#if CFG_skipNotifyDestroyedOnExit
            var8 = var6 + var5 / 2 + 1;
            u_i_al = u_i_aw - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw > u_i_ax) {
                u_i_al = u_i_al - u_aimage_b[5].getWidth() / 2;
//#elif DEV_KU990
            int var31 = var28;
            int var32 = var28;
            drawImage(var0, k_aimage_c[k_i_Z], k_i_ay, var32, 17);
            var31 += var28 + k_aimage_c[k_i_Z].getHeight();
            if (k_az_a[0]) {
                k_i_R = 0;
//#else
            int var31 = var28;
            int var32 = var28;
            drawImage(var0, pageImages[currentPage], screenCenterX, var32, 17);
            var31 += var28 + pageImages[currentPage].getHeight();
            if (maybeOperatorOnlyFlags[0]) {
                fontColorIndex = 0;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            u_i_aj = (u_i_aw >> 1) - (u_i_al >> 1);
            var7 = u_i_aw / 100;
            var4 = (var2 = u_i_aj + var7) + u_aaimage_a[u_i_ad][0].getWidth() + var7;

            for (int var9 = u_i_ag; var9 < u_i_ag + u_i_af; var9++) {
                int var10 = u_aai_a[u_i_ad][var9];
                drawImage(var3, u_aaimage_a[u_i_ad][var10], var2, var8, 6);
                if (u_i_ad == 2 || var10 == u_aai_b[u_i_ad].length - 1) {
                    u_i_R = 2;
                }

                drawBitmapText(getText(u_aai_b[u_i_ad][var10]), var3, var4, var8, 6);
                var8 += var5;
//#elif DEV_KU990
            if (var24) {
                var23 = -(k_i_M / 2);
//#else
            if (var24) {
                var23 = -(fontLineHeight / 2);
//#endif
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            u_i_ai = u_i_ah - u_i_ag;
            u_i_ak = var6 + var5 * u_i_ai;
            u_i_am = var5;
            var3.setColor(16545540);
            var3.drawRect(u_i_aj, u_i_ak, u_i_al, u_i_am);
        } else if (u_i_Z == u_i_p) {
            int var11 = u_i_aw / 2;
            var1 = (u_i_ax << 3) / 100;
            drawImage(var0, u_aimage_c[u_i_p], var11, var1, 17);
            u_z_a = true;
            drawTextById(u_i_q, null, 0, 0, 0);
            u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            drawString(getText(u_i_r), var0, u_i_aw - (u_aimage_b[4].getWidth() + 8 << 1), u_i_aw / 2, u_i_ax * 60 / 100, 3);
        } else if (u_i_Z == u_i_l) {
            boolean var12 = u_i_ax >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            var2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e + var2 * 3 / 5;
            if (u_aimage_c[u_i_l].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(u_i_ay + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c[u_i_l].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(u_i_ay + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c[u_i_l].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(u_i_ay + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c[u_i_l].getHeight();
            drawImage(var0, u_aimage_c[u_i_l], u_i_ay, var14, 33);
            drawImage(var0, u_image_a, u_i_ay + (u_aimage_c[u_i_l].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(var0, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (var13) {
                u_i_R = 2;
                int var15 = u_i_au - var14;
                byte var16 = 3;
                if (u_i_M << 1 > var15) {
                    var14 += u_i_M / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h, var0, u_i_aw, u_i_ay, var14, var16);
            }
        } else if (u_i_Z == u_i_o) {
            boolean var17 = u_i_ax >= 128;
            var1 = u_aimage_c[u_i_Z].getWidth() * 70 / 100;
            var2 = u_aimage_c[u_i_Z].getHeight() >> 1;
            int var18 = (u_i_aw >> 1) - (var1 >> 1);
            int var19 = (u_i_ax >> 1) - (var2 >> 1);
            int var20 = var1;
            int var21 = var2;
            boolean var22 = false;
            int var23 = 15812117;
            var2 = 16437549;
            int var24 = var21;
            int var25 = var20;
            int var26 = var19;
            var2 = var18;
            Graphics var27 = var0;
            if (var26 + var24 > u_i_ax) {
                var24 = u_i_ax - var26;
            }

            if (var2 + var25 > u_i_aw) {
                var25 = u_i_aw - var2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                var27.setColor(var29, var30, var31);
                var27.drawLine(var2, var28, var2 + var25, var28);
            }

            int var32 = u_i_ax / 2;
            drawImage(var0, u_aimage_c[u_i_Z], u_i_ay, var32, 3);
            if (var17) {
                drawImage(var0, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (u_image_b == null) {
                u_z_a = true;
                drawString(getText(u_i_ap), null, 0, 0, 0, 0);
                var32 -= u_i_S / 2;
                var1 = u_i_R;
                u_i_R = 0;
                drawString(getText(u_i_ap), var0, u_aimage_c[u_i_Z].getWidth() / 2, u_i_ay, var32, 17);
                u_i_R = var1;
            } else {
                drawImage(var0, u_image_b, u_i_ay, u_i_ax / 2, 3);
            }
        } else {
            u_z_a = true;
            drawString(getText(u_i_ap), var0, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z].getHeight();
            var1 = 0;
            var2 = 0;
            boolean var34 = false;
            if (u_i_T > u_i_aw - (u_aimage_b[9].getWidth() << 1)) {
                var1 = u_aimage_b[9].getHeight();
            }

            int var35 = var33 + u_i_S + var1;
            int var36 = Math.max(0, u_i_ax - var35);
            int var37 = u_i_aw <= 176 ? 2 : 0;
            if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > (u_i_M + var37) / 2) {
                var35 = var33 + (u_i_M << 1) + var1;
                var36 = Math.max(0, u_i_ax - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (var1 > 0) {
                var1 = u_i_ax - u_aimage_b[9].getHeight();
                var35 = var33 + u_i_S;
                var36 = Math.max(0, u_i_ax - var35);
                if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > u_i_S - (u_i_M + var37 << 1)) {
                    var35 = var33 + (u_i_M << 1);
                    var36 = Math.max(0, u_i_ax - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S + u_aimage_c[u_i_Z].getHeight() < var1) {
                    var38 = var33;
                }
            }

            var1 = var38;
            var33 = var38;
            drawImage(var0, u_aimage_c[u_i_Z], u_i_ay, var33, 17);
            var1 += var38 + u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            if (var34) {
                var2 = -(u_i_M / 2);
            }

            drawString(getText(u_i_ap), var0, 0, u_i_ay, var1 + var2, 17);
//#elif DEV_KU990
            drawString(getText(k_i_ap), var0, 0, k_i_ay, var31 + var23, 17);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            u_i_ai = u_i_ah - u_i_ag;
            u_i_ak = var6 + var5 * u_i_ai;
            u_i_am = var5;
            u_i_aF = var6;
            var3.setColor(16545540);
            var3.drawRect(u_i_aj, u_i_ak, u_i_al, u_i_am);
        } else if (u_i_Z == u_i_p) {
            int var11 = u_i_aw / 2;
            var1 = (u_i_ax << 3) / 100;
            drawImage(var0, u_aimage_c[u_i_p], var11, var1, 17);
            u_z_a = true;
            drawTextById(u_i_q, null, 0, 0, 0);
            u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            drawString(getText(u_i_r), var0, u_i_aw - (u_aimage_b[4].getWidth() + 8 << 1), u_i_aw / 2, u_i_ax * 60 / 100, 3);
        } else if (u_i_Z == u_i_l) {
            boolean var12 = u_i_ax >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            var2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e + var2 * 3 / 5;
            if (u_aimage_c[u_i_l].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(u_i_ay + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c[u_i_l].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(u_i_ay + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c[u_i_l].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(u_i_ay + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c[u_i_l].getHeight();
            drawImage(var0, u_aimage_c[u_i_l], u_i_ay, var14, 33);
            drawImage(var0, u_image_a, u_i_ay + (u_aimage_c[u_i_l].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(var0, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (var13) {
                u_i_R = 2;
                int var15 = u_i_au - var14;
                byte var16 = 3;
                if (u_i_M << 1 > var15) {
                    var14 += u_i_M / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h, var0, u_i_aw, u_i_ay, var14, var16);
            }
        } else if (u_i_Z == u_i_o) {
            boolean var17 = u_i_ax >= 128;
            var1 = u_aimage_c[u_i_Z].getWidth() * 70 / 100;
            var2 = u_aimage_c[u_i_Z].getHeight() >> 1;
            int var18 = (u_i_aw >> 1) - (var1 >> 1);
            int var19 = (u_i_ax >> 1) - (var2 >> 1);
            int var20 = var1;
            int var21 = var2;
            boolean var22 = false;
            int var23 = 15812117;
            var2 = 16437549;
            int var24 = var21;
            int var25 = var20;
            int var26 = var19;
            var2 = var18;
            Graphics var27 = var0;
            if (var26 + var24 > u_i_ax) {
                var24 = u_i_ax - var26;
            }

            if (var2 + var25 > u_i_aw) {
                var25 = u_i_aw - var2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                var27.setColor(var29, var30, var31);
                var27.drawLine(var2, var28, var2 + var25, var28);
            }

            int var32 = u_i_ax / 2;
            drawImage(var0, u_aimage_c[u_i_Z], u_i_ay, var32, 3);
            if (var17) {
                drawImage(var0, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (u_image_b == null) {
                u_z_a = true;
                drawString(getText(u_i_ap), null, 0, 0, 0, 0);
                var32 -= u_i_S / 2;
                var1 = u_i_R;
                u_i_R = 0;
                drawString(getText(u_i_ap), var0, u_aimage_c[u_i_Z].getWidth() / 2, u_i_ay, var32, 17);
                u_i_R = var1;
            } else {
                drawImage(var0, u_image_b, u_i_ay, u_i_ax / 2, 3);
            }
        } else {
            u_z_a = true;
            drawString(getText(u_i_ap), var0, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z].getHeight();
            var1 = 0;
            var2 = 0;
            boolean var34 = false;
            if (u_i_T > u_i_aw - (u_aimage_b[12].getWidth() << 1)) {
                var1 = u_aimage_b[12].getHeight();
            } else if (u_i_T > u_i_aw - (u_aimage_b[9].getWidth() << 1)) {
                var1 = u_aimage_b[9].getHeight();
            }

            int var35 = var33 + u_i_S + var1;
            int var36 = Math.max(0, u_i_ax - var35);
            int var37 = u_i_aw <= 176 ? 2 : 0;
            if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > (u_i_M + var37) / 2) {
                var35 = var33 + (u_i_M << 1) + var1;
                var36 = Math.max(0, u_i_ax - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (var1 > 0) {
                var1 = u_i_ax - u_aimage_b[12].getHeight();
                var35 = var33 + u_i_S;
                var36 = Math.max(0, u_i_ax - var35);
                if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > u_i_S - (u_i_M + var37 << 1)) {
                    var35 = var33 + (u_i_M << 1);
                    var36 = Math.max(0, u_i_ax - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S + u_aimage_c[u_i_Z].getHeight() < var1) {
                    var38 = var33;
                }
            }

            var1 = var38;
            var33 = var38;
            drawImage(var0, u_aimage_c[u_i_Z], u_i_ay, var33, 17);
            var1 += var38 + u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            if (var34) {
                var2 = -(u_i_M / 2);
            }

            drawString(getText(u_i_ap), var0, 0, u_i_ay, var1 + var2, 17);
//#else
            drawString(getText(captionTextId), var0, 0, screenCenterX, var31 + var23, 17);
//#endif
        }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        drawSoftKeyIcons(var0);
        if (u_i_an > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            byte var42 = 1;
            byte var43 = 3;
            if (u_z_d) {
                var40 = 4;
                var42 = 0;
                u_i_W++;
//#elif DEV_KU990
        km_e_583(var0);
        if (k_i_an > 1) {
            int var33 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var34 = 5;
            byte var35 = 7;
            boolean var36 = false;
            boolean var37 = false;
            if (k_z_d || k_i_aA == 23) {
                var34 = 4;
                k_i_W++;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        km_e_583(var0);
        if (u_i_an > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            if (u_z_d || u_i_aA == 23) {
                var40 = 4;
                u_i_W++;
//#else
        drawSoftKeyIcons(var0);
        if (availablePageCount > 1) {
            int var33 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var34 = 5;
            byte var35 = 7;
            byte var36 = 1;
            byte var37 = 3;
            if (isLeftArrowFlashing) {
                var34 = 4;
                var36 = 0;
                arrowFlashTicks++;
//#endif
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            if (u_z_e) {
                var41 = 6;
                var43 = 2;
                u_i_W++;
//#elif DEV_KU990
            if (k_z_e || k_i_aA == 24) {
                var35 = 6;
                k_i_W++;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            if (u_z_e || u_i_aA == 24) {
                var41 = 6;
                u_i_W++;
//#else
            if (isRightArrowFlashing) {
                var35 = 6;
                var37 = 2;
                arrowFlashTicks++;
//#endif
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            int var44;
            int var45 = (var44 = var39 + 1 + u_aimage_b[var40].getWidth()) - u_aimage_b[var40].getWidth() * 20 / 100;
            drawImage(var0, u_aimage_b[var40], var44, u_i_az, 10);
            drawImage(var0, u_aimage_b[var42], var45, u_i_az, 10);
            drawImage(var0, u_aimage_b[var41], u_i_aw - var44, u_i_az, 6);
            drawImage(var0, u_aimage_b[var43], u_i_aw - var45, u_i_az, 6);
            if (u_i_W > 4) {
                u_z_d = false;
                u_z_e = false;
                u_i_W = 0;
//#elif DEV_KU990
            int var38 = 1 + var33 + k_aimage_b[var34].getWidth();
            k_aimage_b[var34].getWidth();
            boolean var39 = false;
            drawImage(var0, k_aimage_b[var34], var38, k_i_az, 10);
            drawImage(var0, k_aimage_b[var35], k_i_aw - var38, k_i_az, 6);
            if (k_i_W > 4) {
                k_z_d = false;
                k_z_e = false;
                k_i_W = 0;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            int var42 = var39 + 1 + u_aimage_b[var40].getWidth();
            u_aimage_b[var40].getWidth();
            drawImage(var0, u_aimage_b[var40], var42, u_i_az, 10);
            drawImage(var0, u_aimage_b[var41], u_i_aw - var42, u_i_az, 6);
            if (u_i_W > 4) {
                u_z_d = false;
                u_z_e = false;
                u_i_W = 0;
//#else
            int var38;
            int var39 = (var38 = 1 + var33 + uiImages[var34].getWidth()) - uiImages[var34].getWidth() * 20 / 100;
            drawImage(var0, uiImages[var34], var38, screenCenterY, 10);
            drawImage(var0, uiImages[var36], var39, screenCenterY, 10);
            drawImage(var0, uiImages[var35], screenWidth - var38, screenCenterY, 6);
            drawImage(var0, uiImages[var37], screenWidth - var39, screenCenterY, 6);
            if (arrowFlashTicks > 4) {
                isLeftArrowFlashing = false;
                isRightArrowFlashing = false;
                arrowFlashTicks = 0;
//#endif
            }
        }
    }

//#if DEV_S40V3A
    private static void um_a_170(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_F480 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
    private static void um_a_169(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_KU990
    private static void drawItemList(Graphics var0) {
        int var1 = k_i_g;
        if (k_i_ax > 128) {
            drawImage(var0, k_aimage_c[k_i_Z], k_i_ay, k_i_g, 17);
            var1 += k_aimage_c[k_i_Z].getHeight();
        }

        int var2 = var1;
        k_i_R = 2;
        drawTextById(k_i_ap, var0, k_i_ay, var2, 17);
        int var3 = Math.max(2 * k_i_M, k_aaimage_a[k_i_ad][k_aai_a[k_i_ad][0]].getHeight());
        k_z_a = true;
        drawTextById(k_i_ap, null, 0, 0, 0);
        int var4 = var2 + k_i_S;
        int var5;
        int var6 = var5 = k_i_ax * 7 / 100;
        int var7 = (k_i_ax / 2 - var4) * 2;
        int var8 = k_i_ax - k_aimage_b[12].getHeight() - 2 - var4;
        k_i_af = k_i_ae;
        if (var7 / var3 >= k_i_ae) {
            var4 = var4 + var7 / 2 - k_i_af * var3 / 2;
        } else {
            if (var8 / var3 < k_i_ae) {
                k_i_af = (var8 - 2 * var6) / var3;
            }

            var4 = var4 + var8 / 2 - k_i_af * var3 / 2;
        }

        int var9 = var4;
        if (k_i_af < k_i_ae) {
            int var10 = 16777215;
            if (k_i_ag > 0) {
                if (k_i_aA == 21) {
                    var10 = 46319;
                }

                drawScrollArrow(var0, k_i_ay, var9 - var6, var5, var10, true, false);
                k_i_aG = var9 - var6;
            }

            if (k_i_ag + k_i_af < k_i_ae) {
                if (k_i_aA == 32) {
                    var10 = 46319;
                }

                drawScrollArrow(var0, k_i_ay, var9 + k_i_af * var3 + var6, var5, var10, true, true);
                k_i_aH = var9 + k_i_af * var3;
            }
        }

        var9 = var4 + var3 / 2 + 1;
        k_i_al = k_i_aw - 3 * k_aimage_b[5].getWidth();
        if (k_i_aw > k_i_ax) {
            k_i_al = k_i_al - k_aimage_b[5].getWidth() / 2;
        }

        k_i_aj = (k_i_aw >> 1) - (k_i_al >> 1);
        int var11 = k_i_aw * 1 / 100;
        int var12;
        int var13 = (var12 = k_i_aj + var11) + k_aaimage_a[k_i_ad][0].getWidth() + var11;

        for (int var14 = k_i_ag; var14 < k_i_ag + k_i_af; var14++) {
            int var15 = k_aai_a[k_i_ad][var14];
            drawImage(var0, k_aaimage_a[k_i_ad][var15], var12, var9, 6);
            if (k_i_ad == 2 || var15 == k_aai_b[k_i_ad].length - 1) {
                k_i_R = 2;
            }

            drawBitmapText(getText(k_aai_b[k_i_ad][var15]), var0, var13, var9, 6);
            var9 += var3;
        }

        k_i_ai = k_i_ah - k_i_ag;
        k_i_ak = var4 + var3 * k_i_ai;
        k_i_am = var3;
        k_i_aF = var4;
        var0.setColor(16545540);
        var0.drawRect(k_i_aj, k_i_ak, k_i_al, k_i_am);
    }

    private static void drawScrollArrow(Graphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var6 ? -1 : 1;
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S8000
    private static void um_a_165(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_V8
    private static void um_a_164(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_GTM8800
    private static void um_a_168(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_KURARA || DEV_SGHI900
    private static void um_a_167(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_X1 || DEV_Z140V || DEV_ZV10
    private static void um_a_171(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#elif DEV_C702
    private static void um_a_166(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
//#else
    private static void drawItemList(Graphics var0) {
        int var1 = topMargin;
        if (screenHeight > 128) {
            drawImage(var0, pageImages[currentPage], screenCenterX, topMargin, 17);
            var1 += pageImages[currentPage].getHeight();
        }

        int var2 = var1;
        fontColorIndex = 2;
        drawTextById(captionTextId, var0, screenCenterX, var2, 17);
        int var3 = Math.max(2 * fontLineHeight, listIcons[currentList][listItemIndices[currentList][0]].getHeight());
        measureOnly = true;
        drawTextById(captionTextId, null, 0, 0, 0);
        int var4 = var2 + textBlockHeight;
        int var5;
        int var6 = var5 = screenHeight * 7 / 100;
        int var7 = (screenHeight / 2 - var4) * 2;
        int var8 = screenHeight - uiImages[8].getHeight() - 2 - var4;
        visibleRowCount = listItemCount;
        if (var7 / var3 >= listItemCount) {
            var4 = var4 + var7 / 2 - visibleRowCount * var3 / 2;
        } else {
            if (var8 / var3 < listItemCount) {
                visibleRowCount = (var8 - 2 * var6) / var3;
            }

            var4 = var4 + var8 / 2 - visibleRowCount * var3 / 2;
        }

        int var9 = var4;
        if (visibleRowCount < listItemCount) {
            int var10 = 16777215;
            if (firstVisibleRow > 0) {
                if (heldKey == 21) {
                    var10 = 46319;
                }

                drawScrollArrow(var0, screenCenterX, var9 - var6, var5, var10, true, false);
            }

            if (firstVisibleRow + visibleRowCount < listItemCount) {
                if (heldKey == 32) {
                    var10 = 46319;
                }

                drawScrollArrow(var0, screenCenterX, var9 + visibleRowCount * var3 + var6, var5, var10, true, true);
            }
        }

        var9 = var4 + var3 / 2 + 1;
        listWidth = screenWidth - 3 * uiImages[5].getWidth();
        if (screenWidth > screenHeight) {
            listWidth = listWidth - uiImages[5].getWidth() / 2;
        }

        listX = (screenWidth >> 1) - (listWidth >> 1);
        int var11 = screenWidth * 1 / 100;
        int var12;
        int var13 = (var12 = listX + var11) + listIcons[currentList][0].getWidth() + var11;

        for (int var14 = firstVisibleRow; var14 < firstVisibleRow + visibleRowCount; var14++) {
            int var15 = listItemIndices[currentList][var14];
            drawImage(var0, listIcons[currentList][var15], var12, var9, 6);
            if (currentList == 2 || var15 == listItemTextIds[currentList].length - 1) {
                fontColorIndex = 2;
            }

            drawBitmapText(getText(listItemTextIds[currentList][var15]), var0, var13, var9, 6);
            var9 += var3;
        }

        selectedRow = selectedItem - firstVisibleRow;
        selectionY = var4 + var3 * selectedRow;
        rowHeight = var3;
        var0.setColor(16545540);
        var0.drawRect(listX, selectionY, listWidth, rowHeight);
    }

    private static void drawScrollArrow(Graphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var6 ? -1 : 1;
//#endif
        if (var3 % 2 == 0) {
            var3--;
        }

        var0.setColor(46319);
//#if CFG_skipNotifyDestroyedOnExit
        fillTriangle(var0, var1, var2, var1 - (var3 >> 1), var2 + var5 * (var3 >> 1), var1 + (var3 >> 1), var2 + var5 * (var3 >> 1));
//#else
        if (var5) {
            fillTriangle(var0, var1, var2, var1 - (var3 >> 1), var2 + var7 * (var3 >> 1), var1 + (var3 >> 1), var2 + var7 * (var3 >> 1));
        } else {
            fillTriangle(var0, var1, var2, var1 - var7 * (var3 >> 1), var2 - (var3 >> 1), var1 - var7 * (var3 >> 1), var2 + (var3 >> 1));
        }

//#endif
        var0.setColor(var4);
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        fillTriangle(
            var0, var1, var2 + var5, var1 - (var3 >> 1) + 2, var2 + var5 * (var3 >> 1) - var5, var1 + (var3 >> 1) - 2, var2 + var5 * (var3 >> 1) - var5
        );
    }

    private static void drawSoftKeyIcons(Graphics var0) {
        int var1 = u_i_ax - 2;
        int var2 = u_i_c;
        int var3 = u_i_aw - u_i_d;
        if (!u_z_f) {
            if (((u_b_a = (byte)((u_b_a = (byte)(u_b_a | 1)) | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var2, var1, 36);
//#elif DEV_KU990
        if (var5) {
            fillTriangle(
                var0, var1, var2 + var7, var1 - (var3 >> 1) + 2, var2 + var7 * (var3 >> 1) - var7, var1 + (var3 >> 1) - 2, var2 + var7 * (var3 >> 1) - var7
            );
        } else {
            fillTriangle(
                var0, var1 - var7, var2, var1 - var7 * (var3 >> 1) + var7, var2 - (var3 >> 1) + 2, var1 - var7 * (var3 >> 1) + var7, var2 + (var3 >> 1) - 2
            );
        }
    }

    private static void layoutButton() {
        k_z_a = true;
        drawTextById(k_i_aq, null, 0, 0, 3);
        int var0 = getGlyphField(32, k_i_P) / 2;
        int var1 = getGlyphField(32, k_i_Q) / 3;
        k_i_ar = k_i_T + var0;
        k_i_as = k_i_S + var1;
        if ((k_i_S + k_i_as) % 2 != 0) {
            k_i_as++;
        }

        k_i_at = k_i_ay - k_i_ar / 2;
        if (k_ai_e[k_i_Z] == 4 || k_i_Z == k_i_p) {
            k_i_au = k_i_h - k_i_as / 2;
        } else if (k_i_Z == k_i_l || k_i_Z == k_i_o) {
            k_i_au = k_i_i - k_i_as / 2;
        }

        if (k_az_a[0] && k_i_Z == k_i_p) {
            k_i_au = k_i_ax * 80 / 100;
        }
    }

    private static void drawButton(Graphics var0) {
        if (k_z_j) {
            var0.setColor(k_i_d);
            if (k_az_a[0]) {
                var0.setColor(16744192);
            }

            if (!k_z_m && k_i_aA == 27) {
                var0.setColor(14588928);
                var0.drawRect(k_i_at - 2, k_i_au - 2, k_i_ar + 3, k_i_as + 4);
                var0.drawRect(k_i_at - 1, k_i_au - 1, k_i_ar + 1, k_i_as + 2);
                var0.setColor(5767410);
            }

            k_i_R = 0;
            var0.fillRect(k_i_at, k_i_au, k_i_ar, k_i_as + 1);
            drawTextById(k_i_aq, var0, k_i_ay, k_i_au + (k_i_as >> 1), 3);
        }
    }

    private static void km_e_583(Graphics var0) {
        int var1 = k_i_ax - 2;
        int var2 = k_i_e;
        int var3 = k_i_aw - k_i_f;
        if (!k_z_f) {
            Image var4 = k_aimage_b[12];
            Image var5 = k_aimage_b[12];
            if (k_i_aA == 26) {
                var5 = k_aimage_b[13];
            } else if (k_i_aA == 25 && k_z_m) {
                var4 = k_aimage_b[13];
//#elif DEV_GS290
        fillTriangle(
            var0, var1, var2 + var5, var1 - (var3 >> 1) + 2, var2 + var5 * (var3 >> 1) - var5, var1 + (var3 >> 1) - 2, var2 + var5 * (var3 >> 1) - var5
        );
    }

    private static void km_e_583(Graphics var0) {
        int var1 = u_i_ax - 2;
        int var2 = u_i_c;
        int var3 = u_i_aw - u_i_d;
        if (!u_z_f) {
            Image var4 = u_aimage_b[12];
            Image var5 = u_aimage_b[12];
            if (u_i_aA == 26) {
                var5 = u_aimage_b[13];
            }

            u_b_b = (byte)(u_b_b | 2);
            u_b_a = (byte)(u_b_a | 2);
            if ((u_b_b & 1) != 0) {
                drawImage(var0, var4, var2, var1, 36);
            }

            if ((u_b_b & 2) != 0) {
                drawImage(var0, var5, var3, var1, 40);
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        fillTriangle(
            var0, var1, var2 + var5, var1 - (var3 >> 1) + 2, var2 + var5 * (var3 >> 1) - var5, var1 + (var3 >> 1) - 2, var2 + var5 * (var3 >> 1) - var5
        );
    }

    private static void km_e_583(Graphics var0) {
        int var1 = u_i_ax - 2;
        int var2 = u_i_c;
        int var3 = u_i_aw - u_i_d;
        if (!u_z_f) {
            Image var4 = u_aimage_b[12];
            Image var5 = u_aimage_b[12];
            if (u_i_aA == 26) {
                var5 = u_aimage_b[13];
            } else if (u_i_aA == 25 && u_z_m) {
                var4 = u_aimage_b[13];
            }

            u_b_b = (byte)(u_b_b | 1);
            u_b_a = (byte)(u_b_a | 1);
            u_b_b = (byte)(u_b_b | 2);
            u_b_a = (byte)(u_b_a | 2);
            if ((u_b_b & 1) != 0) {
                drawImage(var0, var4, var2, var1, 36);
            }

            if ((u_b_b & 2) != 0) {
                drawImage(var0, var5, var3, var1, 40);
//#else
        if (var5) {
            fillTriangle(
                var0, var1, var2 + var7, var1 - (var3 >> 1) + 2, var2 + var7 * (var3 >> 1) - var7, var1 + (var3 >> 1) - 2, var2 + var7 * (var3 >> 1) - var7
            );
        } else {
            fillTriangle(
                var0, var1 - var7, var2, var1 - var7 * (var3 >> 1) + var7, var2 - (var3 >> 1) + 2, var1 - var7 * (var3 >> 1) + var7, var2 + (var3 >> 1) - 2
            );
        }
    }

    private static void layoutButton() {
        measureOnly = true;
        drawTextById(currentButtonTextId, null, 0, 0, 3);
        int var0 = getGlyphField(32, glyphFieldWidth) / 2;
        int var1 = getGlyphField(32, glyphFieldHeight) / 3;
        buttonWidth = textBlockWidth + var0;
        buttonHeight = textBlockHeight + var1;
        if ((textBlockHeight + buttonHeight) % 2 != 0) {
            buttonHeight++;
        }

        buttonX = screenCenterX - buttonWidth / 2;
        if (pageKinds[currentPage] == 4 || currentPage == landingPageIndex) {
            buttonY = buttonCenterYMiddle - buttonHeight / 2;
        } else if (currentPage == promoPageIndex || currentPage == operatorPageIndex) {
            buttonY = buttonCenterYBottom - buttonHeight / 2;
        }

        if (maybeOperatorOnlyFlags[0] && currentPage == landingPageIndex) {
            buttonY = screenHeight * 80 / 100;
        }
    }

    private static void drawButton(Graphics var0) {
        if (hasButton) {
            var0.setColor(buttonFillColor);
            if (maybeOperatorOnlyFlags[0]) {
                var0.setColor(16744192);
            }

            if (!maybeIsFireReleased && heldKey == 27) {
                var0.setColor(14588928);
                var0.drawRect(buttonX - 2, buttonY - 2, buttonWidth + 3, buttonHeight + 4);
                var0.drawRect(buttonX - 1, buttonY - 1, buttonWidth + 1, buttonHeight + 2);
                var0.setColor(5767410);
            }

            fontColorIndex = 0;
            var0.fillRect(buttonX, buttonY, buttonWidth, buttonHeight + 1);
            drawTextById(currentButtonTextId, var0, screenCenterX, buttonY + (buttonHeight >> 1), 3);
        }
    }

    private static void drawSoftKeyIcons(Graphics var0) {
        int var1 = screenHeight - 2;
        int var2 = softKeyMarginLeft;
        int var3 = screenWidth - softKeyMarginRight;
        if (!useCommandSoftKeys) {
            softKeyVisibleMask = (byte)(softKeyVisibleMask | 1);
            softKeyVisibleMask = (byte)(softKeyVisibleMask | 2);
            if ((softKeyVisibleMask & 1) != 0) {
                drawImage(var0, uiImages[9], var2, var1, 36);
//#endif
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            if ((u_b_a & 2) != 0) {
                drawImage(var0, u_aimage_b[8], var3, var1, 40);
//#elif DEV_KU990
            k_b_b = (byte)(k_b_b | 1);
            k_b_a = (byte)(k_b_a | 1);
            k_b_b = (byte)(k_b_b | 2);
            k_b_a = (byte)(k_b_a | 2);
            if ((k_b_b & 1) != 0) {
                drawImage(var0, var4, var2, var1, 36);
            }

            if ((k_b_b & 2) != 0) {
                drawImage(var0, var5, var3, var1, 40);
            }

            var2 += k_aimage_b[12].getWidth() / 2 - k_aimage_b[9].getWidth() / 2;
            var3 += -k_aimage_b[12].getWidth() / 2 + k_aimage_b[8].getWidth() / 2;
            var1 += -k_aimage_b[12].getHeight() / 2 + k_aimage_b[9].getHeight() / 2;
            k_b_a = (byte)(k_b_a | 1);
            k_b_a = (byte)(k_b_a | 2);
            if ((k_b_a & 1) != 0) {
                drawImage(var0, k_aimage_b[9], var2, var1, 36);
            }

            if ((k_b_a & 2) != 0) {
                drawImage(var0, k_aimage_b[8], var3, var1, 40);
//#elif DEV_GS290
            var2 += u_aimage_b[12].getWidth() / 2 - u_aimage_b[9].getWidth() / 2;
            var3 += -u_aimage_b[12].getWidth() / 2 + u_aimage_b[8].getWidth() / 2;
            var1 += -u_aimage_b[12].getHeight() / 2 + u_aimage_b[9].getHeight() / 2;
            if (((u_b_a = (byte)(u_b_a | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var2, var1, 36);
            }

            if ((u_b_a & 2) != 0) {
                drawImage(var0, u_aimage_b[8], var3, var1, 40);
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            var2 += u_aimage_b[12].getWidth() / 2 - u_aimage_b[9].getWidth() / 2;
            var3 += -u_aimage_b[12].getWidth() / 2 + u_aimage_b[8].getWidth() / 2;
            var1 += -u_aimage_b[12].getHeight() / 2 + u_aimage_b[9].getHeight() / 2;
            if (((u_b_a = (byte)((u_b_a = (byte)(u_b_a | 1)) | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var2, var1, 36);
            }

            if ((u_b_a & 2) != 0) {
                drawImage(var0, u_aimage_b[8], var3, var1, 40);
//#else
            if ((softKeyVisibleMask & 2) != 0) {
                drawImage(var0, uiImages[8], var3, var1, 40);
//#endif
            }
        }
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static Image recolorPngPalette(byte[] var0, int var1, int var2, int var3, int var4) {
        var1 = 0;
//#elif DEV_KU990
    private static void setCommands(boolean var0, boolean var1) {
        if (k_command_b != null) {
            k_canvas_a.removeCommand(k_command_b);
        }
//#else
    private static void setCommands(boolean var0, boolean var1) {
        if (backCommand != null) {
            canvas.removeCommand(backCommand);
        }
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var5 = 2; var1 == 0 && var5 < var2 + 2; var5++) {
            if ((var0[var5] & 255) == 80 && (var0[var5 + 1] & 255) == 76 && (var0[var5 + 2] & 255) == 84 && (var0[var5 + 3] & 255) == 69) {
                var1 = var5;
//#elif DEV_KU990
        if (k_command_a != null) {
            k_canvas_a.removeCommand(k_command_a);
        }

        if (var0) {
            k_canvas_a.addCommand(k_command_a);
        }

        if (var1) {
            k_canvas_a.addCommand(k_command_b);
        }
    }

    private static void removeCommands() {
        if (k_command_b != null) {
            k_canvas_a.removeCommand(k_command_b);
            k_command_b = null;
        }

        if (k_command_a != null) {
            k_canvas_a.removeCommand(k_command_a);
            k_command_a = null;
        }
    }

    private static void fillGradient(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (var2 + var4 > k_i_ax) {
            var4 = k_i_ax - var2;
        }

        if (var1 + var3 > k_i_aw) {
            var3 = k_i_aw - var1;
        }

        int var8 = var5 >> 16;
        int var9 = var5 >> 8 & 0xFF;
        int var10 = var5 & 0xFF;
        int var11 = var6 >> 16;
        int var12 = var6 >> 8 & 0xFF;
        int var13 = var6 & 0xFF;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var13 - var10;
        int var17 = var8;
        int var18 = var9;
        int var19 = var10;
        int var20 = 0;

        for (int var21 = var2; var21 < var2 + var4; var21++) {
            if (var7) {
                if (var21 < var4 / 2) {
                    var20 = var21;
                } else if (var21 == var4 / 2) {
                    var17 = var11;
                    var18 = var12;
                    var19 = var13;
                    var20 = 0;
                } else {
                    var20 = var4 / 2 - var21;
                }

                var0.setColor(var17 + var14 * var20 / (k_i_ax / 2), var18 + var15 * var20 / (k_i_ax / 2), var19 + var16 * var20 / (k_i_ax / 2));
            } else {
                int var22 = var8 + (var21 - var2) * var14 / var4;
                int var23 = var9 + (var21 - var2) * var15 / var4;
                int var24 = var10 + (var21 - var2) * var16 / var4;
                var0.setColor(var22, var23, var24);
            }

            var0.drawLine(var1, var21, var1 + var3, var21);
        }
    }

    private static Image recolorPngPalette(byte[] var0, int var1, int var2, int var3, int var4) {
        int var5 = 0;

        for (int var6 = var1; var5 == 0 && var6 < var1 + var2; var6++) {
            if ((var0[var6] & 255) == 80 && (var0[var6 + 1] & 255) == 76 && (var0[var6 + 2] & 255) == 84 && (var0[var6 + 3] & 255) == 69) {
                var5 = var6;
//#else
        if (okCommand != null) {
            canvas.removeCommand(okCommand);
        }

        if (var0) {
            canvas.addCommand(okCommand);
        }

        if (var1) {
            canvas.addCommand(backCommand);
        }
    }

    private static void removeCommands() {
        if (backCommand != null) {
            canvas.removeCommand(backCommand);
            backCommand = null;
        }

        if (okCommand != null) {
            canvas.removeCommand(okCommand);
            okCommand = null;
        }
    }

    private static void fillGradient(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (var2 + var4 > screenHeight) {
            var4 = screenHeight - var2;
        }

        if (var1 + var3 > screenWidth) {
            var3 = screenWidth - var1;
        }

        int var8 = var5 >> 16;
        int var9 = var5 >> 8 & 0xFF;
        int var10 = var5 & 0xFF;
        int var11 = var6 >> 16;
        int var12 = var6 >> 8 & 0xFF;
        int var13 = var6 & 0xFF;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var13 - var10;
        int var17 = var8;
        int var18 = var9;
        int var19 = var10;
        int var20 = 0;

        for (int var21 = var2; var21 < var2 + var4; var21++) {
            if (var7) {
                if (var21 < var4 / 2) {
                    var20 = var21;
                } else if (var21 == var4 / 2) {
                    var17 = var11;
                    var18 = var12;
                    var19 = var13;
                    var20 = 0;
                } else {
                    var20 = var4 / 2 - var21;
                }

                var0.setColor(
                    var17 + var14 * var20 / (screenHeight / 2), var18 + var15 * var20 / (screenHeight / 2), var19 + var16 * var20 / (screenHeight / 2)
                );
            } else {
                int var22 = var8 + (var21 - var2) * var14 / var4;
                int var23 = var9 + (var21 - var2) * var15 / var4;
                int var24 = var10 + (var21 - var2) * var16 / var4;
                var0.setColor(var22, var23, var24);
            }

            var0.drawLine(var1, var21, var1 + var3, var21);
        }
    }

    private static Image recolorPngPalette(byte[] var0, int var1, int var2, int var3, int var4) {
        int var5 = 0;

        for (int var6 = var1; var5 == 0 && var6 < var1 + var2; var6++) {
            if ((var0[var6] & 255) == 80 && (var0[var6 + 1] & 255) == 76 && (var0[var6 + 2] & 255) == 84 && (var0[var6 + 3] & 255) == 69) {
                var5 = var6;
//#endif
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        var3 = (var0[var1 - 4] << 24 & 0xFF000000) + (var0[var1 - 3] << 16 & 0xFF0000) + (var0[var1 - 2] << 8 & 0xFF00) + (var0[var1 - 1] & 255);
        var0[var1 + 4 + 3] = (byte)(var4 >> 16 & 0xFF);
        var0[var1 + 4 + 3 + 1] = (byte)(var4 >> 8 & 0xFF);
        var0[var1 + 4 + 3 + 2] = (byte)var4;
        byte[] var6 = new byte[var3 + 4];
        System.arraycopy(var0, var1, var6, 0, var3 + 4);
        long[] var7 = new long[256];
//#else
        int var7 = (var0[var5 - 4] << 24 & 0xFF000000) + (var0[var5 - 3] << 16 & 0xFF0000) + (var0[var5 - 2] << 8 & 0xFF00) + (var0[var5 - 1] << 0 & 0xFF);
        var0[var5 + 4 + 3 * var3] = (byte)((var4 & 0xFF0000) >> 16);
        var0[var5 + 4 + 3 * var3 + 1] = (byte)((var4 & 0xFF00) >> 8);
        var0[var5 + 4 + 3 * var3 + 2] = (byte)(var4 & 0xFF);
        byte[] var8 = new byte[var7 + 4];
        System.arraycopy(var0, var5, var8, 0, var7 + 4);
        long[] var9 = new long[256];
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var8 = 0; var8 < 256; var8++) {
            long var9 = var8;
//#else
        for (int var10 = 0; var10 < 256; var10++) {
            long var11 = var10;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var10 = 0; var10 < 8; var10++) {
                if ((var9 & 1L) == 1L) {
                    var9 = 3988292384L ^ var9 >> 1;
//#else
            for (int var12 = 0; var12 < 8; var12++) {
                if ((var11 & 1L) == 1L) {
                    var11 = 3988292384L ^ var11 >> 1;
//#endif
                } else {
//#if CFG_skipNotifyDestroyedOnExit
                    var9 >>= 1;
//#else
                    var11 >>= 1;
//#endif
                }
            }

//#if CFG_skipNotifyDestroyedOnExit
            var7[var8] = var9;
//#else
            var9[var10] = var11;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        long var11 = 4294967295L;
//#else
        long var13 = 4294967295L;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var12 = 0; var12 < var6.length; var12++) {
            var11 = var7[(int)(var11 ^ var6[var12]) & 0xFF] ^ var11 >> 8;
//#else
        for (int var14 = 0; var14 < var8.length; var14++) {
            var13 = var9[(int)(var13 ^ var8[var14]) & 0xFF] ^ var13 >> 8;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        var11 ^= 4294967295L;
        var0[var1 + 4 + var3] = (byte)((var11 & -16777216L) >> 24);
        var0[var1 + 4 + var3 + 1] = (byte)((var11 & 16711680L) >> 16);
        var0[var1 + 4 + var3 + 2] = (byte)((var11 & 65280L) >> 8);
        var0[var1 + 4 + var3 + 3] = (byte)(var11 & 255L);
//#else
        var13 ^= 4294967295L;
        var0[var5 + 4 + var7] = (byte)((var13 & -16777216L) >> 24);
        var0[var5 + 4 + var7 + 1] = (byte)((var13 & 16711680L) >> 16);
        var0[var5 + 4 + var7 + 2] = (byte)((var13 & 65280L) >> 8);
        var0[var5 + 4 + var7 + 3] = (byte)((var13 & 255L) >> 0);
//#endif
        System.gc();
//#if CFG_skipNotifyDestroyedOnExit
        var2 = var2;
        byte var13 = 2;
        return Image.createImage(var0, var13, var2);
//#elif DEV_KU990
        return createImage(var0, var1, var2);
    }

    private static void drawProgressBar(Graphics var0, int var1, int var2, int var3, int var4) {
        if (var3 > var4) {
            var3 = var4;
        }

        int var5 = (k_i_aw - var2) / 2;
        var0.setColor(16777215);
        var0.drawRect(var5, var1, var2, 6);
        int var6 = (var2 - 2 - 2) * var3 / var4 + 1;
        var0.setColor(16711680);
        var0.fillRect(var5 + 1 + 1, var1 + 1 + 1, var6, 3);
//#else
        return createImage(var0, var1, var2);
    }

    private static void drawProgressBar(Graphics var0, int var1, int var2, int var3, int var4) {
        if (var3 > var4) {
            var3 = var4;
        }

        int var5 = (screenWidth - var2) / 2;
        var0.setColor(16777215);
        var0.drawRect(var5, var1, var2, 6);
        int var6 = (var2 - 2 - 2) * var3 / var4 + 1;
        var0.setColor(16711680);
        var0.fillRect(var5 + 1 + 1, var1 + 1 + 1, var6, 3);
//#endif
    }

    private static void fillTriangle(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0.fillTriangle(var1, var2, var3, var4, var5, var6);
//#if CFG_skipNotifyDestroyedOnExit
//#else
    }

    private static void drawGlyph(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.drawRegion(var1, var2, var3, var4, var5, 0, var6, var7, 20);
//#endif
    }

    private static void drawImage(Graphics var0, Image var1, int var2, int var3, int var4) {
        var0.drawImage(var1, var2, var3, var4);
    }

    private static void setClipClamped(Graphics var0, int var1, int var2, int var3, int var4) {
        var1 = Math.max(var1, 0);
        var2 = Math.max(var2, 0);
//#if CFG_skipNotifyDestroyedOnExit
        var3 = Math.min(var3, u_i_aw);
        var4 = Math.min(var4, u_i_ax);
//#elif DEV_KU990
        var3 = Math.min(var3, k_i_aw);
        var4 = Math.min(var4, k_i_ax);
//#else
        var3 = Math.min(var3, screenWidth);
        var4 = Math.min(var4, screenHeight);
//#endif
        var0.setClip(var1, var2, var3, var4);
    }

    public final void run() {
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        while (u_z_g) {
            try {
                if (u_str_g != null) {
                    if ((u_str_d = u_str_g) != null && u_str_d.length() > 0) {
                        String var0 = u_str_d;
                        u_str_d = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(var0);
//#elif DEV_KU990
        while (k_z_g) {
            try {
                if (k_str_g != null) {
                    k_str_c = k_str_g;
                    openPendingUrl();
                    k_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var0) {
            }
        }
    }
//#else
    }
//#endif

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000 || DEV_X1
                        try {
                            String var1 = var0;
                            u_mIDlet_a.platformRequest(var1);
                            Thread.sleep(200L);
                        } catch (Exception var2) {
                        }

                        u_i_X = 1;
                        u_mIDlet_a.notifyDestroyed();
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
    }

//#elif DEV_S40V6C300
                        try {
                            String var1 = var0;
                            u_mIDlet_a.platformRequest(var1);
                            Thread.sleep(2000L);
                        } catch (Exception var2) {
                        }

                        if (!u_z_n) {
                            u_i_X = 1;
                        } else {
                            u_i_X = 4;
                        }
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
    }

//#elif DEV_KU990
    private static void touchRecordStore() {
        RecordStore var0 = null;

        try {
            var0 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var1) {
            try {
                var0 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var2) {
            }
        }

        try {
            if (var0 != null) {
                var0.closeRecordStore();
            }
        } catch (Exception var3) {
        }
    }

    private static void openPendingUrl() {
        if (k_str_c != null && k_str_c.length() > 0) {
            String var0 = k_str_c;
            k_str_c = null;
            new StringBuffer().append("urlPlatformRequest = ").append(var0);

            try {
                String var1 = var0;
                k_mIDlet_a.platformRequest(var1);
                Thread.sleep(200L);
            } catch (Exception var2) {
            }

            k_i_X = 4;
            k_mIDlet_a.notifyDestroyed();
        }
    }

//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
//#elif DEV_GTM8800 || DEV_SGHI900
                        try {
                            String var1 = var0;
                            u_mIDlet_a.platformRequest(var1);
                            Thread.sleep(200L);
                        } catch (Exception var2) {
                        }

                        u_i_X = 4;
                        u_mIDlet_a.notifyDestroyed();
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
    }

//#else
    private static void touchRecordStore() {
        RecordStore var0 = null;

        try {
            var0 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var1) {
            try {
                var0 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var2) {
            }
        }

        try {
            if (var0 != null) {
                var0.closeRecordStore();
            }
        } catch (Exception var3) {
        }
    }

    private static void openPendingUrl() {
        if (pendingUrl != null && pendingUrl.length() > 0) {
            String var0 = pendingUrl;
            pendingUrl = null;
            new StringBuffer().append("urlPlatformRequest = ").append(var0);

            try {
                String var1 = var0;
                midlet.platformRequest(var1);
                Thread.sleep(200L);
            } catch (Exception var2) {
            }

            if (!maybeIsHeadlessMode) {
                state = 1;
            } else {
                state = 4;
            }

            midlet.notifyDestroyed();
        }
    }

//#endif
    public final void commandAction(Command var0, Displayable var1) {
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
        if (u_z_f) {
            if (var0 == u_command_a) {
                updateAndHandleKey(25);
//#elif DEV_KU990
        if (k_z_f) {
            if (var0 == k_command_a) {
                updateAndHandleKey(25);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        if (u_z_f) {
            if (var0 == u_command_a) {
                km_a_97(25);
//#else
        if (useCommandSoftKeys) {
            if (var0 == okCommand) {
                updateAndHandleKey(25);
//#endif
                return;
            }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
            if (var0 == u_command_b) {
                updateAndHandleKey(26);
//#elif DEV_KU990
            if (var0 == k_command_b) {
                updateAndHandleKey(26);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            if (var0 == u_command_b) {
                km_a_97(26);
//#else
            if (var0 == backCommand) {
                updateAndHandleKey(26);
//#endif
            }
        }
//#if CFG_skipNotifyDestroyedOnExit
//#elif DEV_KU990
    }

    private static final String getAppProperty(String var0) {
        return k_mIDlet_a.getAppProperty(var0);
//#else
    }

    private static final String getAppProperty(String var0) {
        return midlet.getAppProperty(var0);
//#endif
    }

    private static InputStream openResource(String var0) {
        return "a".getClass().getResourceAsStream(var0);
    }

//#if CFG_useCallSerially
    private static void um_e_296() {
        int var0 = u_i_aw;
//#elif DEV_S40V6C300
    private static void um_f_307() {
        int var0 = u_i_aw;
//#elif DEV_KU990
    private static void wrapAllTexts() {
        int var0 = k_i_aw;
//#elif DEV_GS290 || DEV_KP500
    private static void um_f_323() {
        int var0 = u_i_aw;
//#elif DEV_KE970
    private static void um_e_292() {
        int var0 = u_i_aw;
//#elif DEV_KM900
    private static void um_f_326() {
        int var0 = u_i_aw;
//#elif DEV_KS360
    private static void um_e_293() {
        int var0 = u_i_aw;
//#elif DEV_V8
    private static void um_e_290() {
        int var0 = u_i_aw;
//#elif DEV_GTM8800
    private static void um_f_327() {
        int var0 = u_i_aw;
//#elif DEV_SGHI900
    private static void um_f_322() {
        int var0 = u_i_aw;
//#elif CFG_screenHeight_480
    private static void um_f_328() {
        int var0 = u_i_aw;
//#elif DEV_F480
    private static void um_f_325() {
        int var0 = u_i_aw;
//#elif DEV_Z140V || DEV_ZV10
    private static void um_e_299() {
        int var0 = u_i_aw;
//#elif DEV_C702
    private static void um_e_294() {
        int var0 = u_i_aw;
//#elif CFG_screenHeight_360
    private static void um_f_324() {
        int var0 = u_i_aw;
//#else
    private static void wrapAllTexts() {
        int var0 = screenWidth;
//#endif

        try {
//#if CFG_skipNotifyDestroyedOnExit
            int var1 = u_i_aw - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw > u_i_ax) {
                var1 -= u_aimage_b[5].getWidth() / 2;
//#elif DEV_KU990
            int var1 = k_i_aw - 3 * k_aimage_b[5].getWidth();
            if (k_i_aw > k_i_ax) {
                var1 -= k_aimage_b[5].getWidth() / 2;
//#else
            int var1 = screenWidth - 3 * uiImages[5].getWidth();
            if (screenWidth > screenHeight) {
                var1 -= uiImages[5].getWidth() / 2;
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            int var2 = (u_i_aw >> 1) - (var1 >> 1);
            int var3 = u_i_aw / 100;
//#elif DEV_KU990
            int var2 = (k_i_aw >> 1) - (var1 >> 1);
            int var3 = k_i_aw * 1 / 100;
//#else
            int var2 = (screenWidth >> 1) - (var1 >> 1);
            int var3 = screenWidth * 1 / 100;
//#endif
            int var4;
//#if CFG_skipNotifyDestroyedOnExit
            var3 = (var4 = var2 + var3) + u_aaimage_a[u_i_ad][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception var5) {
//#elif DEV_KU990
            int var5 = (var4 = var2 + var3) + k_aaimage_a[k_i_ad][0].getWidth() + var3;
            var0 = var2 + var1 - var5;
        } catch (Exception var6) {
//#else
            int var5 = (var4 = var2 + var3) + listIcons[currentList][0].getWidth() + var3;
            var0 = var2 + var1 - var5;
        } catch (Exception var6) {
//#endif
        }

        try {
//#if CFG_skipNotifyDestroyedOnExit
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
                    && (var6 == u_i_s || var6 == u_i_u || var6 == u_i_y || var6 < u_i_q || var6 >= u_i_D && var6 < u_i_F + u_astr_d.length)) {
                    int var7;
//#elif DEV_KU990
            for (int var7 = 0; var7 < k_astr_f.length; var7++) {
                if (k_astr_f[var7] != null
                    && (var7 == k_i_s || var7 == k_i_u || var7 == k_i_y || var7 < k_i_q || var7 >= k_i_D && var7 < k_i_F + k_astr_d.length)) {
//#else
            for (int var7 = 0; var7 < texts.length; var7++) {
                if (texts[var7] != null
                    && (
                        var7 == defaultButtonTextId
                            || var7 == maybeWrappedTextIdU
                            || var7 == maybeWrappedTextIdY
                            || var7 < landingHeadingTextId
                            || var7 >= whatsNewFirstTextId && var7 < bestSellersFirstTextId + bestSellerKeys.length
                    )) {
//#endif
                    int var8;
//#if CFG_skipNotifyDestroyedOnExit
                    label160: {
                        var7 = u_i_aw;
                        var8 = 3;
                        int var9;
                        if ((u_astr_c.length <= 1 || var6 < u_i_D || var6 >= u_i_D + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var6 < u_i_F || var6 >= u_i_F + u_astr_d.length)) {
                            if (var6 != u_i_s && var6 != u_i_u && var6 != u_i_y) {
                                if (var6 != u_i_q - 1) {
                                    break label160;
//#elif DEV_KU990
                    byte var9;
                    label102: {
                        var8 = k_i_aw;
                        var9 = 3;
                        int var10;
                        if ((k_astr_c.length <= 1 || var7 < k_i_D || var7 >= k_i_D + k_astr_c.length)
                            && (k_astr_d.length <= 1 || var7 < k_i_F || var7 >= k_i_F + k_astr_d.length)) {
                            if (var7 != k_i_s && var7 != k_i_u && var7 != k_i_y) {
                                if (var7 != k_i_q - 1) {
                                    break label102;
//#else
                    byte var9;
                    label102: {
                        var8 = screenWidth;
                        var9 = 3;
                        int var10;
                        if ((whatsNewKeys.length <= 1 || var7 < whatsNewFirstTextId || var7 >= whatsNewFirstTextId + whatsNewKeys.length)
                            && (bestSellerKeys.length <= 1 || var7 < bestSellersFirstTextId || var7 >= bestSellersFirstTextId + bestSellerKeys.length)) {
                            if (var7 != defaultButtonTextId && var7 != maybeWrappedTextIdU && var7 != maybeWrappedTextIdY) {
                                if (var7 != landingHeadingTextId - 1) {
                                    break label102;
//#endif
                                }

//#if CFG_skipNotifyDestroyedOnExit
                                var9 = u_aimage_c[u_i_o] != null ? u_aimage_c[u_i_o].getWidth() >> 1 : u_i_aw;
//#elif DEV_KU990
                                var10 = k_aimage_c[k_i_o] != null ? k_aimage_c[k_i_o].getWidth() >> 1 : k_i_aw;
//#else
                                var10 = pageImages[operatorPageIndex] != null ? pageImages[operatorPageIndex].getWidth() >> 1 : screenWidth;
//#endif
                            } else {
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
                                var8 = 2;
                                var9 = u_i_aw - (u_aimage_b[9].getWidth() << 1) - 8;
//#elif DEV_KU990
                                var9 = 2;
                                var10 = k_i_aw - k_aimage_b[12].getWidth() * 2 - 8;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                                var8 = 2;
                                var9 = u_i_aw - (u_aimage_b[12].getWidth() << 1) - 8;
//#else
                                var9 = 2;
                                var10 = screenWidth - uiImages[9].getWidth() * 2 - 8;
//#endif
                            }
                        } else {
//#if CFG_skipNotifyDestroyedOnExit
                            var9 = var0;
//#else
                            var10 = var0;
//#endif
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        var7 = var9;
//#else
                        var8 = var10;
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    String[] var10 = u_astr_f;
                    String var11 = u_astr_f[var6];
                    boolean var12 = true;
                    byte var13 = (byte)var8;
                    var8 = var7;
                    String var14 = var11;
                    String var15 = "";
                    int var16 = 0;
                    int var17 = 0;
                    String var18 = var14;
                    String var19 = "";
                    char[] var20 = var18.toCharArray();

                    for (int var21 = 0; var21 < var18.length(); var21++) {
                        if (var20[var21] == '，' || var20[var21] == '！' || var20[var21] == '？' || var20[var21] == '；' || var20[var21] == '：') {
                            var19 = var19 + var20[var21];
                            var19 = var19 + '|';
                        } else if (var20[var21] == '\b') {
                            var19 = var19 + '|';
                        } else if (var20[var21] == '\n') {
                            var19 = var19 + ' ';
                        } else {
                            var19 = var19 + var20[var21];
                        }
                    }

                    if (u_astr_b[u_i_av].equals("ZH-TW") && var19.indexOf(124) == -1 && var19.indexOf(32) == -1 && var19.length() > 5) {
                        var19 = var19.substring(0, var19.length() >> 1) + "|" + var19.substring(var19.length() >> 1, var19.length());
                    }

                    String var22 = var19;
                    short[] var23 = computeLineBreaks(var19, var8, true);

                    for (int var24 = 0; var24 < var23[0]; var24++) {
                        if (var16 != 0) {
                            var17++;
                            var15 = var15.trim();
                            if (var17 >= var13) {
                                break;
                            }

                            var15 = var15 + "\n";
                        }

                        var15 = var15 + var22.substring(var16, var23[(var24 << 1) + 1]);
                        var16 = var23[(var24 << 1) + 1];
                        if (var22.length() != var16 && var22.charAt(var23[(var24 << 1) + 1]) == '\n') {
                            var16++;
                        }
                    }

                    var10[var6] = var15;
                    u_astr_f[var6] = removeBreakMarks(u_astr_f[var6]);
//#elif DEV_KU990
                    k_astr_f[var7] = wrapText(k_astr_f[var7], var8, var9, true);
                    k_astr_f[var7] = removeBreakMarks(k_astr_f[var7]);
//#else
                    texts[var7] = wrapText(texts[var7], var8, var9, true);
                    texts[var7] = removeBreakMarks(texts[var7]);
//#endif
                }
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var25) {
//#else
        } catch (Exception var11) {
//#endif
        }
//#if CFG_skipNotifyDestroyedOnExit
//#else
    }

    private static String wrapText(String var0, int var1, int var2, boolean var3) {
        String var4 = "";
        int var5 = 0;
        int var6 = 0;
        if (var3) {
            var0 = insertCjkBreakMarks(var0);
        }

        short[] var7 = computeLineBreaks(var0, var1, var3);

        for (int var8 = 0; var8 < var7[0]; var8++) {
            if (var5 != 0) {
                var6++;
                var4 = var4.trim();
                if (var6 >= var2) {
                    break;
                }

                var4 = var4 + "\n";
            }

            var4 = var4 + var0.substring(var5, var7[(var8 << 1) + 1]);
            var5 = var7[(var8 << 1) + 1];
            if (var0.length() != var5 && var0.charAt(var7[(var8 << 1) + 1]) == '\n') {
                var5++;
            }
        }

        return var4;
//#endif
    }

    private static short[] computeLineBreaks(String var0, int var1, boolean var2) {
        int var3 = var0.length();
        short var4 = 0;
        int var5 = 1;
        int var6 = 0;
//#if CFG_skipNotifyDestroyedOnExit
        boolean var7 = false;
        short var8 = 0;
//#else
        int var7 = 0;
        boolean var8 = false;
        short var9 = 0;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var9 = 0; var9 < var3; var9++) {
            char var10;
            if ((var10 = var0.charAt(var9)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var10, u_i_P));
                int var11 = var6;
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), u_i_P) > var1) {
                    var6 = var11;
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
//#elif DEV_KU990
        for (int var10 = 0; var10 < var3; var10++) {
            char var11;
            if ((var11 = var0.charAt(var10)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var11, k_i_P));
                var7 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), k_i_P) > var1) {
                    var6 = var7;
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
//#else
        for (int var10 = 0; var10 < var3; var10++) {
            char var11;
            if ((var11 = var0.charAt(var10)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var11, glyphFieldWidth));
                var7 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), glyphFieldWidth) > var1) {
                    var6 = var7;
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
//#endif
                    var4 = 0;
                }

                if (var4 > var1) {
//#if CFG_skipNotifyDestroyedOnExit
                    var7 = false;
//#else
                    var8 = false;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P))) {
//#elif DEV_KU990
                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_P))) {
//#else
                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldWidth))) {
//#endif
                        var12--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && var0.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    if (var13 == 1 && var9 == var3 - 2) {
                        var6 = var11;
//#else
                    if (var13 == 1 && var10 == var3 - 2) {
                        var6 = var7;
//#endif
                    } else {
//#if CFG_skipNotifyDestroyedOnExit
                        var9 = --var6;
//#else
                        var10 = --var6;
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
//#elif DEV_KU990
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
//#else
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
//#endif
                    var4 = 0;
                }
//#if CFG_skipNotifyDestroyedOnExit
            } else if (var10 == '|') {
//#else
            } else if (var11 == '|') {
//#endif
                if (!var2) {
                    break;
                }

//#if CFG_skipNotifyDestroyedOnExit
                var4 = (short)(var4 + getGlyphField(var10, u_i_P));
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
//#elif DEV_KU990
                var4 = (short)(var4 + getGlyphField(var11, k_i_P));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
//#else
                var4 = (short)(var4 + getGlyphField(var11, glyphFieldWidth));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
//#endif
                if (var4 > var1) {
//#if CFG_skipNotifyDestroyedOnExit
                    var7 = false;
//#else
                    var8 = false;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P))) {
//#elif DEV_KU990
                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_P))) {
//#else
                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldWidth))) {
//#endif
                        var14--;
                    }

                    while (var6 < var3 && var0.charAt(var6) == ' ') {
                        var6++;
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var9 = --var6;
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
//#elif DEV_KU990
                    var10 = --var6;
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
//#else
                    var10 = --var6;
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
//#endif
                    var4 = 0;
                }
//#if CFG_skipNotifyDestroyedOnExit
            } else if (var10 == '\n') {
                u_as_b[var5++] = (short)var9;
                u_as_b[var5++] = var4;
//#elif DEV_KU990
            } else if (var11 == '\n') {
                k_as_b[var5++] = (short)var10;
                k_as_b[var5++] = var4;
//#else
            } else if (var11 == '\n') {
                lineBreakBuffer[var5++] = (short)var10;
                lineBreakBuffer[var5++] = var4;
//#endif
                var4 = 0;
//#if CFG_skipNotifyDestroyedOnExit
                var8 = 0;
//#else
                var9 = 0;
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                int var15 = getGlyphField(var10, u_i_P) + u_i_h;
                var8 = (short)(var8 + var15);
                if ((var4 = (short)(var4 + var15)) > var1 && var7) {
                    var7 = false;
//#elif DEV_KU990
                int var15 = getGlyphField(var11, k_i_P) + k_i_j;
                var9 = (short)(var9 + var15);
                if ((var4 = (short)(var4 + var15)) > var1 && var8) {
                    var8 = false;
//#else
                int var15 = getGlyphField(var11, glyphFieldWidth) + letterSpacing;
                var9 = (short)(var9 + var15);
                if ((var4 = (short)(var4 + var15)) > var1 && var8) {
                    var8 = false;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q))) {
//#elif DEV_KU990
                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_Q))) {
//#else
                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldHeight))) {
//#endif
                        var16--;
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)(var4 - var8);
//#elif DEV_KU990
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - var9);
//#else
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - var9);
//#endif
                    var4 = 0;
//#if CFG_skipNotifyDestroyedOnExit
                    var9 = var6;
//#else
                    var10 = var6;
//#endif
                }
            }
        }

        if (var4 != 0) {
//#if CFG_skipNotifyDestroyedOnExit
            u_as_b[var5++] = (short)var3;
            u_as_b[var5++] = var4;
//#elif DEV_KU990
            k_as_b[var5++] = (short)var3;
            k_as_b[var5++] = var4;
//#else
            lineBreakBuffer[var5++] = (short)var3;
            lineBreakBuffer[var5++] = var4;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_as_b[0] = (short)(var5 / 2);
        return u_as_b;
//#elif DEV_KU990
        k_as_b[0] = (short)(var5 / 2);
        return k_as_b;
    }

    private static String insertCjkBreakMarks(String var0) {
        String var1 = "";
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var0.length(); var3++) {
            if (var2[var3] == '，' || var2[var3] == '！' || var2[var3] == '？' || var2[var3] == '；' || var2[var3] == '：') {
                var1 = var1 + var2[var3];
                var1 = var1 + '|';
            } else if (var2[var3] == '\b') {
                var1 = var1 + '|';
            } else if (var2[var3] == '\n') {
                var1 = var1 + ' ';
            } else {
                var1 = var1 + var2[var3];
            }
        }

        if (k_astr_a[k_i_av].equals("ZH-TW") && var1.indexOf(124) == -1 && var1.indexOf(32) == -1 && var1.length() > 5) {
            var1 = var1.substring(0, var1.length() >> 1) + "|" + var1.substring(var1.length() >> 1, var1.length());
        }

        return var1;
//#else
        lineBreakBuffer[0] = (short)(var5 / 2);
        return lineBreakBuffer;
    }

    private static String insertCjkBreakMarks(String var0) {
        String var1 = "";
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var0.length(); var3++) {
            if (var2[var3] == '，' || var2[var3] == '！' || var2[var3] == '？' || var2[var3] == '；' || var2[var3] == '：') {
                var1 = var1 + var2[var3];
                var1 = var1 + '|';
            } else if (var2[var3] == '\b') {
                var1 = var1 + '|';
            } else if (var2[var3] == '\n') {
                var1 = var1 + ' ';
            } else {
                var1 = var1 + var2[var3];
            }
        }

        if (languageCodes[languageIndex].equals("ZH-TW") && var1.indexOf(124) == -1 && var1.indexOf(32) == -1 && var1.length() > 5) {
            var1 = var1.substring(0, var1.length() >> 1) + "|" + var1.substring(var1.length() >> 1, var1.length());
        }

        return var1;
//#endif
    }

    private static String removeBreakMarks(String var0) {
        String var1 = "";
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var0.length(); var3++) {
            if (var2[var3] != '|') {
                var1 = var1 + var2[var3];
            }
        }

        return var1;
    }
}
