package com.oplus.systemui.plugins.r8;

import android.util.Log;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0559t5 {
    public float a;
    public float b;
    public float c;
    public boolean d;
    public int e;
    public Un f;

    public final float a() {
        if (this.e > 0) {
            Un un = this.f;
            if (un.c() != null) {
                if (this.d || un.c) {
                    float f = this.a;
                    float f2 = 0.0f;
                    if (this.e > 0 && un.c() != null) {
                        float f3 = this.e * 0.5f;
                        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = un.c ? un.b : null;
                        if (cOUITouchMotionAnimator$DeformAnchor != null) {
                            int iOrdinal = cOUITouchMotionAnimator$DeformAnchor.ordinal();
                            if (iOrdinal != 1) {
                                f2 = iOrdinal != 4 ? this.e * 0.5f : this.e;
                            }
                        } else {
                            f2 = un.c().c;
                        }
                        float f4 = f3 - f2;
                        float f5 = this.b - 1.0f;
                        float f6 = f4 * f5;
                        if (C0587u5.o) {
                            StringBuilder sb = new StringBuilder("computePivotCompensationX: defaultPivotX=");
                            sb.append(f3);
                            sb.append(" actualPivotX=");
                            sb.append(f2);
                            sb.append(" pivotDelta=");
                            com.heytap.log.a.w(sb, f4, " scaleDelta=", f5, " compensation=");
                            sb.append(f6);
                            Log.d("TouchMotionAnimator", sb.toString());
                        }
                        f2 = f6;
                    }
                    return f + f2;
                }
                boolean z = C0587u5.o;
            }
        }
        return this.a;
    }

    public final void b(COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property, float f) {
        int iOrdinal = cOUIIComposeMotionUnit$Property.ordinal();
        if (iOrdinal == 0) {
            this.a += f;
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 3) {
                this.b = (f - 1.0f) + this.b;
            } else {
                if (iOrdinal != 4) {
                    return;
                }
                this.c = (f - 1.0f) + this.c;
            }
        }
    }
}
