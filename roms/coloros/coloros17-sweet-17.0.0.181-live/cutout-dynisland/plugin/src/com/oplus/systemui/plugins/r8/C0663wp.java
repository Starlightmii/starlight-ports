package com.oplus.systemui.plugins.r8;

import java.util.function.Function;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0663wp implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ double b;

    public /* synthetic */ C0663wp(double d, int i) {
        this.a = i;
        this.b = d;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                break;
        }
        return Double.valueOf(this.b);
    }
}
