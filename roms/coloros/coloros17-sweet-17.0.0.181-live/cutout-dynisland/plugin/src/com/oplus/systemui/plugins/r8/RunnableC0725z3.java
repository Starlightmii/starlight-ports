package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.naive.parse.COERenderer;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0725z3 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ COERenderer c;
    public final /* synthetic */ String d;

    public /* synthetic */ RunnableC0725z3(COERenderer cOERenderer, String str, int i) {
        this.b = i;
        this.c = cOERenderer;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                COERenderer.onAnimStart$lambda$6(this.c, this.d);
                break;
            default:
                COERenderer.onAnimEnd$lambda$10(this.c, this.d);
                break;
        }
    }
}
