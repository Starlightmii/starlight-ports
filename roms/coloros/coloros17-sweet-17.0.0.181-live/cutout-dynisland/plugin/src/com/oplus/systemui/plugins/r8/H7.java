package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonIOException;

/* JADX INFO: loaded from: classes2.dex */
public final class H7 implements InterfaceC0348lh {
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ H7(String str, int i) {
        this.b = i;
        this.c = str;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0348lh
    public final Object m() {
        switch (this.b) {
            case 0:
                throw new JsonIOException(this.c);
            default:
                throw new JsonIOException(this.c);
        }
    }
}
