package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import com.facebook.rebound.ui.SpringConfiguratorView;
import com.google.common.reflect.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import k2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1509b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f1508a = i9;
        this.f1509b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0292  */
    /* JADX WARN: Code duplicated, block: B:105:0x029a  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:111:0x030e  */
    /* JADX WARN: Code duplicated, block: B:114:0x031c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0322  */
    /* JADX WARN: Code duplicated, block: B:119:0x0339  */
    /* JADX WARN: Code duplicated, block: B:121:0x0340  */
    /* JADX WARN: Code duplicated, block: B:122:0x0376  */
    /* JADX WARN: Code duplicated, block: B:131:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:133:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x046e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0491  */
    /* JADX WARN: Code duplicated, block: B:166:0x0499  */
    /* JADX WARN: Code duplicated, block: B:168:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:170:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:175:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:176:0x050c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0578  */
    /* JADX WARN: Code duplicated, block: B:187:0x0583  */
    /* JADX WARN: Code duplicated, block: B:190:0x059e  */
    /* JADX WARN: Code duplicated, block: B:194:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:196:0x05bb A[LOOP:6: B:192:0x05ad->B:196:0x05bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:203:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:233:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x05be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x05df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x026d  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        long j3;
        long j4;
        float f3;
        float f10;
        j jVar;
        boolean z10;
        ThreadLocal threadLocal;
        b bVar;
        ArrayList arrayList;
        int iIndexOf;
        int i9;
        ArrayList arrayList2;
        int size;
        float f11;
        long j10;
        long j11;
        g1.i iVar;
        float f12;
        int i10;
        float f13;
        g1.j jVar2;
        boolean z11;
        float f14;
        float f15;
        g1.b bVar2;
        double d;
        boolean z12;
        boolean z13;
        switch (this.f1508a) {
            case 0:
                a0.d dVar = (a0.d) ((ta.d) this.f1509b).f13188b;
                dVar.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                b bVar3 = (b) dVar.f31a;
                bVar3.getClass();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                boolean z14 = false;
                int i11 = 0;
                while (true) {
                    ArrayList arrayList3 = bVar3.f1512b;
                    if (i11 >= arrayList3.size()) {
                        if (bVar3.f1513e) {
                            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                                if (arrayList3.get(size2) == null) {
                                    arrayList3.remove(size2);
                                }
                            }
                            bVar3.f1513e = false;
                        }
                        if (arrayList3.size() > 0) {
                            if (bVar3.d == null) {
                                bVar3.d = new ta.d(bVar3.c);
                            }
                            ta.d dVar2 = bVar3.d;
                            ((Choreographer) dVar2.c).postFrameCallback((a) dVar2.d);
                            return;
                        }
                        return;
                    }
                    i iVar2 = (i) arrayList3.get(i11);
                    if (iVar2 != null) {
                        k.j jVar3 = bVar3.f1511a;
                        Long l4 = (Long) jVar3.getOrDefault(iVar2, null);
                        if (l4 != null) {
                            if (l4.longValue() < jUptimeMillis2) {
                                jVar3.remove(iVar2);
                                j3 = iVar2.f1530g;
                                if (j3 == 0) {
                                    iVar2.f1530g = jUptimeMillis;
                                    iVar2.b(iVar2.f1527b);
                                    i11 = i11;
                                } else {
                                    j4 = jUptimeMillis - j3;
                                    iVar2.f1530g = jUptimeMillis;
                                    if (iVar2.f1536m) {
                                        f11 = iVar2.f1535l;
                                        if (f11 != Float.MAX_VALUE) {
                                            iVar2.f1534k.f1543i = f11;
                                            iVar2.f1535l = Float.MAX_VALUE;
                                        }
                                        iVar2.f1527b = (float) iVar2.f1534k.f1543i;
                                        iVar2.f1526a = 0.0f;
                                        iVar2.f1536m = z14;
                                        i11 = i11;
                                    } else {
                                        if (iVar2.f1535l != Float.MAX_VALUE) {
                                            j jVar4 = iVar2.f1534k;
                                            double d10 = jVar4.f1543i;
                                            long j12 = j4 / 2;
                                            d dVarC = jVar4.c(iVar2.f1527b, iVar2.f1526a, j12);
                                            j jVar5 = iVar2.f1534k;
                                            jVar5.f1543i = iVar2.f1535l;
                                            iVar2.f1535l = Float.MAX_VALUE;
                                            d dVarC2 = jVar5.c(dVarC.f1515a, dVarC.f1516b, j12);
                                            iVar2.f1527b = dVarC2.f1515a;
                                            iVar2.f1526a = dVarC2.f1516b;
                                            f3 = 0.0f;
                                        } else {
                                            f3 = 0.0f;
                                            d dVarC3 = iVar2.f1534k.c(iVar2.f1527b, iVar2.f1526a, j4);
                                            iVar2.f1527b = dVarC3.f1515a;
                                            iVar2.f1526a = dVarC3.f1516b;
                                        }
                                        float fMax = Math.max(iVar2.f1527b, -3.4028235E38f);
                                        iVar2.f1527b = fMax;
                                        float fMin = Math.min(fMax, Float.MAX_VALUE);
                                        iVar2.f1527b = fMin;
                                        f10 = iVar2.f1526a;
                                        jVar = iVar2.f1534k;
                                        jVar.getClass();
                                        if (Math.abs(f10) < jVar.f1539e || Math.abs(fMin - ((float) jVar.f1543i)) >= jVar.d) {
                                            z10 = false;
                                        } else {
                                            iVar2.f1527b = (float) iVar2.f1534k.f1543i;
                                            iVar2.f1526a = f3;
                                        }
                                        float fMin2 = Math.min(iVar2.f1527b, Float.MAX_VALUE);
                                        iVar2.f1527b = fMin2;
                                        float fMax2 = Math.max(fMin2, -3.4028235E38f);
                                        iVar2.f1527b = fMax2;
                                        iVar2.b(fMax2);
                                        if (z10) {
                                            iVar2.f1529f = false;
                                            threadLocal = b.f1510f;
                                            if (threadLocal.get() == null) {
                                                threadLocal.set(new b());
                                            }
                                            bVar = (b) threadLocal.get();
                                            bVar.f1511a.remove(iVar2);
                                            arrayList = bVar.f1512b;
                                            iIndexOf = arrayList.indexOf(iVar2);
                                            if (iIndexOf >= 0) {
                                                arrayList.set(iIndexOf, null);
                                                bVar.f1513e = true;
                                            }
                                            iVar2.f1530g = 0L;
                                            iVar2.c = false;
                                            i9 = 0;
                                            while (true) {
                                                arrayList2 = iVar2.f1532i;
                                                if (i9 < arrayList2.size()) {
                                                    while (size >= 0) {
                                                        if (arrayList2.get(size) == null) {
                                                            arrayList2.remove(size);
                                                        }
                                                    }
                                                }
                                                if (arrayList2.get(i9) == null) {
                                                    arrayList2.get(i9).getClass();
                                                    throw new ClassCastException();
                                                }
                                                i9++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    z10 = true;
                                    float fMin3 = Math.min(iVar2.f1527b, Float.MAX_VALUE);
                                    iVar2.f1527b = fMin3;
                                    float fMax3 = Math.max(fMin3, -3.4028235E38f);
                                    iVar2.f1527b = fMax3;
                                    iVar2.b(fMax3);
                                    if (z10) {
                                        iVar2.f1529f = false;
                                        threadLocal = b.f1510f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new b());
                                        }
                                        bVar = (b) threadLocal.get();
                                        bVar.f1511a.remove(iVar2);
                                        arrayList = bVar.f1512b;
                                        iIndexOf = arrayList.indexOf(iVar2);
                                        if (iIndexOf >= 0) {
                                            arrayList.set(iIndexOf, null);
                                            bVar.f1513e = true;
                                        }
                                        iVar2.f1530g = 0L;
                                        iVar2.c = false;
                                        i9 = 0;
                                        while (true) {
                                            arrayList2 = iVar2.f1532i;
                                            if (i9 < arrayList2.size()) {
                                                while (size >= 0) {
                                                    if (arrayList2.get(size) == null) {
                                                        arrayList2.remove(size);
                                                    }
                                                }
                                            }
                                            if (arrayList2.get(i9) == null) {
                                                arrayList2.get(i9).getClass();
                                                throw new ClassCastException();
                                            }
                                            i9++;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                i11 = i11;
                            }
                            break;
                        } else {
                            j3 = iVar2.f1530g;
                            if (j3 == 0) {
                                iVar2.f1530g = jUptimeMillis;
                                iVar2.b(iVar2.f1527b);
                                i11 = i11;
                            } else {
                                j4 = jUptimeMillis - j3;
                                iVar2.f1530g = jUptimeMillis;
                                if (iVar2.f1536m) {
                                    f11 = iVar2.f1535l;
                                    if (f11 != Float.MAX_VALUE) {
                                        iVar2.f1534k.f1543i = f11;
                                        iVar2.f1535l = Float.MAX_VALUE;
                                    }
                                    iVar2.f1527b = (float) iVar2.f1534k.f1543i;
                                    iVar2.f1526a = 0.0f;
                                    iVar2.f1536m = z14;
                                    i11 = i11;
                                } else {
                                    if (iVar2.f1535l != Float.MAX_VALUE) {
                                        j jVar6 = iVar2.f1534k;
                                        double d11 = jVar6.f1543i;
                                        long j13 = j4 / 2;
                                        d dVarC4 = jVar6.c(iVar2.f1527b, iVar2.f1526a, j13);
                                        j jVar7 = iVar2.f1534k;
                                        jVar7.f1543i = iVar2.f1535l;
                                        iVar2.f1535l = Float.MAX_VALUE;
                                        d dVarC5 = jVar7.c(dVarC4.f1515a, dVarC4.f1516b, j13);
                                        iVar2.f1527b = dVarC5.f1515a;
                                        iVar2.f1526a = dVarC5.f1516b;
                                        f3 = 0.0f;
                                    } else {
                                        f3 = 0.0f;
                                        d dVarC6 = iVar2.f1534k.c(iVar2.f1527b, iVar2.f1526a, j4);
                                        iVar2.f1527b = dVarC6.f1515a;
                                        iVar2.f1526a = dVarC6.f1516b;
                                    }
                                    float fMax4 = Math.max(iVar2.f1527b, -3.4028235E38f);
                                    iVar2.f1527b = fMax4;
                                    float fMin4 = Math.min(fMax4, Float.MAX_VALUE);
                                    iVar2.f1527b = fMin4;
                                    f10 = iVar2.f1526a;
                                    jVar = iVar2.f1534k;
                                    jVar.getClass();
                                    if (Math.abs(f10) < jVar.f1539e) {
                                    }
                                    z10 = false;
                                    float fMin5 = Math.min(iVar2.f1527b, Float.MAX_VALUE);
                                    iVar2.f1527b = fMin5;
                                    float fMax5 = Math.max(fMin5, -3.4028235E38f);
                                    iVar2.f1527b = fMax5;
                                    iVar2.b(fMax5);
                                    if (z10) {
                                        iVar2.f1529f = false;
                                        threadLocal = b.f1510f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new b());
                                        }
                                        bVar = (b) threadLocal.get();
                                        bVar.f1511a.remove(iVar2);
                                        arrayList = bVar.f1512b;
                                        iIndexOf = arrayList.indexOf(iVar2);
                                        if (iIndexOf >= 0) {
                                            arrayList.set(iIndexOf, null);
                                            bVar.f1513e = true;
                                        }
                                        iVar2.f1530g = 0L;
                                        iVar2.c = false;
                                        i9 = 0;
                                        while (true) {
                                            arrayList2 = iVar2.f1532i;
                                            if (i9 < arrayList2.size()) {
                                                for (size = arrayList2.size() - 1; size >= 0; size--) {
                                                    if (arrayList2.get(size) == null) {
                                                        arrayList2.remove(size);
                                                    }
                                                }
                                            }
                                            if (arrayList2.get(i9) == null) {
                                                arrayList2.get(i9).getClass();
                                                throw new ClassCastException();
                                            }
                                            i9++;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                z10 = true;
                                float fMin6 = Math.min(iVar2.f1527b, Float.MAX_VALUE);
                                iVar2.f1527b = fMin6;
                                float fMax6 = Math.max(fMin6, -3.4028235E38f);
                                iVar2.f1527b = fMax6;
                                iVar2.b(fMax6);
                                if (z10) {
                                    iVar2.f1529f = false;
                                    threadLocal = b.f1510f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new b());
                                    }
                                    bVar = (b) threadLocal.get();
                                    bVar.f1511a.remove(iVar2);
                                    arrayList = bVar.f1512b;
                                    iIndexOf = arrayList.indexOf(iVar2);
                                    if (iIndexOf >= 0) {
                                        arrayList.set(iIndexOf, null);
                                        bVar.f1513e = true;
                                    }
                                    iVar2.f1530g = 0L;
                                    iVar2.c = false;
                                    i9 = 0;
                                    while (true) {
                                        arrayList2 = iVar2.f1532i;
                                        if (i9 < arrayList2.size()) {
                                            while (size >= 0) {
                                                if (arrayList2.get(size) == null) {
                                                    arrayList2.remove(size);
                                                }
                                            }
                                        }
                                        if (arrayList2.get(i9) == null) {
                                            arrayList2.get(i9).getClass();
                                            throw new ClassCastException();
                                        }
                                        i9++;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else {
                        i11 = i11;
                    }
                    i11++;
                    z14 = false;
                    break;
                }
                break;
            case 1:
                w9.a aVar = (w9.a) ((w) this.f1509b).f6708b;
                aVar.getClass();
                long jUptimeMillis3 = SystemClock.uptimeMillis();
                g1.a aVar2 = (g1.a) aVar.f13533a;
                aVar2.getClass();
                long jUptimeMillis4 = SystemClock.uptimeMillis();
                int i12 = 0;
                while (true) {
                    ArrayList arrayList4 = aVar2.f9021b;
                    if (i12 >= arrayList4.size()) {
                        if (aVar2.f9022e) {
                            for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
                                if (arrayList4.get(size3) == null) {
                                    arrayList4.remove(size3);
                                }
                            }
                            aVar2.f9022e = false;
                        }
                        if (arrayList4.size() > 0) {
                            if (aVar2.d == null) {
                                aVar2.d = new w(aVar2.c);
                            }
                            w wVar = aVar2.d;
                            ((Choreographer) wVar.c).postFrameCallback((a) wVar.d);
                            return;
                        }
                        return;
                    }
                    g1.h hVar = (g1.h) arrayList4.get(i12);
                    if (hVar == null) {
                        jUptimeMillis4 = jUptimeMillis4;
                        i10 = i12;
                    } else {
                        k.j jVar8 = aVar2.f9020a;
                        Long l10 = (Long) jVar8.getOrDefault(hVar, null);
                        if (l10 == null) {
                            j10 = hVar.f9045l;
                            if (j10 == 0) {
                                hVar.f9045l = jUptimeMillis3;
                                hVar.i(hVar.d);
                                jUptimeMillis4 = jUptimeMillis4;
                                i10 = i12;
                            } else {
                                j11 = jUptimeMillis3 - j10;
                                iVar = (g1.i) hVar;
                                iVar.f9049p += j11;
                                f12 = iVar.x.f9063m;
                                if (f12 > 0.0f) {
                                    f15 = j11;
                                    iVar.j(iVar.d);
                                    iVar.c = iVar.c;
                                    i10 = i12;
                                    if (f15 < f12) {
                                        g1.j jVar9 = iVar.x;
                                        float f16 = jVar9.f9061k;
                                        float fA = androidx.view.e.a(jVar9.f9062l, f16, f15 / f12, f16);
                                        jVar9.f9061k = fA;
                                        jVar9.f9053a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fA), 2.0d));
                                        jVar9.c = false;
                                        iVar.x.f9063m = f12 - f15;
                                    } else {
                                        g1.j jVar10 = iVar.x;
                                        float f17 = jVar10.f9062l;
                                        jVar10.f9061k = f17;
                                        jVar10.f9053a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f17), 2.0d));
                                        jVar10.c = false;
                                        iVar.x.f9063m = 0.0f;
                                    }
                                } else {
                                    i10 = i12;
                                }
                                hVar.f9045l = jUptimeMillis3;
                                if (iVar.f9052z) {
                                    f14 = iVar.f9051y;
                                    if (f14 != Float.MAX_VALUE) {
                                        iVar.x.f9059i = f14;
                                        iVar.f9051y = Float.MAX_VALUE;
                                    }
                                    iVar.d = (float) iVar.x.f9059i;
                                    iVar.c = 0.0f;
                                    iVar.f9052z = false;
                                } else {
                                    if (iVar.f9051y != Float.MAX_VALUE) {
                                        g1.j jVar11 = iVar.x;
                                        double d12 = jVar11.f9059i;
                                        long j14 = j11 / 2;
                                        d dVarC7 = jVar11.c(iVar.d, iVar.c, j14);
                                        g1.j jVar12 = iVar.x;
                                        jVar12.f9059i = iVar.f9051y;
                                        iVar.f9051y = Float.MAX_VALUE;
                                        d dVarC8 = jVar12.c(dVarC7.f1515a, dVarC7.f1516b, j14);
                                        iVar.d = dVarC8.f1515a;
                                        iVar.c = dVarC8.f1516b;
                                    } else {
                                        d dVarC9 = iVar.x.c(iVar.d, iVar.c, j11);
                                        iVar.d = dVarC9.f1515a;
                                        iVar.c = dVarC9.f1516b;
                                    }
                                    float fMax7 = Math.max(iVar.d, iVar.f9044k);
                                    iVar.d = fMax7;
                                    float fMin7 = Math.min(fMax7, iVar.f9043j);
                                    iVar.d = fMin7;
                                    f13 = iVar.c;
                                    jVar2 = iVar.x;
                                    jVar2.getClass();
                                    if (Math.abs(f13) < jVar2.f9055e) {
                                    }
                                    z11 = false;
                                    float fMin8 = Math.min(hVar.d, hVar.f9043j);
                                    hVar.d = fMin8;
                                    float fMax8 = Math.max(fMin8, hVar.f9044k);
                                    hVar.d = fMax8;
                                    hVar.i(fMax8);
                                    hVar.f9036a.getClass();
                                    if (hVar.f9049p >= (iVar.x.f9062l * 1000.0f) + 50.0f) {
                                        hVar.e();
                                    }
                                    if (z11) {
                                        hVar.d(false);
                                    }
                                }
                                z11 = true;
                                float fMin9 = Math.min(hVar.d, hVar.f9043j);
                                hVar.d = fMin9;
                                float fMax9 = Math.max(fMin9, hVar.f9044k);
                                hVar.d = fMax9;
                                hVar.i(fMax9);
                                hVar.f9036a.getClass();
                                if (hVar.f9049p >= (iVar.x.f9062l * 1000.0f) + 50.0f) {
                                    hVar.e();
                                }
                                if (z11) {
                                    hVar.d(false);
                                }
                            }
                        } else if (l10.longValue() < jUptimeMillis4) {
                            jVar8.remove(hVar);
                            j10 = hVar.f9045l;
                            if (j10 == 0) {
                                hVar.f9045l = jUptimeMillis3;
                                hVar.i(hVar.d);
                                jUptimeMillis4 = jUptimeMillis4;
                                i10 = i12;
                            } else {
                                j11 = jUptimeMillis3 - j10;
                                iVar = (g1.i) hVar;
                                iVar.f9049p += j11;
                                f12 = iVar.x.f9063m;
                                if (f12 > 0.0f) {
                                    f15 = j11;
                                    iVar.j(iVar.d);
                                    iVar.c = iVar.c;
                                    i10 = i12;
                                    if (f15 < f12) {
                                        g1.j jVar13 = iVar.x;
                                        float f18 = jVar13.f9061k;
                                        float fA2 = androidx.view.e.a(jVar13.f9062l, f18, f15 / f12, f18);
                                        jVar13.f9061k = fA2;
                                        jVar13.f9053a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fA2), 2.0d));
                                        jVar13.c = false;
                                        iVar.x.f9063m = f12 - f15;
                                    } else {
                                        g1.j jVar14 = iVar.x;
                                        float f19 = jVar14.f9062l;
                                        jVar14.f9061k = f19;
                                        jVar14.f9053a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f19), 2.0d));
                                        jVar14.c = false;
                                        iVar.x.f9063m = 0.0f;
                                    }
                                } else {
                                    i10 = i12;
                                }
                                hVar.f9045l = jUptimeMillis3;
                                if (iVar.f9052z) {
                                    f14 = iVar.f9051y;
                                    if (f14 != Float.MAX_VALUE) {
                                        iVar.x.f9059i = f14;
                                        iVar.f9051y = Float.MAX_VALUE;
                                    }
                                    iVar.d = (float) iVar.x.f9059i;
                                    iVar.c = 0.0f;
                                    iVar.f9052z = false;
                                } else {
                                    if (iVar.f9051y != Float.MAX_VALUE) {
                                        g1.j jVar15 = iVar.x;
                                        double d13 = jVar15.f9059i;
                                        long j15 = j11 / 2;
                                        d dVarC10 = jVar15.c(iVar.d, iVar.c, j15);
                                        g1.j jVar16 = iVar.x;
                                        jVar16.f9059i = iVar.f9051y;
                                        iVar.f9051y = Float.MAX_VALUE;
                                        d dVarC11 = jVar16.c(dVarC10.f1515a, dVarC10.f1516b, j15);
                                        iVar.d = dVarC11.f1515a;
                                        iVar.c = dVarC11.f1516b;
                                    } else {
                                        d dVarC12 = iVar.x.c(iVar.d, iVar.c, j11);
                                        iVar.d = dVarC12.f1515a;
                                        iVar.c = dVarC12.f1516b;
                                    }
                                    float fMax10 = Math.max(iVar.d, iVar.f9044k);
                                    iVar.d = fMax10;
                                    float fMin10 = Math.min(fMax10, iVar.f9043j);
                                    iVar.d = fMin10;
                                    f13 = iVar.c;
                                    jVar2 = iVar.x;
                                    jVar2.getClass();
                                    if (Math.abs(f13) < jVar2.f9055e || Math.abs(fMin10 - ((float) jVar2.f9059i)) >= jVar2.d) {
                                        z11 = false;
                                    } else {
                                        iVar.d = (float) iVar.x.f9059i;
                                        iVar.c = 0.0f;
                                    }
                                    float fMin11 = Math.min(hVar.d, hVar.f9043j);
                                    hVar.d = fMin11;
                                    float fMax11 = Math.max(fMin11, hVar.f9044k);
                                    hVar.d = fMax11;
                                    hVar.i(fMax11);
                                    hVar.f9036a.getClass();
                                    if (hVar.f9049p >= (iVar.x.f9062l * 1000.0f) + 50.0f) {
                                        hVar.e();
                                    }
                                    if (z11) {
                                        hVar.d(false);
                                    }
                                }
                                z11 = true;
                                float fMin12 = Math.min(hVar.d, hVar.f9043j);
                                hVar.d = fMin12;
                                float fMax12 = Math.max(fMin12, hVar.f9044k);
                                hVar.d = fMax12;
                                hVar.i(fMax12);
                                hVar.f9036a.getClass();
                                if (hVar.f9049p >= (iVar.x.f9062l * 1000.0f) + 50.0f) {
                                    hVar.e();
                                }
                                if (z11) {
                                    hVar.d(false);
                                }
                            }
                        } else {
                            jUptimeMillis4 = jUptimeMillis4;
                            i10 = i12;
                        }
                    }
                    i12 = i10 + 1;
                    jUptimeMillis4 = jUptimeMillis4;
                }
                break;
            case 2:
                k kVar = (k) this.f1509b;
                k2.j jVar17 = kVar.f10685a;
                if (jVar17 != null) {
                    jVar17.x = jVar17.f10680y;
                    jVar17.f10680y = j2;
                    jVar17.f10681z = true;
                }
                k2.j jVar18 = kVar.f10686b;
                if (jVar18 != null) {
                    jVar18.x = jVar18.f10680y;
                    jVar18.f10680y = j2;
                    jVar18.f10681z = true;
                }
                if (kVar.f10691i) {
                    return;
                }
                Choreographer.getInstance().postFrameCallback(this);
                return;
            default:
                l3.a aVar3 = (l3.a) this.f1509b;
                if (!aVar3.d || aVar3.f11328a == null) {
                    return;
                }
                long jUptimeMillis5 = SystemClock.uptimeMillis();
                g1.b bVar4 = aVar3.f11328a;
                double d14 = jUptimeMillis5 - aVar3.f11330e;
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) bVar4.f9025e;
                Iterator it = copyOnWriteArraySet.iterator();
                if (it.hasNext()) {
                    throw androidx.view.e.e(it);
                }
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) bVar4.c;
                Iterator it2 = copyOnWriteArraySet2.iterator();
                while (it2.hasNext()) {
                    l3.b bVar5 = (l3.b) it2.next();
                    if (bVar5.a() && bVar5.f11336g) {
                        copyOnWriteArraySet2.remove(bVar5);
                    } else {
                        double d15 = d14 / 1000.0d;
                        boolean zA = bVar5.a();
                        if (!zA || !bVar5.f11336g) {
                            if (d15 > 0.064d) {
                                d15 = 0.064d;
                            }
                            bVar5.f11338i += d15;
                            l3.c cVar = bVar5.f11332a;
                            double d16 = cVar.f11341b;
                            double d17 = d14;
                            double d18 = cVar.f11340a;
                            k2.h hVar2 = bVar5.c;
                            double d19 = hVar2.f10655a;
                            double d20 = hVar2.f10656b;
                            k2.h hVar3 = bVar5.f11334e;
                            double d21 = hVar3.f10655a;
                            double d22 = hVar3.f10656b;
                            double d23 = d21;
                            double d24 = d20;
                            double d25 = d19;
                            while (true) {
                                double d26 = bVar5.f11338i;
                                d = d17;
                                k2.h hVar4 = bVar5.d;
                                if (d26 >= 0.001d) {
                                    double d27 = d26 - 0.001d;
                                    bVar5.f11338i = d27;
                                    if (d27 < 0.001d) {
                                        hVar4.f10655a = d25;
                                        hVar4.f10656b = d24;
                                    }
                                    double d28 = bVar5.f11335f;
                                    double d29 = ((d28 - d23) * d16) - (d18 * d24);
                                    double d30 = (d29 * 0.001d * 0.5d) + d24;
                                    double d31 = ((d28 - (((d24 * 0.001d) * 0.5d) + d25)) * d16) - (d18 * d30);
                                    double d32 = (d31 * 0.001d * 0.5d) + d24;
                                    double d33 = ((d28 - (((d30 * 0.001d) * 0.5d) + d25)) * d16) - (d18 * d32);
                                    double d34 = (d32 * 0.001d) + d25;
                                    double d35 = (d33 * 0.001d) + d24;
                                    d25 = ((((d30 + d32) * 2.0d) + d24 + d35) * 0.16666666666666666d * 0.001d) + d25;
                                    d24 += (((d31 + d33) * 2.0d) + d29 + (((d28 - d34) * d16) - (d18 * d35))) * 0.16666666666666666d * 0.001d;
                                    d17 = d;
                                    d23 = d34;
                                    d22 = d35;
                                } else {
                                    hVar3.f10655a = d23;
                                    hVar3.f10656b = d22;
                                    hVar2.f10655a = d25;
                                    hVar2.f10656b = d24;
                                    if (d26 > 0.0d) {
                                        double d36 = d26 / 0.001d;
                                        double d37 = 1.0d - d36;
                                        hVar2.f10655a = (hVar4.f10655a * d37) + (d25 * d36);
                                        hVar2.f10656b = (hVar4.f10656b * d37) + (d24 * d36);
                                    }
                                    if (bVar5.a()) {
                                        if (d16 > 0.0d) {
                                            hVar2.f10655a = bVar5.f11335f;
                                        } else {
                                            bVar5.f11335f = hVar2.f10655a;
                                        }
                                        if (0.0d != hVar2.f10656b) {
                                            hVar2.f10656b = 0.0d;
                                            bVar5.f11339j.a(bVar5.f11333b);
                                        }
                                        z12 = true;
                                    } else {
                                        z12 = zA;
                                    }
                                    if (bVar5.f11336g) {
                                        bVar5.f11336g = false;
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        bVar5.f11336g = true;
                                    }
                                    for (m3.a aVar4 : bVar5.f11337h) {
                                        if (z13) {
                                            aVar4.getClass();
                                        }
                                        aVar4.getClass();
                                        float f20 = (float) hVar2.f10655a;
                                        SpringConfiguratorView springConfiguratorView = aVar4.f11532a;
                                        float f21 = springConfiguratorView.f4917e;
                                        springConfiguratorView.setTranslationY(((springConfiguratorView.d - f21) * f20) + f21);
                                    }
                                }
                            }
                        }
                        aVar3 = aVar3;
                        bVar4 = bVar4;
                        it2 = it2;
                        jUptimeMillis5 = jUptimeMillis5;
                        copyOnWriteArraySet = copyOnWriteArraySet;
                        copyOnWriteArraySet2 = copyOnWriteArraySet2;
                        d14 = d;
                    }
                    d = d14;
                    aVar3 = aVar3;
                    bVar4 = bVar4;
                    it2 = it2;
                    jUptimeMillis5 = jUptimeMillis5;
                    copyOnWriteArraySet = copyOnWriteArraySet;
                    copyOnWriteArraySet2 = copyOnWriteArraySet2;
                    d14 = d;
                }
                l3.a aVar5 = aVar3;
                long j16 = jUptimeMillis5;
                g1.b bVar6 = bVar4;
                CopyOnWriteArraySet copyOnWriteArraySet3 = copyOnWriteArraySet;
                if (copyOnWriteArraySet2.isEmpty()) {
                    bVar2 = bVar6;
                    bVar2.f9023a = true;
                } else {
                    bVar2 = bVar6;
                }
                Iterator it3 = copyOnWriteArraySet3.iterator();
                if (it3.hasNext()) {
                    throw androidx.view.e.e(it3);
                }
                if (bVar2.f9023a) {
                    l3.a aVar6 = (l3.a) bVar2.d;
                    aVar6.d = false;
                    aVar6.f11329b.removeFrameCallback(aVar6.c);
                }
                aVar5.f11330e = j16;
                aVar5.f11329b.postFrameCallback(aVar5.c);
                return;
        }
    }
}
