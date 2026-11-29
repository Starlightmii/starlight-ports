package a6;

import android.os.SystemClock;
import android.view.Choreographer;
import d5.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import l.l;
import q0.i;
import q0.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f99a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f100b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f99a = i7;
        this.f100b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:208:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:33:0x0100  */
    /* JADX WARN: Code duplicated, block: B:35:0x0107  */
    /* JADX WARN: Code duplicated, block: B:36:0x013d  */
    /* JADX WARN: Code duplicated, block: B:45:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0258  */
    /* JADX WARN: Code duplicated, block: B:80:0x0261  */
    /* JADX WARN: Code duplicated, block: B:82:0x0270  */
    /* JADX WARN: Code duplicated, block: B:84:0x0276  */
    /* JADX WARN: Code duplicated, block: B:86:0x028b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0291  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x032f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0348  */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z10;
        boolean z11;
        long j3;
        long j4;
        i iVar;
        boolean z12;
        float f2;
        float f10;
        float f11;
        j jVar;
        boolean z13;
        float f12;
        long j6;
        long j7;
        y3.h hVar;
        float f13;
        long j10;
        boolean z14;
        float f14;
        y3.i iVar2;
        boolean z15;
        float f15;
        float f16;
        switch (this.f99a) {
            case 0:
                b bVar = (b) this.f100b;
                if (!bVar.d || bVar.f101a == null) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                h hVar2 = bVar.f101a;
                double d = jUptimeMillis - bVar.f104e;
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) hVar2.d;
                Iterator it = copyOnWriteArraySet.iterator();
                if (it.hasNext()) {
                    throw okio.a.e(it);
                }
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) hVar2.f123c;
                Iterator it2 = copyOnWriteArraySet2.iterator();
                while (it2.hasNext()) {
                    d dVar = (d) it2.next();
                    if (dVar.a() && dVar.f113g) {
                        copyOnWriteArraySet2.remove(dVar);
                    } else {
                        double d2 = d / 1000.0d;
                        boolean zA = dVar.a();
                        if (!zA || !dVar.f113g) {
                            dVar.f115i += d2 > 0.064d ? 0.064d : d2;
                            e eVar = dVar.f108a;
                            double d9 = eVar.f118b;
                            double d10 = eVar.f117a;
                            c cVar = dVar.f110c;
                            double d11 = cVar.f105a;
                            double d12 = cVar.f106b;
                            c cVar2 = dVar.f111e;
                            double d13 = d12;
                            double d14 = cVar2.f105a;
                            double d15 = cVar2.f106b;
                            double d16 = d11;
                            while (true) {
                                double d17 = dVar.f115i;
                                c cVar3 = dVar.d;
                                if (d17 >= 0.001d) {
                                    double d18 = d17 - 0.001d;
                                    dVar.f115i = d18;
                                    if (d18 < 0.001d) {
                                        cVar3.f105a = d16;
                                        cVar3.f106b = d13;
                                    }
                                    double d19 = dVar.f112f;
                                    double d20 = ((d19 - d14) * d9) - (d10 * d13);
                                    double d21 = (d20 * 0.001d * 0.5d) + d13;
                                    double d22 = ((d19 - (((d13 * 0.001d) * 0.5d) + d16)) * d9) - (d10 * d21);
                                    double d23 = (d22 * 0.001d * 0.5d) + d13;
                                    double d24 = ((d19 - (((d21 * 0.001d) * 0.5d) + d16)) * d9) - (d10 * d23);
                                    double d25 = (d23 * 0.001d) + d16;
                                    double d26 = (d24 * 0.001d) + d13;
                                    d16 = ((((d21 + d23) * 2.0d) + d13 + d26) * 0.16666666666666666d * 0.001d) + d16;
                                    d13 += (((d22 + d24) * 2.0d) + d20 + (((d19 - d25) * d9) - (d10 * d26))) * 0.16666666666666666d * 0.001d;
                                    d14 = d25;
                                    d15 = d26;
                                } else {
                                    cVar2.f105a = d14;
                                    cVar2.f106b = d15;
                                    cVar.f105a = d16;
                                    cVar.f106b = d13;
                                    if (d17 > 0.0d) {
                                        double d27 = d17 / 0.001d;
                                        double d28 = 1.0d - d27;
                                        cVar.f105a = (cVar3.f105a * d28) + (d16 * d27);
                                        cVar.f106b = (cVar3.f106b * d28) + (d13 * d27);
                                    }
                                    if (dVar.a()) {
                                        if (d9 > 0.0d) {
                                            cVar.f105a = dVar.f112f;
                                        } else {
                                            dVar.f112f = cVar.f105a;
                                        }
                                        if (0.0d != cVar.f106b) {
                                            cVar.f106b = 0.0d;
                                            dVar.j.a(dVar.f109b);
                                        }
                                        zA = true;
                                    }
                                    if (dVar.f113g) {
                                        dVar.f113g = false;
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (zA) {
                                        dVar.f113g = true;
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    for (g gVar : dVar.f114h) {
                                        if (z10) {
                                            gVar.onSpringActivate(dVar);
                                        }
                                        gVar.onSpringUpdate(dVar);
                                        if (z11) {
                                            gVar.onSpringAtRest(dVar);
                                        }
                                    }
                                }
                            }
                        }
                        copyOnWriteArraySet = copyOnWriteArraySet;
                        d = d;
                        copyOnWriteArraySet2 = copyOnWriteArraySet2;
                        it2 = it2;
                        bVar = bVar;
                        jUptimeMillis = jUptimeMillis;
                    }
                    copyOnWriteArraySet = copyOnWriteArraySet;
                    d = d;
                    copyOnWriteArraySet2 = copyOnWriteArraySet2;
                    it2 = it2;
                    bVar = bVar;
                    jUptimeMillis = jUptimeMillis;
                }
                b bVar2 = bVar;
                long j11 = jUptimeMillis;
                CopyOnWriteArraySet copyOnWriteArraySet3 = copyOnWriteArraySet;
                if (copyOnWriteArraySet2.isEmpty()) {
                    hVar2.f121a = true;
                }
                Iterator it3 = copyOnWriteArraySet3.iterator();
                if (it3.hasNext()) {
                    throw okio.a.e(it3);
                }
                if (hVar2.f121a) {
                    b bVar3 = (b) hVar2.f124e;
                    bVar3.d = false;
                    bVar3.f102b.removeFrameCallback(bVar3.f103c);
                }
                bVar2.f104e = j11;
                bVar2.f102b.postFrameCallback(bVar2.f103c);
                return;
            case 1:
                k kVar = (k) this.f100b;
                d5.j jVar2 = kVar.f5480a;
                if (jVar2 != null) {
                    jVar2.f5474x = jVar2.f5475y;
                    jVar2.f5475y = j;
                    jVar2.f5476z = true;
                }
                d5.j jVar3 = kVar.f5481b;
                if (jVar3 != null) {
                    jVar3.f5474x = jVar3.f5475y;
                    jVar3.f5475y = j;
                    jVar3.f5476z = true;
                }
                if (kVar.f5487i) {
                    return;
                }
                Choreographer.getInstance().postFrameCallback(this);
                return;
            case 2:
                y8.c cVar4 = (y8.c) ((t8.a) this.f100b).f9424b;
                cVar4.getClass();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                q0.a aVar = (q0.a) cVar4.f10811b;
                aVar.getClass();
                long jUptimeMillis3 = SystemClock.uptimeMillis();
                boolean z16 = false;
                int i7 = 0;
                while (true) {
                    ArrayList arrayList = aVar.f8360b;
                    if (i7 >= arrayList.size()) {
                        if (aVar.f8362e) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                if (arrayList.get(size) == null) {
                                    arrayList.remove(size);
                                }
                            }
                            aVar.f8362e = false;
                        }
                        if (arrayList.size() > 0) {
                            if (aVar.d == null) {
                                aVar.d = new t8.a(aVar.f8361c);
                            }
                            t8.a aVar2 = aVar.d;
                            ((Choreographer) aVar2.f9425c).postFrameCallback((a) aVar2.d);
                            return;
                        }
                        return;
                    }
                    q0.g gVar2 = (q0.g) arrayList.get(i7);
                    if (gVar2 != null) {
                        l lVar = aVar.f8359a;
                        Long l2 = (Long) lVar.getOrDefault(gVar2, null);
                        if (l2 == null) {
                            j3 = gVar2.f8376h;
                            if (j3 == 0) {
                                gVar2.f8376h = jUptimeMillis2;
                                gVar2.b(gVar2.f8371b);
                            } else {
                                j4 = jUptimeMillis2 - j3;
                                gVar2.f8376h = jUptimeMillis2;
                                iVar = (i) gVar2;
                                if (iVar.f8382t) {
                                    f12 = iVar.f8381s;
                                    if (f12 != Float.MAX_VALUE) {
                                        iVar.f8380r.f8390i = f12;
                                        iVar.f8381s = Float.MAX_VALUE;
                                    }
                                    iVar.f8371b = (float) iVar.f8380r.f8390i;
                                    iVar.f8370a = 0.0f;
                                    iVar.f8382t = z16;
                                    z13 = true;
                                } else {
                                    if (iVar.f8381s != Float.MAX_VALUE) {
                                        j jVar4 = iVar.f8380r;
                                        double d29 = jVar4.f8390i;
                                        z12 = true;
                                        long j12 = j4 / 2;
                                        b4.d dVarC = jVar4.c(iVar.f8371b, iVar.f8370a, j12);
                                        j jVar5 = iVar.f8380r;
                                        jVar5.f8390i = iVar.f8381s;
                                        iVar.f8381s = Float.MAX_VALUE;
                                        b4.d dVarC2 = jVar5.c(dVarC.f2545b, dVarC.f2546c, j12);
                                        iVar.f8371b = dVarC2.f2545b;
                                        iVar.f8370a = dVarC2.f2546c;
                                        f10 = Float.MAX_VALUE;
                                        f2 = 0.0f;
                                    } else {
                                        z12 = true;
                                        f2 = 0.0f;
                                        f10 = Float.MAX_VALUE;
                                        b4.d dVarC3 = iVar.f8380r.c(iVar.f8371b, iVar.f8370a, j4);
                                        iVar.f8371b = dVarC3.f2545b;
                                        iVar.f8370a = dVarC3.f2546c;
                                    }
                                    float fMax = Math.max(iVar.f8371b, iVar.f8375g);
                                    iVar.f8371b = fMax;
                                    float fMin = Math.min(fMax, f10);
                                    iVar.f8371b = fMin;
                                    f11 = iVar.f8370a;
                                    jVar = iVar.f8380r;
                                    jVar.getClass();
                                    if (Math.abs(f11) < jVar.f8386e) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                float fMin2 = Math.min(gVar2.f8371b, Float.MAX_VALUE);
                                gVar2.f8371b = fMin2;
                                float fMax2 = Math.max(fMin2, gVar2.f8375g);
                                gVar2.f8371b = fMax2;
                                gVar2.b(fMax2);
                                if (z13) {
                                    gVar2.a(false);
                                }
                            }
                        } else if (l2.longValue() < jUptimeMillis3) {
                            lVar.remove(gVar2);
                            j3 = gVar2.f8376h;
                            if (j3 == 0) {
                                gVar2.f8376h = jUptimeMillis2;
                                gVar2.b(gVar2.f8371b);
                            } else {
                                j4 = jUptimeMillis2 - j3;
                                gVar2.f8376h = jUptimeMillis2;
                                iVar = (i) gVar2;
                                if (iVar.f8382t) {
                                    f12 = iVar.f8381s;
                                    if (f12 != Float.MAX_VALUE) {
                                        iVar.f8380r.f8390i = f12;
                                        iVar.f8381s = Float.MAX_VALUE;
                                    }
                                    iVar.f8371b = (float) iVar.f8380r.f8390i;
                                    iVar.f8370a = 0.0f;
                                    iVar.f8382t = z16;
                                    z13 = true;
                                } else {
                                    if (iVar.f8381s != Float.MAX_VALUE) {
                                        j jVar6 = iVar.f8380r;
                                        double d210 = jVar6.f8390i;
                                        z12 = true;
                                        long j13 = j4 / 2;
                                        b4.d dVarC4 = jVar6.c(iVar.f8371b, iVar.f8370a, j13);
                                        j jVar7 = iVar.f8380r;
                                        jVar7.f8390i = iVar.f8381s;
                                        iVar.f8381s = Float.MAX_VALUE;
                                        b4.d dVarC5 = jVar7.c(dVarC4.f2545b, dVarC4.f2546c, j13);
                                        iVar.f8371b = dVarC5.f2545b;
                                        iVar.f8370a = dVarC5.f2546c;
                                        f10 = Float.MAX_VALUE;
                                        f2 = 0.0f;
                                    } else {
                                        z12 = true;
                                        f2 = 0.0f;
                                        f10 = Float.MAX_VALUE;
                                        b4.d dVarC6 = iVar.f8380r.c(iVar.f8371b, iVar.f8370a, j4);
                                        iVar.f8371b = dVarC6.f2545b;
                                        iVar.f8370a = dVarC6.f2546c;
                                    }
                                    float fMax3 = Math.max(iVar.f8371b, iVar.f8375g);
                                    iVar.f8371b = fMax3;
                                    float fMin3 = Math.min(fMax3, f10);
                                    iVar.f8371b = fMin3;
                                    f11 = iVar.f8370a;
                                    jVar = iVar.f8380r;
                                    jVar.getClass();
                                    if (Math.abs(f11) < jVar.f8386e || Math.abs(fMin3 - ((float) jVar.f8390i)) >= jVar.d) {
                                        z13 = false;
                                    } else {
                                        iVar.f8371b = (float) iVar.f8380r.f8390i;
                                        iVar.f8370a = f2;
                                        z13 = z12;
                                    }
                                }
                                float fMin4 = Math.min(gVar2.f8371b, Float.MAX_VALUE);
                                gVar2.f8371b = fMin4;
                                float fMax4 = Math.max(fMin4, gVar2.f8375g);
                                gVar2.f8371b = fMax4;
                                gVar2.b(fMax4);
                                if (z13) {
                                    gVar2.a(false);
                                }
                            }
                        }
                    }
                    i7++;
                    z16 = false;
                }
                break;
            default:
                y8.c cVar5 = (y8.c) ((t8.a) this.f100b).f9424b;
                cVar5.getClass();
                long jUptimeMillis4 = SystemClock.uptimeMillis();
                y3.a aVar3 = (y3.a) cVar5.f10811b;
                aVar3.getClass();
                long jUptimeMillis5 = SystemClock.uptimeMillis();
                int i10 = 0;
                while (true) {
                    ArrayList arrayList2 = aVar3.f10747b;
                    if (i10 >= arrayList2.size()) {
                        if (aVar3.f10749e) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                if (arrayList2.get(size2) == null) {
                                    arrayList2.remove(size2);
                                }
                            }
                            aVar3.f10749e = false;
                        }
                        if (arrayList2.size() > 0) {
                            if (aVar3.d == null) {
                                aVar3.d = new t8.a(aVar3.f10748c, (byte) 0);
                            }
                            t8.a aVar4 = aVar3.d;
                            ((Choreographer) aVar4.f9425c).postFrameCallback((a) aVar4.d);
                            return;
                        }
                        return;
                    }
                    y3.g gVar3 = (y3.g) arrayList2.get(i10);
                    if (gVar3 == null) {
                        jUptimeMillis5 = jUptimeMillis5;
                    } else {
                        l lVar2 = aVar3.f10746a;
                        Long l4 = (Long) lVar2.getOrDefault(gVar3, null);
                        if (l4 == null) {
                            j6 = gVar3.f10772k;
                            if (j6 == 0) {
                                gVar3.f10772k = jUptimeMillis4;
                                gVar3.i(gVar3.d);
                                jUptimeMillis5 = jUptimeMillis5;
                            } else {
                                j7 = jUptimeMillis4 - j6;
                                hVar = (y3.h) gVar3;
                                hVar.f10776o += j7;
                                f13 = hVar.f10778y.f10790m;
                                if (f13 > 0.0f) {
                                    f16 = j7;
                                    hVar.j(hVar.d);
                                    hVar.f10766c = hVar.f10766c;
                                    j10 = j7;
                                    z14 = true;
                                    if (f16 < f13) {
                                        y3.i iVar3 = hVar.f10778y;
                                        float f17 = iVar3.f10788k;
                                        float fC = okio.a.c(iVar3.f10789l, f17, f16 / f13, f17);
                                        iVar3.f10788k = fC;
                                        iVar3.f10780a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fC), 2.0d));
                                        iVar3.f10782c = false;
                                        hVar.f10778y.f10790m = f13 - f16;
                                    } else {
                                        y3.i iVar4 = hVar.f10778y;
                                        float f18 = iVar4.f10789l;
                                        iVar4.f10788k = f18;
                                        iVar4.f10780a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f18), 2.0d));
                                        iVar4.f10782c = false;
                                        hVar.f10778y.f10790m = 0.0f;
                                    }
                                } else {
                                    j10 = j7;
                                    z14 = true;
                                }
                                gVar3.f10772k = jUptimeMillis4;
                                if (hVar.A) {
                                    f15 = hVar.f10779z;
                                    if (f15 != Float.MAX_VALUE) {
                                        hVar.f10778y.f10787i = f15;
                                        hVar.f10779z = Float.MAX_VALUE;
                                    }
                                    hVar.d = (float) hVar.f10778y.f10787i;
                                    hVar.f10766c = 0.0f;
                                    hVar.A = false;
                                } else {
                                    if (hVar.f10779z != Float.MAX_VALUE) {
                                        y3.i iVar5 = hVar.f10778y;
                                        double d30 = iVar5.f10787i;
                                        long j14 = j10 / 2;
                                        b4.d dVarC7 = iVar5.c(hVar.d, hVar.f10766c, j14);
                                        y3.i iVar6 = hVar.f10778y;
                                        iVar6.f10787i = hVar.f10779z;
                                        hVar.f10779z = Float.MAX_VALUE;
                                        b4.d dVarC8 = iVar6.c(dVarC7.f2545b, dVarC7.f2546c, j14);
                                        hVar.d = dVarC8.f2545b;
                                        hVar.f10766c = dVarC8.f2546c;
                                    } else {
                                        b4.d dVarC9 = hVar.f10778y.c(hVar.d, hVar.f10766c, j10);
                                        hVar.d = dVarC9.f2545b;
                                        hVar.f10766c = dVarC9.f2546c;
                                    }
                                    float fMax5 = Math.max(hVar.d, hVar.j);
                                    hVar.d = fMax5;
                                    float fMin5 = Math.min(fMax5, hVar.f10771i);
                                    hVar.d = fMin5;
                                    f14 = hVar.f10766c;
                                    iVar2 = hVar.f10778y;
                                    iVar2.getClass();
                                    if (Math.abs(f14) < iVar2.f10783e) {
                                    }
                                    z15 = false;
                                    float fMin6 = Math.min(gVar3.d, gVar3.f10771i);
                                    gVar3.d = fMin6;
                                    float fMax6 = Math.max(fMin6, gVar3.j);
                                    gVar3.d = fMax6;
                                    gVar3.i(fMax6);
                                    gVar3.f10764a.getClass();
                                    if (gVar3.f10776o >= (hVar.f10778y.f10789l * 1000.0f) + 50.0f) {
                                        gVar3.e();
                                    }
                                    if (z15) {
                                        gVar3.d(false);
                                    }
                                }
                                z15 = z14;
                                float fMin7 = Math.min(gVar3.d, gVar3.f10771i);
                                gVar3.d = fMin7;
                                float fMax7 = Math.max(fMin7, gVar3.j);
                                gVar3.d = fMax7;
                                gVar3.i(fMax7);
                                gVar3.f10764a.getClass();
                                if (gVar3.f10776o >= (hVar.f10778y.f10789l * 1000.0f) + 50.0f) {
                                    gVar3.e();
                                }
                                if (z15) {
                                    gVar3.d(false);
                                }
                            }
                        } else if (l4.longValue() < jUptimeMillis5) {
                            lVar2.remove(gVar3);
                            j6 = gVar3.f10772k;
                            if (j6 == 0) {
                                gVar3.f10772k = jUptimeMillis4;
                                gVar3.i(gVar3.d);
                                jUptimeMillis5 = jUptimeMillis5;
                            } else {
                                j7 = jUptimeMillis4 - j6;
                                hVar = (y3.h) gVar3;
                                hVar.f10776o += j7;
                                f13 = hVar.f10778y.f10790m;
                                if (f13 > 0.0f) {
                                    f16 = j7;
                                    hVar.j(hVar.d);
                                    hVar.f10766c = hVar.f10766c;
                                    j10 = j7;
                                    z14 = true;
                                    if (f16 < f13) {
                                        y3.i iVar7 = hVar.f10778y;
                                        float f19 = iVar7.f10788k;
                                        float fC2 = okio.a.c(iVar7.f10789l, f19, f16 / f13, f19);
                                        iVar7.f10788k = fC2;
                                        iVar7.f10780a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) fC2), 2.0d));
                                        iVar7.f10782c = false;
                                        hVar.f10778y.f10790m = f13 - f16;
                                    } else {
                                        y3.i iVar8 = hVar.f10778y;
                                        float f110 = iVar8.f10789l;
                                        iVar8.f10788k = f110;
                                        iVar8.f10780a = Math.sqrt((float) Math.pow(6.283185307179586d / ((double) f110), 2.0d));
                                        iVar8.f10782c = false;
                                        hVar.f10778y.f10790m = 0.0f;
                                    }
                                } else {
                                    j10 = j7;
                                    z14 = true;
                                }
                                gVar3.f10772k = jUptimeMillis4;
                                if (hVar.A) {
                                    f15 = hVar.f10779z;
                                    if (f15 != Float.MAX_VALUE) {
                                        hVar.f10778y.f10787i = f15;
                                        hVar.f10779z = Float.MAX_VALUE;
                                    }
                                    hVar.d = (float) hVar.f10778y.f10787i;
                                    hVar.f10766c = 0.0f;
                                    hVar.A = false;
                                } else {
                                    if (hVar.f10779z != Float.MAX_VALUE) {
                                        y3.i iVar9 = hVar.f10778y;
                                        double d31 = iVar9.f10787i;
                                        long j15 = j10 / 2;
                                        b4.d dVarC10 = iVar9.c(hVar.d, hVar.f10766c, j15);
                                        y3.i iVar10 = hVar.f10778y;
                                        iVar10.f10787i = hVar.f10779z;
                                        hVar.f10779z = Float.MAX_VALUE;
                                        b4.d dVarC11 = iVar10.c(dVarC10.f2545b, dVarC10.f2546c, j15);
                                        hVar.d = dVarC11.f2545b;
                                        hVar.f10766c = dVarC11.f2546c;
                                    } else {
                                        b4.d dVarC12 = hVar.f10778y.c(hVar.d, hVar.f10766c, j10);
                                        hVar.d = dVarC12.f2545b;
                                        hVar.f10766c = dVarC12.f2546c;
                                    }
                                    float fMax8 = Math.max(hVar.d, hVar.j);
                                    hVar.d = fMax8;
                                    float fMin8 = Math.min(fMax8, hVar.f10771i);
                                    hVar.d = fMin8;
                                    f14 = hVar.f10766c;
                                    iVar2 = hVar.f10778y;
                                    iVar2.getClass();
                                    if (Math.abs(f14) < iVar2.f10783e || Math.abs(fMin8 - ((float) iVar2.f10787i)) >= iVar2.d) {
                                        z15 = false;
                                    } else {
                                        hVar.d = (float) hVar.f10778y.f10787i;
                                        hVar.f10766c = 0.0f;
                                    }
                                    float fMin9 = Math.min(gVar3.d, gVar3.f10771i);
                                    gVar3.d = fMin9;
                                    float fMax9 = Math.max(fMin9, gVar3.j);
                                    gVar3.d = fMax9;
                                    gVar3.i(fMax9);
                                    gVar3.f10764a.getClass();
                                    if (gVar3.f10776o >= (hVar.f10778y.f10789l * 1000.0f) + 50.0f) {
                                        gVar3.e();
                                    }
                                    if (z15) {
                                        gVar3.d(false);
                                    }
                                }
                                z15 = z14;
                                float fMin10 = Math.min(gVar3.d, gVar3.f10771i);
                                gVar3.d = fMin10;
                                float fMax10 = Math.max(fMin10, gVar3.j);
                                gVar3.d = fMax10;
                                gVar3.i(fMax10);
                                gVar3.f10764a.getClass();
                                if (gVar3.f10776o >= (hVar.f10778y.f10789l * 1000.0f) + 50.0f) {
                                    gVar3.e();
                                }
                                if (z15) {
                                    gVar3.d(false);
                                }
                            }
                        } else {
                            jUptimeMillis5 = jUptimeMillis5;
                        }
                    }
                    i10++;
                    jUptimeMillis5 = jUptimeMillis5;
                }
                break;
        }
    }
}
