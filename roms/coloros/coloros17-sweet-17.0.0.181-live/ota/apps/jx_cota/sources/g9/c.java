package g9;

import androidx.emoji2.text.t;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6081c;
    public f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f6082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f6083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f6084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e9.a f6085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f9.b f6086i;
    public f9.a j;

    public final f9.a a(f9.b bVar, e9.a aVar) {
        if (bVar == null || aVar == null) {
            return null;
        }
        b4.d dVar = bVar.f5785c;
        b4.d dVar2 = aVar.f5613c;
        dVar.f2545b = dVar2.f2545b;
        dVar.f2546c = dVar2.f2546c;
        e9.b bVar2 = this.f6083f.f6101g;
        f9.a aVar2 = new f9.a((b4.d) bVar2.f5632e, bVar);
        aVar2.f5766a = null;
        f9.a aVar3 = (f9.a) bVar2.d;
        aVar2.f5767b = aVar3;
        if (aVar3 != null) {
            aVar3.f5766a = aVar2;
        }
        bVar2.d = aVar2;
        bVar2.f5630b++;
        t tVar = aVar2.f5768c;
        tVar.f1414c = aVar2;
        e9.a aVar4 = aVar2.f5776m;
        tVar.f1413b = aVar4;
        tVar.d = null;
        e9.a aVar5 = aVar2.f5775l;
        t tVar2 = aVar5.f5617h;
        tVar.f1415e = tVar2;
        if (tVar2 != null) {
            tVar2.d = tVar;
        }
        aVar5.f5617h = tVar;
        t tVar3 = aVar2.d;
        tVar3.f1414c = aVar2;
        tVar3.f1413b = aVar5;
        tVar3.d = null;
        t tVar4 = aVar4.f5617h;
        tVar3.f1415e = tVar4;
        if (tVar4 != null) {
            tVar4.d = tVar3;
        }
        aVar4.f5617h = tVar3;
        return aVar2;
    }

    public final void b() {
        h hVar = this.f6084g;
        e9.a aVar = this.f6085h;
        b4.d dVar = aVar.f5611a;
        float f2 = dVar.f2545b;
        b4.d dVar2 = aVar.d;
        float f10 = f2 - dVar2.f2545b;
        float f11 = z7.d.d;
        float f12 = (dVar.f2546c - dVar2.f2546c) * f11;
        b4.d dVar3 = hVar.f6108g;
        dVar3.f2545b = f10 * f11;
        dVar3.f2546c = f12;
    }

    public abstract boolean c();

    public final void d() {
        String str;
        e9.a aVarA;
        g gVar = this.f6083f;
        if (gVar != null && this.f6085h == null) {
            Iterator it = gVar.f6097b.iterator();
            while (true) {
                l.g gVar2 = (l.g) it;
                if (!gVar2.hasNext()) {
                    break;
                } else {
                    h hVar = ((c) gVar2.next()).f6084g;
                }
            }
            h hVar2 = new h();
            hVar2.f6103a = 0.0f;
            hVar2.f6104b = 0.0f;
            this.f6084g = hVar2;
            g gVar3 = this.f6083f;
            int i7 = this.d != null ? 0 : 1;
            Iterator it2 = gVar3.f6097b.iterator();
            while (true) {
                l.g gVar4 = (l.g) it2;
                if (!gVar4.hasNext()) {
                    b4.d dVar = (b4.d) gVar3.f6101g.f5632e;
                    b4.d dVar2 = hVar2.d;
                    float f2 = dVar2.f2545b;
                    float f10 = z7.d.d;
                    float f11 = dVar2.f2546c / f10;
                    dVar.f2545b = f2 / f10;
                    dVar.f2546c = f11;
                    float f12 = hVar2.f6103a / f10;
                    float f13 = hVar2.f6104b / f10;
                    if (i7 == 1) {
                        str = "position";
                    } else if (i7 == 2) {
                        str = "scale";
                    } else if (i7 != 3) {
                        str = i7 != 4 ? "custom" : "alpha";
                    } else {
                        str = "rotation";
                    }
                    aVarA = gVar3.a(dVar, 1, i7, f12, f13, str);
                    b4.d dVar3 = aVarA.f5614e;
                    dVar3.f2545b = 0.0f;
                    dVar3.f2546c = 0.0f;
                    aVarA.f5618i = true;
                    break;
                }
                c cVar = (c) gVar4.next();
                h hVar3 = cVar.f6084g;
                if (hVar3 != null && hVar3 == hVar2 && (aVarA = cVar.f6085h) != null && aVarA.f5625q == i7) {
                    break;
                }
            }
            this.f6085h = aVarA;
            e eVar = (e) this;
            f9.b bVar = eVar.f6086i;
            if (bVar != null) {
                bVar.f5784b = eVar.f6085h;
            }
            e9.a aVar = eVar.f6085h;
            float f14 = bVar.d;
            aVar.getClass();
            f9.b bVar2 = eVar.f6090l;
            if (bVar2 != null) {
                e9.a aVarA2 = eVar.f6089k;
                if (aVarA2 == null) {
                    aVarA2 = eVar.f6083f.a(aVar.f5611a, aVar.f5624p, aVar.f5625q, aVar.j, aVar.f5619k, "SimulateTouch");
                } else {
                    aVarA2.a(aVar.j, aVar.f5619k);
                }
                b4.d dVar4 = eVar.f6085h.f5614e;
                if (aVarA2.f5624p != 0) {
                    b4.d dVar5 = aVarA2.f5614e;
                    dVar5.f2545b = dVar4.f2545b;
                    dVar5.f2546c = dVar4.f2546c;
                }
                aVarA2.f5618i = false;
                eVar.f6089k = aVarA2;
                bVar2.f5784b = aVarA2;
            }
        }
    }

    public final String toString() {
        return "BaseBehavior{type=0, mFirstProperty=" + this.d + ", mValueThreshold=" + this.f6079a + ", mTarget=null, mPropertyBody=" + this.f6085h + ", mActiveUIItem=" + this.f6084g + ", mSpring=" + this.j + ", mSpringDef=" + this.f6086i + ", mIsSpringApplied=" + this.f6080b + ", mIsStarted=" + this.f6081c + ", mHasCustomStartVelocity=false}@" + hashCode();
    }
}
