package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements g1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ToolbarGroupTransitionController f4800b;
    public final /* synthetic */ g1.i c;

    public /* synthetic */ j(ToolbarGroupTransitionController toolbarGroupTransitionController, g1.i iVar, int i9) {
        this.f4799a = i9;
        this.f4800b = toolbarGroupTransitionController;
        this.c = iVar;
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        switch (this.f4799a) {
            case 0:
                this.f4800b.lambda$ensureScaleExitAnim$8(this.c, hVar, z10, f3, f10);
                break;
            case 1:
                this.f4800b.lambda$ensureBlurExitAnim$12(this.c, hVar, z10, f3, f10);
                break;
            case 2:
                this.f4800b.lambda$ensureAlphaEnterAnim$2(this.c, hVar, z10, f3, f10);
                break;
            case 3:
                this.f4800b.lambda$ensureScaleEnterAnim$6(this.c, hVar, z10, f3, f10);
                break;
            case 4:
                this.f4800b.lambda$ensureAlphaExitAnim$4(this.c, hVar, z10, f3, f10);
                break;
            default:
                this.f4800b.lambda$ensureBlurEnterAnim$10(this.c, hVar, z10, f3, f10);
                break;
        }
    }
}
