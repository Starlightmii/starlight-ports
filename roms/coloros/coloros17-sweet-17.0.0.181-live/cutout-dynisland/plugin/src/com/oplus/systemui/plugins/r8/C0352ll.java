package com.oplus.systemui.plugins.r8;

import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0352ll {
    public final Object a;
    public final Function3 b;
    public final Function3 c;
    public final C0248i0 d;
    public final InterfaceC0677xb e;
    public final Function3 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ kotlinx.coroutines.selects.b i;

    public C0352ll(kotlinx.coroutines.selects.b bVar, Object obj, Function3 function3, Function3 function4, C0248i0 c0248i0, InterfaceC0677xb interfaceC0677xb, Function3 function5) {
        this.i = bVar;
        this.a = obj;
        this.b = function3;
        this.c = function4;
        this.d = c0248i0;
        this.e = interfaceC0677xb;
        this.f = function5;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof AbstractC0296jl) {
            ((AbstractC0296jl) obj).g(this.h, this.i.b);
            return;
        }
        V8 v8 = obj instanceof V8 ? (V8) obj : null;
        if (v8 != null) {
            v8.dispose();
        }
    }
}
