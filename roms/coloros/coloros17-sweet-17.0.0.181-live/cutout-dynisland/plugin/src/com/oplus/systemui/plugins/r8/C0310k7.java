package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0310k7 implements Z3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0366m7 b;

    public /* synthetic */ C0310k7(C0366m7 c0366m7, int i) {
        this.a = i;
        this.b = c0366m7;
    }

    @Override // com.oplus.systemui.plugins.r8.Z3
    public final void a(float f) {
        switch (this.a) {
            case 0:
                C0366m7 this$0 = this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                float fD = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
                float f2 = this$0.q;
                this$0.j = com.heytap.log.a.a(this$0.r, f2, fD, f2);
                float f3 = this$0.s;
                this$0.k = com.heytap.log.a.a(this$0.t, f3, fD, f3);
                float f4 = this$0.u;
                this$0.l = com.heytap.log.a.a(this$0.v, f4, fD, f4);
                float f5 = this$0.w;
                this$0.m = com.heytap.log.a.a(this$0.x, f5, fD, f5);
                float f6 = this$0.y;
                this$0.p = com.heytap.log.a.a(this$0.z, f6, fD, f6);
                this$0.c();
                this$0.a.invalidate();
                break;
            default:
                C0366m7 this$1 = this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                float fD2 = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
                float f7 = this$1.A;
                this$1.n = com.heytap.log.a.a(this$1.B, f7, fD2, f7);
                float f8 = this$1.C;
                this$1.o = com.heytap.log.a.a(this$1.D, f8, fD2, f8);
                this$1.c();
                this$1.a.invalidate();
                break;
        }
    }
}
