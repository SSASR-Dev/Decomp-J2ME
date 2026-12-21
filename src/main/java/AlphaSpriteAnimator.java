public final class AlphaSpriteAnimator {
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
    int spriteId;
    int animationId;
    private boolean useSecondBank;
    int paletteIndex;
    private boolean maybeDrawFlag;
    private int fade;
    private int elapsedTime;
    private int duration;
    private int loopCount;
    private int loopsLeft;
    boolean isStopped;
    boolean isAssigned;
//#elif DEV_S40V6C300
    private int spriteId;
    private int animationId;
    private boolean useSecondBank;
    private int paletteIndex;
    private boolean maybeDrawFlag;
    private int fade;
    int elapsedTime;
    private int duration;
    private int loopCount;
    private int loopsLeft;
    boolean isStopped;
    boolean isAssigned;
//#elif DEV_C702
    private int spriteId;
    private int animationId;
    private boolean useSecondBank;
    private int paletteIndex;
    private boolean maybeDrawFlag;
    private int fade;
    int elapsedTime;
    private int duration;
    private int loopCount;
    private int loopsLeft;
    boolean isStopped = true;
    boolean isAssigned;
//#else
    int spriteId;
    int animationId;
    boolean useSecondBank;
    public int paletteIndex;
    boolean maybeDrawFlag;
    int fade;
    int elapsedTime;
    int duration;
    int loopCount;
    int loopsLeft;
    public boolean isStopped;
    public boolean isAssigned;
//#endif
    int maybeOwnerId;

    public AlphaSpriteAnimator(boolean var0) {
//#if DEV_C702
//#else
        this.isStopped = true;
//#endif
        this.spriteId = -1;
        this.animationId = -1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
//#if DEV_C702 || DEV_S40V6C300
        this.isAssigned = false;
//#else
//#endif
        this.elapsedTime = 0;
        this.duration = 0;
        this.loopsLeft = 0;
//#if DEV_C702 || DEV_S40V6C300
//#else
        this.isAssigned = false;
//#endif
        this.maybeOwnerId = -1;
//#if CFG_skipNotifyDestroyedOnExit
        this.useSecondBank = false;
//#else
        this.useSecondBank = var0;
//#endif
    }

//#if DEV_C702
    public final void um_a_83(int var0, int var1, int var2, int var3) {
//#else
    public AlphaSpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
//#endif
        this.isStopped = false;
//#if DEV_GTM8800 || DEV_S40V3A || DEV_Z140V || DEV_ZV10
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_S40V51MB || DEV_S40V5600KB || DEV_SGHI900
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_84(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_S40V6C300
        this.spriteId = 50;
        this.animationId = 0;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.isAssigned = true;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_83(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_KE970
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_82(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_KS360 || DEV_V8
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_81(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_F480 || DEV_P100 || DEV_S8000
        this.spriteId = var0;
        this.animationId = 2;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_85(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_C702
//#elif DEV_KURARA
        this.spriteId = var0;
        this.animationId = 2;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_83(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#elif DEV_X1
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = 1;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = false;
    }

    public final void um_a_89(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#else
        this.spriteId = var0;
        this.animationId = var1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = var3;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
        this.isAssigned = false;
        this.useSecondBank = var4;
    }

    public final void start(int var0, int var1, int var2, int var3) {
        this.isStopped = false;
        this.isAssigned = true;
//#endif
        this.spriteId = var0;
        this.animationId = var1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = var3;
//#if DEV_C702 || DEV_S40V6C300
        this.isAssigned = true;
//#else
//#endif
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
    }

//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
    public final void um_a_73(int var0) {
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    public final void um_a_72(int var0) {
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    public final void um_a_70(int var0) {
//#elif DEV_KS360 || DEV_V8
    public final void um_a_69(int var0) {
//#elif DEV_C702 || DEV_SGHI900
    public final void um_a_71(int var0) {
//#elif DEV_X1
    public final void um_a_76(int var0) {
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
//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                this.um_a_65();
//#elif DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB
                this.um_a_64();
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
                this.um_a_62();
//#elif DEV_KS360 || DEV_KURARA || DEV_V8
                this.um_a_61();
//#elif DEV_C702 || DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
                this.um_a_63();
//#elif DEV_X1
                this.um_a_68();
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

//#if CFG_useCallSerially
    public final void um_b_235(int var0, int var1, int var2, int var3) {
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
//#elif DEV_S40V6C300
    public final void um_b_238(int var0, int var1, int var2, int var3) {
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
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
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
//#elif CFG_screenHeight_304
    public final void um_b_232(int var0, int var1, int var2, int var3) {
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
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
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
//#elif DEV_V8
    public final void um_b_230(int var0, int var1, int var2, int var3) {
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
//#elif DEV_Z140V || DEV_ZV10
    public final void um_b_237(int var0, int var1, int var2, int var3) {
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
//#elif DEV_C702
    public final void um_b_234(int var0, int var1, int var2, int var3) {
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
        this.drawWithAlpha(var0, var1, var2, var3, var4, 255);
    }

    private void drawWithAlpha(int var0, int var1, int var2, int var3, boolean var4, int var5) {
//#endif
        if (!this.isStopped) {
//#if DEV_S40V3A
            UCls_b.um_a_123(this.paletteIndex, false, this.fade);
            UCls_b.um_a_96(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_b.um_b_222();
//#elif DEV_S40V51MB || DEV_S40V5600KB
            UCls_c.um_a_122(this.paletteIndex, false, this.fade);
            UCls_c.um_a_95(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_222();
//#elif DEV_C702 || DEV_S40V6C300
            KCls_v.km_a_162(0, false, this.fade);
            KCls_v.km_a_129(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6);
            KCls_v.km_b_407();
//#elif DEV_GS290 || DEV_KP500
            UCls_c.um_a_120(this.paletteIndex, false, this.fade);
            UCls_c.um_a_95(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_238();
//#elif DEV_KE970
            UCls_c.um_a_119(this.paletteIndex, false, this.fade);
            UCls_c.um_a_93(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_62();
//#elif DEV_KM900
            UCls_c.um_a_120(this.paletteIndex, false, this.fade);
            UCls_c.um_a_94(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_241();
//#elif DEV_KS360
            UCls_c.um_a_119(this.paletteIndex, false, this.fade);
            UCls_c.um_a_92(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_61();
//#elif DEV_V8
            UCls_b.um_a_117(this.paletteIndex, false, this.fade);
            UCls_b.um_a_91(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_b.um_b_217();
//#elif DEV_GTM8800
            UCls_c.um_a_123(this.paletteIndex, false, this.fade);
            UCls_c.um_a_97(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_242();
//#elif DEV_SGHI900
            UCls_c.um_a_122(this.paletteIndex, false, this.fade);
            UCls_c.um_a_96(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_235();
//#elif DEV_S8000
            UCls_c.um_a_121(this.paletteIndex, false, this.fade);
            UCls_c.um_a_96(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_63();
//#elif DEV_F480
            UCls_c.um_a_123(this.paletteIndex, false, this.fade);
            UCls_c.um_a_97(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_63();
//#elif DEV_Z140V || DEV_ZV10
            UCls_s.um_a_125(this.paletteIndex, false, this.fade);
            UCls_s.um_a_97(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_s.um_b_224();
//#elif DEV_KURARA
            UCls_c.um_a_120(this.paletteIndex, false, this.fade);
            UCls_c.um_a_94(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_61();
//#elif DEV_P100
            UCls_c.um_a_122(this.paletteIndex, false, this.fade);
            UCls_c.um_a_96(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_63();
//#elif DEV_X1
            UCls_c.um_a_126(this.paletteIndex, false, this.fade);
            UCls_c.um_a_101(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_a_68();
//#else
            AlphaSpriteFrameCache.setDrawState(this.paletteIndex, this.maybeDrawFlag, this.fade);
            AlphaSpriteFrameCache.drawAnimationAlpha(
                this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var4, var5
            );
            AlphaSpriteFrameCache.resetDrawState();
//#endif
        }
    }

//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
    public final void um_a_65() {
//#elif DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB
    public final void um_a_64() {
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
    public final void um_a_62() {
//#elif DEV_KS360 || DEV_KURARA || DEV_V8
    public final void um_a_61() {
//#elif DEV_C702 || DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
    public final void um_a_63() {
//#elif DEV_X1
    public final void um_a_68() {
//#else
    public final void stop() {
//#endif
        this.isStopped = true;
        this.elapsedTime = 0;
    }

//#if CFG_useCallSerially
    public final void um_b_222() {
//#elif DEV_S40V6C300
    public final void um_b_225() {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    public final void um_b_238() {
//#elif CFG_screenHeight_304
    public final void um_b_219() {
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    public final void um_b_241() {
//#elif DEV_V8
    public final void um_b_217() {
//#elif DEV_GTM8800
    public final void um_b_242() {
//#elif DEV_SGHI900
    public final void um_b_235() {
//#elif DEV_F480
    public final void um_b_240() {
//#elif DEV_Z140V || DEV_ZV10
    public final void um_b_224() {
//#elif DEV_C702
    public final void um_b_221() {
//#elif DEV_P100
    public final void um_b_239() {
//#else
    public final void restart() {
//#endif
        this.isStopped = false;
        this.elapsedTime = 0;
        this.loopsLeft = this.loopCount;
    }

//#if CFG_useCallSerially
    public final void um_c_258() {
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
    public final void um_c_260() {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    public final void um_c_275() {
//#elif DEV_KE970
    public final void um_c_254() {
//#elif DEV_KM900
    public final void um_c_278() {
//#elif DEV_KS360
    public final void um_c_255() {
//#elif DEV_V8
    public final void um_c_252() {
//#elif DEV_GTM8800
    public final void um_c_280() {
//#elif DEV_SGHI900
    public final void um_c_274() {
//#elif DEV_F480 || DEV_S8000 || DEV_X1
    public final void um_c_277() {
//#elif DEV_C702
    public final void um_c_256() {
//#elif DEV_P100
    public final void um_c_276() {
//#else
    public final void release() {
//#endif
        this.isAssigned = false;
        this.maybeOwnerId = -1;
    }
}
