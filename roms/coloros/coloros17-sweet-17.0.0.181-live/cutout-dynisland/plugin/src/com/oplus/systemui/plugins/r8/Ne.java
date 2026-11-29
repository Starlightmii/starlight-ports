package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Ne implements Z3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Pe b;

    public /* synthetic */ Ne(Pe pe, int i) {
        this.a = i;
        this.b = pe;
    }

    @Override // com.oplus.systemui.plugins.r8.Z3
    public final void a(float f) {
        switch (this.a) {
            case 0:
                Pe this$0 = this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                float fD = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
                this$0.j = fD;
                if (!this$0.h(fD, this$0.k)) {
                    this$0.k = this$0.j;
                    this$0.a.invalidate();
                    break;
                }
                break;
            default:
                Pe this$1 = this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                float fD2 = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
                this$1.e = fD2;
                if (!this$1.h(fD2, this$1.f)) {
                    this$1.f = this$1.e;
                    this$1.a.invalidate();
                    break;
                }
                break;
        }
    }
}
