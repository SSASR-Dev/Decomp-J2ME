public final class AlphaSpriteAnimator {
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
    int maybeOwnerId;

    public AlphaSpriteAnimator(boolean var0) {
        this.isStopped = true;
        this.spriteId = -1;
        this.animationId = -1;
        this.paletteIndex = 0;
        this.maybeDrawFlag = false;
        this.fade = -1;
        this.isAssigned = false;
        this.elapsedTime = 0;
        this.duration = 0;
        this.loopsLeft = 0;
        this.maybeOwnerId = -1;
        this.useSecondBank = false;
    }

    public AlphaSpriteAnimator(int var0, int var1, int var2, int var3, boolean var4) {
        this.isStopped = false;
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
        this.spriteId = var0;
        this.animationId = var1;
        this.elapsedTime = 0;
        this.duration = var2;
        this.loopCount = var3;
        this.isAssigned = true;
        if (this.loopCount == 0) {
            this.loopCount = 1;
        }

        this.maybeOwnerId = -1;
        this.loopsLeft = this.loopCount;
    }

    public final void um_a_73(int var0) {
        if (!this.isStopped) {
            this.elapsedTime += var0;
            if (this.elapsedTime > this.duration && this.loopsLeft > 1) {
                this.elapsedTime = this.elapsedTime - this.duration;
                this.loopsLeft--;
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == 1) {
                this.um_a_65();
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == -1) {
                this.elapsedTime = this.elapsedTime - this.duration;
            }
        }
    }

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
        if (!this.isStopped) {
            KCls_v.km_a_162(0, false, this.fade);
            KCls_v.km_a_129(this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var6);
            KCls_v.km_b_407();
        }
    }

    public final void um_a_65() {
        this.isStopped = true;
        this.elapsedTime = 0;
    }

    public final void um_b_225() {
        this.isStopped = false;
        this.elapsedTime = 0;
        this.loopsLeft = this.loopCount;
    }

    public final void um_c_260() {
        this.isAssigned = false;
        this.maybeOwnerId = -1;
    }
}
