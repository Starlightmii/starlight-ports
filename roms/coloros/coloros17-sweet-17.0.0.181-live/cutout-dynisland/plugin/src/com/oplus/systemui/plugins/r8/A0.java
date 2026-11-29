package com.oplus.systemui.plugins.r8;

import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import com.oplus.vfxsdk.common.UniformValue;
import com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A0 implements Choreographer.FrameCallback {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ A0(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0380  */
    /* JADX WARN: Code duplicated, block: B:127:0x0383  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:244:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0111  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0165  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x025f  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        boolean z2;
        com.oplus.vfxsdk.common.a aVar;
        long j2;
        Object[] array;
        boolean z3;
        View view;
        long j3;
        long j4;
        C0086c5 c0086c5;
        float f;
        int i;
        float f2;
        C0253i5 c0253i5;
        boolean z4;
        float f3;
        float f4;
        switch (this.b) {
            case 0:
                B0 b0 = (B0) this.c;
                if (!b0.d || b0.a == null) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                Q3 q3 = b0.a;
                double d = jUptimeMillis - b0.e;
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) q3.e;
                Iterator it = copyOnWriteArraySet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) q3.c;
                Iterator it2 = copyOnWriteArraySet2.iterator();
                while (it2.hasNext()) {
                    C0437om spring = (C0437om) it2.next();
                    if (spring.a() && spring.g) {
                        copyOnWriteArraySet2.remove(spring);
                    } else {
                        double d2 = d / 1000.0d;
                        boolean zA = spring.a();
                        if (!zA || !spring.g) {
                            spring.i += d2 > 0.064d ? 0.064d : d2;
                            C0465pm c0465pm = spring.a;
                            double d3 = c0465pm.b;
                            C0381mm c0381mm = spring.c;
                            double d4 = c0381mm.a;
                            double d5 = c0381mm.b;
                            C0381mm c0381mm2 = spring.e;
                            double d6 = d4;
                            double d7 = c0381mm2.a;
                            double d8 = c0381mm2.b;
                            double d9 = d5;
                            while (true) {
                                double d10 = spring.i;
                                C0381mm c0381mm3 = spring.d;
                                if (d10 >= 0.001d) {
                                    double d11 = d10 - 0.001d;
                                    spring.i = d11;
                                    if (d11 < 0.001d) {
                                        c0381mm3.a = d6;
                                        c0381mm3.b = d9;
                                    }
                                    double d12 = spring.f;
                                    double d13 = (d12 - d7) * d3;
                                    double d14 = c0465pm.a;
                                    double d15 = d13 - (d14 * d9);
                                    double d16 = (d15 * 0.001d * 0.5d) + d9;
                                    double d17 = ((d12 - (((d9 * 0.001d) * 0.5d) + d6)) * d3) - (d14 * d16);
                                    double d18 = (d17 * 0.001d * 0.5d) + d9;
                                    double d19 = ((d12 - (((d16 * 0.001d) * 0.5d) + d6)) * d3) - (d14 * d18);
                                    double d20 = (d18 * 0.001d) + d6;
                                    double d21 = (d19 * 0.001d) + d9;
                                    double d22 = (((d17 + d19) * 2.0d) + d15 + (((d12 - d20) * d3) - (d14 * d21))) * 0.16666666666666666d;
                                    d6 = ((((d16 + d18) * 2.0d) + d9 + d21) * 0.16666666666666666d * 0.001d) + d6;
                                    d9 = (d22 * 0.001d) + d9;
                                    d7 = d20;
                                    d8 = d21;
                                } else {
                                    c0381mm2.a = d7;
                                    c0381mm2.b = d8;
                                    c0381mm.a = d6;
                                    c0381mm.b = d9;
                                    if (d10 > 0.0d) {
                                        double d23 = d10 / 0.001d;
                                        double d24 = 1.0d - d23;
                                        c0381mm.a = (c0381mm3.a * d24) + (d6 * d23);
                                        c0381mm.b = (c0381mm3.b * d24) + (d9 * d23);
                                    }
                                    if (spring.a()) {
                                        if (d3 > 0.0d) {
                                            c0381mm.a = spring.f;
                                        } else {
                                            spring.f = c0381mm.a;
                                        }
                                        if (0.0d != c0381mm.b) {
                                            c0381mm.b = 0.0d;
                                            spring.j.a(spring.b);
                                        }
                                        zA = true;
                                    }
                                    if (spring.g) {
                                        spring.g = false;
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (zA) {
                                        spring.g = true;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    for (S4 s4 : spring.h) {
                                        if (z) {
                                            s4.getClass();
                                            Intrinsics.checkNotNullParameter(spring, "spring");
                                        }
                                        s4.getClass();
                                        Intrinsics.checkNotNullParameter(spring, "spring");
                                        com.coui.appcompat.seekbar.core.a aVar2 = s4.a;
                                        if (aVar2.getMFastMoveScaleOffsetX() != ((float) spring.f)) {
                                            aVar2.setMFastMoveScaleOffsetX(aVar2.isEnabled() ? (float) c0381mm.a : 0.0f);
                                            aVar2.invalidate();
                                        }
                                        if (z2) {
                                            Intrinsics.checkNotNullParameter(spring, "spring");
                                        }
                                    }
                                }
                            }
                        }
                        copyOnWriteArraySet = copyOnWriteArraySet;
                        d = d;
                        copyOnWriteArraySet2 = copyOnWriteArraySet2;
                        it2 = it2;
                        b0 = b0;
                        jUptimeMillis = jUptimeMillis;
                    }
                    copyOnWriteArraySet = copyOnWriteArraySet;
                    d = d;
                    copyOnWriteArraySet2 = copyOnWriteArraySet2;
                    it2 = it2;
                    b0 = b0;
                    jUptimeMillis = jUptimeMillis;
                }
                B0 b1 = b0;
                long j5 = jUptimeMillis;
                CopyOnWriteArraySet copyOnWriteArraySet3 = copyOnWriteArraySet;
                if (copyOnWriteArraySet2.isEmpty()) {
                    q3.a = true;
                }
                Iterator it3 = copyOnWriteArraySet3.iterator();
                if (it3.hasNext()) {
                    it3.next().getClass();
                    throw new ClassCastException();
                }
                if (q3.a) {
                    B0 b2 = (B0) q3.d;
                    b2.d = false;
                    b2.b.removeFrameCallback(b2.c);
                }
                b1.e = j5;
                b1.b.postFrameCallback(b1.c);
                return;
            case 1:
                long jCurrentTimeMillis = System.currentTimeMillis();
                R0 r0 = (R0) this.c;
                long j6 = jCurrentTimeMillis - r0.b;
                ArrayList arrayList = r0.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    int i3 = i2 + 1;
                    C0135e c0135e = (C0135e) ((InterfaceC0454pb) obj);
                    ArrayList arrayList2 = c0135e.a;
                    int size2 = arrayList2.size();
                    boolean z5 = false;
                    int i4 = 0;
                    while (true) {
                        aVar = c0135e.b;
                        if (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            C0080c c0080c = (C0080c) obj2;
                            int i5 = i3;
                            long duration = c0080c.b.getDuration();
                            UniformValue uniformValue = c0080c.b;
                            ArrayList arrayList3 = arrayList;
                            float delay = uniformValue.getDelay();
                            aVar.getClass();
                            if (c0080c.e) {
                                j2 = j6;
                            } else {
                                float f5 = j6;
                                if (f5 < delay) {
                                    j2 = j6;
                                } else {
                                    float f6 = f5 - delay;
                                    boolean zAreEqual = Intrinsics.areEqual(uniformValue.getIpol(), "bezier");
                                    AbstractC0163f abstractC0163f = c0080c.a;
                                    j2 = j6;
                                    Wh wh = abstractC0163f.a;
                                    float interpolation = zAreEqual ? wh.c.getInterpolation(Math.min(1.0f, f6 / duration)) : wh.c.getInterpolation(f6);
                                    Object obj3 = c0080c.c;
                                    boolean z6 = obj3 instanceof Float;
                                    Object obj4 = c0080c.d;
                                    if (z6) {
                                        float fFloatValue = ((Number) obj3).floatValue();
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                                        array = new Object[]{Float.valueOf((((Float) obj4).floatValue() * interpolation) + fFloatValue)};
                                    } else {
                                        if (obj3 instanceof Integer) {
                                            float fFloatValue2 = ((Number) obj3).floatValue();
                                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                            array = new Object[]{Float.valueOf((((Integer) obj4).intValue() * interpolation) + fFloatValue2)};
                                        } else {
                                            if (!(obj3 instanceof float[])) {
                                                throw new IllegalArgumentException(com.heytap.log.a.B("Unsupported type: ", obj3 != null ? obj3.getClass().getSimpleName() : null));
                                            }
                                            float[] fArr = (float[]) obj3;
                                            ArrayList arrayList4 = new ArrayList(fArr.length);
                                            int length = fArr.length;
                                            int i6 = 0;
                                            int i7 = 0;
                                            while (i6 < length) {
                                                float f7 = fArr[i6];
                                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.FloatArray");
                                                arrayList4.add(Float.valueOf((((float[]) obj4)[i7] * interpolation) + f7));
                                                i6++;
                                                i7++;
                                            }
                                            array = arrayList4.toArray(new Object[0]);
                                        }
                                        com.oplus.vfxsdk.common.a.h(abstractC0163f, array);
                                        if (interpolation >= r1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        c0080c.e = z3;
                                        if (interpolation < 1065353216) {
                                        }
                                        i3 = i5;
                                        arrayList = arrayList3;
                                        j6 = j2;
                                    }
                                    com.oplus.vfxsdk.common.a.h(abstractC0163f, array);
                                    if (interpolation >= r1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    c0080c.e = z3;
                                    if (interpolation < 1065353216) {
                                    }
                                    i3 = i5;
                                    arrayList = arrayList3;
                                    j6 = j2;
                                }
                                i3 = i5;
                                arrayList = arrayList3;
                                j6 = j2;
                            }
                            z5 = z5;
                            i3 = i5;
                            arrayList = arrayList3;
                            j6 = j2;
                        }
                    }
                    long j7 = j6;
                    ArrayList arrayList5 = arrayList;
                    int i8 = i3;
                    if (!z5) {
                        R0 r1 = aVar.i;
                        r1.a = false;
                        r1.c.clear();
                        Choreographer.getInstance().removeFrameCallback(r1.d);
                        Function0 function0 = c0135e.c;
                        if (function0 != null) {
                        }
                        Function0 function1 = aVar.k;
                        if (function1 != null) {
                        }
                    }
                    i2 = i8;
                    arrayList = arrayList5;
                    j6 = j7;
                }
                if (r0.a) {
                    Choreographer.getInstance().postFrameCallback(this);
                    return;
                }
                return;
            case 2:
                G3 g3 = (G3) this.c;
                WeakReference weakReference = g3.h;
                if (weakReference == null || (view = (View) weakReference.get()) == null) {
                    return;
                }
                C0426ob c0426ob = g3.l;
                boolean z7 = true;
                if (c0426ob.a != null) {
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    Long l = c0426ob.a;
                    if (l != null) {
                        z7 = jElapsedRealtimeNanos - c0426ob.b >= l.longValue();
                    }
                    if (z7) {
                        c0426ob.b = jElapsedRealtimeNanos;
                    }
                }
                if (z7) {
                    view.invalidate();
                }
                if (g3.k == COEShadowDrawable$StatusType.RUNNING) {
                    Choreographer.getInstance().postFrameCallback(this);
                    return;
                }
                return;
            case 3:
                Wg wg = (Wg) ((C0222h2) this.c).b;
                wg.getClass();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                J3 j8 = (J3) wg.c;
                j8.getClass();
                long jUptimeMillis3 = SystemClock.uptimeMillis();
                int i9 = 0;
                while (true) {
                    ArrayList arrayList6 = j8.b;
                    if (i9 >= arrayList6.size()) {
                        if (j8.e) {
                            for (int size3 = arrayList6.size() - 1; size3 >= 0; size3--) {
                                if (arrayList6.get(size3) == null) {
                                    arrayList6.remove(size3);
                                }
                            }
                            j8.e = false;
                        }
                        if (arrayList6.size() > 0) {
                            if (j8.d == null) {
                                j8.d = new C0222h2(j8.c);
                            }
                            C0222h2 c0222h2 = j8.d;
                            ((Choreographer) c0222h2.c).postFrameCallback((A0) c0222h2.a);
                            return;
                        }
                        return;
                    }
                    AbstractC0029a4 abstractC0029a4 = (AbstractC0029a4) arrayList6.get(i9);
                    if (abstractC0029a4 == null) {
                        jUptimeMillis3 = jUptimeMillis3;
                        i = i9;
                    } else {
                        Xl xl = j8.a;
                        Long l2 = (Long) xl.get(abstractC0029a4);
                        if (l2 == null) {
                            j3 = abstractC0029a4.l;
                            if (j3 == 0) {
                                abstractC0029a4.l = jUptimeMillis2;
                                abstractC0029a4.i(abstractC0029a4.d);
                                jUptimeMillis3 = jUptimeMillis3;
                                i = i9;
                            } else {
                                j4 = jUptimeMillis2 - j3;
                                c0086c5 = (C0086c5) abstractC0029a4;
                                c0086c5.p += j4;
                                f = c0086c5.z.m;
                                if (f > 0.0f) {
                                    f4 = j4;
                                    c0086c5.j(c0086c5.d);
                                    c0086c5.c = c0086c5.c;
                                    i = i9;
                                    if (f4 < f) {
                                        C0253i5 c0253i6 = c0086c5.z;
                                        float f8 = c0253i6.k;
                                        float fA = com.heytap.log.a.a(c0253i6.l, f8, f4 / f, f8);
                                        c0253i6.k = fA;
                                        c0253i6.a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fA), 2.0d));
                                        c0253i6.c = false;
                                        c0086c5.z.m = f - f4;
                                    } else {
                                        C0253i5 c0253i7 = c0086c5.z;
                                        float f9 = c0253i7.l;
                                        c0253i7.k = f9;
                                        c0253i7.a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f9), 2.0d));
                                        c0253i7.c = false;
                                        c0086c5.z.m = 0.0f;
                                    }
                                } else {
                                    i = i9;
                                }
                                abstractC0029a4.l = jUptimeMillis2;
                                if (c0086c5.B) {
                                    f3 = c0086c5.A;
                                    if (f3 != Float.MAX_VALUE) {
                                        c0086c5.z.i = f3;
                                        c0086c5.A = Float.MAX_VALUE;
                                    }
                                    c0086c5.d = (float) c0086c5.z.i;
                                    c0086c5.c = 0.0f;
                                    c0086c5.B = false;
                                } else {
                                    if (c0086c5.A != Float.MAX_VALUE) {
                                        C0253i5 c0253i8 = c0086c5.z;
                                        double d25 = c0253i8.i;
                                        long j9 = j4 / 2;
                                        defpackage.c cVarC = c0253i8.c(c0086c5.d, c0086c5.c, j9);
                                        C0253i5 c0253i9 = c0086c5.z;
                                        c0253i9.i = c0086c5.A;
                                        c0086c5.A = Float.MAX_VALUE;
                                        defpackage.c cVarC2 = c0253i9.c(cVarC.b, cVarC.c, j9);
                                        c0086c5.d = cVarC2.b;
                                        c0086c5.c = cVarC2.c;
                                    } else {
                                        defpackage.c cVarC3 = c0086c5.z.c(c0086c5.d, c0086c5.c, j4);
                                        c0086c5.d = cVarC3.b;
                                        c0086c5.c = cVarC3.c;
                                    }
                                    float fMax = Math.max(c0086c5.d, c0086c5.k);
                                    c0086c5.d = fMax;
                                    float fMin = Math.min(fMax, c0086c5.j);
                                    c0086c5.d = fMin;
                                    f2 = c0086c5.c;
                                    c0253i5 = c0086c5.z;
                                    c0253i5.getClass();
                                    if (Math.abs(f2) < c0253i5.e) {
                                    }
                                    z4 = false;
                                    float fMin2 = Math.min(abstractC0029a4.d, abstractC0029a4.j);
                                    abstractC0029a4.d = fMin2;
                                    float fMax2 = Math.max(fMin2, abstractC0029a4.k);
                                    abstractC0029a4.d = fMax2;
                                    abstractC0029a4.i(fMax2);
                                    abstractC0029a4.a.getClass();
                                    if (abstractC0029a4.p >= (c0086c5.z.l * 1000.0f) + 50.0f) {
                                        abstractC0029a4.e();
                                    }
                                    if (z4) {
                                        abstractC0029a4.d(false);
                                    }
                                }
                                z4 = true;
                                float fMin3 = Math.min(abstractC0029a4.d, abstractC0029a4.j);
                                abstractC0029a4.d = fMin3;
                                float fMax3 = Math.max(fMin3, abstractC0029a4.k);
                                abstractC0029a4.d = fMax3;
                                abstractC0029a4.i(fMax3);
                                abstractC0029a4.a.getClass();
                                if (abstractC0029a4.p >= (c0086c5.z.l * 1000.0f) + 50.0f) {
                                    abstractC0029a4.e();
                                }
                                if (z4) {
                                    abstractC0029a4.d(false);
                                }
                            }
                        } else if (l2.longValue() < jUptimeMillis3) {
                            xl.remove(abstractC0029a4);
                            j3 = abstractC0029a4.l;
                            if (j3 == 0) {
                                abstractC0029a4.l = jUptimeMillis2;
                                abstractC0029a4.i(abstractC0029a4.d);
                                jUptimeMillis3 = jUptimeMillis3;
                                i = i9;
                            } else {
                                j4 = jUptimeMillis2 - j3;
                                c0086c5 = (C0086c5) abstractC0029a4;
                                c0086c5.p += j4;
                                f = c0086c5.z.m;
                                if (f > 0.0f) {
                                    f4 = j4;
                                    c0086c5.j(c0086c5.d);
                                    c0086c5.c = c0086c5.c;
                                    i = i9;
                                    if (f4 < f) {
                                        C0253i5 c0253i10 = c0086c5.z;
                                        float f10 = c0253i10.k;
                                        float fA2 = com.heytap.log.a.a(c0253i10.l, f10, f4 / f, f10);
                                        c0253i10.k = fA2;
                                        c0253i10.a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fA2), 2.0d));
                                        c0253i10.c = false;
                                        c0086c5.z.m = f - f4;
                                    } else {
                                        C0253i5 c0253i11 = c0086c5.z;
                                        float f11 = c0253i11.l;
                                        c0253i11.k = f11;
                                        c0253i11.a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f11), 2.0d));
                                        c0253i11.c = false;
                                        c0086c5.z.m = 0.0f;
                                    }
                                } else {
                                    i = i9;
                                }
                                abstractC0029a4.l = jUptimeMillis2;
                                if (c0086c5.B) {
                                    f3 = c0086c5.A;
                                    if (f3 != Float.MAX_VALUE) {
                                        c0086c5.z.i = f3;
                                        c0086c5.A = Float.MAX_VALUE;
                                    }
                                    c0086c5.d = (float) c0086c5.z.i;
                                    c0086c5.c = 0.0f;
                                    c0086c5.B = false;
                                } else {
                                    if (c0086c5.A != Float.MAX_VALUE) {
                                        C0253i5 c0253i12 = c0086c5.z;
                                        double d26 = c0253i12.i;
                                        long j10 = j4 / 2;
                                        defpackage.c cVarC4 = c0253i12.c(c0086c5.d, c0086c5.c, j10);
                                        C0253i5 c0253i13 = c0086c5.z;
                                        c0253i13.i = c0086c5.A;
                                        c0086c5.A = Float.MAX_VALUE;
                                        defpackage.c cVarC5 = c0253i13.c(cVarC4.b, cVarC4.c, j10);
                                        c0086c5.d = cVarC5.b;
                                        c0086c5.c = cVarC5.c;
                                    } else {
                                        defpackage.c cVarC6 = c0086c5.z.c(c0086c5.d, c0086c5.c, j4);
                                        c0086c5.d = cVarC6.b;
                                        c0086c5.c = cVarC6.c;
                                    }
                                    float fMax4 = Math.max(c0086c5.d, c0086c5.k);
                                    c0086c5.d = fMax4;
                                    float fMin4 = Math.min(fMax4, c0086c5.j);
                                    c0086c5.d = fMin4;
                                    f2 = c0086c5.c;
                                    c0253i5 = c0086c5.z;
                                    c0253i5.getClass();
                                    if (Math.abs(f2) < c0253i5.e || Math.abs(fMin4 - ((float) c0253i5.i)) >= c0253i5.d) {
                                        z4 = false;
                                    } else {
                                        c0086c5.d = (float) c0086c5.z.i;
                                        c0086c5.c = 0.0f;
                                    }
                                    float fMin5 = Math.min(abstractC0029a4.d, abstractC0029a4.j);
                                    abstractC0029a4.d = fMin5;
                                    float fMax5 = Math.max(fMin5, abstractC0029a4.k);
                                    abstractC0029a4.d = fMax5;
                                    abstractC0029a4.i(fMax5);
                                    abstractC0029a4.a.getClass();
                                    if (abstractC0029a4.p >= (c0086c5.z.l * 1000.0f) + 50.0f) {
                                        abstractC0029a4.e();
                                    }
                                    if (z4) {
                                        abstractC0029a4.d(false);
                                    }
                                }
                                z4 = true;
                                float fMin6 = Math.min(abstractC0029a4.d, abstractC0029a4.j);
                                abstractC0029a4.d = fMin6;
                                float fMax6 = Math.max(fMin6, abstractC0029a4.k);
                                abstractC0029a4.d = fMax6;
                                abstractC0029a4.i(fMax6);
                                abstractC0029a4.a.getClass();
                                if (abstractC0029a4.p >= (c0086c5.z.l * 1000.0f) + 50.0f) {
                                    abstractC0029a4.e();
                                }
                                if (z4) {
                                    abstractC0029a4.d(false);
                                }
                            }
                        } else {
                            jUptimeMillis3 = jUptimeMillis3;
                            i = i9;
                        }
                    }
                    i9 = i + 1;
                    jUptimeMillis3 = jUptimeMillis3;
                }
                break;
            default:
                C0632vm c0632vm = (C0632vm) this.c;
                C0604um c0604um = c0632vm.a;
                if (c0604um != null) {
                    c0604um.w = c0604um.x;
                    c0604um.x = j;
                    c0604um.y = true;
                }
                C0604um c0604um2 = c0632vm.b;
                if (c0604um2 != null) {
                    c0604um2.w = c0604um2.x;
                    c0604um2.x = j;
                    c0604um2.y = true;
                }
                if (c0632vm.i) {
                    return;
                }
                Choreographer.getInstance().postFrameCallback(this);
                return;
        }
    }
}
