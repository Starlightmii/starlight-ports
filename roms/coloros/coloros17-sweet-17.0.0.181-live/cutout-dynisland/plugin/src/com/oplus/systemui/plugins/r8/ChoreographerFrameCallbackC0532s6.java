package com.oplus.systemui.plugins.r8;

import android.graphics.RectF;
import android.view.Choreographer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC0532s6 implements Choreographer.FrameCallback {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ChoreographerFrameCallbackC0532s6(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        C0265ii c0265ii;
        Float fValueOf;
        float f;
        switch (this.b) {
            case 0:
                C0560t6 c0560t6 = (C0560t6) this.c;
                c0560t6.b = false;
                K8 k8 = (K8) c0560t6.e;
                if (k8 != null) {
                    C0435ok c0435ok = (C0435ok) k8.g;
                    float f2 = AbstractC0423o8.W0;
                    for (C0390n3 c0390n3 = (C0390n3) c0435ok.d; c0390n3 != null; c0390n3 = c0390n3.j) {
                        c0390n3.w = false;
                    }
                    for (C0409nm c0409nm = (C0409nm) c0435ok.e; c0409nm != null; c0409nm = c0409nm.b) {
                        c0409nm.e = false;
                    }
                    C0390n3 c0390n4 = (C0390n3) c0435ok.d;
                    while (true) {
                        float f3 = 0.0f;
                        if (c0390n4 == null) {
                            B2 b2 = (B2) k8.b;
                            b2.getClass();
                            C0556t2 c0556t2 = new C0556t2(b2);
                            while (c0556t2.hasNext()) {
                                Ka baseBehavior = (Ka) c0556t2.next();
                                if (baseBehavior != null) {
                                    baseBehavior.b();
                                    K8.d(baseBehavior);
                                    HashMap map = (HashMap) k8.e;
                                    if (map != null && (c0265ii = (C0265ii) map.get(baseBehavior)) != null) {
                                        Intrinsics.checkNotNullParameter(baseBehavior, "baseBehavior");
                                        Oa oa = baseBehavior.d;
                                        if (oa == null) {
                                            Lo lo = baseBehavior.g;
                                            fValueOf = null;
                                            if ((lo != null ? lo.g : null) != null) {
                                                fValueOf = Float.valueOf((lo != null ? lo.g : null).b);
                                            }
                                        } else {
                                            fValueOf = Float.valueOf(oa.c);
                                        }
                                        if (fValueOf != null) {
                                            float fFloatValue = fValueOf.floatValue();
                                            C0390n3 c0390n5 = baseBehavior.h;
                                            float f4 = (c0390n5 != null ? c0390n5.e : new defpackage.c()).b * AbstractC0423o8.Y0;
                                            C0248i0 c0248i0 = c0265ii.g;
                                            if (c0248i0 != null) {
                                                ((com.coui.appcompat.seekbar.a) c0248i0.c).F(fFloatValue, f4);
                                            }
                                        }
                                    }
                                    if (baseBehavior.e()) {
                                        C0390n3 c0390n6 = baseBehavior.h;
                                        defpackage.c cVar = c0390n6.e;
                                        float f5 = cVar.b;
                                        if (f5 <= 0.0f) {
                                            f5 = -f5;
                                        }
                                        float f6 = AbstractC0423o8.X0;
                                        if (f5 < f6) {
                                            float f7 = cVar.c;
                                            if (f7 <= 0.0f) {
                                                f7 = -f7;
                                            }
                                            if (f7 < f6) {
                                                defpackage.c cVar2 = c0390n6.a;
                                                C0409nm c0409nm2 = baseBehavior.j;
                                                if (c0409nm2 != null) {
                                                    defpackage.c cVar3 = c0409nm2.p;
                                                    float f8 = cVar3.b - cVar2.b;
                                                    if (f8 <= 0.0f) {
                                                        f8 = -f8;
                                                    }
                                                    float f9 = cVar3.c - cVar2.c;
                                                    if (f9 <= 0.0f) {
                                                        f9 = -f9;
                                                    }
                                                    if (f9 + f8 < f6) {
                                                    }
                                                }
                                                baseBehavior.i();
                                            }
                                        }
                                    } else {
                                        defpackage.c cVar4 = baseBehavior.h.e;
                                        float f10 = cVar4.b;
                                        if (f10 <= 0.0f) {
                                            f10 = -f10;
                                        }
                                        float f11 = AbstractC0423o8.X0;
                                        if (f10 < f11) {
                                            float f12 = cVar4.c;
                                            if (f12 <= 0.0f) {
                                                f12 = -f12;
                                            }
                                            if (f12 < f11) {
                                                baseBehavior.i();
                                            }
                                        }
                                    }
                                }
                            }
                            if (!b2.isEmpty()) {
                                C0560t6 c0560t7 = (C0560t6) k8.f;
                                if (!c0560t7.b && ((K8) c0560t7.e) != null) {
                                    ((Choreographer) c0560t7.c).postFrameCallback((ChoreographerFrameCallbackC0532s6) c0560t7.d);
                                    c0560t7.b = true;
                                    break;
                                }
                            } else if (k8.a) {
                                C0560t6 c0560t8 = (C0560t6) k8.f;
                                if (c0560t8.b) {
                                    ((Choreographer) c0560t8.c).removeFrameCallback((ChoreographerFrameCallbackC0532s6) c0560t8.d);
                                    z = false;
                                    c0560t8.b = false;
                                } else {
                                    z = false;
                                }
                                k8.a = z;
                                break;
                            }
                        } else {
                            if (!c0390n4.w && c0390n4.l && c0390n4.t != 0) {
                                RectF rectF = c0390n4.i;
                                if (rectF != null && !rectF.isEmpty()) {
                                    Ka ka = c0390n4.g;
                                }
                                float f13 = c0390n4.r;
                                defpackage.c cVar5 = c0390n4.f;
                                cVar5.b(f13);
                                cVar5.b(f2);
                                defpackage.c cVar6 = c0390n4.e;
                                cVar6.a(cVar5);
                                float f14 = 1.0f;
                                cVar6.b(1.0f / ((c0390n4.s * f2) + 1.0f));
                                R7 r7 = c0390n4.k;
                                while (true) {
                                    defpackage.c cVar7 = c0390n4.c;
                                    if (r7 != null) {
                                        C0409nm c0409nm3 = (C0409nm) r7.b;
                                        if (c0409nm3.e) {
                                            f = f14;
                                        } else {
                                            c0409nm3.e = true;
                                            C0390n3 c0390n7 = (C0390n3) r7.a;
                                            if (c0390n7.w || !c0390n7.l) {
                                                f = f14;
                                            } else {
                                                float f15 = c0390n4.r;
                                                c0409nm3.k = f15;
                                                float f16 = c0409nm3.f * 6.2831855f;
                                                float f17 = c0390n4.q;
                                                f = f14;
                                                float f18 = 2.0f * f17 * c0409nm3.g * f16;
                                                float f19 = f16 * f16 * f17 * f2;
                                                float f20 = f18 + f19;
                                                if (f20 > 1.1920929E-7f) {
                                                    c0409nm3.j = f20 * f2;
                                                }
                                                float f21 = c0409nm3.j;
                                                if (f21 != f3) {
                                                    c0409nm3.j = f / f21;
                                                }
                                                float f22 = c0409nm3.j;
                                                c0409nm3.h = f19 * f22;
                                                C0667x1 c0667x1 = c0409nm3.s;
                                                defpackage.c cVar8 = (defpackage.c) c0667x1.c;
                                                float f23 = f15 + f22;
                                                cVar8.b = f23;
                                                defpackage.c cVar9 = (defpackage.c) c0667x1.d;
                                                cVar9.c = f23;
                                                float f24 = cVar9.b;
                                                float f25 = cVar8.c;
                                                float f26 = (f23 * f23) - (f24 * f25);
                                                if (f26 != f3) {
                                                    f26 = f / f26;
                                                }
                                                float f27 = f26;
                                                float f28 = f23 * f27;
                                                cVar8.b = f28;
                                                float f29 = -f27;
                                                cVar9.b = f24 * f29;
                                                cVar8.c = f29 * f25;
                                                cVar9.c = f28;
                                                defpackage.c cVar10 = c0409nm3.o;
                                                cVar10.b = cVar7.b;
                                                cVar10.c = cVar7.c;
                                                cVar10.c(c0409nm3.n);
                                                cVar10.c(c0409nm3.p);
                                                cVar10.b(c0409nm3.h);
                                                float f30 = cVar6.b;
                                                float f31 = c0409nm3.k;
                                                defpackage.c cVar11 = c0409nm3.q;
                                                cVar6.b = (cVar11.b * f31) + f30;
                                                cVar6.c = (f31 * cVar11.c) + cVar6.c;
                                                for (int i = 0; i < 4; i++) {
                                                    C0409nm c0409nm4 = (C0409nm) r7.b;
                                                    defpackage.c cVar12 = c0409nm4.r;
                                                    defpackage.c cVar13 = c0409nm4.q;
                                                    cVar12.getClass();
                                                    cVar12.b = cVar13.b;
                                                    cVar12.c = cVar13.c;
                                                    cVar12.b(c0409nm4.j);
                                                    cVar12.a(c0409nm4.o);
                                                    cVar12.a(cVar6);
                                                    float f32 = -cVar12.b;
                                                    cVar12.b = f32;
                                                    float f33 = -cVar12.c;
                                                    cVar12.c = f33;
                                                    C0667x1 c0667x2 = c0409nm4.s;
                                                    defpackage.c cVar14 = (defpackage.c) c0667x2.c;
                                                    float f34 = cVar14.b * f32;
                                                    defpackage.c cVar15 = (defpackage.c) c0667x2.d;
                                                    float f35 = (cVar15.b * f33) + f34;
                                                    cVar12.b = f35;
                                                    cVar12.c = (cVar15.c * f33) + (cVar14.c * f35);
                                                    cVar13.a(cVar12);
                                                    cVar12.b(c0409nm4.k);
                                                    cVar6.a(cVar12);
                                                }
                                            }
                                        }
                                        r7 = (R7) r7.d;
                                        f14 = f;
                                        f3 = 0.0f;
                                    } else {
                                        float f36 = (cVar6.b * f2) + cVar7.b;
                                        cVar7.b = f36;
                                        float f37 = (cVar6.c * f2) + cVar7.c;
                                        cVar7.c = f37;
                                        defpackage.c cVar16 = c0390n4.b;
                                        float f38 = f36 - cVar16.b;
                                        float f39 = f37 - cVar16.c;
                                        defpackage.c cVar17 = c0390n4.a;
                                        cVar17.b = f38;
                                        cVar17.c = f39;
                                        c0390n4.w = true;
                                        cVar5.b = 0.0f;
                                        cVar5.c = 0.0f;
                                    }
                                }
                            }
                            c0390n4 = c0390n4.j;
                        }
                    }
                }
                break;
            default:
                ((Runnable) this.c).run();
                break;
        }
    }
}
