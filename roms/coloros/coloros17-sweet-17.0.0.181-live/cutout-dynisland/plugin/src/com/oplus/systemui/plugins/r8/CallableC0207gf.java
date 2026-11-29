package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0207gf implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ CallableC0207gf(Object obj, int i, String str) {
        this.a = i;
        this.c = obj;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                com.airbnb.lottie.a aVar = (com.airbnb.lottie.a) obj;
                if (!aVar.n) {
                    return AbstractC0486qf.b(aVar.getContext(), str, null);
                }
                Context context = aVar.getContext();
                HashMap map = AbstractC0486qf.a;
                return AbstractC0486qf.b(context, str, "asset_" + str);
            default:
                return AbstractC0486qf.c((ByteArrayInputStream) obj, str);
        }
    }
}
