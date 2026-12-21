public final class AlphaSpriteAnimator {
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
        this.useSecondBank = var0;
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

    public final void update(int var0) {
        if (!this.isStopped) {
            this.elapsedTime += var0;
            if (this.elapsedTime > this.duration && this.loopsLeft > 1) {
                this.elapsedTime = this.elapsedTime - this.duration;
                this.loopsLeft--;
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == 1) {
                this.stop();
                return;
            }

            if (this.elapsedTime > this.duration && this.loopsLeft == -1) {
                this.elapsedTime = this.elapsedTime - this.duration;
            }
        }
    }

    public final void draw(int var0, int var1, int var2, int var3) {
        this.drawImpl(var0, var1, var2, var3, false);
    }

    private void drawImpl(int var0, int var1, int var2, int var3, boolean var4) {
        this.drawWithAlpha(var0, var1, var2, var3, var4, 255);
    }

    private void drawWithAlpha(int var0, int var1, int var2, int var3, boolean var4, int var5) {
        if (!this.isStopped) {
            AlphaSpriteFrameCache.setDrawState(this.paletteIndex, this.maybeDrawFlag, this.fade);
            AlphaSpriteFrameCache.drawAnimationAlpha(
                this.spriteId, this.animationId, var2, var0, var1, var3, this.elapsedTime, this.duration, this.useSecondBank, var4, var5
            );
            AlphaSpriteFrameCache.resetDrawState();
        }
    }

    public final void stop() {
        this.isStopped = true;
        this.elapsedTime = 0;
    }

    public final void restart() {
        this.isStopped = false;
        this.elapsedTime = 0;
        this.loopsLeft = this.loopCount;
    }

    public final void release() {
        this.isAssigned = false;
        this.maybeOwnerId = -1;
    }
}
