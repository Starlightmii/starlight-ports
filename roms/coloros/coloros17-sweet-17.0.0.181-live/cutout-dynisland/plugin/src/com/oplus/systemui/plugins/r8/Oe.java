package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.seekbar.effect.LoadingEffectRenderer$LoadingMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Oe implements Y3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Pe b;

    public /* synthetic */ Oe(Pe pe, int i) {
        this.a = i;
        this.b = pe;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        switch (this.a) {
            case 0:
                Pe this$0 = this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!z && this$0.c == LoadingEffectRenderer$LoadingMode.d) {
                    C0086c5 c0086c5 = this$0.i;
                    if (c0086c5 != null) {
                        c0086c5.d = 0.0f;
                        c0086c5.e = true;
                    }
                    if (c0086c5 != null) {
                        c0086c5.k(10000.0f);
                    }
                    break;
                }
                break;
            default:
                Pe this$1 = this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (this$1.h) {
                    this$1.h = false;
                    this$1.e = 0.0f;
                    this$1.a.invalidate();
                } else if (!z && this$1.c == LoadingEffectRenderer$LoadingMode.c) {
                    C0086c5 c0086c6 = this$1.d;
                    if (c0086c6 != null) {
                        c0086c6.d = 0.0f;
                        c0086c6.e = true;
                    }
                    if (c0086c6 != null) {
                        c0086c6.k(10000.0f);
                    }
                }
                break;
        }
    }
}
