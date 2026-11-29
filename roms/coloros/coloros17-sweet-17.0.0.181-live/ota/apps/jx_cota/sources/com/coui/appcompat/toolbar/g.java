package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements y3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ToolbarGroupTransitionController f4059b;

    public /* synthetic */ g(ToolbarGroupTransitionController toolbarGroupTransitionController, int i7) {
        this.f4058a = i7;
        this.f4059b = toolbarGroupTransitionController;
    }

    @Override // y3.f
    public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
        int i7 = this.f4058a;
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.f4059b;
        switch (i7) {
            case 0:
                toolbarGroupTransitionController.lambda$ensureBlurExitAnim$11(gVar, f2, f10);
                break;
            case 1:
                toolbarGroupTransitionController.lambda$ensureScaleExitAnim$7(gVar, f2, f10);
                break;
            case 2:
                toolbarGroupTransitionController.lambda$ensureAlphaEnterAnim$1(gVar, f2, f10);
                break;
            case 3:
                toolbarGroupTransitionController.lambda$ensureScaleEnterAnim$5(gVar, f2, f10);
                break;
            case 4:
                toolbarGroupTransitionController.lambda$ensureAlphaExitAnim$3(gVar, f2, f10);
                break;
            default:
                toolbarGroupTransitionController.lambda$ensureBlurEnterAnim$9(gVar, f2, f10);
                break;
        }
    }
}
