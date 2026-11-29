package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements g1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ToolbarGroupTransitionController f4798b;

    public /* synthetic */ i(ToolbarGroupTransitionController toolbarGroupTransitionController, int i9) {
        this.f4797a = i9;
        this.f4798b = toolbarGroupTransitionController;
    }

    @Override // g1.g
    public final void a(g1.h hVar, float f3, float f10) {
        int i9 = this.f4797a;
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.f4798b;
        switch (i9) {
            case 0:
                toolbarGroupTransitionController.lambda$ensureBlurExitAnim$11(hVar, f3, f10);
                break;
            case 1:
                toolbarGroupTransitionController.lambda$ensureScaleExitAnim$7(hVar, f3, f10);
                break;
            case 2:
                toolbarGroupTransitionController.lambda$ensureAlphaEnterAnim$1(hVar, f3, f10);
                break;
            case 3:
                toolbarGroupTransitionController.lambda$ensureScaleEnterAnim$5(hVar, f3, f10);
                break;
            case 4:
                toolbarGroupTransitionController.lambda$ensureAlphaExitAnim$3(hVar, f3, f10);
                break;
            default:
                toolbarGroupTransitionController.lambda$ensureBlurEnterAnim$9(hVar, f3, f10);
                break;
        }
    }
}
