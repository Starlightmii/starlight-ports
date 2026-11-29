package p;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import q.n;
import q.o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public final n.c A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public b[] F0;
    public b[] G0;
    public int H0;
    public boolean I0;
    public boolean J0;
    public WeakReference K0;
    public WeakReference L0;
    public WeakReference M0;
    public WeakReference N0;
    public final HashSet O0;
    public final q.b P0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ArrayList f8064u0 = new ArrayList();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final t8.a f8065v0 = new t8.a(this);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final q.e f8066w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f8067x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public androidx.constraintlayout.widget.d f8068y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f8069z0;

    public f() {
        q.e eVar = new q.e();
        eVar.f8322b = true;
        eVar.f8323c = true;
        eVar.f8324e = new ArrayList();
        new ArrayList();
        eVar.f8325f = null;
        eVar.f8326g = new q.b();
        eVar.f8327h = new ArrayList();
        eVar.f8321a = this;
        eVar.d = this;
        this.f8066w0 = eVar;
        this.f8068y0 = null;
        this.f8069z0 = false;
        this.A0 = new n.c();
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = new b[4];
        this.G0 = new b[4];
        this.H0 = TarConstants.MAGIC_OFFSET;
        this.I0 = false;
        this.J0 = false;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.O0 = new HashSet();
        this.P0 = new q.b();
    }

    public static void W(e eVar, androidx.constraintlayout.widget.d dVar, q.b bVar) {
        int i7;
        int i10;
        if (dVar == null) {
            return;
        }
        if (eVar.f8036i0 == 8 || (eVar instanceof i) || (eVar instanceof a)) {
            bVar.f8314e = 0;
            bVar.f8315f = 0;
            return;
        }
        d[] dVarArr = eVar.U;
        bVar.f8311a = dVarArr[0];
        bVar.f8312b = dVarArr[1];
        bVar.f8313c = eVar.r();
        bVar.d = eVar.l();
        bVar.f8318i = false;
        bVar.j = 0;
        d dVar2 = bVar.f8311a;
        d dVar3 = d.f8019c;
        boolean z10 = dVar2 == dVar3;
        boolean z11 = bVar.f8312b == dVar3;
        boolean z12 = z10 && eVar.Y > 0.0f;
        boolean z13 = z11 && eVar.Y > 0.0f;
        d dVar4 = d.f8018b;
        d dVar5 = d.f8017a;
        if (z10 && eVar.u(0) && eVar.f8052r == 0 && !z12) {
            bVar.f8311a = dVar4;
            if (z11 && eVar.f8054s == 0) {
                bVar.f8311a = dVar5;
            }
            z10 = false;
        }
        if (z11 && eVar.u(1) && eVar.f8054s == 0 && !z13) {
            bVar.f8312b = dVar4;
            if (z10 && eVar.f8052r == 0) {
                bVar.f8312b = dVar5;
            }
            z11 = false;
        }
        if (eVar.B()) {
            bVar.f8311a = dVar5;
            z10 = false;
        }
        if (eVar.C()) {
            bVar.f8312b = dVar5;
            z11 = false;
        }
        int[] iArr = eVar.f8056t;
        if (z12) {
            if (iArr[0] == 4) {
                bVar.f8311a = dVar5;
            } else if (!z11) {
                if (bVar.f8312b == dVar5) {
                    i10 = bVar.d;
                } else {
                    bVar.f8311a = dVar4;
                    dVar.b(eVar, bVar);
                    i10 = bVar.f8315f;
                }
                bVar.f8311a = dVar5;
                bVar.f8313c = (int) (eVar.Y * i10);
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                bVar.f8312b = dVar5;
            } else if (!z10) {
                if (bVar.f8311a == dVar5) {
                    i7 = bVar.f8313c;
                } else {
                    bVar.f8312b = dVar4;
                    dVar.b(eVar, bVar);
                    i7 = bVar.f8314e;
                }
                bVar.f8312b = dVar5;
                if (eVar.Z == -1) {
                    bVar.d = (int) (i7 / eVar.Y);
                } else {
                    bVar.d = (int) (eVar.Y * i7);
                }
            }
        }
        dVar.b(eVar, bVar);
        eVar.P(bVar.f8314e);
        eVar.M(bVar.f8315f);
        eVar.E = bVar.f8317h;
        eVar.J(bVar.f8316g);
        bVar.j = 0;
    }

    @Override // p.e
    public final void D() {
        this.A0.t();
        this.B0 = 0;
        this.C0 = 0;
        this.f8064u0.clear();
        super.D();
    }

    @Override // p.e
    public final void G(t8.a aVar) {
        super.G(aVar);
        int size = this.f8064u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((e) this.f8064u0.get(i7)).G(aVar);
        }
    }

    @Override // p.e
    public final void Q(boolean z10, boolean z11) {
        super.Q(z10, z11);
        int size = this.f8064u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((e) this.f8064u0.get(i7)).Q(z10, z11);
        }
    }

    public final void S(e eVar, int i7) {
        if (i7 == 0) {
            int i10 = this.D0 + 1;
            b[] bVarArr = this.G0;
            if (i10 >= bVarArr.length) {
                this.G0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.G0;
            int i11 = this.D0;
            bVarArr2[i11] = new b(eVar, 0, this.f8069z0);
            this.D0 = i11 + 1;
            return;
        }
        if (i7 == 1) {
            int i12 = this.E0 + 1;
            b[] bVarArr3 = this.F0;
            if (i12 >= bVarArr3.length) {
                this.F0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.F0;
            int i13 = this.E0;
            bVarArr4[i13] = new b(eVar, 1, this.f8069z0);
            this.E0 = i13 + 1;
        }
    }

    public final void T(n.c cVar) {
        f fVar;
        n.c cVar2;
        boolean zX = X(64);
        b(cVar, zX);
        int size = this.f8064u0.size();
        boolean z10 = false;
        for (int i7 = 0; i7 < size; i7++) {
            e eVar = (e) this.f8064u0.get(i7);
            boolean[] zArr = eVar.T;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i10 = 0; i10 < size; i10++) {
                e eVar2 = (e) this.f8064u0.get(i10);
                if (eVar2 instanceof a) {
                    a aVar = (a) eVar2;
                    for (int i11 = 0; i11 < aVar.f8098v0; i11++) {
                        e eVar3 = aVar.f8097u0[i11];
                        if (aVar.f7991x0 || eVar3.c()) {
                            int i12 = aVar.f7990w0;
                            if (i12 == 0 || i12 == 1) {
                                eVar3.T[0] = true;
                            } else if (i12 == 2 || i12 == 3) {
                                eVar3.T[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.O0;
        hashSet.clear();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = (e) this.f8064u0.get(i13);
            eVar4.getClass();
            boolean z11 = eVar4 instanceof m;
            if (z11 || (eVar4 instanceof i)) {
                if (z11) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.b(cVar, zX);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                m mVar = (m) ((e) it.next());
                for (int i14 = 0; i14 < mVar.f8098v0; i14++) {
                    if (hashSet.contains(mVar.f8097u0[i14])) {
                        mVar.b(cVar, zX);
                        hashSet.remove(mVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).b(cVar, zX);
                }
                hashSet.clear();
            }
        }
        boolean z12 = n.c.f7177p;
        d dVar = d.f8018b;
        if (z12) {
            HashSet<e> hashSet2 = new HashSet();
            for (int i15 = 0; i15 < size; i15++) {
                e eVar5 = (e) this.f8064u0.get(i15);
                eVar5.getClass();
                if (!(eVar5 instanceof m) && !(eVar5 instanceof i)) {
                    hashSet2.add(eVar5);
                }
            }
            fVar = this;
            cVar2 = cVar;
            fVar.a(this, cVar2, hashSet2, this.U[0] == dVar ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                k.b(fVar, cVar2, eVar6);
                eVar6.b(cVar2, zX);
            }
        } else {
            fVar = this;
            cVar2 = cVar;
            for (int i16 = 0; i16 < size; i16++) {
                e eVar7 = (e) fVar.f8064u0.get(i16);
                if (eVar7 instanceof f) {
                    d[] dVarArr = eVar7.U;
                    d dVar2 = dVarArr[0];
                    d dVar3 = dVarArr[1];
                    d dVar4 = d.f8017a;
                    if (dVar2 == dVar) {
                        eVar7.N(dVar4);
                    }
                    if (dVar3 == dVar) {
                        eVar7.O(dVar4);
                    }
                    eVar7.b(cVar2, zX);
                    if (dVar2 == dVar) {
                        eVar7.N(dVar2);
                    }
                    if (dVar3 == dVar) {
                        eVar7.O(dVar3);
                    }
                } else {
                    k.b(fVar, cVar2, eVar7);
                    if (!(eVar7 instanceof m) && !(eVar7 instanceof i)) {
                        eVar7.b(cVar2, zX);
                    }
                }
            }
        }
        if (fVar.D0 > 0) {
            k.a(fVar, cVar2, null, 0);
        }
        if (fVar.E0 > 0) {
            k.a(fVar, cVar2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    public final boolean U(int i7, boolean z10) {
        boolean z11;
        d dVar;
        boolean z12;
        q.e eVar = this.f8066w0;
        f fVar = eVar.f8321a;
        boolean z13 = false;
        d dVarK = fVar.k(0);
        d dVarK2 = fVar.k(1);
        int iS = fVar.s();
        int iT = fVar.t();
        ArrayList arrayList = eVar.f8324e;
        d dVar2 = d.f8017a;
        if (z10 && (dVarK == (dVar = d.f8018b) || dVarK2 == dVar)) {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z12 = z10;
                    break;
                }
                Object obj = arrayList.get(i10);
                i10++;
                o oVar = (o) obj;
                if (oVar.f8354f == i7 && !oVar.k()) {
                    z12 = false;
                    break;
                }
            }
            if (i7 == 0) {
                if (z12 && dVarK == dVar) {
                    fVar.N(dVar2);
                    fVar.P(eVar.d(fVar, 0));
                    fVar.d.f8353e.d(fVar.r());
                }
            } else if (z12 && dVarK2 == dVar) {
                fVar.O(dVar2);
                fVar.M(eVar.d(fVar, 1));
                fVar.f8027e.f8353e.d(fVar.l());
            }
        }
        d dVar3 = d.d;
        if (i7 == 0) {
            d dVar4 = fVar.U[0];
            if (dVar4 == dVar2 || dVar4 == dVar3) {
                int iR = fVar.r() + iS;
                fVar.d.f8357i.d(iR);
                fVar.d.f8353e.d(iR - iS);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            d dVar5 = fVar.U[1];
            if (dVar5 == dVar2 || dVar5 == dVar3) {
                int iL = fVar.l() + iT;
                fVar.f8027e.f8357i.d(iL);
                fVar.f8027e.f8353e.d(iL - iT);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList.get(i11);
            i11++;
            o oVar2 = (o) obj2;
            if (oVar2.f8354f == i7 && (oVar2.f8351b != fVar || oVar2.f8355g)) {
                oVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList.get(i12);
            i12++;
            o oVar3 = (o) obj3;
            if (oVar3.f8354f == i7 && (z11 || oVar3.f8351b != fVar)) {
                if (!oVar3.f8356h.j || !oVar3.f8357i.j || (!(oVar3 instanceof q.c) && !oVar3.f8353e.j)) {
                    fVar.N(dVarK);
                    fVar.O(dVarK2);
                    return z13;
                }
            }
        }
        z13 = true;
        fVar.N(dVarK);
        fVar.O(dVarK2);
        return z13;
    }

    /* JADX WARN: Code duplicated, block: B:338:0x0604  */
    /* JADX WARN: Code duplicated, block: B:340:0x060d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0626  */
    /* JADX WARN: Code duplicated, block: B:348:0x062d  */
    /* JADX WARN: Code duplicated, block: B:354:0x0640  */
    /* JADX WARN: Code duplicated, block: B:360:0x0658  */
    /* JADX WARN: Code duplicated, block: B:363:0x065e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0666 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:368:0x0674  */
    /* JADX WARN: Code duplicated, block: B:374:0x0684  */
    /* JADX WARN: Code duplicated, block: B:378:0x068f  */
    /* JADX WARN: Code duplicated, block: B:381:0x069a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:383:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:386:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:390:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:393:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:395:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:399:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:404:0x06eb A[Catch: Exception -> 0x06f9, LOOP:12: B:403:0x06e9->B:404:0x06eb, LOOP_END, TryCatch #4 {Exception -> 0x06f9, blocks: (B:402:0x06e1, B:404:0x06eb, B:408:0x0703), top: B:544:0x06e1 }] */
    /* JADX WARN: Code duplicated, block: B:413:0x0710 A[Catch: Exception -> 0x0741, TRY_LEAVE, TryCatch #11 {Exception -> 0x0741, blocks: (B:411:0x070a, B:413:0x0710), top: B:558:0x070a }] */
    /* JADX WARN: Code duplicated, block: B:430:0x0743  */
    /* JADX WARN: Code duplicated, block: B:433:0x074b A[Catch: Exception -> 0x0733, TRY_ENTER, TryCatch #9 {Exception -> 0x0733, blocks: (B:419:0x072c, B:433:0x074b, B:435:0x0751, B:438:0x0771, B:440:0x0777, B:444:0x078f), top: B:554:0x072c }] */
    /* JADX WARN: Code duplicated, block: B:438:0x0771 A[Catch: Exception -> 0x0733, TRY_ENTER, TryCatch #9 {Exception -> 0x0733, blocks: (B:419:0x072c, B:433:0x074b, B:435:0x0751, B:438:0x0771, B:440:0x0777, B:444:0x078f), top: B:554:0x072c }] */
    /* JADX WARN: Code duplicated, block: B:450:0x079e A[Catch: Exception -> 0x07cb, TryCatch #1 {Exception -> 0x07cb, blocks: (B:431:0x0747, B:436:0x076d, B:448:0x079a, B:450:0x079e, B:452:0x07a4), top: B:538:0x0747 }] */
    /* JADX WARN: Code duplicated, block: B:466:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:476:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:478:0x0816  */
    /* JADX WARN: Code duplicated, block: B:480:0x082c  */
    /* JADX WARN: Code duplicated, block: B:482:0x0830  */
    /* JADX WARN: Code duplicated, block: B:485:0x083c  */
    /* JADX WARN: Code duplicated, block: B:487:0x0845 A[LOOP:15: B:486:0x0843->B:487:0x0845, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:491:0x0858 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:506:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:509:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:512:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:513:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:515:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:517:0x0905 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:520:0x090d  */
    /* JADX WARN: Code duplicated, block: B:523:0x091f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:527:0x0935 A[PHI: r15 r25
      0x0935: PHI (r15v10 ??) = (r15v9 ??), (r15v14 ??), (r15v14 ??), (r15v14 ??) binds: [B:514:0x08fb, B:522:0x091d, B:523:0x091f, B:525:0x0925] A[DONT_GENERATE, DONT_INLINE]
      0x0935: PHI (r25v6 boolean) = (r25v5 boolean), (r25v7 boolean), (r25v7 boolean), (r25v7 boolean) binds: [B:514:0x08fb, B:522:0x091d, B:523:0x091f, B:525:0x0925] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:529:0x093b  */
    /* JADX WARN: Code duplicated, block: B:533:0x094b  */
    /* JADX WARN: Code duplicated, block: B:558:0x070a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x06cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x093c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v70 */
    /* JADX WARN: Type inference failed for: r15v71 */
    /* JADX WARN: Type inference failed for: r15v72 */
    /* JADX WARN: Type inference failed for: r15v73 */
    /* JADX WARN: Type inference failed for: r15v79 */
    /* JADX WARN: Type inference failed for: r15v80 */
    /* JADX WARN: Type inference failed for: r15v81 */
    /* JADX WARN: Type inference failed for: r15v82 */
    /* JADX WARN: Type inference failed for: r15v83 */
    /* JADX WARN: Type inference failed for: r15v84 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r33v0, types: [p.e, p.f] */
    public final void V() {
        c cVar;
        int i7;
        n.c cVar2;
        d dVar;
        c cVar3;
        int i10;
        d dVar2;
        d dVar3;
        d dVar4;
        boolean z10;
        boolean z11;
        char c5;
        d[] dVarArr;
        boolean z12;
        int i11;
        int i12;
        boolean zX;
        boolean z13;
        int i13;
        ?? r15;
        boolean z14;
        int i14;
        d dVar5;
        boolean z15;
        boolean z16;
        ?? r16;
        boolean[] zArr;
        boolean[] zArr2;
        int i15;
        boolean z17;
        int iMax;
        boolean z18;
        int iMax2;
        ?? r11;
        ?? r17;
        int i16;
        ?? r18;
        boolean zX2;
        int size;
        int i17;
        boolean z19;
        e eVar;
        ?? r19;
        ?? r110;
        int i18;
        char c10;
        WeakReference weakReference;
        c cVar4;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        c cVar5;
        e eVar2;
        int i19;
        d dVar6;
        d dVar7;
        n nVar;
        n nVar2;
        int i20;
        int iR;
        int i21;
        int iL;
        int size2;
        int i22;
        int i23;
        n nVar3;
        int iB;
        n nVar4;
        n nVar5;
        int i24;
        c cVar6;
        this.f8022a0 = 0;
        this.f8024b0 = 0;
        this.I0 = false;
        this.J0 = false;
        int size3 = this.f8064u0.size();
        int iMax3 = Math.max(0, r());
        int iMax4 = Math.max(0, l());
        d[] dVarArr2 = this.U;
        d dVar8 = dVarArr2[1];
        d dVar9 = dVarArr2[0];
        int i25 = this.f8067x0;
        d dVar10 = d.f8019c;
        c cVar7 = this.K;
        c cVar8 = this.J;
        d dVar11 = d.f8017a;
        if (i25 == 0 && k.c(this.H0, 1)) {
            androidx.constraintlayout.widget.d dVar12 = this.f8068y0;
            d[] dVarArr3 = this.U;
            d dVar13 = dVarArr3[0];
            d dVar14 = dVarArr3[1];
            F();
            ArrayList arrayList = this.f8064u0;
            int size4 = arrayList.size();
            for (int i26 = 0; i26 < size4; i26++) {
                ((e) arrayList.get(i26)).F();
            }
            boolean z20 = this.f8069z0;
            if (dVar13 == dVar11) {
                K(0, r());
            } else {
                cVar8.l(0);
                this.f8022a0 = 0;
            }
            boolean z21 = false;
            int i27 = 0;
            boolean z22 = false;
            while (i27 < size4) {
                boolean z23 = z21;
                e eVar3 = (e) arrayList.get(i27);
                int i28 = i27;
                if (eVar3 instanceof i) {
                    i iVar = (i) eVar3;
                    cVar6 = cVar8;
                    if (iVar.f8095y0 == 1) {
                        int i29 = iVar.f8092v0;
                        if (i29 != -1) {
                            iVar.S(i29);
                        } else if (iVar.f8093w0 != -1 && B()) {
                            iVar.S(r() - iVar.f8093w0);
                        } else if (B()) {
                            iVar.S((int) ((iVar.f8091u0 * r()) + 0.5f));
                        }
                        z23 = true;
                    }
                } else {
                    cVar6 = cVar8;
                    if ((eVar3 instanceof a) && ((a) eVar3).W() == 0) {
                        z21 = z23;
                        z22 = true;
                    }
                    i27 = i28 + 1;
                    cVar8 = cVar6;
                }
                z21 = z23;
                i27 = i28 + 1;
                cVar8 = cVar6;
            }
            cVar = cVar8;
            if (z21) {
                for (int i30 = 0; i30 < size4; i30 = i24 + 1) {
                    e eVar4 = (e) arrayList.get(i30);
                    if (eVar4 instanceof i) {
                        i iVar2 = (i) eVar4;
                        i24 = i30;
                        if (iVar2.f8095y0 == 1) {
                            q.h.c(0, dVar12, iVar2, z20);
                        }
                    } else {
                        i24 = i30;
                    }
                }
            }
            q.h.c(0, dVar12, this, z20);
            if (z22) {
                for (int i31 = 0; i31 < size4; i31++) {
                    e eVar5 = (e) arrayList.get(i31);
                    if (eVar5 instanceof a) {
                        a aVar = (a) eVar5;
                        if (aVar.W() == 0 && aVar.V()) {
                            q.h.c(1, dVar12, aVar, z20);
                        }
                    }
                }
            }
            if (dVar14 == dVar11) {
                L(0, l());
            } else {
                cVar7.l(0);
                this.f8024b0 = 0;
            }
            int i32 = 0;
            boolean z24 = false;
            boolean z25 = false;
            while (i32 < size4) {
                e eVar6 = (e) arrayList.get(i32);
                int i33 = i32;
                if (eVar6 instanceof i) {
                    i iVar3 = (i) eVar6;
                    if (iVar3.f8095y0 == 0) {
                        int i34 = iVar3.f8092v0;
                        if (i34 != -1) {
                            iVar3.S(i34);
                        } else if (iVar3.f8093w0 != -1 && C()) {
                            iVar3.S(l() - iVar3.f8093w0);
                        } else if (C()) {
                            iVar3.S((int) ((iVar3.f8091u0 * l()) + 0.5f));
                        }
                        z24 = true;
                    }
                } else if ((eVar6 instanceof a) && ((a) eVar6).W() == 1) {
                    z25 = true;
                }
                i32 = i33 + 1;
            }
            if (z24) {
                for (int i35 = 0; i35 < size4; i35++) {
                    e eVar7 = (e) arrayList.get(i35);
                    if (eVar7 instanceof i) {
                        i iVar4 = (i) eVar7;
                        if (iVar4.f8095y0 == 0) {
                            q.h.i(1, dVar12, iVar4);
                        }
                    }
                }
            }
            q.h.i(0, dVar12, this);
            if (z25) {
                for (int i36 = 0; i36 < size4; i36++) {
                    e eVar8 = (e) arrayList.get(i36);
                    if (eVar8 instanceof a) {
                        a aVar2 = (a) eVar8;
                        if (aVar2.W() == 1 && aVar2.V()) {
                            q.h.i(1, dVar12, aVar2);
                        }
                    }
                }
            }
            for (int i37 = 0; i37 < size4; i37++) {
                e eVar9 = (e) arrayList.get(i37);
                if (eVar9.A() && q.h.a(eVar9)) {
                    W(eVar9, dVar12, q.h.f8339a);
                    if (!(eVar9 instanceof i)) {
                        q.h.c(0, dVar12, eVar9, z20);
                        q.h.i(0, dVar12, eVar9);
                    } else if (((i) eVar9).f8095y0 == 0) {
                        q.h.i(0, dVar12, eVar9);
                    } else {
                        q.h.c(0, dVar12, eVar9, z20);
                    }
                }
            }
            for (int i38 = 0; i38 < size3; i38++) {
                e eVar10 = (e) this.f8064u0.get(i38);
                if (eVar10.A() && !(eVar10 instanceof i) && !(eVar10 instanceof a) && !(eVar10 instanceof m) && !eVar10.G) {
                    d dVarK = eVar10.k(0);
                    d dVarK2 = eVar10.k(1);
                    if (dVarK != dVar10 || eVar10.f8052r == 1 || dVarK2 != dVar10 || eVar10.f8054s == 1) {
                        W(eVar10, this.f8068y0, new q.b());
                    }
                }
            }
        } else {
            iMax4 = iMax4;
            cVar = cVar8;
        }
        d dVar15 = d.f8018b;
        n.c cVar9 = this.A0;
        if (size3 <= 2 || !((dVar9 == dVar15 || dVar8 == dVar15) && k.c(this.H0, 1024))) {
            i7 = size3;
            cVar2 = cVar9;
            dVar = dVar8;
            cVar3 = cVar7;
            i10 = iMax3;
            dVar2 = dVar15;
            dVar3 = dVar9;
            dVar4 = dVar11;
        } else {
            androidx.constraintlayout.widget.d dVar16 = this.f8068y0;
            ArrayList arrayList2 = this.f8064u0;
            int size5 = arrayList2.size();
            int i39 = 0;
            while (true) {
                if (i39 < size5) {
                    e eVar11 = (e) arrayList2.get(i39);
                    d[] dVarArr4 = this.U;
                    d dVar17 = dVarArr4[0];
                    int i40 = i39;
                    d dVar18 = dVarArr4[1];
                    cVar3 = cVar7;
                    d[] dVarArr5 = eVar11.U;
                    i7 = size3;
                    if (q.h.h(dVar17, dVar18, dVarArr5[0], dVarArr5[1]) && !(eVar11 instanceof h)) {
                        i39 = i40 + 1;
                        cVar7 = cVar3;
                        size3 = i7;
                    } else {
                        i19 = iMax3;
                        dVar2 = dVar15;
                        cVar2 = cVar9;
                        dVar7 = dVar9;
                        dVar6 = dVar8;
                        dVar4 = dVar11;
                    }
                } else {
                    i7 = size3;
                    cVar3 = cVar7;
                    i19 = iMax3;
                    dVar6 = dVar8;
                    ArrayList arrayList3 = null;
                    int i41 = 0;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i41 < size5) {
                        int i42 = i41;
                        e eVar12 = (e) arrayList2.get(i41);
                        d dVar19 = dVar9;
                        d[] dVarArr6 = this.U;
                        d dVar20 = dVarArr6[0];
                        d dVar21 = dVar11;
                        d dVar22 = dVarArr6[1];
                        n.c cVar10 = cVar9;
                        d[] dVarArr7 = eVar12.U;
                        d dVar23 = dVar15;
                        if (!q.h.h(dVar20, dVar22, dVarArr7[0], dVarArr7[1])) {
                            W(eVar12, dVar16, this.P0);
                        }
                        boolean z26 = eVar12 instanceof i;
                        if (z26) {
                            i iVar5 = (i) eVar12;
                            if (iVar5.f8095y0 == 0) {
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(iVar5);
                            }
                            if (iVar5.f8095y0 == 1) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(iVar5);
                            }
                        }
                        if (eVar12 instanceof j) {
                            if (eVar12 instanceof a) {
                                a aVar3 = (a) eVar12;
                                if (aVar3.W() == 0) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(aVar3);
                                }
                                if (aVar3.W() == 1) {
                                    if (arrayList8 == null) {
                                        arrayList8 = new ArrayList();
                                    }
                                    arrayList8.add(aVar3);
                                }
                            } else {
                                j jVar = (j) eVar12;
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(jVar);
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(jVar);
                            }
                        }
                        if (eVar12.J.f8013f == null && eVar12.L.f8013f == null && !z26 && !(eVar12 instanceof a)) {
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(eVar12);
                        }
                        if (eVar12.K.f8013f == null && eVar12.M.f8013f == null && eVar12.N.f8013f == null && !z26 && !(eVar12 instanceof a)) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(eVar12);
                        }
                        i41 = i42 + 1;
                        dVar9 = dVar19;
                        cVar9 = cVar10;
                        dVar11 = dVar21;
                        dVar15 = dVar23;
                    }
                    d dVar24 = dVar15;
                    n.c cVar11 = cVar9;
                    dVar7 = dVar9;
                    d dVar25 = dVar11;
                    ArrayList arrayList9 = new ArrayList();
                    if (arrayList4 != null) {
                        int size6 = arrayList4.size();
                        int i43 = 0;
                        while (i43 < size6) {
                            Object obj = arrayList4.get(i43);
                            i43++;
                            q.h.b((i) obj, 0, arrayList9, null);
                        }
                    }
                    if (arrayList6 != null) {
                        int size7 = arrayList6.size();
                        int i44 = 0;
                        while (i44 < size7) {
                            Object obj2 = arrayList6.get(i44);
                            i44++;
                            j jVar2 = (j) obj2;
                            n nVarB = q.h.b(jVar2, 0, arrayList9, null);
                            jVar2.T(0, arrayList9, nVarB);
                            nVarB.a(arrayList9);
                        }
                    }
                    HashSet hashSet = j(2).f8009a;
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            q.h.b(((c) it.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = j(4).f8009a;
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            q.h.b(((c) it2.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = j(7).f8009a;
                    if (hashSet3 != null) {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            q.h.b(((c) it3.next()).d, 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        int size8 = arrayList5.size();
                        int i45 = 0;
                        while (i45 < size8) {
                            Object obj3 = arrayList5.get(i45);
                            i45++;
                            q.h.b((e) obj3, 0, arrayList9, null);
                        }
                    }
                    if (arrayList7 != null) {
                        int size9 = arrayList7.size();
                        int i46 = 0;
                        while (i46 < size9) {
                            Object obj4 = arrayList7.get(i46);
                            i46++;
                            q.h.b((i) obj4, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        int size10 = arrayList8.size();
                        int i47 = 0;
                        while (i47 < size10) {
                            Object obj5 = arrayList8.get(i47);
                            i47++;
                            j jVar3 = (j) obj5;
                            n nVarB2 = q.h.b(jVar3, 1, arrayList9, null);
                            jVar3.T(1, arrayList9, nVarB2);
                            nVarB2.a(arrayList9);
                        }
                    }
                    HashSet hashSet4 = j(3).f8009a;
                    if (hashSet4 != null) {
                        Iterator it4 = hashSet4.iterator();
                        while (it4.hasNext()) {
                            q.h.b(((c) it4.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = j(6).f8009a;
                    if (hashSet5 != null) {
                        Iterator it5 = hashSet5.iterator();
                        while (it5.hasNext()) {
                            q.h.b(((c) it5.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = j(5).f8009a;
                    if (hashSet6 != null) {
                        Iterator it6 = hashSet6.iterator();
                        while (it6.hasNext()) {
                            q.h.b(((c) it6.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = j(7).f8009a;
                    if (hashSet7 != null) {
                        Iterator it7 = hashSet7.iterator();
                        while (it7.hasNext()) {
                            q.h.b(((c) it7.next()).d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList3 != null) {
                        int size11 = arrayList3.size();
                        int i48 = 0;
                        while (i48 < size11) {
                            Object obj6 = arrayList3.get(i48);
                            i48++;
                            q.h.b((e) obj6, 1, arrayList9, null);
                        }
                    }
                    for (int i49 = 0; i49 < size5; i49++) {
                        e eVar13 = (e) arrayList2.get(i49);
                        d[] dVarArr8 = eVar13.U;
                        if (dVarArr8[0] == dVar10 && dVarArr8[1] == dVar10) {
                            int i50 = eVar13.f8055s0;
                            int size12 = arrayList9.size();
                            int i51 = 0;
                            while (true) {
                                if (i51 >= size12) {
                                    nVar4 = null;
                                    break;
                                }
                                nVar4 = (n) arrayList9.get(i51);
                                if (i50 == nVar4.f8347b) {
                                    break;
                                } else {
                                    i51++;
                                }
                            }
                            int i52 = eVar13.f8057t0;
                            int size13 = arrayList9.size();
                            int i53 = 0;
                            while (true) {
                                if (i53 >= size13) {
                                    nVar5 = null;
                                    break;
                                }
                                nVar5 = (n) arrayList9.get(i53);
                                if (i52 == nVar5.f8347b) {
                                    break;
                                } else {
                                    i53++;
                                }
                            }
                            if (nVar4 != null && nVar5 != null) {
                                nVar4.c(0, nVar5);
                                nVar5.f8348c = 2;
                                arrayList9.remove(nVar4);
                            }
                        }
                    }
                    if (arrayList9.size() > 1) {
                        dVar2 = dVar24;
                        if (this.U[0] == dVar2) {
                            int size14 = arrayList9.size();
                            int i54 = 0;
                            int i55 = 0;
                            nVar = null;
                            while (i55 < size14) {
                                Object obj7 = arrayList9.get(i55);
                                i55++;
                                n nVar6 = (n) obj7;
                                if (nVar6.f8348c != 1) {
                                    n.c cVar12 = cVar11;
                                    int iB2 = nVar6.b(cVar12, 0);
                                    if (iB2 > i54) {
                                        nVar = nVar6;
                                        i54 = iB2;
                                    }
                                    cVar11 = cVar12;
                                }
                            }
                            cVar2 = cVar11;
                            dVar4 = dVar25;
                            if (nVar != null) {
                                N(dVar4);
                                P(i54);
                            }
                            if (this.U[1] == dVar2) {
                                size2 = arrayList9.size();
                                i22 = 0;
                                i23 = 0;
                                nVar2 = null;
                                while (i23 < size2) {
                                    Object obj8 = arrayList9.get(i23);
                                    i23++;
                                    nVar3 = (n) obj8;
                                    if (nVar3.f8348c != 0 && (iB = nVar3.b(cVar2, 1)) > i22) {
                                        nVar2 = nVar3;
                                        i22 = iB;
                                    }
                                }
                                if (nVar2 != null) {
                                    O(dVar4);
                                    M(i22);
                                } else {
                                    nVar2 = null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar == null || nVar2 != null) {
                                dVar3 = dVar7;
                                if (dVar3 == dVar2) {
                                    i20 = i19;
                                    if (i20 < r() || i20 <= 0) {
                                        iR = r();
                                    } else {
                                        P(i20);
                                        this.I0 = true;
                                    }
                                    dVar = dVar6;
                                    if (dVar == dVar2) {
                                        i21 = iMax4;
                                        if (i21 < l() || i21 <= 0) {
                                            iL = l();
                                        } else {
                                            M(i21);
                                            this.J0 = true;
                                        }
                                        iMax4 = iL;
                                        i10 = iR;
                                        z10 = true;
                                    } else {
                                        i21 = iMax4;
                                    }
                                    iL = i21;
                                    iMax4 = iL;
                                    i10 = iR;
                                    z10 = true;
                                } else {
                                    i20 = i19;
                                }
                                iR = i20;
                                dVar = dVar6;
                                if (dVar == dVar2) {
                                    i21 = iMax4;
                                    if (i21 < l()) {
                                    }
                                    iL = l();
                                    iMax4 = iL;
                                    i10 = iR;
                                    z10 = true;
                                } else {
                                    i21 = iMax4;
                                }
                                iL = i21;
                                iMax4 = iL;
                                i10 = iR;
                                z10 = true;
                            }
                            if (!X(64) || X(128)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            cVar2.getClass();
                            cVar2.f7184g = false;
                            if (this.H0 == 0 && z11) {
                                c5 = 1;
                                cVar2.f7184g = true;
                            } else {
                                c5 = 1;
                            }
                            ArrayList arrayList10 = this.f8064u0;
                            dVarArr = this.U;
                            if (dVarArr[0] != dVar2 || dVarArr[c5] == dVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            this.D0 = 0;
                            this.E0 = 0;
                            i11 = i7;
                            for (i12 = 0; i12 < i11; i12++) {
                                eVar2 = (e) this.f8064u0.get(i12);
                                if (eVar2 instanceof f) {
                                    ((f) eVar2).V();
                                }
                            }
                            zX = X(64);
                            z13 = z10;
                            i13 = 0;
                            r15 = 1;
                            while (r15 != 0) {
                                i14 = i13 + 1;
                                try {
                                    cVar2.t();
                                    dVar5 = dVar4;
                                    try {
                                        this.D0 = 0;
                                        this.E0 = 0;
                                        h(cVar2);
                                        for (i18 = 0; i18 < i11; i18++) {
                                            ((e) this.f8064u0.get(i18)).h(cVar2);
                                        }
                                        T(cVar2);
                                        try {
                                            weakReference = this.K0;
                                            if (weakReference != null) {
                                                try {
                                                    if (weakReference.get() != null) {
                                                        c cVar13 = (c) this.K0.get();
                                                        cVar4 = cVar3;
                                                        try {
                                                            n.g gVarK = cVar2.k(cVar4);
                                                            cVar3 = cVar4;
                                                            try {
                                                                n.c cVar14 = this.A0;
                                                                z15 = z12;
                                                                z16 = z13;
                                                                try {
                                                                    cVar14.f(cVar14.k(cVar13), gVarK, 0, 5);
                                                                    this.K0 = null;
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    r110 = 1;
                                                                    r19 = r110;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    r16 = r19;
                                                                    zArr = k.f8099a;
                                                                    if (r16 != 0) {
                                                                        zArr[2] = false;
                                                                        zX2 = X(64);
                                                                        R(cVar2, zX2);
                                                                        size = this.f8064u0.size();
                                                                        i17 = 0;
                                                                        z19 = false;
                                                                        while (i17 < size) {
                                                                            boolean[] zArr3 = zArr;
                                                                            eVar = (e) this.f8064u0.get(i17);
                                                                            eVar.R(cVar2, zX2);
                                                                            int i56 = i17;
                                                                            boolean z27 = zX2;
                                                                            if (eVar.f8033h == -1) {
                                                                                z19 = true;
                                                                            } else {
                                                                                z19 = true;
                                                                            }
                                                                            i17 = i56 + 1;
                                                                            zArr = zArr3;
                                                                            zX2 = z27;
                                                                            z19 = z19;
                                                                        }
                                                                        zArr2 = zArr;
                                                                        z17 = z19;
                                                                    } else {
                                                                        zArr2 = zArr;
                                                                        R(cVar2, zX);
                                                                        for (i15 = 0; i15 < i11; i15++) {
                                                                            ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                                                        }
                                                                        z17 = false;
                                                                    }
                                                                    if (!z15) {
                                                                    }
                                                                    iMax = Math.max(this.d0, r());
                                                                    z18 = z17;
                                                                    if (iMax > r()) {
                                                                        P(iMax);
                                                                        this.U[0] = dVar5;
                                                                        z18 = true;
                                                                        z16 = true;
                                                                    }
                                                                    iMax2 = Math.max(this.f8028e0, l());
                                                                    if (iMax2 > l()) {
                                                                        M(iMax2);
                                                                        r11 = 1;
                                                                        this.U[1] = dVar5;
                                                                        r17 = 1;
                                                                        z16 = true;
                                                                    } else {
                                                                        r11 = 1;
                                                                    }
                                                                    if (z16) {
                                                                        r17 = z18;
                                                                        z13 = z16;
                                                                        i16 = 8;
                                                                        r18 = r17;
                                                                    } else {
                                                                        r17 = z18;
                                                                        if (this.U[0] == dVar2) {
                                                                            r17 = r17;
                                                                            if (r() > i10) {
                                                                                this.I0 = r11;
                                                                                this.U[0] = dVar5;
                                                                                P(i10);
                                                                                ?? r111 = r11;
                                                                                z16 = r111 == true ? 1 : 0;
                                                                                r17 = r111;
                                                                            }
                                                                        }
                                                                        r17 = r17;
                                                                        r17 = r17;
                                                                        if (this.U[r11] == dVar2) {
                                                                            r17 = z18;
                                                                            z13 = z16;
                                                                            i16 = 8;
                                                                            r18 = r17;
                                                                        } else {
                                                                            r17 = z18;
                                                                            z13 = z16;
                                                                            i16 = 8;
                                                                            r18 = r17;
                                                                        }
                                                                    }
                                                                    if (i14 > i16) {
                                                                        r18 = 0;
                                                                    }
                                                                    i13 = i14;
                                                                    z12 = z15;
                                                                    dVar4 = dVar5;
                                                                    r15 = r18;
                                                                }
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                z15 = z12;
                                                                z16 = z13;
                                                                r110 = 1;
                                                                r19 = r110;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                r16 = r19;
                                                                zArr = k.f8099a;
                                                                if (r16 != 0) {
                                                                    zArr[2] = false;
                                                                    zX2 = X(64);
                                                                    R(cVar2, zX2);
                                                                    size = this.f8064u0.size();
                                                                    i17 = 0;
                                                                    z19 = false;
                                                                    while (i17 < size) {
                                                                        boolean[] zArr4 = zArr;
                                                                        eVar = (e) this.f8064u0.get(i17);
                                                                        eVar.R(cVar2, zX2);
                                                                        int i57 = i17;
                                                                        boolean z28 = zX2;
                                                                        if (eVar.f8033h == -1) {
                                                                            z19 = true;
                                                                        } else {
                                                                            z19 = true;
                                                                        }
                                                                        i17 = i57 + 1;
                                                                        zArr = zArr4;
                                                                        zX2 = z28;
                                                                        z19 = z19;
                                                                    }
                                                                    zArr2 = zArr;
                                                                    z17 = z19;
                                                                } else {
                                                                    zArr2 = zArr;
                                                                    R(cVar2, zX);
                                                                    while (i15 < i11) {
                                                                        ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                                                    }
                                                                    z17 = false;
                                                                }
                                                                if (!z15) {
                                                                }
                                                                iMax = Math.max(this.d0, r());
                                                                z18 = z17;
                                                                if (iMax > r()) {
                                                                    P(iMax);
                                                                    this.U[0] = dVar5;
                                                                    z18 = true;
                                                                    z16 = true;
                                                                }
                                                                iMax2 = Math.max(this.f8028e0, l());
                                                                if (iMax2 > l()) {
                                                                    M(iMax2);
                                                                    r11 = 1;
                                                                    this.U[1] = dVar5;
                                                                    r17 = 1;
                                                                    z16 = true;
                                                                } else {
                                                                    r11 = 1;
                                                                }
                                                                if (z16) {
                                                                    r17 = z18;
                                                                    if (this.U[0] == dVar2) {
                                                                        r17 = r17;
                                                                        if (r() > i10) {
                                                                            this.I0 = r11;
                                                                            this.U[0] = dVar5;
                                                                            P(i10);
                                                                            ?? r112 = r11;
                                                                            z16 = r112 == true ? 1 : 0;
                                                                            r17 = r112;
                                                                        }
                                                                    }
                                                                    r17 = r17;
                                                                    r17 = r17;
                                                                    if (this.U[r11] == dVar2) {
                                                                        r17 = z18;
                                                                        z13 = z16;
                                                                        i16 = 8;
                                                                        r18 = r17;
                                                                    } else {
                                                                        r17 = z18;
                                                                        z13 = z16;
                                                                        i16 = 8;
                                                                        r18 = r17;
                                                                    }
                                                                } else {
                                                                    r17 = z18;
                                                                    z13 = z16;
                                                                    i16 = 8;
                                                                    r18 = r17;
                                                                }
                                                                if (i14 > i16) {
                                                                    r18 = 0;
                                                                }
                                                                i13 = i14;
                                                                z12 = z15;
                                                                dVar4 = dVar5;
                                                                r15 = r18;
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            cVar3 = cVar4;
                                                        }
                                                    } else {
                                                        z15 = z12;
                                                        z16 = z13;
                                                    }
                                                    try {
                                                        weakReference2 = this.M0;
                                                        if (weakReference2 != null && weakReference2.get() != null) {
                                                            c cVar15 = (c) this.M0.get();
                                                            n.g gVarK2 = cVar2.k(this.M);
                                                            n.c cVar16 = this.A0;
                                                            cVar16.f(gVarK2, cVar16.k(cVar15), 0, 5);
                                                            this.M0 = null;
                                                        }
                                                        weakReference3 = this.L0;
                                                        if (weakReference3 != null && weakReference3.get() != null) {
                                                            c cVar17 = (c) this.L0.get();
                                                            cVar5 = cVar;
                                                            try {
                                                                n.g gVarK3 = cVar2.k(cVar5);
                                                                n.c cVar18 = this.A0;
                                                                cVar = cVar5;
                                                                cVar18.f(cVar18.k(cVar17), gVarK3, 0, 5);
                                                                this.L0 = null;
                                                            } catch (Exception e13) {
                                                                e = e13;
                                                                cVar = cVar5;
                                                                r110 = 1;
                                                                r19 = r110;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                r16 = r19;
                                                            }
                                                        }
                                                        weakReference4 = this.N0;
                                                        if (weakReference4 != null || weakReference4.get() == null) {
                                                            c10 = 5;
                                                        } else {
                                                            c cVar19 = (c) this.N0.get();
                                                            n.g gVarK4 = cVar2.k(this.L);
                                                            try {
                                                                n.c cVar20 = this.A0;
                                                                c10 = 5;
                                                                try {
                                                                    cVar20.f(gVarK4, cVar20.k(cVar19), 0, 5);
                                                                    try {
                                                                        this.N0 = null;
                                                                    } catch (Exception e14) {
                                                                        e = e14;
                                                                        r19 = 1;
                                                                        e.printStackTrace();
                                                                        System.out.println("EXCEPTION : " + e);
                                                                        r16 = r19;
                                                                    }
                                                                } catch (Exception e15) {
                                                                    e = e15;
                                                                }
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                                c10 = 5;
                                                                r19 = 1;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                r16 = r19;
                                                                zArr = k.f8099a;
                                                                if (r16 != 0) {
                                                                    zArr[2] = false;
                                                                    zX2 = X(64);
                                                                    R(cVar2, zX2);
                                                                    size = this.f8064u0.size();
                                                                    i17 = 0;
                                                                    z19 = false;
                                                                    while (i17 < size) {
                                                                        boolean[] zArr5 = zArr;
                                                                        eVar = (e) this.f8064u0.get(i17);
                                                                        eVar.R(cVar2, zX2);
                                                                        int i58 = i17;
                                                                        boolean z29 = zX2;
                                                                        if (eVar.f8033h == -1) {
                                                                            z19 = true;
                                                                        } else {
                                                                            z19 = true;
                                                                        }
                                                                        i17 = i58 + 1;
                                                                        zArr = zArr5;
                                                                        zX2 = z29;
                                                                        z19 = z19;
                                                                    }
                                                                    zArr2 = zArr;
                                                                    z17 = z19;
                                                                } else {
                                                                    zArr2 = zArr;
                                                                    R(cVar2, zX);
                                                                    while (i15 < i11) {
                                                                        ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                                                    }
                                                                    z17 = false;
                                                                }
                                                                if (!z15) {
                                                                }
                                                                iMax = Math.max(this.d0, r());
                                                                z18 = z17;
                                                                if (iMax > r()) {
                                                                    P(iMax);
                                                                    this.U[0] = dVar5;
                                                                    z18 = true;
                                                                    z16 = true;
                                                                }
                                                                iMax2 = Math.max(this.f8028e0, l());
                                                                if (iMax2 > l()) {
                                                                    M(iMax2);
                                                                    r11 = 1;
                                                                    this.U[1] = dVar5;
                                                                    r17 = 1;
                                                                    z16 = true;
                                                                } else {
                                                                    r11 = 1;
                                                                }
                                                                if (z16) {
                                                                    r17 = z18;
                                                                    if (this.U[0] == dVar2) {
                                                                        r17 = r17;
                                                                        if (r() > i10) {
                                                                            this.I0 = r11;
                                                                            this.U[0] = dVar5;
                                                                            P(i10);
                                                                            ?? r113 = r11;
                                                                            z16 = r113 == true ? 1 : 0;
                                                                            r17 = r113;
                                                                        }
                                                                    }
                                                                    r17 = r17;
                                                                    r17 = r17;
                                                                    if (this.U[r11] == dVar2) {
                                                                        r17 = z18;
                                                                        z13 = z16;
                                                                        i16 = 8;
                                                                        r18 = r17;
                                                                    } else {
                                                                        r17 = z18;
                                                                        z13 = z16;
                                                                        i16 = 8;
                                                                        r18 = r17;
                                                                    }
                                                                } else {
                                                                    r17 = z18;
                                                                    z13 = z16;
                                                                    i16 = 8;
                                                                    r18 = r17;
                                                                }
                                                                if (i14 > i16) {
                                                                    r18 = 0;
                                                                }
                                                                i13 = i14;
                                                                z12 = z15;
                                                                dVar4 = dVar5;
                                                                r15 = r18;
                                                            }
                                                        }
                                                        cVar2.p();
                                                        r16 = 1;
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                }
                                            } else {
                                                z15 = z12;
                                                z16 = z13;
                                                weakReference2 = this.M0;
                                                if (weakReference2 != null) {
                                                    c cVar110 = (c) this.M0.get();
                                                    n.g gVarK5 = cVar2.k(this.M);
                                                    n.c cVar111 = this.A0;
                                                    cVar111.f(gVarK5, cVar111.k(cVar110), 0, 5);
                                                    this.M0 = null;
                                                }
                                                weakReference3 = this.L0;
                                                if (weakReference3 != null) {
                                                    c cVar112 = (c) this.L0.get();
                                                    cVar5 = cVar;
                                                    n.g gVarK6 = cVar2.k(cVar5);
                                                    n.c cVar113 = this.A0;
                                                    cVar = cVar5;
                                                    cVar113.f(cVar113.k(cVar112), gVarK6, 0, 5);
                                                    this.L0 = null;
                                                }
                                                weakReference4 = this.N0;
                                                if (weakReference4 != null) {
                                                    c10 = 5;
                                                } else {
                                                    c10 = 5;
                                                }
                                                cVar2.p();
                                                r16 = 1;
                                            }
                                        } catch (Exception e19) {
                                            e = e19;
                                            z15 = z12;
                                            z16 = z13;
                                        }
                                    } catch (Exception e20) {
                                        e = e20;
                                        z15 = z12;
                                        z16 = z13;
                                        r110 = r15;
                                        r19 = r110;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                        r16 = r19;
                                        zArr = k.f8099a;
                                        if (r16 != 0) {
                                            zArr[2] = false;
                                            zX2 = X(64);
                                            R(cVar2, zX2);
                                            size = this.f8064u0.size();
                                            i17 = 0;
                                            z19 = false;
                                            while (i17 < size) {
                                                boolean[] zArr6 = zArr;
                                                eVar = (e) this.f8064u0.get(i17);
                                                eVar.R(cVar2, zX2);
                                                int i59 = i17;
                                                boolean z210 = zX2;
                                                if (eVar.f8033h == -1) {
                                                    z19 = true;
                                                } else {
                                                    z19 = true;
                                                }
                                                i17 = i59 + 1;
                                                zArr = zArr6;
                                                zX2 = z210;
                                                z19 = z19;
                                            }
                                            zArr2 = zArr;
                                            z17 = z19;
                                        } else {
                                            zArr2 = zArr;
                                            R(cVar2, zX);
                                            while (i15 < i11) {
                                                ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                            }
                                            z17 = false;
                                        }
                                        if (!z15) {
                                        }
                                        iMax = Math.max(this.d0, r());
                                        z18 = z17;
                                        if (iMax > r()) {
                                            P(iMax);
                                            this.U[0] = dVar5;
                                            z18 = true;
                                            z16 = true;
                                        }
                                        iMax2 = Math.max(this.f8028e0, l());
                                        if (iMax2 > l()) {
                                            M(iMax2);
                                            r11 = 1;
                                            this.U[1] = dVar5;
                                            r17 = 1;
                                            z16 = true;
                                        } else {
                                            r11 = 1;
                                        }
                                        if (z16) {
                                            r17 = z18;
                                            if (this.U[0] == dVar2) {
                                                r17 = r17;
                                                if (r() > i10) {
                                                    this.I0 = r11;
                                                    this.U[0] = dVar5;
                                                    P(i10);
                                                    ?? r114 = r11;
                                                    z16 = r114 == true ? 1 : 0;
                                                    r17 = r114;
                                                }
                                            }
                                            r17 = r17;
                                            r17 = r17;
                                            if (this.U[r11] == dVar2) {
                                                r17 = z18;
                                                z13 = z16;
                                                i16 = 8;
                                                r18 = r17;
                                            } else {
                                                r17 = z18;
                                                z13 = z16;
                                                i16 = 8;
                                                r18 = r17;
                                            }
                                        } else {
                                            r17 = z18;
                                            z13 = z16;
                                            i16 = 8;
                                            r18 = r17;
                                        }
                                        if (i14 > i16) {
                                            r18 = 0;
                                        }
                                        i13 = i14;
                                        z12 = z15;
                                        dVar4 = dVar5;
                                        r15 = r18;
                                    }
                                } catch (Exception e21) {
                                    e = e21;
                                    dVar5 = dVar4;
                                }
                                zArr = k.f8099a;
                                if (r16 != 0) {
                                    zArr[2] = false;
                                    zX2 = X(64);
                                    R(cVar2, zX2);
                                    size = this.f8064u0.size();
                                    i17 = 0;
                                    z19 = false;
                                    while (i17 < size) {
                                        boolean[] zArr7 = zArr;
                                        eVar = (e) this.f8064u0.get(i17);
                                        eVar.R(cVar2, zX2);
                                        int i510 = i17;
                                        boolean z211 = zX2;
                                        if (eVar.f8033h == -1 || eVar.f8035i != -1) {
                                            z19 = true;
                                        }
                                        i17 = i510 + 1;
                                        zArr = zArr7;
                                        zX2 = z211;
                                        z19 = z19;
                                    }
                                    zArr2 = zArr;
                                    z17 = z19;
                                } else {
                                    zArr2 = zArr;
                                    R(cVar2, zX);
                                    while (i15 < i11) {
                                        ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                    }
                                    z17 = false;
                                }
                                if (!z15 && i14 < 8) {
                                    if (zArr2[2]) {
                                        int iMax5 = 0;
                                        int iMax6 = 0;
                                        for (int i60 = 0; i60 < i11; i60++) {
                                            e eVar14 = (e) this.f8064u0.get(i60);
                                            iMax6 = Math.max(iMax6, eVar14.r() + eVar14.f8022a0);
                                            iMax5 = Math.max(iMax5, eVar14.l() + eVar14.f8024b0);
                                        }
                                        int iMax7 = Math.max(this.d0, iMax6);
                                        int iMax8 = Math.max(this.f8028e0, iMax5);
                                        z17 = z17;
                                        if (dVar3 == dVar2 && r() < iMax7) {
                                            z17 = z17;
                                            P(iMax7);
                                            this.U[0] = dVar2;
                                            z17 = true;
                                            z16 = true;
                                        }
                                        if (dVar == dVar2 && l() < iMax8) {
                                            M(iMax8);
                                            this.U[1] = dVar2;
                                            z17 = true;
                                            z16 = true;
                                        }
                                    }
                                }
                                iMax = Math.max(this.d0, r());
                                z18 = z17;
                                if (iMax > r()) {
                                    P(iMax);
                                    this.U[0] = dVar5;
                                    z18 = true;
                                    z16 = true;
                                }
                                iMax2 = Math.max(this.f8028e0, l());
                                if (iMax2 > l()) {
                                    M(iMax2);
                                    r11 = 1;
                                    this.U[1] = dVar5;
                                    r17 = 1;
                                    z16 = true;
                                } else {
                                    r11 = 1;
                                }
                                if (z16) {
                                    r17 = z18;
                                    if (this.U[0] == dVar2 && i10 > 0) {
                                        r17 = r17;
                                        if (r() > i10) {
                                            this.I0 = r11;
                                            this.U[0] = dVar5;
                                            P(i10);
                                            ?? r115 = r11;
                                            z16 = r115 == true ? 1 : 0;
                                            r17 = r115;
                                        }
                                    }
                                    r17 = r17;
                                    r17 = r17;
                                    if (this.U[r11] == dVar2 || iMax4 <= 0 || l() <= iMax4) {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    } else {
                                        this.J0 = r11;
                                        this.U[r11] = dVar5;
                                        M(iMax4);
                                        i16 = 8;
                                        z13 = true;
                                        r18 = 1;
                                    }
                                } else {
                                    r17 = z18;
                                    z13 = z16;
                                    i16 = 8;
                                    r18 = r17;
                                }
                                if (i14 > i16) {
                                    r18 = 0;
                                }
                                i13 = i14;
                                z12 = z15;
                                dVar4 = dVar5;
                                r15 = r18;
                            }
                            z14 = z13;
                            this.f8064u0 = arrayList10;
                            if (z14) {
                                d[] dVarArr9 = this.U;
                                dVarArr9[0] = dVar3;
                                dVarArr9[1] = dVar;
                            }
                            G(cVar2.f7188l);
                        }
                        cVar2 = cVar11;
                        dVar4 = dVar25;
                        nVar = null;
                        if (this.U[1] == dVar2) {
                            size2 = arrayList9.size();
                            i22 = 0;
                            i23 = 0;
                            nVar2 = null;
                            while (i23 < size2) {
                                Object obj9 = arrayList9.get(i23);
                                i23++;
                                nVar3 = (n) obj9;
                                if (nVar3.f8348c != 0) {
                                    nVar2 = nVar3;
                                    i22 = iB;
                                }
                            }
                            if (nVar2 != null) {
                                O(dVar4);
                                M(i22);
                            } else {
                                nVar2 = null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar == null) {
                        }
                        dVar3 = dVar7;
                        if (dVar3 == dVar2) {
                            i20 = i19;
                            if (i20 < r()) {
                            }
                            iR = r();
                            dVar = dVar6;
                            if (dVar == dVar2) {
                                i21 = iMax4;
                                if (i21 < l()) {
                                }
                                iL = l();
                                iMax4 = iL;
                                i10 = iR;
                                z10 = true;
                                if (X(64)) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                cVar2.getClass();
                                cVar2.f7184g = false;
                                if (this.H0 == 0) {
                                    c5 = 1;
                                } else {
                                    c5 = 1;
                                }
                                ArrayList arrayList11 = this.f8064u0;
                                dVarArr = this.U;
                                if (dVarArr[0] != dVar2) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                this.D0 = 0;
                                this.E0 = 0;
                                i11 = i7;
                                while (i12 < i11) {
                                    eVar2 = (e) this.f8064u0.get(i12);
                                    if (eVar2 instanceof f) {
                                        ((f) eVar2).V();
                                    }
                                }
                                zX = X(64);
                                z13 = z10;
                                i13 = 0;
                                r15 = 1;
                                while (r15 != 0) {
                                    i14 = i13 + 1;
                                    cVar2.t();
                                    dVar5 = dVar4;
                                    this.D0 = 0;
                                    this.E0 = 0;
                                    h(cVar2);
                                    while (i18 < i11) {
                                        ((e) this.f8064u0.get(i18)).h(cVar2);
                                    }
                                    T(cVar2);
                                    weakReference = this.K0;
                                    if (weakReference != null) {
                                        if (weakReference.get() != null) {
                                            c cVar114 = (c) this.K0.get();
                                            cVar4 = cVar3;
                                            n.g gVarK7 = cVar2.k(cVar4);
                                            cVar3 = cVar4;
                                            n.c cVar115 = this.A0;
                                            z15 = z12;
                                            z16 = z13;
                                            cVar115.f(cVar115.k(cVar114), gVarK7, 0, 5);
                                            this.K0 = null;
                                        } else {
                                            z15 = z12;
                                            z16 = z13;
                                        }
                                        weakReference2 = this.M0;
                                        if (weakReference2 != null) {
                                            c cVar116 = (c) this.M0.get();
                                            n.g gVarK8 = cVar2.k(this.M);
                                            n.c cVar117 = this.A0;
                                            cVar117.f(gVarK8, cVar117.k(cVar116), 0, 5);
                                            this.M0 = null;
                                        }
                                        weakReference3 = this.L0;
                                        if (weakReference3 != null) {
                                            c cVar118 = (c) this.L0.get();
                                            cVar5 = cVar;
                                            n.g gVarK9 = cVar2.k(cVar5);
                                            n.c cVar119 = this.A0;
                                            cVar = cVar5;
                                            cVar119.f(cVar119.k(cVar118), gVarK9, 0, 5);
                                            this.L0 = null;
                                        }
                                        weakReference4 = this.N0;
                                        if (weakReference4 != null) {
                                            c10 = 5;
                                        } else {
                                            c10 = 5;
                                        }
                                        cVar2.p();
                                        r16 = 1;
                                    } else {
                                        z15 = z12;
                                        z16 = z13;
                                        weakReference2 = this.M0;
                                        if (weakReference2 != null) {
                                            c cVar1110 = (c) this.M0.get();
                                            n.g gVarK10 = cVar2.k(this.M);
                                            n.c cVar1111 = this.A0;
                                            cVar1111.f(gVarK10, cVar1111.k(cVar1110), 0, 5);
                                            this.M0 = null;
                                        }
                                        weakReference3 = this.L0;
                                        if (weakReference3 != null) {
                                            c cVar1112 = (c) this.L0.get();
                                            cVar5 = cVar;
                                            n.g gVarK11 = cVar2.k(cVar5);
                                            n.c cVar1113 = this.A0;
                                            cVar = cVar5;
                                            cVar1113.f(cVar1113.k(cVar1112), gVarK11, 0, 5);
                                            this.L0 = null;
                                        }
                                        weakReference4 = this.N0;
                                        if (weakReference4 != null) {
                                            c10 = 5;
                                        } else {
                                            c10 = 5;
                                        }
                                        cVar2.p();
                                        r16 = 1;
                                    }
                                    zArr = k.f8099a;
                                    if (r16 != 0) {
                                        zArr[2] = false;
                                        zX2 = X(64);
                                        R(cVar2, zX2);
                                        size = this.f8064u0.size();
                                        i17 = 0;
                                        z19 = false;
                                        while (i17 < size) {
                                            boolean[] zArr8 = zArr;
                                            eVar = (e) this.f8064u0.get(i17);
                                            eVar.R(cVar2, zX2);
                                            int i511 = i17;
                                            boolean z212 = zX2;
                                            if (eVar.f8033h == -1) {
                                                z19 = true;
                                            } else {
                                                z19 = true;
                                            }
                                            i17 = i511 + 1;
                                            zArr = zArr8;
                                            zX2 = z212;
                                            z19 = z19;
                                        }
                                        zArr2 = zArr;
                                        z17 = z19;
                                    } else {
                                        zArr2 = zArr;
                                        R(cVar2, zX);
                                        while (i15 < i11) {
                                            ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                        }
                                        z17 = false;
                                    }
                                    if (!z15) {
                                    }
                                    iMax = Math.max(this.d0, r());
                                    z18 = z17;
                                    if (iMax > r()) {
                                        P(iMax);
                                        this.U[0] = dVar5;
                                        z18 = true;
                                        z16 = true;
                                    }
                                    iMax2 = Math.max(this.f8028e0, l());
                                    if (iMax2 > l()) {
                                        M(iMax2);
                                        r11 = 1;
                                        this.U[1] = dVar5;
                                        r17 = 1;
                                        z16 = true;
                                    } else {
                                        r11 = 1;
                                    }
                                    if (z16) {
                                        r17 = z18;
                                        if (this.U[0] == dVar2) {
                                            r17 = r17;
                                            if (r() > i10) {
                                                this.I0 = r11;
                                                this.U[0] = dVar5;
                                                P(i10);
                                                ?? r116 = r11;
                                                z16 = r116 == true ? 1 : 0;
                                                r17 = r116;
                                            }
                                        }
                                        r17 = r17;
                                        r17 = r17;
                                        if (this.U[r11] == dVar2) {
                                            r17 = z18;
                                            z13 = z16;
                                            i16 = 8;
                                            r18 = r17;
                                        } else {
                                            r17 = z18;
                                            z13 = z16;
                                            i16 = 8;
                                            r18 = r17;
                                        }
                                    } else {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    }
                                    if (i14 > i16) {
                                        r18 = 0;
                                    }
                                    i13 = i14;
                                    z12 = z15;
                                    dVar4 = dVar5;
                                    r15 = r18;
                                }
                                z14 = z13;
                                this.f8064u0 = arrayList11;
                                if (z14) {
                                    d[] dVarArr10 = this.U;
                                    dVarArr10[0] = dVar3;
                                    dVarArr10[1] = dVar;
                                }
                                G(cVar2.f7188l);
                            }
                            i21 = iMax4;
                            iL = i21;
                            iMax4 = iL;
                            i10 = iR;
                            z10 = true;
                            if (X(64)) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            cVar2.getClass();
                            cVar2.f7184g = false;
                            if (this.H0 == 0) {
                                c5 = 1;
                            } else {
                                c5 = 1;
                            }
                            ArrayList arrayList12 = this.f8064u0;
                            dVarArr = this.U;
                            if (dVarArr[0] != dVar2) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            this.D0 = 0;
                            this.E0 = 0;
                            i11 = i7;
                            while (i12 < i11) {
                                eVar2 = (e) this.f8064u0.get(i12);
                                if (eVar2 instanceof f) {
                                    ((f) eVar2).V();
                                }
                            }
                            zX = X(64);
                            z13 = z10;
                            i13 = 0;
                            r15 = 1;
                            while (r15 != 0) {
                                i14 = i13 + 1;
                                cVar2.t();
                                dVar5 = dVar4;
                                this.D0 = 0;
                                this.E0 = 0;
                                h(cVar2);
                                while (i18 < i11) {
                                    ((e) this.f8064u0.get(i18)).h(cVar2);
                                }
                                T(cVar2);
                                weakReference = this.K0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        c cVar1114 = (c) this.K0.get();
                                        cVar4 = cVar3;
                                        n.g gVarK12 = cVar2.k(cVar4);
                                        cVar3 = cVar4;
                                        n.c cVar1115 = this.A0;
                                        z15 = z12;
                                        z16 = z13;
                                        cVar1115.f(cVar1115.k(cVar1114), gVarK12, 0, 5);
                                        this.K0 = null;
                                    } else {
                                        z15 = z12;
                                        z16 = z13;
                                    }
                                    weakReference2 = this.M0;
                                    if (weakReference2 != null) {
                                        c cVar1116 = (c) this.M0.get();
                                        n.g gVarK13 = cVar2.k(this.M);
                                        n.c cVar1117 = this.A0;
                                        cVar1117.f(gVarK13, cVar1117.k(cVar1116), 0, 5);
                                        this.M0 = null;
                                    }
                                    weakReference3 = this.L0;
                                    if (weakReference3 != null) {
                                        c cVar1118 = (c) this.L0.get();
                                        cVar5 = cVar;
                                        n.g gVarK14 = cVar2.k(cVar5);
                                        n.c cVar1119 = this.A0;
                                        cVar = cVar5;
                                        cVar1119.f(cVar1119.k(cVar1118), gVarK14, 0, 5);
                                        this.L0 = null;
                                    }
                                    weakReference4 = this.N0;
                                    if (weakReference4 != null) {
                                        c10 = 5;
                                    } else {
                                        c10 = 5;
                                    }
                                    cVar2.p();
                                    r16 = 1;
                                } else {
                                    z15 = z12;
                                    z16 = z13;
                                    weakReference2 = this.M0;
                                    if (weakReference2 != null) {
                                        c cVar11110 = (c) this.M0.get();
                                        n.g gVarK15 = cVar2.k(this.M);
                                        n.c cVar11111 = this.A0;
                                        cVar11111.f(gVarK15, cVar11111.k(cVar11110), 0, 5);
                                        this.M0 = null;
                                    }
                                    weakReference3 = this.L0;
                                    if (weakReference3 != null) {
                                        c cVar11112 = (c) this.L0.get();
                                        cVar5 = cVar;
                                        n.g gVarK16 = cVar2.k(cVar5);
                                        n.c cVar11113 = this.A0;
                                        cVar = cVar5;
                                        cVar11113.f(cVar11113.k(cVar11112), gVarK16, 0, 5);
                                        this.L0 = null;
                                    }
                                    weakReference4 = this.N0;
                                    if (weakReference4 != null) {
                                        c10 = 5;
                                    } else {
                                        c10 = 5;
                                    }
                                    cVar2.p();
                                    r16 = 1;
                                }
                                zArr = k.f8099a;
                                if (r16 != 0) {
                                    zArr[2] = false;
                                    zX2 = X(64);
                                    R(cVar2, zX2);
                                    size = this.f8064u0.size();
                                    i17 = 0;
                                    z19 = false;
                                    while (i17 < size) {
                                        boolean[] zArr9 = zArr;
                                        eVar = (e) this.f8064u0.get(i17);
                                        eVar.R(cVar2, zX2);
                                        int i512 = i17;
                                        boolean z213 = zX2;
                                        if (eVar.f8033h == -1) {
                                            z19 = true;
                                        } else {
                                            z19 = true;
                                        }
                                        i17 = i512 + 1;
                                        zArr = zArr9;
                                        zX2 = z213;
                                        z19 = z19;
                                    }
                                    zArr2 = zArr;
                                    z17 = z19;
                                } else {
                                    zArr2 = zArr;
                                    R(cVar2, zX);
                                    while (i15 < i11) {
                                        ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                    }
                                    z17 = false;
                                }
                                if (!z15) {
                                }
                                iMax = Math.max(this.d0, r());
                                z18 = z17;
                                if (iMax > r()) {
                                    P(iMax);
                                    this.U[0] = dVar5;
                                    z18 = true;
                                    z16 = true;
                                }
                                iMax2 = Math.max(this.f8028e0, l());
                                if (iMax2 > l()) {
                                    M(iMax2);
                                    r11 = 1;
                                    this.U[1] = dVar5;
                                    r17 = 1;
                                    z16 = true;
                                } else {
                                    r11 = 1;
                                }
                                if (z16) {
                                    r17 = z18;
                                    if (this.U[0] == dVar2) {
                                        r17 = r17;
                                        if (r() > i10) {
                                            this.I0 = r11;
                                            this.U[0] = dVar5;
                                            P(i10);
                                            ?? r117 = r11;
                                            z16 = r117 == true ? 1 : 0;
                                            r17 = r117;
                                        }
                                    }
                                    r17 = r17;
                                    r17 = r17;
                                    if (this.U[r11] == dVar2) {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    } else {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    }
                                } else {
                                    r17 = z18;
                                    z13 = z16;
                                    i16 = 8;
                                    r18 = r17;
                                }
                                if (i14 > i16) {
                                    r18 = 0;
                                }
                                i13 = i14;
                                z12 = z15;
                                dVar4 = dVar5;
                                r15 = r18;
                            }
                            z14 = z13;
                            this.f8064u0 = arrayList12;
                            if (z14) {
                                d[] dVarArr11 = this.U;
                                dVarArr11[0] = dVar3;
                                dVarArr11[1] = dVar;
                            }
                            G(cVar2.f7188l);
                        }
                        i20 = i19;
                        iR = i20;
                        dVar = dVar6;
                        if (dVar == dVar2) {
                            i21 = iMax4;
                            if (i21 < l()) {
                            }
                            iL = l();
                            iMax4 = iL;
                            i10 = iR;
                            z10 = true;
                            if (X(64)) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            cVar2.getClass();
                            cVar2.f7184g = false;
                            if (this.H0 == 0) {
                                c5 = 1;
                            } else {
                                c5 = 1;
                            }
                            ArrayList arrayList13 = this.f8064u0;
                            dVarArr = this.U;
                            if (dVarArr[0] != dVar2) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            this.D0 = 0;
                            this.E0 = 0;
                            i11 = i7;
                            while (i12 < i11) {
                                eVar2 = (e) this.f8064u0.get(i12);
                                if (eVar2 instanceof f) {
                                    ((f) eVar2).V();
                                }
                            }
                            zX = X(64);
                            z13 = z10;
                            i13 = 0;
                            r15 = 1;
                            while (r15 != 0) {
                                i14 = i13 + 1;
                                cVar2.t();
                                dVar5 = dVar4;
                                this.D0 = 0;
                                this.E0 = 0;
                                h(cVar2);
                                while (i18 < i11) {
                                    ((e) this.f8064u0.get(i18)).h(cVar2);
                                }
                                T(cVar2);
                                weakReference = this.K0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        c cVar11114 = (c) this.K0.get();
                                        cVar4 = cVar3;
                                        n.g gVarK17 = cVar2.k(cVar4);
                                        cVar3 = cVar4;
                                        n.c cVar11115 = this.A0;
                                        z15 = z12;
                                        z16 = z13;
                                        cVar11115.f(cVar11115.k(cVar11114), gVarK17, 0, 5);
                                        this.K0 = null;
                                    } else {
                                        z15 = z12;
                                        z16 = z13;
                                    }
                                    weakReference2 = this.M0;
                                    if (weakReference2 != null) {
                                        c cVar11116 = (c) this.M0.get();
                                        n.g gVarK18 = cVar2.k(this.M);
                                        n.c cVar11117 = this.A0;
                                        cVar11117.f(gVarK18, cVar11117.k(cVar11116), 0, 5);
                                        this.M0 = null;
                                    }
                                    weakReference3 = this.L0;
                                    if (weakReference3 != null) {
                                        c cVar11118 = (c) this.L0.get();
                                        cVar5 = cVar;
                                        n.g gVarK19 = cVar2.k(cVar5);
                                        n.c cVar11119 = this.A0;
                                        cVar = cVar5;
                                        cVar11119.f(cVar11119.k(cVar11118), gVarK19, 0, 5);
                                        this.L0 = null;
                                    }
                                    weakReference4 = this.N0;
                                    if (weakReference4 != null) {
                                        c10 = 5;
                                    } else {
                                        c10 = 5;
                                    }
                                    cVar2.p();
                                    r16 = 1;
                                } else {
                                    z15 = z12;
                                    z16 = z13;
                                    weakReference2 = this.M0;
                                    if (weakReference2 != null) {
                                        c cVar111110 = (c) this.M0.get();
                                        n.g gVarK110 = cVar2.k(this.M);
                                        n.c cVar111111 = this.A0;
                                        cVar111111.f(gVarK110, cVar111111.k(cVar111110), 0, 5);
                                        this.M0 = null;
                                    }
                                    weakReference3 = this.L0;
                                    if (weakReference3 != null) {
                                        c cVar111112 = (c) this.L0.get();
                                        cVar5 = cVar;
                                        n.g gVarK111 = cVar2.k(cVar5);
                                        n.c cVar111113 = this.A0;
                                        cVar = cVar5;
                                        cVar111113.f(cVar111113.k(cVar111112), gVarK111, 0, 5);
                                        this.L0 = null;
                                    }
                                    weakReference4 = this.N0;
                                    if (weakReference4 != null) {
                                        c10 = 5;
                                    } else {
                                        c10 = 5;
                                    }
                                    cVar2.p();
                                    r16 = 1;
                                }
                                zArr = k.f8099a;
                                if (r16 != 0) {
                                    zArr[2] = false;
                                    zX2 = X(64);
                                    R(cVar2, zX2);
                                    size = this.f8064u0.size();
                                    i17 = 0;
                                    z19 = false;
                                    while (i17 < size) {
                                        boolean[] zArr10 = zArr;
                                        eVar = (e) this.f8064u0.get(i17);
                                        eVar.R(cVar2, zX2);
                                        int i513 = i17;
                                        boolean z214 = zX2;
                                        if (eVar.f8033h == -1) {
                                            z19 = true;
                                        } else {
                                            z19 = true;
                                        }
                                        i17 = i513 + 1;
                                        zArr = zArr10;
                                        zX2 = z214;
                                        z19 = z19;
                                    }
                                    zArr2 = zArr;
                                    z17 = z19;
                                } else {
                                    zArr2 = zArr;
                                    R(cVar2, zX);
                                    while (i15 < i11) {
                                        ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                    }
                                    z17 = false;
                                }
                                if (!z15) {
                                }
                                iMax = Math.max(this.d0, r());
                                z18 = z17;
                                if (iMax > r()) {
                                    P(iMax);
                                    this.U[0] = dVar5;
                                    z18 = true;
                                    z16 = true;
                                }
                                iMax2 = Math.max(this.f8028e0, l());
                                if (iMax2 > l()) {
                                    M(iMax2);
                                    r11 = 1;
                                    this.U[1] = dVar5;
                                    r17 = 1;
                                    z16 = true;
                                } else {
                                    r11 = 1;
                                }
                                if (z16) {
                                    r17 = z18;
                                    if (this.U[0] == dVar2) {
                                        r17 = r17;
                                        if (r() > i10) {
                                            this.I0 = r11;
                                            this.U[0] = dVar5;
                                            P(i10);
                                            ?? r118 = r11;
                                            z16 = r118 == true ? 1 : 0;
                                            r17 = r118;
                                        }
                                    }
                                    r17 = r17;
                                    r17 = r17;
                                    if (this.U[r11] == dVar2) {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    } else {
                                        r17 = z18;
                                        z13 = z16;
                                        i16 = 8;
                                        r18 = r17;
                                    }
                                } else {
                                    r17 = z18;
                                    z13 = z16;
                                    i16 = 8;
                                    r18 = r17;
                                }
                                if (i14 > i16) {
                                    r18 = 0;
                                }
                                i13 = i14;
                                z12 = z15;
                                dVar4 = dVar5;
                                r15 = r18;
                            }
                            z14 = z13;
                            this.f8064u0 = arrayList13;
                            if (z14) {
                                d[] dVarArr12 = this.U;
                                dVarArr12[0] = dVar3;
                                dVarArr12[1] = dVar;
                            }
                            G(cVar2.f7188l);
                        }
                        i21 = iMax4;
                        iL = i21;
                        iMax4 = iL;
                        i10 = iR;
                        z10 = true;
                        if (X(64)) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        cVar2.getClass();
                        cVar2.f7184g = false;
                        if (this.H0 == 0) {
                            c5 = 1;
                        } else {
                            c5 = 1;
                        }
                        ArrayList arrayList14 = this.f8064u0;
                        dVarArr = this.U;
                        if (dVarArr[0] != dVar2) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        this.D0 = 0;
                        this.E0 = 0;
                        i11 = i7;
                        while (i12 < i11) {
                            eVar2 = (e) this.f8064u0.get(i12);
                            if (eVar2 instanceof f) {
                                ((f) eVar2).V();
                            }
                        }
                        zX = X(64);
                        z13 = z10;
                        i13 = 0;
                        r15 = 1;
                        while (r15 != 0) {
                            i14 = i13 + 1;
                            cVar2.t();
                            dVar5 = dVar4;
                            this.D0 = 0;
                            this.E0 = 0;
                            h(cVar2);
                            while (i18 < i11) {
                                ((e) this.f8064u0.get(i18)).h(cVar2);
                            }
                            T(cVar2);
                            weakReference = this.K0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    c cVar111114 = (c) this.K0.get();
                                    cVar4 = cVar3;
                                    n.g gVarK112 = cVar2.k(cVar4);
                                    cVar3 = cVar4;
                                    n.c cVar111115 = this.A0;
                                    z15 = z12;
                                    z16 = z13;
                                    cVar111115.f(cVar111115.k(cVar111114), gVarK112, 0, 5);
                                    this.K0 = null;
                                } else {
                                    z15 = z12;
                                    z16 = z13;
                                }
                                weakReference2 = this.M0;
                                if (weakReference2 != null) {
                                    c cVar111116 = (c) this.M0.get();
                                    n.g gVarK113 = cVar2.k(this.M);
                                    n.c cVar111117 = this.A0;
                                    cVar111117.f(gVarK113, cVar111117.k(cVar111116), 0, 5);
                                    this.M0 = null;
                                }
                                weakReference3 = this.L0;
                                if (weakReference3 != null) {
                                    c cVar111118 = (c) this.L0.get();
                                    cVar5 = cVar;
                                    n.g gVarK114 = cVar2.k(cVar5);
                                    n.c cVar111119 = this.A0;
                                    cVar = cVar5;
                                    cVar111119.f(cVar111119.k(cVar111118), gVarK114, 0, 5);
                                    this.L0 = null;
                                }
                                weakReference4 = this.N0;
                                if (weakReference4 != null) {
                                    c10 = 5;
                                } else {
                                    c10 = 5;
                                }
                                cVar2.p();
                                r16 = 1;
                            } else {
                                z15 = z12;
                                z16 = z13;
                                weakReference2 = this.M0;
                                if (weakReference2 != null) {
                                    c cVar1111110 = (c) this.M0.get();
                                    n.g gVarK115 = cVar2.k(this.M);
                                    n.c cVar1111111 = this.A0;
                                    cVar1111111.f(gVarK115, cVar1111111.k(cVar1111110), 0, 5);
                                    this.M0 = null;
                                }
                                weakReference3 = this.L0;
                                if (weakReference3 != null) {
                                    c cVar1111112 = (c) this.L0.get();
                                    cVar5 = cVar;
                                    n.g gVarK116 = cVar2.k(cVar5);
                                    n.c cVar1111113 = this.A0;
                                    cVar = cVar5;
                                    cVar1111113.f(cVar1111113.k(cVar1111112), gVarK116, 0, 5);
                                    this.L0 = null;
                                }
                                weakReference4 = this.N0;
                                if (weakReference4 != null) {
                                    c10 = 5;
                                } else {
                                    c10 = 5;
                                }
                                cVar2.p();
                                r16 = 1;
                            }
                            zArr = k.f8099a;
                            if (r16 != 0) {
                                zArr[2] = false;
                                zX2 = X(64);
                                R(cVar2, zX2);
                                size = this.f8064u0.size();
                                i17 = 0;
                                z19 = false;
                                while (i17 < size) {
                                    boolean[] zArr11 = zArr;
                                    eVar = (e) this.f8064u0.get(i17);
                                    eVar.R(cVar2, zX2);
                                    int i514 = i17;
                                    boolean z215 = zX2;
                                    if (eVar.f8033h == -1) {
                                        z19 = true;
                                    } else {
                                        z19 = true;
                                    }
                                    i17 = i514 + 1;
                                    zArr = zArr11;
                                    zX2 = z215;
                                    z19 = z19;
                                }
                                zArr2 = zArr;
                                z17 = z19;
                            } else {
                                zArr2 = zArr;
                                R(cVar2, zX);
                                while (i15 < i11) {
                                    ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                                }
                                z17 = false;
                            }
                            if (!z15) {
                            }
                            iMax = Math.max(this.d0, r());
                            z18 = z17;
                            if (iMax > r()) {
                                P(iMax);
                                this.U[0] = dVar5;
                                z18 = true;
                                z16 = true;
                            }
                            iMax2 = Math.max(this.f8028e0, l());
                            if (iMax2 > l()) {
                                M(iMax2);
                                r11 = 1;
                                this.U[1] = dVar5;
                                r17 = 1;
                                z16 = true;
                            } else {
                                r11 = 1;
                            }
                            if (z16) {
                                r17 = z18;
                                if (this.U[0] == dVar2) {
                                    r17 = r17;
                                    if (r() > i10) {
                                        this.I0 = r11;
                                        this.U[0] = dVar5;
                                        P(i10);
                                        ?? r119 = r11;
                                        z16 = r119 == true ? 1 : 0;
                                        r17 = r119;
                                    }
                                }
                                r17 = r17;
                                r17 = r17;
                                if (this.U[r11] == dVar2) {
                                    r17 = z18;
                                    z13 = z16;
                                    i16 = 8;
                                    r18 = r17;
                                } else {
                                    r17 = z18;
                                    z13 = z16;
                                    i16 = 8;
                                    r18 = r17;
                                }
                            } else {
                                r17 = z18;
                                z13 = z16;
                                i16 = 8;
                                r18 = r17;
                            }
                            if (i14 > i16) {
                                r18 = 0;
                            }
                            i13 = i14;
                            z12 = z15;
                            dVar4 = dVar5;
                            r15 = r18;
                        }
                        z14 = z13;
                        this.f8064u0 = arrayList14;
                        if (z14) {
                            d[] dVarArr13 = this.U;
                            dVarArr13[0] = dVar3;
                            dVarArr13[1] = dVar;
                        }
                        G(cVar2.f7188l);
                    }
                    cVar2 = cVar11;
                    dVar4 = dVar25;
                    dVar2 = dVar24;
                }
                dVar = dVar6;
                i10 = i19;
                dVar3 = dVar7;
            }
        }
        z10 = false;
        if (X(64)) {
            z11 = true;
        } else {
            z11 = true;
        }
        cVar2.getClass();
        cVar2.f7184g = false;
        if (this.H0 == 0) {
            c5 = 1;
        } else {
            c5 = 1;
        }
        ArrayList arrayList15 = this.f8064u0;
        dVarArr = this.U;
        if (dVarArr[0] != dVar2) {
            z12 = true;
        } else {
            z12 = true;
        }
        this.D0 = 0;
        this.E0 = 0;
        i11 = i7;
        while (i12 < i11) {
            eVar2 = (e) this.f8064u0.get(i12);
            if (eVar2 instanceof f) {
                ((f) eVar2).V();
            }
        }
        zX = X(64);
        z13 = z10;
        i13 = 0;
        r15 = 1;
        while (r15 != 0) {
            i14 = i13 + 1;
            cVar2.t();
            dVar5 = dVar4;
            this.D0 = 0;
            this.E0 = 0;
            h(cVar2);
            while (i18 < i11) {
                ((e) this.f8064u0.get(i18)).h(cVar2);
            }
            T(cVar2);
            weakReference = this.K0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    c cVar1111114 = (c) this.K0.get();
                    cVar4 = cVar3;
                    n.g gVarK117 = cVar2.k(cVar4);
                    cVar3 = cVar4;
                    n.c cVar1111115 = this.A0;
                    z15 = z12;
                    z16 = z13;
                    cVar1111115.f(cVar1111115.k(cVar1111114), gVarK117, 0, 5);
                    this.K0 = null;
                } else {
                    z15 = z12;
                    z16 = z13;
                }
                weakReference2 = this.M0;
                if (weakReference2 != null) {
                    c cVar1111116 = (c) this.M0.get();
                    n.g gVarK118 = cVar2.k(this.M);
                    n.c cVar1111117 = this.A0;
                    cVar1111117.f(gVarK118, cVar1111117.k(cVar1111116), 0, 5);
                    this.M0 = null;
                }
                weakReference3 = this.L0;
                if (weakReference3 != null) {
                    c cVar1111118 = (c) this.L0.get();
                    cVar5 = cVar;
                    n.g gVarK119 = cVar2.k(cVar5);
                    n.c cVar1111119 = this.A0;
                    cVar = cVar5;
                    cVar1111119.f(cVar1111119.k(cVar1111118), gVarK119, 0, 5);
                    this.L0 = null;
                }
                weakReference4 = this.N0;
                if (weakReference4 != null) {
                    c10 = 5;
                } else {
                    c10 = 5;
                }
                cVar2.p();
                r16 = 1;
            } else {
                z15 = z12;
                z16 = z13;
                weakReference2 = this.M0;
                if (weakReference2 != null) {
                    c cVar11111110 = (c) this.M0.get();
                    n.g gVarK1110 = cVar2.k(this.M);
                    n.c cVar11111111 = this.A0;
                    cVar11111111.f(gVarK1110, cVar11111111.k(cVar11111110), 0, 5);
                    this.M0 = null;
                }
                weakReference3 = this.L0;
                if (weakReference3 != null) {
                    c cVar11111112 = (c) this.L0.get();
                    cVar5 = cVar;
                    n.g gVarK1111 = cVar2.k(cVar5);
                    n.c cVar11111113 = this.A0;
                    cVar = cVar5;
                    cVar11111113.f(cVar11111113.k(cVar11111112), gVarK1111, 0, 5);
                    this.L0 = null;
                }
                weakReference4 = this.N0;
                if (weakReference4 != null) {
                    c10 = 5;
                } else {
                    c10 = 5;
                }
                cVar2.p();
                r16 = 1;
            }
            zArr = k.f8099a;
            if (r16 != 0) {
                zArr[2] = false;
                zX2 = X(64);
                R(cVar2, zX2);
                size = this.f8064u0.size();
                i17 = 0;
                z19 = false;
                while (i17 < size) {
                    boolean[] zArr12 = zArr;
                    eVar = (e) this.f8064u0.get(i17);
                    eVar.R(cVar2, zX2);
                    int i515 = i17;
                    boolean z216 = zX2;
                    if (eVar.f8033h == -1) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    i17 = i515 + 1;
                    zArr = zArr12;
                    zX2 = z216;
                    z19 = z19;
                }
                zArr2 = zArr;
                z17 = z19;
            } else {
                zArr2 = zArr;
                R(cVar2, zX);
                while (i15 < i11) {
                    ((e) this.f8064u0.get(i15)).R(cVar2, zX);
                }
                z17 = false;
            }
            if (!z15) {
            }
            iMax = Math.max(this.d0, r());
            z18 = z17;
            if (iMax > r()) {
                P(iMax);
                this.U[0] = dVar5;
                z18 = true;
                z16 = true;
            }
            iMax2 = Math.max(this.f8028e0, l());
            if (iMax2 > l()) {
                M(iMax2);
                r11 = 1;
                this.U[1] = dVar5;
                r17 = 1;
                z16 = true;
            } else {
                r11 = 1;
            }
            if (z16) {
                r17 = z18;
                if (this.U[0] == dVar2) {
                    r17 = r17;
                    if (r() > i10) {
                        this.I0 = r11;
                        this.U[0] = dVar5;
                        P(i10);
                        ?? r1110 = r11;
                        z16 = r1110 == true ? 1 : 0;
                        r17 = r1110;
                    }
                }
                r17 = r17;
                r17 = r17;
                if (this.U[r11] == dVar2) {
                    r17 = z18;
                    z13 = z16;
                    i16 = 8;
                    r18 = r17;
                } else {
                    r17 = z18;
                    z13 = z16;
                    i16 = 8;
                    r18 = r17;
                }
            } else {
                r17 = z18;
                z13 = z16;
                i16 = 8;
                r18 = r17;
            }
            if (i14 > i16) {
                r18 = 0;
            }
            i13 = i14;
            z12 = z15;
            dVar4 = dVar5;
            r15 = r18;
        }
        z14 = z13;
        this.f8064u0 = arrayList15;
        if (z14) {
            d[] dVarArr14 = this.U;
            dVarArr14[0] = dVar3;
            dVarArr14[1] = dVar;
        }
        G(cVar2.f7188l);
    }

    public final boolean X(int i7) {
        return (this.H0 & i7) == i7;
    }

    @Override // p.e
    public final void o(StringBuilder sb) {
        StringBuilder sbO = okio.a.o(new StringBuilder(), this.j, ":{\n", sb, "  actualWidth:");
        sbO.append(this.W);
        sb.append(sbO.toString());
        sb.append(StringUtils.LF);
        sb.append("  actualHeight:" + this.X);
        sb.append(StringUtils.LF);
        ArrayList arrayList = this.f8064u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((e) obj).o(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
