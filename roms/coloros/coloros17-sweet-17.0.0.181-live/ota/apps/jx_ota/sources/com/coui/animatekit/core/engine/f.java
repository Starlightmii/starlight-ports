package com.coui.animatekit.core.engine;

import android.util.Log;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.ota.shelf.s;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c implements com.coui.animatekit.core.handler.b {
    public Integer A;
    public com.coui.animatekit.core.calculator.c B;
    public boolean C;
    public Long D;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z0.b f3149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f3150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a1.b f3151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public z0.b f3152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3155r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.coui.animatekit.core.calculator.e f3156s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f3159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f3160w;
    public Integer x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f3161y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f3162z;

    public f(z0.b bVar, a params, a1.b curve) {
        j.g(params, "params");
        j.g(curve, "curve");
        this.f3149l = bVar;
        this.f3150m = params;
        this.f3151n = curve;
        Float f3 = params.f3119a;
        this.f3153p = f3 != null ? f3.floatValue() : bVar.c();
        this.f3154q = params.c;
        this.f3157t = -1L;
        this.f3158u = -1L;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final Pair[] b() {
        Integer num = this.f3159v;
        return num == null ? new Pair[0] : new Pair[]{new Pair("parentComboAnimatorId", num), new Pair("parentComboPropertyName", this.f3160w), new Pair("comboComponentIndex", this.x), new Pair("parentComboTargetHash", this.f3161y), new Pair("parentComboTargetLabel", this.f3162z)};
    }

    @Override // com.coui.animatekit.core.engine.c
    public final Pair[] c() {
        Pair[] pairArrB = b();
        Long l4 = this.D;
        if (l4 == null) {
            return pairArrB;
        }
        Pair[] pairArr = {new Pair("logicEndThresholdNs", l4), new Pair("value", Float.valueOf(this.f3153p)), new Pair("velocity", Float.valueOf(this.f3154q))};
        int length = pairArrB.length;
        Object[] objArrCopyOf = Arrays.copyOf(pairArrB, length + 3);
        System.arraycopy(pairArr, 0, objArrCopyOf, length, 3);
        j.d(objArrCopyOf);
        return (Pair[]) objArrCopyOf;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void d(com.coui.animatekit.core.context.b context) {
        j.g(context, "context");
        this.f3138i = context;
        z0.f fVarA = context.a(this.f3149l);
        this.f3152o = fVarA instanceof z0.b ? (z0.b) fVarA : null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x0135  */
    /* JADX WARN: Code duplicated, block: B:45:0x015d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x030d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0330  */
    /* JADX WARN: Code duplicated, block: B:77:0x0345  */
    /* JADX WARN: Code duplicated, block: B:80:0x0444 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    @Override // com.coui.animatekit.core.handler.b
    public final boolean doAnimationFrame(long j2) {
        long j3;
        double d;
        float f3;
        double d10;
        com.coui.animatekit.core.calculator.a aVar;
        double dAbs;
        double d11;
        boolean z10;
        z0.b bVar;
        long j4;
        boolean z11;
        float f10;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        Object obj5;
        ?? r1;
        f fVar;
        Long l4;
        long j10;
        long j11;
        double d12;
        double d13;
        int i9;
        Pair pair;
        double dSin;
        double d14;
        double d15;
        com.coui.animatekit.core.calculator.e eVar = this.f3156s;
        if (eVar == null) {
            return true;
        }
        if (this.f3157t < 0) {
            this.f3157t = j2;
        }
        long j12 = this.f3158u;
        if (j12 >= 0) {
            j3 = j2 - j12;
            this.f3158u = j2;
            if (j3 < 0) {
            }
            d = j3 / 1.0E9d;
            f3 = eVar.f3092f;
            d10 = eVar.d;
            if (d > 0.0d) {
                j10 = j3;
                j11 = eVar.f3093g;
                if (j11 > 0) {
                    if (j10 < j11) {
                        float f11 = j10 / j11;
                        float f12 = eVar.f3091e;
                        eVar.f3091e = androidx.view.e.a(f3, f12, f11, f12);
                        eVar.f3093g = j11 - j10;
                    } else {
                        eVar.f3091e = f3;
                        eVar.f3093g = 0L;
                    }
                    eVar.a((float) Math.pow(6.283185307179586d / ((double) hg.c.g(eVar.f3091e, 0.01f)), 2.0d));
                }
                d12 = eVar.f3090b - d10;
                d13 = eVar.c;
                i9 = com.coui.animatekit.core.calculator.d.$EnumSwitchMapping$0[eVar.f3096j.ordinal()];
                if (i9 != 1) {
                    double d16 = eVar.f3098l;
                    double d17 = ((d16 * d12) - d13) / (d16 - eVar.f3097k);
                    double d18 = d12 - d17;
                    double dExp = Math.exp(d16 * d);
                    double dExp2 = Math.exp(eVar.f3097k * d);
                    pair = new Pair(Double.valueOf((d17 * dExp2) + (d18 * dExp)), Double.valueOf((d17 * eVar.f3097k * dExp2) + (d18 * eVar.f3098l * dExp)));
                } else {
                    if (i9 == 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    double d19 = eVar.f3099m * d;
                    dSin = Math.sin(d19);
                    double dCos = Math.cos(d19);
                    d14 = eVar.f3099m;
                    if (d14 < 1.0E-9d) {
                        d15 = d;
                    } else {
                        d15 = dSin / d14;
                    }
                    double d20 = eVar.f3095i;
                    double d21 = -d20;
                    double dExp3 = Math.exp(eVar.f3094h * d21 * d);
                    double d22 = eVar.f3094h;
                    double d23 = (d20 * d22 * d12) + d13;
                    double d24 = ((d15 * d23) + (d12 * dCos)) * dExp3;
                    pair = new Pair(Double.valueOf(d24), Double.valueOf((((d23 * dCos) + ((-eVar.f3099m) * dSin * d12)) * dExp3) + (d21 * d22 * d24)));
                }
                double dDoubleValue = ((Number) pair.component1()).doubleValue();
                double dDoubleValue2 = ((Number) pair.component2()).doubleValue();
                eVar.f3090b = dDoubleValue + d10;
                eVar.c = dDoubleValue2;
            } else {
                f3 = f3;
                d10 = d10;
            }
            double d25 = eVar.f3090b;
            aVar = eVar.f3100n;
            aVar.f3083a = (float) d25;
            aVar.f3084b = (float) eVar.c;
            dAbs = Math.abs(d25 - d10);
            d11 = eVar.f3089a;
            if (dAbs < d11 || Math.abs(eVar.c) >= d11) {
                z10 = false;
            } else {
                z10 = true;
            }
            aVar.c = z10;
            float f13 = aVar.f3083a;
            a aVar2 = this.f3150m;
            float fH = hg.c.h(f13, aVar2.d, aVar2.f3121e);
            this.f3153p = fH;
            this.f3154q = aVar.f3084b;
            bVar = this.f3152o;
            if (bVar == null) {
                bVar = this.f3149l;
            }
            bVar.f13705a.c(bVar.f13706b, fH);
            j4 = j2 - this.f3157t;
            if (!this.f3140k && (l4 = this.D) != null && j4 >= l4.longValue()) {
                j();
            }
            if (!Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
                z11 = true;
            } else {
                z11 = false;
            }
            f10 = f3;
            obj = "velocity";
            obj2 = "value";
            if (z11) {
                float f14 = eVar.f3091e;
                long j13 = eVar.f3093g;
                Pair pair2 = new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode()));
                Pair pair3 = new Pair("propertyName", ((z0.b) g()).f13705a.f13709a);
                Pair pair4 = new Pair("animatorId", Integer.valueOf(hashCode()));
                Pair pair5 = new Pair("buildId", this.d);
                Pair pair6 = new Pair("builderId", this.f3134e);
                Pair pair7 = new Pair("builderClass", this.f3135f);
                Pair pair8 = new Pair("scene", this.f3136g);
                Pair pair9 = new Pair("parentComboAnimatorId", this.f3159v);
                Pair pair10 = new Pair("parentComboPropertyName", this.f3160w);
                Pair pair11 = new Pair("comboComponentIndex", this.x);
                Pair pair12 = new Pair("parentComboTargetHash", this.f3161y);
                Pair pair13 = new Pair("parentComboTargetLabel", this.f3162z);
                obj4 = "parentComboTargetLabel";
                Pair pair14 = new Pair("targetLabel", a.a.Q(((z0.b) g()).f13706b));
                obj3 = "targetLabel";
                Pair pair15 = new Pair(obj2, Float.valueOf(this.f3153p));
                obj2 = obj2;
                Pair pair16 = new Pair(obj, Float.valueOf(this.f3154q));
                obj = obj;
                obj5 = "elapsedNs";
                str = "PropertyAnimator";
                Log.d(str, a.a.g("frameUpdate", pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(DrsTrackProvider.BUNDLE_KEY_RESPONSE, Float.valueOf(f14)), new Pair("finalResponse", Float.valueOf(f10)), new Pair("remainingBlendNs", Long.valueOf(j13)), new Pair(obj5, Long.valueOf(j4))));
            } else {
                obj3 = "targetLabel";
                obj4 = "parentComboTargetLabel";
                str = "PropertyAnimator";
                obj5 = "elapsedNs";
            }
            if (aVar.c) {
                return false;
            }
            if (!Log.isLoggable("AnimateKit", 3) || Log.isLoggable(str, 3)) {
                f fVar2 = this;
                Log.d(str, a.a.g("frameFinished", new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode())), new Pair("propertyName", ((z0.b) g()).f13705a.f13709a), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", fVar2.d), new Pair("builderId", fVar2.f3134e), new Pair("builderClass", fVar2.f3135f), new Pair("scene", fVar2.f3136g), new Pair("parentComboAnimatorId", fVar2.f3159v), new Pair("parentComboPropertyName", fVar2.f3160w), new Pair("comboComponentIndex", fVar2.x), new Pair("parentComboTargetHash", fVar2.f3161y), new Pair(obj4, fVar2.f3162z), new Pair(obj3, a.a.Q(((z0.b) g()).f13706b)), new Pair(obj2, Float.valueOf(fVar2.f3153p)), new Pair(obj, Float.valueOf(fVar2.f3154q)), new Pair(obj5, Long.valueOf(j4))));
                r1 = 0;
                fVar = fVar2;
            } else {
                r1 = 0;
                fVar = this;
            }
            fVar.f3155r = r1;
            fVar.i(r1);
            return true;
        }
        this.f3158u = j2;
        j3 = 0;
        d = j3 / 1.0E9d;
        f3 = eVar.f3092f;
        d10 = eVar.d;
        if (d > 0.0d) {
            j10 = j3;
            j11 = eVar.f3093g;
            if (j11 > 0) {
                if (j10 < j11) {
                    float f15 = j10 / j11;
                    float f16 = eVar.f3091e;
                    eVar.f3091e = androidx.view.e.a(f3, f16, f15, f16);
                    eVar.f3093g = j11 - j10;
                } else {
                    eVar.f3091e = f3;
                    eVar.f3093g = 0L;
                }
                eVar.a((float) Math.pow(6.283185307179586d / ((double) hg.c.g(eVar.f3091e, 0.01f)), 2.0d));
            }
            d12 = eVar.f3090b - d10;
            d13 = eVar.c;
            i9 = com.coui.animatekit.core.calculator.d.$EnumSwitchMapping$0[eVar.f3096j.ordinal()];
            if (i9 != 1) {
                double d110 = eVar.f3098l;
                double d111 = ((d110 * d12) - d13) / (d110 - eVar.f3097k);
                double d112 = d12 - d111;
                double dExp4 = Math.exp(d110 * d);
                double dExp5 = Math.exp(eVar.f3097k * d);
                pair = new Pair(Double.valueOf((d111 * dExp5) + (d112 * dExp4)), Double.valueOf((d111 * eVar.f3097k * dExp5) + (d112 * eVar.f3098l * dExp4)));
            } else {
                if (i9 == 2) {
                    throw new NoWhenBranchMatchedException();
                }
                double d113 = eVar.f3099m * d;
                dSin = Math.sin(d113);
                double dCos2 = Math.cos(d113);
                d14 = eVar.f3099m;
                if (d14 < 1.0E-9d) {
                    d15 = d;
                } else {
                    d15 = dSin / d14;
                }
                double d26 = eVar.f3095i;
                double d27 = -d26;
                double dExp6 = Math.exp(eVar.f3094h * d27 * d);
                double d28 = eVar.f3094h;
                double d29 = (d26 * d28 * d12) + d13;
                double d210 = ((d15 * d29) + (d12 * dCos2)) * dExp6;
                pair = new Pair(Double.valueOf(d210), Double.valueOf((((d29 * dCos2) + ((-eVar.f3099m) * dSin * d12)) * dExp6) + (d27 * d28 * d210)));
            }
            double dDoubleValue3 = ((Number) pair.component1()).doubleValue();
            double dDoubleValue4 = ((Number) pair.component2()).doubleValue();
            eVar.f3090b = dDoubleValue3 + d10;
            eVar.c = dDoubleValue4;
        } else {
            f3 = f3;
            d10 = d10;
        }
        double d211 = eVar.f3090b;
        aVar = eVar.f3100n;
        aVar.f3083a = (float) d211;
        aVar.f3084b = (float) eVar.c;
        dAbs = Math.abs(d211 - d10);
        d11 = eVar.f3089a;
        if (dAbs < d11) {
            z10 = false;
        } else {
            z10 = false;
        }
        aVar.c = z10;
        float f17 = aVar.f3083a;
        a aVar3 = this.f3150m;
        float fH2 = hg.c.h(f17, aVar3.d, aVar3.f3121e);
        this.f3153p = fH2;
        this.f3154q = aVar.f3084b;
        bVar = this.f3152o;
        if (bVar == null) {
            bVar = this.f3149l;
        }
        bVar.f13705a.c(bVar.f13706b, fH2);
        j4 = j2 - this.f3157t;
        if (!this.f3140k) {
            j();
        }
        if (Log.isLoggable("AnimateKit", 3)) {
            z11 = true;
        } else {
            z11 = true;
        }
        f10 = f3;
        obj = "velocity";
        obj2 = "value";
        if (z11) {
            float f18 = eVar.f3091e;
            long j14 = eVar.f3093g;
            Pair pair17 = new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode()));
            Pair pair18 = new Pair("propertyName", ((z0.b) g()).f13705a.f13709a);
            Pair pair19 = new Pair("animatorId", Integer.valueOf(hashCode()));
            Pair pair20 = new Pair("buildId", this.d);
            Pair pair21 = new Pair("builderId", this.f3134e);
            Pair pair22 = new Pair("builderClass", this.f3135f);
            Pair pair23 = new Pair("scene", this.f3136g);
            Pair pair24 = new Pair("parentComboAnimatorId", this.f3159v);
            Pair pair110 = new Pair("parentComboPropertyName", this.f3160w);
            Pair pair111 = new Pair("comboComponentIndex", this.x);
            Pair pair112 = new Pair("parentComboTargetHash", this.f3161y);
            Pair pair113 = new Pair("parentComboTargetLabel", this.f3162z);
            obj4 = "parentComboTargetLabel";
            Pair pair114 = new Pair("targetLabel", a.a.Q(((z0.b) g()).f13706b));
            obj3 = "targetLabel";
            Pair pair115 = new Pair(obj2, Float.valueOf(this.f3153p));
            obj2 = obj2;
            Pair pair116 = new Pair(obj, Float.valueOf(this.f3154q));
            obj = obj;
            obj5 = "elapsedNs";
            str = "PropertyAnimator";
            Log.d(str, a.a.g("frameUpdate", pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair110, pair111, pair112, pair113, pair114, pair115, pair116, new Pair(DrsTrackProvider.BUNDLE_KEY_RESPONSE, Float.valueOf(f18)), new Pair("finalResponse", Float.valueOf(f10)), new Pair("remainingBlendNs", Long.valueOf(j14)), new Pair(obj5, Long.valueOf(j4))));
        } else {
            obj3 = "targetLabel";
            obj4 = "parentComboTargetLabel";
            str = "PropertyAnimator";
            obj5 = "elapsedNs";
        }
        if (aVar.c) {
            return false;
        }
        if (Log.isLoggable("AnimateKit", 3)) {
            f fVar3 = this;
            Log.d(str, a.a.g("frameFinished", new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode())), new Pair("propertyName", ((z0.b) g()).f13705a.f13709a), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", fVar3.d), new Pair("builderId", fVar3.f3134e), new Pair("builderClass", fVar3.f3135f), new Pair("scene", fVar3.f3136g), new Pair("parentComboAnimatorId", fVar3.f3159v), new Pair("parentComboPropertyName", fVar3.f3160w), new Pair("comboComponentIndex", fVar3.x), new Pair("parentComboTargetHash", fVar3.f3161y), new Pair(obj4, fVar3.f3162z), new Pair(obj3, a.a.Q(((z0.b) g()).f13706b)), new Pair(obj2, Float.valueOf(fVar3.f3153p)), new Pair(obj, Float.valueOf(fVar3.f3154q)), new Pair(obj5, Long.valueOf(j4))));
            r1 = 0;
            fVar = fVar3;
        } else {
            f fVar4 = this;
            Log.d(str, a.a.g("frameFinished", new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode())), new Pair("propertyName", ((z0.b) g()).f13705a.f13709a), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", fVar4.d), new Pair("builderId", fVar4.f3134e), new Pair("builderClass", fVar4.f3135f), new Pair("scene", fVar4.f3136g), new Pair("parentComboAnimatorId", fVar4.f3159v), new Pair("parentComboPropertyName", fVar4.f3160w), new Pair("comboComponentIndex", fVar4.x), new Pair("parentComboTargetHash", fVar4.f3161y), new Pair(obj4, fVar4.f3162z), new Pair(obj3, a.a.Q(((z0.b) g()).f13706b)), new Pair(obj2, Float.valueOf(fVar4.f3153p)), new Pair(obj, Float.valueOf(fVar4.f3154q)), new Pair(obj5, Long.valueOf(j4))));
            r1 = 0;
            fVar = fVar4;
        }
        fVar.f3155r = r1;
        fVar.i(r1);
        return true;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void f(int i9) {
        if (this.f3155r) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
                Log.d("PropertyAnimator", a.a.g("propertyCancel", new Pair("targetHash", Integer.valueOf(((z0.b) g()).f13706b.hashCode())), new Pair("propertyName", ((z0.b) g()).f13705a.f13709a), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", this.d), new Pair("builderId", this.f3134e), new Pair("builderClass", this.f3135f), new Pair("scene", this.f3136g), new Pair("parentComboAnimatorId", this.f3159v), new Pair("parentComboPropertyName", this.f3160w), new Pair("comboComponentIndex", this.x), new Pair("parentComboTargetHash", this.f3161y), new Pair("parentComboTargetLabel", this.f3162z), new Pair("targetLabel", a.a.Q(((z0.b) g()).f13706b)), new Pair("value", Float.valueOf(this.f3153p)), new Pair("velocity", Float.valueOf(this.f3154q)), new Pair("reasonCode", Integer.valueOf(i9))));
            }
            this.f3155r = false;
            ThreadLocal threadLocal = com.coui.animatekit.core.handler.c.f3165f;
            k9.a.j(null).a(this);
            i(i9);
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final z0.f g() {
        z0.b bVar = this.f3152o;
        return bVar != null ? bVar : this.f3149l;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final boolean h() {
        return this.f3155r;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x031a A[PHI: r8
      0x031a: PHI (r8v25 java.lang.String) = (r8v24 java.lang.String), (r8v26 java.lang.String), (r8v27 java.lang.String) binds: [B:130:0x032b, B:127:0x0322, B:123:0x0317] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x032d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0331  */
    /* JADX WARN: Code duplicated, block: B:134:0x0334  */
    /* JADX WARN: Code duplicated, block: B:94:0x0199  */
    @Override // com.coui.animatekit.core.engine.c
    public final void k() {
        com.coui.animatekit.core.calculator.b bVar;
        String str;
        String str2;
        long j2;
        c cVar;
        if (this.f3155r) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
                Log.d("PropertyAnimator", "start: already running -> ignore [" + ((z0.b) g()).f13705a.f13709a + "]");
                return;
            }
            return;
        }
        this.A = null;
        this.B = null;
        this.C = false;
        c cVar2 = this.f3132a;
        if (cVar2 == null) {
            cVar2 = null;
        } else if (cVar2.f3133b && !cVar2.c && (cVar = cVar2.f3132a) != null) {
            cVar2 = cVar;
        }
        f fVar = cVar2 instanceof f ? (f) cVar2 : null;
        if (fVar != null) {
            boolean z10 = fVar.f3155r;
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
                Log.d("PropertyAnimator", "start: cancel previous animator [" + ((z0.b) g()).f13705a.f13709a + "] previousWasRunning=" + z10);
            }
            Float fValueOf = Float.valueOf(fVar.f3153p);
            a aVar = this.f3150m;
            aVar.f3119a = fValueOf;
            aVar.c = z10 ? fVar.f3154q : 0.0f;
            if (z10) {
                com.coui.animatekit.core.calculator.e eVar = fVar.f3156s;
                if (eVar == null) {
                    eVar = null;
                }
                this.B = eVar != null ? new com.coui.animatekit.core.calculator.c(eVar.f3091e, eVar.f3092f, eVar.f3093g) : null;
                this.C = true;
            }
            this.f3158u = fVar.f3158u;
            this.f3157t = -1L;
            this.A = Integer.valueOf(fVar.hashCode());
            fVar.f(2);
            this.c = true;
        }
        if (this.f3133b) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
                Log.d("PropertyAnimator", "start: blocked -> ignore [" + ((z0.b) g()).f13705a.f13709a + "]");
            }
            i(2);
            return;
        }
        this.f3140k = false;
        z0.b bVar2 = this.f3152o;
        if (bVar2 == null) {
            bVar2 = this.f3149l;
        }
        Float f3 = this.f3150m.f3119a;
        float fFloatValue = f3 != null ? f3.floatValue() : bVar2.c();
        this.f3153p = fFloatValue;
        this.f3154q = this.f3150m.c;
        a1.b bVar3 = this.f3151n;
        a1.a aVar2 = bVar3 instanceof a1.a ? (a1.a) bVar3 : null;
        this.D = aVar2 != null ? Long.valueOf(((long) ((hg.c.g(aVar2.f36a, 0.01f) + 0.05f) * 1000.0f)) * 1000000) : null;
        a1.b bVar4 = this.f3151n;
        a1.a aVar3 = bVar4 instanceof a1.a ? (a1.a) bVar4 : null;
        if (aVar3 != null) {
            com.coui.animatekit.core.calculator.c cVar3 = this.B;
            if (!this.C || cVar3 == null) {
                bVar2 = bVar2;
                bVar = new com.coui.animatekit.core.calculator.b();
            } else {
                float fG = hg.c.g(aVar3.f36a, 0.01f);
                if (cVar3.f3088b == fG) {
                    j2 = cVar3.c;
                } else {
                    long j3 = aVar3.d;
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    j2 = j3 * 1000000;
                }
                if (j2 > 0) {
                    float f10 = cVar3.f3087a;
                    if (f10 == fG) {
                        bVar = new com.coui.animatekit.core.calculator.b();
                    } else {
                        bVar = new com.coui.animatekit.core.calculator.b(Float.valueOf(f10), j2);
                    }
                } else {
                    bVar = new com.coui.animatekit.core.calculator.b();
                }
            }
        } else {
            bVar2 = bVar2;
            bVar = null;
        }
        a1.b bVar5 = this.f3151n;
        a aVar4 = this.f3150m;
        float f11 = aVar4.f3120b;
        float f12 = aVar4.c;
        j.g(bVar5, "<this>");
        if (!(bVar5 instanceof a1.a)) {
            throw new NoWhenBranchMatchedException();
        }
        a1.a aVar5 = (a1.a) bVar5;
        this.f3156s = new com.coui.animatekit.core.calculator.e(fFloatValue, f11, f12, aVar5.f36a, aVar5.f37b, aVar5.c, bVar != null ? bVar.f3086b : 0L, bVar != null ? bVar.f3085a : null);
        if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3)) {
            Pair[] pairArr = (Pair[]) a.a.R(this.f3151n).toArray(new Pair[0]);
            s sVar = new s(20);
            z0.b bVar6 = bVar2;
            sVar.g(new Pair("targetHash", Integer.valueOf(bVar6.f13706b.hashCode())));
            sVar.g(new Pair("propertyName", bVar6.f13705a.f13709a));
            sVar.g(new Pair("animatorId", Integer.valueOf(hashCode())));
            sVar.g(new Pair("buildId", this.d));
            sVar.g(new Pair("builderId", this.f3134e));
            sVar.g(new Pair("builderClass", this.f3135f));
            sVar.g(new Pair("scene", this.f3136g));
            sVar.g(new Pair("parentComboAnimatorId", this.f3159v));
            sVar.g(new Pair("parentComboPropertyName", this.f3160w));
            sVar.g(new Pair("comboComponentIndex", this.x));
            sVar.g(new Pair("parentComboTargetHash", this.f3161y));
            sVar.g(new Pair("parentComboTargetLabel", this.f3162z));
            sVar.g(new Pair("targetLabel", a.a.Q(bVar6.f13706b)));
            sVar.g(new Pair("startValue", Float.valueOf(fFloatValue)));
            sVar.g(new Pair("finalValue", Float.valueOf(this.f3150m.f3120b)));
            sVar.g(new Pair("startVelocity", Float.valueOf(this.f3150m.c)));
            sVar.g(new Pair("continuationFromAnimatorId", this.A));
            if (this.f3159v != null) {
                str = "ParentCombo";
            } else {
                String str3 = this.f3137h;
                if (str3 != null) {
                    int iHashCode = str3.hashCode();
                    if (iHashCode == -765830151) {
                        str2 = "SameKey";
                        if (str3.equals("SameKey")) {
                            str = str2;
                        } else if (this.A != null) {
                            str = "Unknown";
                        } else {
                            str = "-";
                        }
                    } else if (iHashCode != -589733615) {
                        if (iHashCode == 800531775) {
                            str2 = "AnimationKeyTag";
                            if (str3.equals("AnimationKeyTag")) {
                                str = str2;
                            }
                        }
                        if (this.A != null) {
                            str = "Unknown";
                        } else {
                            str = "-";
                        }
                    } else {
                        str2 = "ContinueFrom";
                        if (str3.equals("ContinueFrom")) {
                            str = str2;
                        } else if (this.A != null) {
                            str = "Unknown";
                        } else {
                            str = "-";
                        }
                    }
                } else if (this.A != null) {
                    str = "Unknown";
                } else {
                    str = "-";
                }
            }
            sVar.g(new Pair("continuationReason", str));
            sVar.g(new Pair("executionLane", a.a.t(this.f3138i)));
            sVar.h(pairArr);
            Log.d("PropertyAnimator", a.a.g("propertyStart", (Pair[]) ((ArrayList) sVar.f8189a).toArray(new Pair[((ArrayList) sVar.f8189a).size()])));
        }
        com.coui.animatekit.core.calculator.e eVar2 = this.f3156s;
        if (eVar2 != null && eVar2.f3090b == eVar2.d && eVar2.c == 0.0d) {
            if (this.f3159v == null && (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("PropertyAnimator", 3))) {
                Log.d("PropertyAnimator", "start: animation is finished [" + ((z0.b) g()).f13705a.f13709a + "]");
            }
            i(0);
            return;
        }
        this.f3155r = true;
        ThreadLocal threadLocal = com.coui.animatekit.core.handler.c.f3165f;
        com.coui.animatekit.core.handler.c cVarJ = k9.a.j(null);
        ArrayList arrayList = cVarJ.c;
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
        if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
            int iIdentityHashCode = System.identityHashCode(cVarJ);
            int size = arrayList.size();
            boolean z11 = cVarJ.f3169e;
            String simpleName = getClass().getSimpleName();
            int iIdentityHashCode2 = System.identityHashCode(this);
            StringBuilder sbT = androidx.view.e.t("addAnimationFrameCallback: handlerId=", iIdentityHashCode, " callbackCount=", size, " scheduled=");
            sbT.append(z11);
            sbT.append(" callback=");
            sbT.append(simpleName);
            sbT.append("@");
            sbT.append(iIdentityHashCode2);
            Log.d("AnimationHandler", sbT.toString());
        }
        cVarJ.b();
    }
}
