public final class AlphaSpriteAnimator {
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
    int maybeOwnerId;

    public AlphaSpriteAnimator(boolean var0) {
        this.isStopped = true;
        this.spriteId = -1;
        this.animationId = -1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.elapsedTime = 0;
        this.duration = 0;
        this.loopsLeft = 0;
        this.isAssigned = false;
        this.maybeOwnerId = -1;
        this.useSecondBank = false;
    }

    public AlphaSpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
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
        this.spriteId = var0;
        this.animationId = var1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = var3;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
    }

    public final void um_a_72(int var0) {
        if (!this.isStopped) {
            this.elapsedTime += var0;
            if (this.elapsedTime > this.duration && this.loopsLeft > 1) {
                this.elapsedTime = this.elapsedTime - this.duration;
                this.loopsLeft--;
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == 1) {
                this.um_a_64();
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == -1) {
                this.elapsedTime = this.elapsedTime - this.duration;
            }
        }
    }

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
        if (!this.isStopped) {
            UCls_c.um_a_122(this.paletteIndex, false, this.fade);
            UCls_c.um_a_95(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6, 255);
            UCls_c.um_b_222();
        }
    }

    public final void um_a_64() {
        this.isStopped = true;
        this.elapsedTime = 0;
    }

    public final void um_b_222() {
        this.isStopped = false;
        this.elapsedTime = 0;
        this.loopsLeft = this.loopCount;
    }

    public final void um_c_258() {
        this.isAssigned = false;
        this.maybeOwnerId = -1;
    }
}
