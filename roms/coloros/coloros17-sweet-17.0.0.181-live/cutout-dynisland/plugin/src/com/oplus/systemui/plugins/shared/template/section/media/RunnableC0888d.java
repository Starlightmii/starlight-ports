package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0888d implements Runnable {
    public final /* synthetic */ C0890e b;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.template.section.model.media.a c;
    public final /* synthetic */ InterfaceC0884b d;

    public RunnableC0888d(View view, C0890e c0890e, com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, InterfaceC0884b interfaceC0884b) {
        this.b = c0890e;
        this.c = aVar;
        this.d = interfaceC0884b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0890e c0890e = this.b;
        c0890e.o = false;
        c0890e.d(this.c, c0890e.i, this.d);
    }
}
