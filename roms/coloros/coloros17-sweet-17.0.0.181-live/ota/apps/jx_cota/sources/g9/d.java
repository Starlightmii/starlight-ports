package g9;

import android.view.Choreographer;
import androidx.emoji2.text.t;
import com.bumptech.glide.manager.n;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6088b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f6087a = i7;
        this.f6088b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z10;
        b bVar;
        float f2;
        switch (this.f6087a) {
            case 0:
                n nVar = (n) this.f6088b;
                int i7 = 0;
                nVar.f2987a = false;
                g gVar = (g) nVar.d;
                if (gVar != null) {
                    e9.b bVar2 = gVar.f6101g;
                    float f10 = z7.d.f11086c;
                    for (e9.a aVar = (e9.a) bVar2.f5631c; aVar != null; aVar = aVar.f5616g) {
                        aVar.f5627s = false;
                    }
                    for (f9.a aVar2 = (f9.a) bVar2.d; aVar2 != null; aVar2 = aVar2.f5767b) {
                        aVar2.f5769e = false;
                    }
                    e9.a aVar3 = (e9.a) bVar2.f5631c;
                    while (aVar3 != null) {
                        if (!aVar3.f5627s && aVar3.f5618i && aVar3.f5624p != 0) {
                            float f11 = aVar3.f5622n;
                            b4.d dVar = aVar3.f5615f;
                            dVar.b(f11);
                            dVar.b(f10);
                            b4.d dVar2 = aVar3.f5614e;
                            dVar2.a(dVar);
                            float f12 = 1.0f;
                            dVar2.b(1.0f / ((aVar3.f5623o * f10) + 1.0f));
                            t tVar = aVar3.f5617h;
                            while (true) {
                                b4.d dVar3 = aVar3.f5613c;
                                if (tVar != null) {
                                    f9.a aVar4 = (f9.a) tVar.f1414c;
                                    if (aVar4.f5769e) {
                                        f2 = f12;
                                    } else {
                                        aVar4.f5769e = true;
                                        e9.a aVar5 = (e9.a) tVar.f1413b;
                                        if (aVar5.f5627s || !aVar5.f5618i) {
                                            f2 = f12;
                                        } else {
                                            float f13 = aVar3.f5622n;
                                            aVar4.f5774k = f13;
                                            float f14 = aVar4.f5770f * 6.2831855f;
                                            float f15 = aVar3.f5621m;
                                            f2 = f12;
                                            float f16 = 2.0f * f15 * aVar4.f5771g * f14;
                                            float f17 = f14 * f14 * f15 * f10;
                                            float f18 = f16 + f17;
                                            if (f18 > 1.1920929E-7f) {
                                                aVar4.j = f18 * f10;
                                            }
                                            float f19 = aVar4.j;
                                            if (f19 != 0.0f) {
                                                aVar4.j = f2 / f19;
                                            }
                                            float f20 = aVar4.j;
                                            aVar4.f5772h = f17 * f20;
                                            q8.b bVar3 = aVar4.f5782s;
                                            b4.d dVar4 = (b4.d) bVar3.f8473b;
                                            float f21 = f13 + f20;
                                            dVar4.f2545b = f21;
                                            b4.d dVar5 = (b4.d) bVar3.f8474c;
                                            dVar5.f2546c = f21;
                                            float f22 = dVar5.f2545b;
                                            float f23 = dVar4.f2546c;
                                            float f24 = (f21 * f21) - (f22 * f23);
                                            if (f24 != 0.0f) {
                                                f24 = f2 / f24;
                                            }
                                            float f25 = f24;
                                            float f26 = f21 * f25;
                                            dVar4.f2545b = f26;
                                            float f27 = -f25;
                                            dVar5.f2545b = f22 * f27;
                                            dVar4.f2546c = f27 * f23;
                                            dVar5.f2546c = f26;
                                            b4.d dVar6 = aVar4.f5778o;
                                            dVar6.f2545b = dVar3.f2545b;
                                            dVar6.f2546c = dVar3.f2546c;
                                            dVar6.d(aVar4.f5777n);
                                            dVar6.d(aVar4.f5779p);
                                            dVar6.b(aVar4.f5772h);
                                            float f28 = dVar2.f2545b;
                                            float f29 = aVar4.f5774k;
                                            b4.d dVar7 = aVar4.f5780q;
                                            dVar2.f2545b = (dVar7.f2545b * f29) + f28;
                                            dVar2.f2546c = (f29 * dVar7.f2546c) + dVar2.f2546c;
                                            for (int i10 = i7; i10 < 4; i10++) {
                                                f9.a aVar6 = (f9.a) tVar.f1414c;
                                                b4.d dVar8 = aVar6.f5781r;
                                                b4.d dVar9 = aVar6.f5780q;
                                                dVar8.getClass();
                                                dVar8.f2545b = dVar9.f2545b;
                                                dVar8.f2546c = dVar9.f2546c;
                                                dVar8.b(aVar6.j);
                                                dVar8.a(aVar6.f5778o);
                                                dVar8.a(dVar2);
                                                float f30 = -dVar8.f2545b;
                                                dVar8.f2545b = f30;
                                                float f31 = -dVar8.f2546c;
                                                dVar8.f2546c = f31;
                                                q8.b bVar4 = aVar6.f5782s;
                                                b4.d dVar10 = (b4.d) bVar4.f8473b;
                                                float f32 = dVar10.f2545b * f30;
                                                b4.d dVar11 = (b4.d) bVar4.f8474c;
                                                float f33 = (dVar11.f2545b * f31) + f32;
                                                dVar8.f2545b = f33;
                                                dVar8.f2546c = (dVar11.f2546c * f31) + (dVar10.f2546c * f33);
                                                dVar9.a(dVar8);
                                                dVar8.b(aVar6.f5774k);
                                                dVar2.a(dVar8);
                                            }
                                        }
                                    }
                                    tVar = (t) tVar.f1415e;
                                    f12 = f2;
                                    i7 = 0;
                                } else {
                                    float f34 = (dVar2.f2545b * f10) + dVar3.f2545b;
                                    dVar3.f2545b = f34;
                                    float f35 = (dVar2.f2546c * f10) + dVar3.f2546c;
                                    dVar3.f2546c = f35;
                                    b4.d dVar12 = aVar3.f5612b;
                                    float f36 = f34 - dVar12.f2545b;
                                    float f37 = f35 - dVar12.f2546c;
                                    b4.d dVar13 = aVar3.f5611a;
                                    dVar13.f2545b = f36;
                                    dVar13.f2546c = f37;
                                    aVar3.f5627s = true;
                                    dVar.f2545b = 0.0f;
                                    dVar.f2546c = 0.0f;
                                }
                            }
                        }
                        aVar3 = aVar3.f5616g;
                        i7 = 0;
                    }
                    l.c cVar = gVar.f6096a;
                    Iterator it = cVar.iterator();
                    while (true) {
                        l.g gVar2 = (l.g) it;
                        if (gVar2.hasNext()) {
                            c cVar2 = (c) gVar2.next();
                            if (cVar2 != null) {
                                cVar2.b();
                                g.b(cVar2);
                                HashMap map = gVar.f6099e;
                                if (map != null && (bVar = (b) map.get(cVar2)) != null) {
                                    bVar.onAnimationUpdate(cVar2);
                                }
                                if (!((e) cVar2).f6092n) {
                                    cVar2.c();
                                }
                            }
                        } else if (!cVar.isEmpty()) {
                            n nVar2 = gVar.f6100f;
                            if (!nVar2.f2987a && ((g) nVar2.d) != null) {
                                ((Choreographer) nVar2.f2988b).postFrameCallback((d) nVar2.f2989c);
                                nVar2.f2987a = true;
                                break;
                            }
                        } else if (gVar.f6098c) {
                            n nVar3 = gVar.f6100f;
                            if (nVar3.f2987a) {
                                ((Choreographer) nVar3.f2988b).removeFrameCallback((d) nVar3.f2989c);
                                z10 = false;
                                nVar3.f2987a = false;
                            } else {
                                z10 = false;
                            }
                            gVar.f6098c = z10;
                            break;
                        }
                    }
                }
                break;
            default:
                ((Runnable) this.f6088b).run();
                break;
        }
    }
}
