package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class B4 extends Na {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B4(String str, int i) {
        super(str);
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final float getValue(Object obj) {
        switch (this.a) {
            case 0:
                C4 c4 = (C4) obj;
                return c4.q + c4.r;
            case 1:
                C0030a5 object = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object, "object");
                return object.k;
            case 2:
                C0030a5 object2 = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object2, "object");
                return object2.l;
            case 3:
                C0030a5 object3 = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object3, "object");
                return object3.i;
            case 4:
                return ((C0448p5) obj).w0;
            default:
                return ((Km) obj).e;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final void setValue(Object obj, float f) {
        float f2;
        switch (this.a) {
            case 0:
                int iFloor = (int) Math.floor(f);
                ((C4) obj).a(f - iFloor, iFloor);
                break;
            case 1:
                C0030a5 object = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object, "object");
                object.k = f;
                float f3 = object.l;
                C0353lm c0353lm = object.b;
                float[] fArr = c0353lm.d;
                fArr[0] = f;
                fArr[1] = f3;
                c0353lm.n = true;
                C0058b5 this$0 = (C0058b5) object.a.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.e = true;
                this$0.invalidateSelf();
                break;
            case 2:
                C0030a5 object2 = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object2, "object");
                object2.l = f;
                float f4 = object2.k;
                C0353lm c0353lm2 = object2.b;
                float[] fArr2 = c0353lm2.d;
                fArr2[0] = f4;
                fArr2[1] = f;
                c0353lm2.n = true;
                C0058b5 this$1 = (C0058b5) object2.a.a;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                this$1.e = true;
                this$1.invalidateSelf();
                break;
            case 3:
                C0030a5 object3 = (C0030a5) obj;
                Intrinsics.checkNotNullParameter(object3, "object");
                object3.b(f);
                break;
            case 4:
                C0448p5 c0448p5 = (C0448p5) obj;
                c0448p5.setCircleTranslation((int) f);
                int i = c0448p5.x0;
                if (i > 0) {
                    f2 = f / i;
                    if (c0448p5.m()) {
                        f2 = 1.0f - f2;
                    }
                } else {
                    f2 = 0.0f;
                }
                c0448p5.setCircleScaleX(f2 < 0.34725848f ? ((f2 / 0.34725848f) * 0.29999995f) + 1.0f : 1.3f - (((f2 - 0.34725848f) / 0.65274155f) * 0.29999995f));
                if (i > 0) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, f2));
                    c0448p5.setInnerCircleAlpha(1.0f - fMax);
                    c0448p5.setBarColor(Q6.c(fMax, c0448p5.M0, c0448p5.L0));
                }
                break;
            default:
                ((Km) obj).c(f);
                break;
        }
    }
}
