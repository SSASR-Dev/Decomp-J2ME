//#if DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KU990 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_W810
public final class SpriteAnimator {
//#if DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900
    private int spriteId;
    private int animationId;
    private boolean useSecondBank;
    private int paletteIndex;
    private boolean maybeDrawFlag;
    private int fade;
//#else
    int spriteId;
    int animationId;
    boolean useSecondBank;
    int paletteIndex;
    boolean maybeDrawFlag;
    int fade;
//#endif
    int elapsedTime;
//#if DEV_KU990
    int duration;
    int loopCount;
    int loopsLeft;
    public boolean isStopped = true;
//#elif DEV_GTM8800 || DEV_KM900 || DEV_SGHI900
    private int duration;
    private int loopCount;
    private int loopsLeft;
    boolean isStopped = true;
//#elif !CFG_useShortModuleHotspots
    private int duration;
    private int loopCount;
    private int loopsLeft;
    boolean isStopped;
//#else
    int duration;
    int loopCount;
    int loopsLeft;
    boolean isStopped = true;
//#endif

    public SpriteAnimator(boolean var0) {
//#if !CFG_useShortModuleHotspots
        this.isStopped = true;
//#else
//#endif
        this.spriteId = -1;
        this.animationId = -1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = 0;
        this.loopsLeft = 0;
//#if DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900
        this.useSecondBank = false;
//#else
        this.useSecondBank = var0;
//#endif
    }

//#if DEV_KM900
    public final void um_a_83(int var0, int var1, int var2, int var3) {
//#elif DEV_GTM8800
    public final void um_a_85(int var0, int var1, int var2, int var3) {
//#elif DEV_SGHI900
    public final void um_a_84(int var0, int var1, int var2, int var3) {
//#elif DEV_S8000
    public SpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
        this.spriteId = 53;
        this.animationId = 0;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.loopsLeft = this.loopCount;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
//#elif DEV_F480
    public SpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
        this.spriteId = 52;
        this.animationId = 0;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.loopsLeft = this.loopCount;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
//#elif DEV_KURARA
    public SpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
        this.spriteId = 54;
        this.animationId = 0;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.loopsLeft = this.loopCount;
        this.useSecondBank = false;
    }

    public final void um_a_83(int var0, int var1, int var2, int var3) {
//#elif DEV_P100
    public SpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
        this.spriteId = 54;
        this.animationId = 0;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.loopsLeft = this.loopCount;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
//#else
    public final void start(int var0, int var1, int var2, int var3) {
//#endif
        this.isStopped = false;
        this.spriteId = var0;
        this.animationId = var1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = var3;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.loopsLeft = this.loopCount;
    }

//#if DEV_KM900 || DEV_KURARA
    public final void um_a_70(int var0) {
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S8000
    public final void um_a_72(int var0) {
//#elif DEV_SGHI900
    public final void um_a_71(int var0) {
//#else
    public final void update(int var0) {
//#endif
        if (!this.isStopped) {
            this.elapsedTime += var0;
            if (this.elapsedTime > this.duration && this.loopsLeft > 1) {
                this.elapsedTime = this.elapsedTime - this.duration;
                this.loopsLeft--;
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == 1) {
//#if DEV_KM900
                this.um_a_62();
//#elif DEV_GTM8800
                this.um_a_64();
//#elif DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
                this.um_a_63();
//#elif DEV_KURARA
                this.um_a_61();
//#else
                this.stop();
//#endif
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == -1) {
                this.elapsedTime = this.elapsedTime - this.duration;
            }
        }
    }

//#if DEV_KM900 || DEV_S8000
    public final void um_b_254(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_GTM8800
    public final void um_b_255(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_SGHI900
    public final void um_b_248(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_F480
    public final void um_b_253(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_KURARA
    public final void um_b_251(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#elif DEV_P100
    public final void um_b_252(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
//#else
    public final void draw(int var0, int var1, int var2, int var3) {
        this.drawImpl(var0, var1, var2, var3, false);
    }

    private void drawImpl(int var0, int var1, int var2, int var3, boolean var4) {
        this.drawWithFade(var0, var1, var2, var3, var4, 255);
    }

    private void drawWithFade(int var0, int var1, int var2, int var3, boolean var4, int var5) {
//#endif
        if (!this.isStopped) {
//#if DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000
            KCls_v.km_a_162(0, false, this.fade);
            KCls_v.km_a_129(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6);
            KCls_v.km_b_407();
//#elif DEV_SGHI900
            UCls_u.um_a_122(0, false, this.fade);
            UCls_u.um_a_94(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6);
            UCls_u.um_b_235();
//#else
            SpriteFrameCache.setDrawState(this.paletteIndex, this.maybeDrawFlag, this.fade);
            SpriteFrameCache.drawAnimation(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var4);
            SpriteFrameCache.resetDrawState();
//#endif
        }
    }

//#if DEV_KU990
    public final void stop() {
//#elif DEV_KM900
    public final void um_a_62() {
//#elif DEV_GTM8800
    public final void um_a_64() {
//#elif DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
    public final void um_a_63() {
//#elif DEV_KURARA
    public final void um_a_61() {
//#else
    private void stop() {
//#endif
        this.isStopped = true;
        this.elapsedTime = 0;
    }

//#if DEV_KM900 || DEV_S8000
    public final void um_b_241() {
//#elif DEV_GTM8800
    public final void um_b_242() {
//#elif DEV_SGHI900
    public final void um_b_235() {
//#elif DEV_F480
    public final void um_b_240() {
//#elif DEV_KURARA
    public final void um_b_238() {
//#elif DEV_P100
    public final void um_b_239() {
//#else
    public final void restart() {
//#endif
        this.isStopped = false;
        this.elapsedTime = 0;
        this.loopsLeft = this.loopCount;
    }
}

//#endif