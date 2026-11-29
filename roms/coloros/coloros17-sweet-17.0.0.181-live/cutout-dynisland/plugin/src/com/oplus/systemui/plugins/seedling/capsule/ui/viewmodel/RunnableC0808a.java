package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.os.Bundle;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0808a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ u c;
    public final /* synthetic */ String d;

    public /* synthetic */ RunnableC0808a(u uVar, String str, int i) {
        this.b = i;
        this.c = uVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.a.getContentResolver().call(this.d, "long_click", (String) null, (Bundle) null);
                break;
            default:
                this.c.a.getContentResolver().call(this.d, "long_click", (String) null, (Bundle) null);
                break;
        }
    }
}
