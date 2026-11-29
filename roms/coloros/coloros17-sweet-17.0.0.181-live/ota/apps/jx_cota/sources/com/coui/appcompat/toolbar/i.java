package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ToolbarGroupTransitionController f4064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y3.h f4065c;

    public /* synthetic */ i(ToolbarGroupTransitionController toolbarGroupTransitionController, y3.h hVar, int i7) {
        this.f4063a = i7;
        this.f4064b = toolbarGroupTransitionController;
        this.f4065c = hVar;
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        switch (this.f4063a) {
            case 0:
                this.f4064b.lambda$ensureScaleExitAnim$8(this.f4065c, gVar, z10, f2, f10);
                break;
            case 1:
                this.f4064b.lambda$ensureBlurExitAnim$12(this.f4065c, gVar, z10, f2, f10);
                break;
            case 2:
                this.f4064b.lambda$ensureAlphaEnterAnim$2(this.f4065c, gVar, z10, f2, f10);
                break;
            case 3:
                this.f4064b.lambda$ensureScaleEnterAnim$6(this.f4065c, gVar, z10, f2, f10);
                break;
            case 4:
                this.f4064b.lambda$ensureAlphaExitAnim$4(this.f4065c, gVar, z10, f2, f10);
                break;
            default:
                this.f4064b.lambda$ensureBlurEnterAnim$10(this.f4065c, gVar, z10, f2, f10);
                break;
        }
    }
}
