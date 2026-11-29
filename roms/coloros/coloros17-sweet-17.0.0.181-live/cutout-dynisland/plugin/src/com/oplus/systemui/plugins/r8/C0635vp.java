package com.oplus.systemui.plugins.r8;

import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0635vp implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0635vp(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                ((C0161ep) this.b).getClass();
                return Double.valueOf(0.0d);
            case 1:
                ((C0161ep) this.b).getClass();
                return Double.valueOf(100.0d);
            default:
                return (Double) ((HashMap) ((R7) this.b).j()).get((C0093cc) obj);
        }
    }
}
