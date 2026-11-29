package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Dm implements Z3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ R7 b;

    public /* synthetic */ Dm(R7 r7, int i) {
        this.a = i;
        this.b = r7;
    }

    @Override // com.oplus.systemui.plugins.r8.Z3
    public final void a(float f) {
        switch (this.a) {
            case 0:
                R7 this$0 = this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C0241hl state = ((com.coui.appcompat.seekbar.core.a) this$0.a).getState();
                if (state != null) {
                    state.t = f;
                    ((com.coui.appcompat.seekbar.core.a) this$0.a).invalidate();
                }
                break;
            default:
                R7 this$1 = this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                com.coui.appcompat.seekbar.core.a aVar = (com.coui.appcompat.seekbar.core.a) this$1.a;
                C0241hl state2 = aVar.getState();
                float seekBarLength = aVar.getSeekBarLength();
                int i = state2.b;
                int i2 = state2.c;
                int i3 = i - i2;
                if (seekBarLength > 0.0f && i3 > 0) {
                    float f2 = seekBarLength / i3;
                    if (f2 > 0.0f) {
                        int iE = AbstractC0594uc.e((int) (f / f2), i2, i);
                        state2.a = iE;
                        float f3 = seekBarLength > 0.0f ? (f - (state2.c * f2)) / seekBarLength : 0.0f;
                        state2.n = f3;
                        state2.o = f3;
                        aVar.y(iE);
                        aVar.invalidate();
                    }
                    break;
                }
                break;
        }
    }
}
