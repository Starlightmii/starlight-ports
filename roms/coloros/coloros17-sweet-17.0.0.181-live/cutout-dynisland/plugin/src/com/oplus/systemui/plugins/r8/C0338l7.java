package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0338l7 implements Y3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0366m7 b;

    public /* synthetic */ C0338l7(C0366m7 c0366m7, int i) {
        this.a = i;
        this.b = c0366m7;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        switch (this.a) {
            case 0:
                C0366m7 this$0 = this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!z) {
                    this$0.j = this$0.r;
                    this$0.k = this$0.t;
                    this$0.l = this$0.v;
                    this$0.m = this$0.x;
                    this$0.p = this$0.z;
                    this$0.c();
                    this$0.f();
                }
                break;
            default:
                C0366m7 this$1 = this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (!z) {
                    this$1.n = this$1.B;
                    this$1.o = this$1.D;
                    this$1.c();
                    this$1.f();
                }
                break;
        }
    }
}
