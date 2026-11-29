package defpackage;

import android.animation.TimeInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements TimeInterpolator {
    public b a;
    public float b;
    public float c;
    public float d;
    public float e;

    public final void a() {
        b bVar = this.a;
        if (bVar == null) {
            throw new IllegalArgumentException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        Intrinsics.checkNotNull(bVar);
        float f = bVar.a;
        if (f > Float.MAX_VALUE) {
            throw new IllegalArgumentException("Final position of the spring cannot be greater than the max value.");
        }
        if (f < -3.4028235E38f) {
            throw new IllegalArgumentException("Final position of the spring cannot be less than the min value.");
        }
        b bVar2 = this.a;
        Intrinsics.checkNotNull(bVar2);
        if (bVar2.c < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.d = 0.0f;
        this.b = 0.0f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        Pair pair;
        float f2 = f - this.d;
        b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        float f3 = this.b;
        float f4 = this.c;
        if (!bVar.d) {
            if (bVar.a == Float.MAX_VALUE) {
                throw new Error("Error: Final position of the spring must be set before the animation starts");
            }
            float f5 = bVar.c;
            if (f5 > 1.0f) {
                float f6 = bVar.b;
                float f7 = 1;
                bVar.f = Float.valueOf((f6 * ((float) Math.sqrt((f5 * f5) - f7))) + ((-f5) * f6));
                float f8 = bVar.c;
                float f9 = bVar.b;
                bVar.g = Float.valueOf(((-f8) * f9) - (f9 * ((float) Math.sqrt((f8 * f8) - f7))));
            } else if (f5 >= 0.0f && f5 < 1.0f) {
                bVar.h = Float.valueOf(bVar.b * ((float) Math.sqrt(1 - (f5 * f5))));
            }
            bVar.d = true;
        }
        double d = ((double) f2) / 1000.0d;
        float f10 = f3 - bVar.a;
        float f11 = bVar.c;
        if (f11 > 1.0f) {
            Float f12 = bVar.g;
            Intrinsics.checkNotNull(f12);
            float fFloatValue = (f12.floatValue() * f10) - f4;
            Float f13 = bVar.g;
            Intrinsics.checkNotNull(f13);
            float fFloatValue2 = f13.floatValue();
            Float f14 = bVar.f;
            Intrinsics.checkNotNull(f14);
            float fFloatValue3 = f10 - (fFloatValue / (fFloatValue2 - f14.floatValue()));
            Float f15 = bVar.g;
            Intrinsics.checkNotNull(f15);
            float fFloatValue4 = (f15.floatValue() * f10) - f4;
            Float f16 = bVar.g;
            Intrinsics.checkNotNull(f16);
            float fFloatValue5 = f16.floatValue();
            Float f17 = bVar.f;
            Intrinsics.checkNotNull(f17);
            float fFloatValue6 = fFloatValue4 / (fFloatValue5 - f17.floatValue());
            Float f18 = bVar.g;
            Intrinsics.checkNotNull(f18);
            double dExp = Math.exp(((double) f18.floatValue()) * d) * ((double) fFloatValue3);
            Float f19 = bVar.f;
            Intrinsics.checkNotNull(f19);
            Double dValueOf = Double.valueOf((Math.exp(((double) f19.floatValue()) * d) * ((double) fFloatValue6)) + dExp);
            Float f20 = bVar.g;
            Intrinsics.checkNotNull(f20);
            double dFloatValue = f20.floatValue() * fFloatValue3;
            Float f21 = bVar.g;
            Intrinsics.checkNotNull(f21);
            double dExp2 = Math.exp(((double) f21.floatValue()) * d) * dFloatValue;
            Float f22 = bVar.f;
            Intrinsics.checkNotNull(f22);
            double dFloatValue2 = f22.floatValue() * fFloatValue6;
            Float f23 = bVar.f;
            Intrinsics.checkNotNull(f23);
            pair = new Pair(dValueOf, Double.valueOf((Math.exp(((double) f23.floatValue()) * d) * dFloatValue2) + dExp2));
        } else if (f11 == 1.0f) {
            float f24 = bVar.b;
            double d2 = (f24 * f10) + f4;
            double d3 = (d2 * d) + ((double) f10);
            Double dValueOf2 = Double.valueOf(Math.exp(((double) (-f24)) * d) * d3);
            double dExp3 = Math.exp(((double) (-bVar.b)) * d) * d3;
            double d4 = -bVar.b;
            pair = new Pair(dValueOf2, Double.valueOf((Math.exp(d4 * d) * d2) + (dExp3 * d4)));
        } else {
            Float f25 = bVar.h;
            Intrinsics.checkNotNull(f25);
            float fFloatValue7 = 1 / f25.floatValue();
            float f26 = bVar.c;
            float f27 = bVar.b;
            float f28 = ((f26 * f27 * f10) + f4) * fFloatValue7;
            double dExp4 = Math.exp(((double) ((-f26) * f27)) * d);
            Float f29 = bVar.h;
            Intrinsics.checkNotNull(f29);
            double dCos = Math.cos(((double) f29.floatValue()) * d) * ((double) f10);
            Float f30 = bVar.h;
            Intrinsics.checkNotNull(f30);
            Double dValueOf3 = Double.valueOf(((Math.sin(((double) f30.floatValue()) * d) * ((double) f28)) + dCos) * dExp4);
            double dExp5 = Math.exp(((double) ((-bVar.c) * bVar.b)) * d);
            double d5 = (-bVar.c) * bVar.b * f10;
            Float f31 = bVar.h;
            Intrinsics.checkNotNull(f31);
            double dCos2 = Math.cos(((double) f31.floatValue()) * d) * d5;
            double d6 = bVar.c * bVar.b * f28;
            Float f32 = bVar.h;
            Intrinsics.checkNotNull(f32);
            double dSin = dCos2 - (Math.sin(((double) f32.floatValue()) * d) * d6);
            Float f33 = bVar.h;
            Intrinsics.checkNotNull(f33);
            double dFloatValue3 = f33.floatValue() * f28;
            Float f34 = bVar.h;
            Intrinsics.checkNotNull(f34);
            double dCos3 = (Math.cos(((double) f34.floatValue()) * d) * dFloatValue3) + dSin;
            Float f35 = bVar.h;
            Intrinsics.checkNotNull(f35);
            double dFloatValue4 = f35.floatValue() * f10;
            Float f36 = bVar.h;
            Intrinsics.checkNotNull(f36);
            pair = new Pair(dValueOf3, Double.valueOf((dCos3 - (Math.sin(((double) f36.floatValue()) * d) * dFloatValue4)) * dExp5));
        }
        double dDoubleValue = ((Number) pair.a()).doubleValue();
        double dDoubleValue2 = ((Number) pair.b()).doubleValue();
        float f37 = bVar.a;
        c cVar = bVar.i;
        cVar.b = (float) (((double) f37) + dDoubleValue);
        float f38 = (float) dDoubleValue2;
        cVar.c = f38;
        if (Math.abs(f38) < bVar.e && Math.abs((((float) dDoubleValue) + f37) - bVar.a) < 0.2f) {
            cVar.b = bVar.a;
            cVar.c = 0.0f;
        }
        float fD = AbstractC0594uc.d(cVar.b, -3.4028235E38f, Float.MAX_VALUE);
        this.b = fD;
        float f39 = cVar.c;
        this.c = f39;
        b bVar2 = this.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.getClass();
        if (Math.abs(f39) < bVar2.e && Math.abs(fD - bVar2.a) < 0.2f) {
            b bVar3 = this.a;
            Intrinsics.checkNotNull(bVar3);
            this.b = bVar3.a;
            this.c = 0.0f;
        }
        this.d = f;
        return this.b / 100.0f;
    }
}
