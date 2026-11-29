package androidx.fragment.app;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$id;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public boolean A;
    public boolean B;
    public ArrayList C;
    public ArrayList D;
    public ArrayList E;
    public l0 F;
    public final g G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1684b;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1685e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.view.n f1687g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y f1691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f1692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f1694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s4.a f1695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u f1696p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u f1697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f0 f1698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e0 f1699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.view.result.c f1700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.view.result.c f1701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.view.result.c f1702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayDeque f1703w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1704y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1705z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1683a = new ArrayList();
    public final i c = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f1686f = new b0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f1688h = new d0(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1689i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f1690j = Collections.synchronizedMap(new HashMap());

    public k0() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.f1691k = new y(this);
        this.f1692l = new CopyOnWriteArrayList();
        this.f1693m = -1;
        this.f1698r = new f0(this);
        this.f1699s = new e0();
        this.f1703w = new ArrayDeque();
        this.G = new g(this, 2);
    }

    public static boolean F(u uVar) {
        if (!uVar.H || !uVar.I) {
            i iVar = uVar.f1771z.c;
            iVar.getClass();
            ArrayList<u> arrayList = new ArrayList();
            for (p0 p0Var : ((HashMap) iVar.f1677b).values()) {
                if (p0Var != null) {
                    arrayList.add(p0Var.c);
                } else {
                    arrayList.add(null);
                }
            }
            boolean zF = false;
            for (u uVar2 : arrayList) {
                if (uVar2 != null) {
                    zF = F(uVar2);
                }
                if (zF) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean G(u uVar) {
        if (uVar == null) {
            return true;
        }
        return uVar.I && (uVar.x == null || G(uVar.A));
    }

    public static boolean H(u uVar) {
        if (uVar == null) {
            return true;
        }
        k0 k0Var = uVar.x;
        return uVar.equals(k0Var.f1697q) && H(k0Var.f1696p);
    }

    public static void V(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + uVar);
        }
        if (uVar.E) {
            uVar.E = false;
            uVar.P = !uVar.P;
        }
    }

    public final void A() {
        for (l lVar : e()) {
            if (lVar.f1708e) {
                lVar.f1708e = false;
                lVar.c();
            }
        }
    }

    public final ViewGroup B(u uVar) {
        ViewGroup viewGroup = uVar.K;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (uVar.C > 0 && this.f1695o.K()) {
            View viewJ = this.f1695o.J(uVar.C);
            if (viewJ instanceof ViewGroup) {
                return (ViewGroup) viewJ;
            }
        }
        return null;
    }

    public final f0 C() {
        u uVar = this.f1696p;
        return uVar != null ? uVar.x.C() : this.f1698r;
    }

    public final e0 D() {
        u uVar = this.f1696p;
        return uVar != null ? uVar.x.D() : this.f1699s;
    }

    public final void E(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + uVar);
        }
        if (uVar.E) {
            return;
        }
        uVar.E = true;
        uVar.P = true ^ uVar.P;
        U(uVar);
    }

    public final void I(int i9, boolean z10) {
        HashMap map;
        x xVar;
        if (this.f1694n == null && i9 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i9 != this.f1693m) {
            this.f1693m = i9;
            i iVar = this.c;
            Iterator it = ((ArrayList) iVar.f1676a).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = (HashMap) iVar.f1677b;
                if (!zHasNext) {
                    break;
                }
                p0 p0Var = (p0) map.get(((u) it.next()).f1757e);
                if (p0Var != null) {
                    p0Var.k();
                }
            }
            for (p0 p0Var2 : map.values()) {
                if (p0Var2 != null) {
                    p0Var2.k();
                    u uVar = p0Var2.c;
                    if (uVar.f1764r && uVar.f1769w <= 0) {
                        iVar.h(p0Var2);
                    }
                }
            }
            W();
            if (this.x && (xVar = this.f1694n) != null && this.f1693m == 7) {
                xVar.f1788s.y();
                this.x = false;
            }
        }
    }

    public final void J() {
        if (this.f1694n == null) {
            return;
        }
        this.f1704y = false;
        this.f1705z = false;
        this.F.f1712h = false;
        for (u uVar : this.c.f()) {
            if (uVar != null) {
                uVar.f1771z.J();
            }
        }
    }

    public final boolean K() {
        u(false);
        t(true);
        u uVar = this.f1697q;
        if (uVar != null && uVar.j().K()) {
            return true;
        }
        boolean zL = L(this.C, this.D, -1, 0);
        if (zL) {
            this.f1684b = true;
            try {
                N(this.C, this.D);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        X();
        q();
        ((HashMap) this.c.f1677b).values().removeAll(Collections.singleton(null));
        return zL;
    }

    public final boolean L(ArrayList arrayList, ArrayList arrayList2, int i9, int i10) {
        int size;
        a aVar;
        ArrayList arrayList3 = this.d;
        if (arrayList3 == null) {
            return false;
        }
        if (i9 >= 0 || (i10 & 1) != 0) {
            if (i9 >= 0) {
                size = arrayList3.size() - 1;
                while (size >= 0) {
                    a aVar2 = (a) this.d.get(size);
                    if (i9 >= 0 && i9 == aVar2.f1650s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i10 & 1) != 0) {
                    do {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        aVar = (a) this.d.get(size);
                        if (i9 < 0) {
                            break;
                        }
                    } while (i9 == aVar.f1650s);
                }
            } else {
                size = -1;
            }
            if (size == this.d.size() - 1) {
                return false;
            }
            for (int size2 = this.d.size() - 1; size2 > size; size2--) {
                arrayList.add(this.d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
        } else {
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                return false;
            }
            arrayList.add(this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void M(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + uVar + " nesting=" + uVar.f1769w);
        }
        boolean z10 = uVar.f1769w > 0;
        if (uVar.F && z10) {
            return;
        }
        i iVar = this.c;
        synchronized (((ArrayList) iVar.f1676a)) {
            ((ArrayList) iVar.f1676a).remove(uVar);
        }
        uVar.f1763p = false;
        if (F(uVar)) {
            this.x = true;
        }
        uVar.f1764r = true;
        U(uVar);
    }

    public final void N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            if (!((a) arrayList.get(i9)).f1647p) {
                if (i10 != i9) {
                    w(arrayList, arrayList2, i10, i9);
                }
                i10 = i9 + 1;
                if (((Boolean) arrayList2.get(i9)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((a) arrayList.get(i10)).f1647p) {
                        i10++;
                    }
                }
                w(arrayList, arrayList2, i9, i10);
                i9 = i10 - 1;
            }
            i9++;
        }
        if (i10 != size) {
            w(arrayList, arrayList2, i10, size);
        }
    }

    public final void O(Parcelable parcelable) {
        int i9;
        y yVar;
        int i10;
        p0 p0Var;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f1612a == null) {
            return;
        }
        i iVar = this.c;
        ((HashMap) iVar.f1677b).clear();
        Iterator it = fragmentManagerState.f1612a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i9 = 2;
            yVar = this.f1691k;
            if (!zHasNext) {
                break;
            }
            FragmentState fragmentState = (FragmentState) it.next();
            if (fragmentState != null) {
                u uVar = (u) this.F.c.get(fragmentState.f1619b);
                if (uVar != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + uVar);
                    }
                    p0Var = new p0(yVar, iVar, uVar, fragmentState);
                } else {
                    p0Var = new p0(this.f1691k, this.c, this.f1694n.f1785j.getClassLoader(), C(), fragmentState);
                }
                u uVar2 = p0Var.c;
                uVar2.x = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + uVar2.f1757e + "): " + uVar2);
                }
                p0Var.m(this.f1694n.f1785j.getClassLoader());
                iVar.g(p0Var);
                p0Var.f1722e = this.f1693m;
            }
        }
        l0 l0Var = this.F;
        l0Var.getClass();
        for (u uVar3 : new ArrayList(l0Var.c.values())) {
            if (!(((HashMap) iVar.f1677b).get(uVar3.f1757e) != null)) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + uVar3 + " that was not found in the set of active Fragments " + fragmentManagerState.f1612a);
                }
                this.F.b(uVar3);
                uVar3.x = this;
                p0 p0Var2 = new p0(yVar, iVar, uVar3);
                p0Var2.f1722e = 1;
                p0Var2.k();
                uVar3.f1764r = true;
                p0Var2.k();
            }
        }
        ArrayList<String> arrayList = fragmentManagerState.f1613b;
        ((ArrayList) iVar.f1676a).clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                u uVarC = iVar.c(str);
                if (uVarC == null) {
                    throw new IllegalStateException(dc.a.u("No instantiated fragment for (", str, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + uVarC);
                }
                iVar.b(uVarC);
            }
        }
        u uVar4 = null;
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList(fragmentManagerState.c.length);
            int i11 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.c;
                if (i11 >= backStackStateArr.length) {
                    break;
                }
                BackStackState backStackState = backStackStateArr[i11];
                backStackState.getClass();
                a aVar = new a(this);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int[] iArr = backStackState.f1592a;
                    if (i12 >= iArr.length) {
                        break;
                    }
                    r0 r0Var = new r0();
                    int i14 = i12 + 1;
                    r0Var.f1736a = iArr[i12];
                    if (Log.isLoggable("FragmentManager", i9)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i13 + " base fragment #" + iArr[i14]);
                    }
                    String str2 = (String) backStackState.f1593b.get(i13);
                    if (str2 != null) {
                        r0Var.f1737b = iVar.c(str2);
                    } else {
                        r0Var.f1737b = uVar4;
                    }
                    r0Var.f1740g = Lifecycle$State.values()[backStackState.c[i13]];
                    r0Var.f1741h = Lifecycle$State.values()[backStackState.d[i13]];
                    int i15 = iArr[i14];
                    r0Var.c = i15;
                    int i16 = iArr[i12 + 2];
                    r0Var.d = i16;
                    int i17 = i12 + 4;
                    int i18 = iArr[i12 + 3];
                    r0Var.f1738e = i18;
                    i12 += 5;
                    int i19 = iArr[i17];
                    r0Var.f1739f = i19;
                    aVar.f1635b = i15;
                    aVar.c = i16;
                    aVar.d = i18;
                    aVar.f1636e = i19;
                    aVar.b(r0Var);
                    i13++;
                    uVar4 = null;
                    i9 = 2;
                }
                aVar.f1637f = backStackState.f1594e;
                aVar.f1640i = backStackState.f1595f;
                aVar.f1650s = backStackState.f1596g;
                aVar.f1638g = true;
                aVar.f1641j = backStackState.f1597h;
                aVar.f1642k = backStackState.f1598i;
                aVar.f1643l = backStackState.f1599j;
                aVar.f1644m = backStackState.f1600p;
                aVar.f1645n = backStackState.f1601r;
                aVar.f1646o = backStackState.f1602s;
                aVar.f1647p = backStackState.f1603t;
                aVar.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sbR = androidx.view.e.r(i11, "restoreAllState: back stack #", " (index ");
                    sbR.append(aVar.f1650s);
                    sbR.append("): ");
                    sbR.append(aVar);
                    Log.v("FragmentManager", sbR.toString());
                    PrintWriter printWriter = new PrintWriter(new t0());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVar);
                i11++;
                i9 = 2;
                uVar4 = null;
            }
            i10 = 0;
        } else {
            i10 = 0;
            this.d = null;
        }
        this.f1689i.set(fragmentManagerState.d);
        String str3 = fragmentManagerState.f1614e;
        if (str3 != null) {
            u uVarC2 = iVar.c(str3);
            this.f1697q = uVarC2;
            n(uVarC2);
        }
        ArrayList arrayList2 = fragmentManagerState.f1615f;
        if (arrayList2 != null) {
            while (i10 < arrayList2.size()) {
                Bundle bundle = (Bundle) fragmentManagerState.f1616g.get(i10);
                bundle.setClassLoader(this.f1694n.f1785j.getClassLoader());
                this.f1690j.put(arrayList2.get(i10), bundle);
                i10++;
            }
        }
        this.f1703w = new ArrayDeque(fragmentManagerState.f1617h);
    }

    public final Parcelable P() {
        int i9;
        BackStackState[] backStackStateArr;
        ArrayList arrayList;
        int size;
        A();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((l) it.next()).e();
        }
        u(true);
        this.f1704y = true;
        this.F.f1712h = true;
        i iVar = this.c;
        iVar.getClass();
        HashMap map = (HashMap) iVar.f1677b;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it2 = map.values().iterator();
        while (true) {
            backStackStateArr = null;
            backStackStateArr = null;
            if (!it2.hasNext()) {
                break;
            }
            p0 p0Var = (p0) it2.next();
            if (p0Var != null) {
                u uVar = p0Var.c;
                FragmentState fragmentState = new FragmentState(uVar);
                if (uVar.f1755a <= -1 || fragmentState.f1628s != null) {
                    fragmentState.f1628s = uVar.f1756b;
                } else {
                    Bundle bundle = new Bundle();
                    uVar.J(bundle);
                    uVar.V.e(bundle);
                    Parcelable parcelableP = uVar.f1771z.P();
                    if (parcelableP != null) {
                        bundle.putParcelable("android:support:fragments", parcelableP);
                    }
                    p0Var.f1720a.j(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (uVar.L != null) {
                        p0Var.o();
                    }
                    if (uVar.c != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", uVar.c);
                    }
                    if (uVar.d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", uVar.d);
                    }
                    if (!uVar.N) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", uVar.N);
                    }
                    fragmentState.f1628s = bundle2;
                    if (uVar.f1760h != null) {
                        if (bundle2 == null) {
                            fragmentState.f1628s = new Bundle();
                        }
                        fragmentState.f1628s.putString("android:target_state", uVar.f1760h);
                        int i10 = uVar.f1761i;
                        if (i10 != 0) {
                            fragmentState.f1628s.putInt("android:target_req_state", i10);
                        }
                    }
                }
                arrayList2.add(fragmentState);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + uVar + ": " + fragmentState.f1628s);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        i iVar2 = this.c;
        synchronized (((ArrayList) iVar2.f1676a)) {
            try {
                if (((ArrayList) iVar2.f1676a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) iVar2.f1676a).size());
                    for (u uVar2 : (ArrayList) iVar2.f1676a) {
                        arrayList.add(uVar2.f1757e);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + uVar2.f1757e + "): " + uVar2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (i9 = 0; i9 < size; i9++) {
                backStackStateArr[i9] = new BackStackState((a) this.d.get(i9));
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sbR = androidx.view.e.r(i9, "saveAllState: adding back stack #", ": ");
                    sbR.append(this.d.get(i9));
                    Log.v("FragmentManager", sbR.toString());
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f1612a = arrayList2;
        fragmentManagerState.f1613b = arrayList;
        fragmentManagerState.c = backStackStateArr;
        fragmentManagerState.d = this.f1689i.get();
        u uVar3 = this.f1697q;
        if (uVar3 != null) {
            fragmentManagerState.f1614e = uVar3.f1757e;
        }
        fragmentManagerState.f1615f.addAll(this.f1690j.keySet());
        fragmentManagerState.f1616g.addAll(this.f1690j.values());
        fragmentManagerState.f1617h = new ArrayList(this.f1703w);
        return fragmentManagerState;
    }

    public final void Q() {
        synchronized (this.f1683a) {
            try {
                if (this.f1683a.size() == 1) {
                    this.f1694n.f1786p.removeCallbacks(this.G);
                    this.f1694n.f1786p.post(this.G);
                    X();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R(u uVar, boolean z10) {
        ViewGroup viewGroupB = B(uVar);
        if (viewGroupB == null || !(viewGroupB instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupB).setDrawDisappearingViewsLast(!z10);
    }

    public final void S(u uVar, Lifecycle$State lifecycle$State) {
        if (uVar.equals(this.c.c(uVar.f1757e)) && (uVar.f1770y == null || uVar.x == this)) {
            uVar.R = lifecycle$State;
            return;
        }
        throw new IllegalArgumentException("Fragment " + uVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void T(u uVar) {
        if (uVar != null) {
            if (!uVar.equals(this.c.c(uVar.f1757e)) || (uVar.f1770y != null && uVar.x != this)) {
                throw new IllegalArgumentException("Fragment " + uVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        u uVar2 = this.f1697q;
        this.f1697q = uVar;
        n(uVar2);
        n(this.f1697q);
    }

    public final void U(u uVar) {
        ViewGroup viewGroupB = B(uVar);
        if (viewGroupB != null) {
            s sVar = uVar.O;
            if ((sVar == null ? 0 : sVar.f1744e) + (sVar == null ? 0 : sVar.d) + (sVar == null ? 0 : sVar.c) + (sVar == null ? 0 : sVar.f1743b) > 0) {
                int i9 = R$id.visible_removing_fragment_view_tag;
                if (viewGroupB.getTag(i9) == null) {
                    viewGroupB.setTag(i9, uVar);
                }
                u uVar2 = (u) viewGroupB.getTag(i9);
                s sVar2 = uVar.O;
                boolean z10 = sVar2 != null ? sVar2.f1742a : false;
                if (uVar2.O == null) {
                    return;
                }
                uVar2.h().f1742a = z10;
            }
        }
    }

    public final void W() {
        for (p0 p0Var : this.c.e()) {
            u uVar = p0Var.c;
            if (uVar.M) {
                if (this.f1684b) {
                    this.B = true;
                } else {
                    uVar.M = false;
                    p0Var.k();
                }
            }
        }
    }

    public final void X() {
        synchronized (this.f1683a) {
            try {
                if (!this.f1683a.isEmpty()) {
                    d0 d0Var = this.f1688h;
                    d0Var.f1660a = true;
                    androidx.view.j jVar = d0Var.c;
                    if (jVar != null) {
                        jVar.accept(Boolean.TRUE);
                    }
                    return;
                }
                d0 d0Var2 = this.f1688h;
                ArrayList arrayList = this.d;
                boolean z10 = (arrayList != null ? arrayList.size() : 0) > 0 && H(this.f1696p);
                d0Var2.f1660a = z10;
                androidx.view.j jVar2 = d0Var2.c;
                if (jVar2 != null) {
                    jVar2.accept(Boolean.valueOf(z10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p0 a(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + uVar);
        }
        p0 p0VarF = f(uVar);
        uVar.x = this;
        i iVar = this.c;
        iVar.g(p0VarF);
        if (!uVar.F) {
            iVar.b(uVar);
            uVar.f1764r = false;
            if (uVar.L == null) {
                uVar.P = false;
            }
            if (F(uVar)) {
                this.x = true;
            }
        }
        return p0VarF;
    }

    public final void b(x xVar, s4.a aVar, u uVar) {
        l0 l0Var;
        if (this.f1694n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1694n = xVar;
        this.f1695o = aVar;
        this.f1696p = uVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1692l;
        if (uVar != null) {
            copyOnWriteArrayList.add(new g0(uVar));
        } else if (xVar != null) {
            copyOnWriteArrayList.add(xVar);
        }
        if (this.f1696p != null) {
            X();
        }
        if (xVar != null) {
            androidx.view.n nVar = xVar.f1788s.f315g;
            this.f1687g = nVar;
            nVar.a(uVar != null ? uVar : xVar, this.f1688h);
        }
        if (uVar != null) {
            l0 l0Var2 = uVar.x.F;
            HashMap map = l0Var2.d;
            l0 l0Var3 = (l0) map.get(uVar.f1757e);
            if (l0Var3 == null) {
                l0Var3 = new l0(l0Var2.f1710f);
                map.put(uVar.f1757e, l0Var3);
            }
            this.F = l0Var3;
        } else if (xVar != null) {
            y0 store = xVar.f1788s.Q();
            kotlin.jvm.internal.j.g(store, "store");
            h0.a defaultCreationExtras = h0.a.f9362b;
            kotlin.jvm.internal.j.g(defaultCreationExtras, "defaultCreationExtras");
            String canonicalName = l0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            String key = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            kotlin.jvm.internal.j.g(key, "key");
            HashMap map2 = store.f1862a;
            androidx.lifecycle.w0 w0Var = (androidx.lifecycle.w0) map2.get(key);
            if (!l0.class.isInstance(w0Var)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(defaultCreationExtras.f9363a);
                linkedHashMap.put(x0.f1861b, key);
                try {
                    l0Var = new l0(true);
                } catch (AbstractMethodError unused) {
                    l0Var = new l0(true);
                }
                w0Var = l0Var;
                androidx.lifecycle.w0 w0Var2 = (androidx.lifecycle.w0) map2.put(key, w0Var);
                if (w0Var2 != null) {
                    w0Var2.a();
                }
            } else if (w0Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            }
            this.F = (l0) w0Var;
        } else {
            this.F = new l0(false);
        }
        l0 l0Var4 = this.F;
        l0Var4.f1712h = this.f1704y || this.f1705z;
        this.c.c = l0Var4;
        x xVar2 = this.f1694n;
        if (xVar2 != null) {
            androidx.view.g gVar = xVar2.f1788s.f317i;
            String strD = androidx.view.e.D("FragmentManager:", uVar != null ? androidx.view.e.p(new StringBuilder(), uVar.f1757e, ":") : "");
            this.f1700t = gVar.d(androidx.view.e.l(strD, "StartActivityForResult"), new h0(2), new c0(this, 2));
            this.f1701u = gVar.d(androidx.view.e.l(strD, "StartIntentSenderForResult"), new h0(0), new c0(this, 0));
            this.f1702v = gVar.d(androidx.view.e.l(strD, "RequestPermissions"), new h0(1), new c0(this, 1));
        }
    }

    public final void c(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + uVar);
        }
        if (uVar.F) {
            uVar.F = false;
            if (uVar.f1763p) {
                return;
            }
            this.c.b(uVar);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + uVar);
            }
            if (F(uVar)) {
                this.x = true;
            }
        }
    }

    public final void d() {
        this.f1684b = false;
        this.D.clear();
        this.C.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.e().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((p0) it.next()).c.K;
            if (viewGroup != null) {
                hashSet.add(l.f(viewGroup, D()));
            }
        }
        return hashSet;
    }

    public final p0 f(u uVar) {
        String str = uVar.f1757e;
        i iVar = this.c;
        p0 p0Var = (p0) ((HashMap) iVar.f1677b).get(str);
        if (p0Var != null) {
            return p0Var;
        }
        p0 p0Var2 = new p0(this.f1691k, iVar, uVar);
        p0Var2.m(this.f1694n.f1785j.getClassLoader());
        p0Var2.f1722e = this.f1693m;
        return p0Var2;
    }

    public final void g(u uVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + uVar);
        }
        if (uVar.F) {
            return;
        }
        uVar.F = true;
        if (uVar.f1763p) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + uVar);
            }
            i iVar = this.c;
            synchronized (((ArrayList) iVar.f1676a)) {
                ((ArrayList) iVar.f1676a).remove(uVar);
            }
            uVar.f1763p = false;
            if (F(uVar)) {
                this.x = true;
            }
            U(uVar);
        }
    }

    public final void h() {
        for (u uVar : this.c.f()) {
            if (uVar != null) {
                uVar.J = true;
                uVar.f1771z.h();
            }
        }
    }

    public final boolean i() {
        if (this.f1693m < 1) {
            return false;
        }
        for (u uVar : this.c.f()) {
            if (uVar != null) {
                if (!uVar.E ? uVar.f1771z.i() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        boolean zJ;
        boolean z10;
        if (this.f1693m < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z11 = false;
        for (u uVar : this.c.f()) {
            if (uVar != null && G(uVar)) {
                if (uVar.E) {
                    zJ = false;
                } else {
                    if (uVar.H && uVar.I) {
                        uVar.A(menu);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zJ = z10 | uVar.f1771z.j(menu, menuInflater);
                }
                if (zJ) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(uVar);
                    z11 = true;
                }
            }
        }
        if (this.f1685e != null) {
            for (int i9 = 0; i9 < this.f1685e.size(); i9++) {
                u uVar2 = (u) this.f1685e.get(i9);
                if (arrayList == null || !arrayList.contains(uVar2)) {
                    uVar2.getClass();
                }
            }
        }
        this.f1685e = arrayList;
        return z11;
    }

    public final void k() {
        this.A = true;
        u(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((l) it.next()).e();
        }
        p(-1);
        this.f1694n = null;
        this.f1695o = null;
        this.f1696p = null;
        if (this.f1687g != null) {
            Iterator it2 = this.f1688h.f1661b.iterator();
            while (it2.hasNext()) {
                ((androidx.view.a) it2.next()).cancel();
            }
            this.f1687g = null;
        }
        androidx.view.result.c cVar = this.f1700t;
        if (cVar != null) {
            cVar.c.f(cVar.f356b);
            androidx.view.result.c cVar2 = this.f1701u;
            cVar2.c.f(cVar2.f356b);
            androidx.view.result.c cVar3 = this.f1702v;
            cVar3.c.f(cVar3.f356b);
        }
    }

    public final boolean l(MenuItem menuItem) {
        if (this.f1693m < 1) {
            return false;
        }
        for (u uVar : this.c.f()) {
            if (uVar != null) {
                if (uVar.E ? false : (uVar.H && uVar.I && uVar.G(menuItem)) ? true : uVar.f1771z.l(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void m() {
        if (this.f1693m < 1) {
            return;
        }
        for (u uVar : this.c.f()) {
            if (uVar != null && !uVar.E) {
                uVar.f1771z.m();
            }
        }
    }

    public final void n(u uVar) {
        if (uVar != null) {
            if (uVar.equals(this.c.c(uVar.f1757e))) {
                uVar.x.getClass();
                boolean zH = H(uVar);
                Boolean bool = uVar.f1762j;
                if (bool == null || bool.booleanValue() != zH) {
                    uVar.f1762j = Boolean.valueOf(zH);
                    k0 k0Var = uVar.f1771z;
                    k0Var.X();
                    k0Var.n(k0Var.f1697q);
                }
            }
        }
    }

    public final boolean o() {
        boolean z10 = false;
        if (this.f1693m < 1) {
            return false;
        }
        for (u uVar : this.c.f()) {
            if (uVar != null && G(uVar)) {
                boolean zO = false;
                if (!uVar.E) {
                    if (uVar.H && uVar.I) {
                        zO = true;
                    }
                    zO |= uVar.f1771z.o();
                }
                if (zO) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    public final void p(int i9) {
        try {
            this.f1684b = true;
            for (p0 p0Var : ((HashMap) this.c.f1677b).values()) {
                if (p0Var != null) {
                    p0Var.f1722e = i9;
                }
            }
            I(i9, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((l) it.next()).e();
            }
            this.f1684b = false;
            u(true);
        } catch (Throwable th) {
            this.f1684b = false;
            throw th;
        }
    }

    public final void q() {
        if (this.B) {
            this.B = false;
            W();
        }
    }

    public final void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strL = androidx.view.e.l(str, "    ");
        i iVar = this.c;
        iVar.getClass();
        String str2 = str + "    ";
        HashMap map = (HashMap) iVar.f1677b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (p0 p0Var : map.values()) {
                printWriter.print(str);
                if (p0Var != null) {
                    u uVar = p0Var.c;
                    printWriter.println(uVar);
                    uVar.getClass();
                    printWriter.print(str2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(uVar.B));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(uVar.C));
                    printWriter.print(" mTag=");
                    printWriter.println(uVar.D);
                    printWriter.print(str2);
                    printWriter.print("mState=");
                    printWriter.print(uVar.f1755a);
                    printWriter.print(" mWho=");
                    printWriter.print(uVar.f1757e);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(uVar.f1769w);
                    printWriter.print(str2);
                    printWriter.print("mAdded=");
                    printWriter.print(uVar.f1763p);
                    printWriter.print(" mRemoving=");
                    printWriter.print(uVar.f1764r);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(uVar.f1765s);
                    printWriter.print(" mInLayout=");
                    printWriter.println(uVar.f1766t);
                    printWriter.print(str2);
                    printWriter.print("mHidden=");
                    printWriter.print(uVar.E);
                    printWriter.print(" mDetached=");
                    printWriter.print(uVar.F);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(uVar.I);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(uVar.H);
                    printWriter.print(str2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(uVar.G);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(uVar.N);
                    if (uVar.x != null) {
                        printWriter.print(str2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(uVar.x);
                    }
                    if (uVar.f1770y != null) {
                        printWriter.print(str2);
                        printWriter.print("mHost=");
                        printWriter.println(uVar.f1770y);
                    }
                    if (uVar.A != null) {
                        printWriter.print(str2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(uVar.A);
                    }
                    if (uVar.f1758f != null) {
                        printWriter.print(str2);
                        printWriter.print("mArguments=");
                        printWriter.println(uVar.f1758f);
                    }
                    if (uVar.f1756b != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(uVar.f1756b);
                    }
                    if (uVar.c != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(uVar.c);
                    }
                    if (uVar.d != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(uVar.d);
                    }
                    Object objQ = uVar.q();
                    if (objQ != null) {
                        printWriter.print(str2);
                        printWriter.print("mTarget=");
                        printWriter.print(objQ);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(uVar.f1761i);
                    }
                    printWriter.print(str2);
                    printWriter.print("mPopDirection=");
                    s sVar = uVar.O;
                    printWriter.println(sVar == null ? false : sVar.f1742a);
                    s sVar2 = uVar.O;
                    if ((sVar2 == null ? 0 : sVar2.f1743b) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getEnterAnim=");
                        s sVar3 = uVar.O;
                        printWriter.println(sVar3 == null ? 0 : sVar3.f1743b);
                    }
                    s sVar4 = uVar.O;
                    if ((sVar4 == null ? 0 : sVar4.c) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getExitAnim=");
                        s sVar5 = uVar.O;
                        printWriter.println(sVar5 == null ? 0 : sVar5.c);
                    }
                    s sVar6 = uVar.O;
                    if ((sVar6 == null ? 0 : sVar6.d) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopEnterAnim=");
                        s sVar7 = uVar.O;
                        printWriter.println(sVar7 == null ? 0 : sVar7.d);
                    }
                    s sVar8 = uVar.O;
                    if ((sVar8 == null ? 0 : sVar8.f1744e) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopExitAnim=");
                        s sVar9 = uVar.O;
                        printWriter.println(sVar9 != null ? sVar9.f1744e : 0);
                    }
                    if (uVar.K != null) {
                        printWriter.print(str2);
                        printWriter.print("mContainer=");
                        printWriter.println(uVar.K);
                    }
                    if (uVar.L != null) {
                        printWriter.print(str2);
                        printWriter.print("mView=");
                        printWriter.println(uVar.L);
                    }
                    if (uVar.k() != null) {
                        new a8.d(uVar, uVar.Q()).l(printWriter, str2);
                    }
                    printWriter.print(str2);
                    printWriter.println("Child " + uVar.f1771z + ":");
                    uVar.f1771z.r(androidx.view.e.l(str2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) iVar.f1676a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i9 = 0; i9 < size3; i9++) {
                u uVar2 = (u) arrayList.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(uVar2.toString());
            }
        }
        ArrayList arrayList2 = this.f1685e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                u uVar3 = (u) this.f1685e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(uVar3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strL, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1689i.get());
        synchronized (this.f1683a) {
            try {
                int size4 = this.f1683a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (i0) this.f1683a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1694n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1695o);
        if (this.f1696p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1696p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1693m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1704y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1705z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.A);
        if (this.x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.x);
        }
    }

    public final void s(i0 i0Var, boolean z10) {
        if (!z10) {
            if (this.f1694n == null) {
                if (!this.A) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f1704y || this.f1705z) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1683a) {
            try {
                if (this.f1694n == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1683a.add(i0Var);
                    Q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(boolean z10) {
        if (this.f1684b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1694n == null) {
            if (!this.A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1694n.f1786p.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && (this.f1704y || this.f1705z)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.C == null) {
            this.C = new ArrayList();
            this.D = new ArrayList();
        }
        this.f1684b = false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        u uVar = this.f1696p;
        if (uVar != null) {
            sb2.append(uVar.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f1696p)));
            sb2.append("}");
        } else {
            x xVar = this.f1694n;
            if (xVar != null) {
                sb2.append(xVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f1694n)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final boolean u(boolean z10) {
        boolean zA;
        t(z10);
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = this.C;
            ArrayList arrayList2 = this.D;
            synchronized (this.f1683a) {
                try {
                    if (this.f1683a.isEmpty()) {
                        zA = false;
                    } else {
                        int size = this.f1683a.size();
                        zA = false;
                        for (int i9 = 0; i9 < size; i9++) {
                            zA |= ((i0) this.f1683a.get(i9)).a(arrayList, arrayList2);
                        }
                        this.f1683a.clear();
                        this.f1694n.f1786p.removeCallbacks(this.G);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!zA) {
                X();
                q();
                ((HashMap) this.c.f1677b).values().removeAll(Collections.singleton(null));
                return z11;
            }
            z11 = true;
            this.f1684b = true;
            try {
                N(this.C, this.D);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    public final void v(a aVar, boolean z10) {
        if (z10 && (this.f1694n == null || this.A)) {
            return;
        }
        t(z10);
        aVar.a(this.C, this.D);
        this.f1684b = true;
        try {
            N(this.C, this.D);
            d();
            X();
            q();
            ((HashMap) this.c.f1677b).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    public final void w(ArrayList arrayList, ArrayList arrayList2, int i9, int i10) {
        ViewGroup viewGroup;
        i iVar;
        i iVar2;
        int i11;
        ArrayList arrayList3 = arrayList;
        boolean z10 = ((a) arrayList3.get(i9)).f1647p;
        ArrayList arrayList4 = this.E;
        if (arrayList4 == null) {
            this.E = new ArrayList();
        } else {
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.E;
        i iVar3 = this.c;
        arrayList5.addAll(iVar3.f());
        u uVar = this.f1697q;
        int i12 = i9;
        boolean z11 = false;
        while (true) {
            int i13 = 1;
            if (i12 >= i10) {
                i iVar4 = iVar3;
                this.E.clear();
                if (!z10 && this.f1693m >= 1) {
                    for (int i14 = i9; i14 < i10; i14++) {
                        Iterator it = ((a) arrayList.get(i14)).f1634a.iterator();
                        while (it.hasNext()) {
                            u uVar2 = ((r0) it.next()).f1737b;
                            if (uVar2 == null || uVar2.x == null) {
                                iVar = iVar4;
                            } else {
                                iVar = iVar4;
                                iVar.g(f(uVar2));
                            }
                            iVar4 = iVar;
                        }
                    }
                }
                for (int i15 = i9; i15 < i10; i15++) {
                    a aVar = (a) arrayList.get(i15);
                    if (((Boolean) arrayList2.get(i15)).booleanValue()) {
                        aVar.c(-1);
                        ArrayList arrayList6 = aVar.f1634a;
                        for (int size = arrayList6.size() - 1; size >= 0; size--) {
                            r0 r0Var = (r0) arrayList6.get(size);
                            u uVar3 = r0Var.f1737b;
                            if (uVar3 != null) {
                                if (uVar3.O != null) {
                                    uVar3.h().f1742a = true;
                                }
                                int i16 = aVar.f1637f;
                                int i17 = 8194;
                                if (i16 != 4097) {
                                    i17 = i16 != 4099 ? i16 != 8194 ? 0 : 4097 : 4099;
                                }
                                if (uVar3.O != null || i17 != 0) {
                                    uVar3.h();
                                    uVar3.O.f1745f = i17;
                                }
                                uVar3.h();
                                uVar3.O.getClass();
                            }
                            int i18 = r0Var.f1736a;
                            k0 k0Var = aVar.f1648q;
                            switch (i18) {
                                case 1:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.R(uVar3, true);
                                    k0Var.M(uVar3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + r0Var.f1736a);
                                case 3:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.a(uVar3);
                                    break;
                                case 4:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.getClass();
                                    V(uVar3);
                                    break;
                                case 5:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.R(uVar3, true);
                                    k0Var.E(uVar3);
                                    break;
                                case 6:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.c(uVar3);
                                    break;
                                case 7:
                                    uVar3.X(r0Var.c, r0Var.d, r0Var.f1738e, r0Var.f1739f);
                                    k0Var.R(uVar3, true);
                                    k0Var.g(uVar3);
                                    break;
                                case 8:
                                    k0Var.T(null);
                                    break;
                                case 9:
                                    k0Var.T(uVar3);
                                    break;
                                case 10:
                                    k0Var.S(uVar3, r0Var.f1740g);
                                    break;
                            }
                        }
                    } else {
                        aVar.c(1);
                        ArrayList arrayList7 = aVar.f1634a;
                        int size2 = arrayList7.size();
                        for (int i19 = 0; i19 < size2; i19++) {
                            r0 r0Var2 = (r0) arrayList7.get(i19);
                            u uVar4 = r0Var2.f1737b;
                            if (uVar4 != null) {
                                if (uVar4.O != null) {
                                    uVar4.h().f1742a = false;
                                }
                                int i20 = aVar.f1637f;
                                if (uVar4.O != null || i20 != 0) {
                                    uVar4.h();
                                    uVar4.O.f1745f = i20;
                                }
                                uVar4.h();
                                uVar4.O.getClass();
                            }
                            int i21 = r0Var2.f1736a;
                            k0 k0Var2 = aVar.f1648q;
                            switch (i21) {
                                case 1:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.R(uVar4, false);
                                    k0Var2.a(uVar4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + r0Var2.f1736a);
                                case 3:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.M(uVar4);
                                    break;
                                case 4:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.E(uVar4);
                                    break;
                                case 5:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.R(uVar4, false);
                                    V(uVar4);
                                    break;
                                case 6:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.g(uVar4);
                                    break;
                                case 7:
                                    uVar4.X(r0Var2.c, r0Var2.d, r0Var2.f1738e, r0Var2.f1739f);
                                    k0Var2.R(uVar4, false);
                                    k0Var2.c(uVar4);
                                    break;
                                case 8:
                                    k0Var2.T(uVar4);
                                    break;
                                case 9:
                                    k0Var2.T(null);
                                    break;
                                case 10:
                                    k0Var2.S(uVar4, r0Var2.f1741h);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                for (int i22 = i9; i22 < i10; i22++) {
                    a aVar2 = (a) arrayList.get(i22);
                    if (zBooleanValue) {
                        for (int size3 = aVar2.f1634a.size() - 1; size3 >= 0; size3--) {
                            u uVar5 = ((r0) aVar2.f1634a.get(size3)).f1737b;
                            if (uVar5 != null) {
                                f(uVar5).k();
                            }
                        }
                    } else {
                        Iterator it2 = aVar2.f1634a.iterator();
                        while (it2.hasNext()) {
                            u uVar6 = ((r0) it2.next()).f1737b;
                            if (uVar6 != null) {
                                f(uVar6).k();
                            }
                        }
                    }
                }
                I(this.f1693m, true);
                HashSet<l> hashSet = new HashSet();
                for (int i23 = i9; i23 < i10; i23++) {
                    Iterator it3 = ((a) arrayList.get(i23)).f1634a.iterator();
                    while (it3.hasNext()) {
                        u uVar7 = ((r0) it3.next()).f1737b;
                        if (uVar7 != null && (viewGroup = uVar7.K) != null) {
                            hashSet.add(l.f(viewGroup, D()));
                        }
                    }
                }
                for (l lVar : hashSet) {
                    lVar.d = zBooleanValue;
                    synchronized (lVar.f1707b) {
                        try {
                            lVar.g();
                            lVar.f1708e = false;
                            for (int size4 = lVar.f1707b.size() - 1; size4 >= 0; size4--) {
                                w0 w0Var = (w0) lVar.f1707b.get(size4);
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom = SpecialEffectsController$Operation$State.from(w0Var.c.L);
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$State = w0Var.f1778a;
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
                                if (specialEffectsController$Operation$State == specialEffectsController$Operation$State2 && specialEffectsController$Operation$StateFrom != specialEffectsController$Operation$State2) {
                                    w0Var.c.getClass();
                                    lVar.f1708e = false;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    lVar.c();
                }
                for (int i24 = i9; i24 < i10; i24++) {
                    a aVar3 = (a) arrayList.get(i24);
                    if (((Boolean) arrayList2.get(i24)).booleanValue() && aVar3.f1650s >= 0) {
                        aVar3.f1650s = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList3.get(i12);
            if (((Boolean) arrayList2.get(i12)).booleanValue()) {
                iVar2 = iVar3;
                int i25 = 1;
                ArrayList arrayList8 = this.E;
                ArrayList arrayList9 = aVar4.f1634a;
                int size5 = arrayList9.size() - 1;
                while (size5 >= 0) {
                    r0 r0Var3 = (r0) arrayList9.get(size5);
                    int i26 = r0Var3.f1736a;
                    if (i26 != i25) {
                        if (i26 != 3) {
                            switch (i26) {
                                case 6:
                                    arrayList8.add(r0Var3.f1737b);
                                    break;
                                case 8:
                                    uVar = null;
                                    break;
                                case 9:
                                    uVar = r0Var3.f1737b;
                                    break;
                                case 10:
                                    r0Var3.f1741h = r0Var3.f1740g;
                                    break;
                            }
                        } else {
                            arrayList8.add(r0Var3.f1737b);
                        }
                        size5--;
                        i25 = 1;
                    }
                    arrayList8.remove(r0Var3.f1737b);
                    size5--;
                    i25 = 1;
                }
            } else {
                ArrayList arrayList10 = this.E;
                int i27 = 0;
                while (true) {
                    ArrayList arrayList11 = aVar4.f1634a;
                    if (i27 < arrayList11.size()) {
                        r0 r0Var4 = (r0) arrayList11.get(i27);
                        int i28 = r0Var4.f1736a;
                        if (i28 != i13) {
                            if (i28 != 2) {
                                if (i28 == 3 || i28 == 6) {
                                    arrayList10.remove(r0Var4.f1737b);
                                    u uVar8 = r0Var4.f1737b;
                                    if (uVar8 == uVar) {
                                        arrayList11.add(i27, new r0(9, uVar8));
                                        i27++;
                                        iVar3 = iVar3;
                                        i11 = 1;
                                        uVar = null;
                                    }
                                } else if (i28 == 7) {
                                    i11 = 1;
                                } else if (i28 == 8) {
                                    arrayList11.add(i27, new r0(9, uVar));
                                    i27++;
                                    uVar = r0Var4.f1737b;
                                }
                                iVar3 = iVar3;
                                i11 = 1;
                            } else {
                                u uVar9 = r0Var4.f1737b;
                                int i29 = uVar9.C;
                                int size6 = arrayList10.size() - 1;
                                boolean z12 = false;
                                while (size6 >= 0) {
                                    i iVar5 = iVar3;
                                    u uVar10 = (u) arrayList10.get(size6);
                                    if (uVar10.C == i29) {
                                        if (uVar10 == uVar9) {
                                            z12 = true;
                                        } else {
                                            if (uVar10 == uVar) {
                                                arrayList11.add(i27, new r0(9, uVar10));
                                                i27++;
                                                uVar = null;
                                            }
                                            r0 r0Var5 = new r0(3, uVar10);
                                            r0Var5.c = r0Var4.c;
                                            r0Var5.f1738e = r0Var4.f1738e;
                                            r0Var5.d = r0Var4.d;
                                            r0Var5.f1739f = r0Var4.f1739f;
                                            arrayList11.add(i27, r0Var5);
                                            arrayList10.remove(uVar10);
                                            i27++;
                                            uVar = uVar;
                                        }
                                    }
                                    size6--;
                                    iVar3 = iVar5;
                                }
                                iVar3 = iVar3;
                                i11 = 1;
                                if (z12) {
                                    arrayList11.remove(i27);
                                    i27--;
                                } else {
                                    r0Var4.f1736a = 1;
                                    arrayList10.add(uVar9);
                                }
                            }
                            i27 += i11;
                            i13 = i11;
                            iVar3 = iVar3;
                        } else {
                            i11 = i13;
                        }
                        arrayList10.add(r0Var4.f1737b);
                        i27 += i11;
                        i13 = i11;
                        iVar3 = iVar3;
                    } else {
                        iVar2 = iVar3;
                    }
                }
            }
            z11 = z11 || aVar4.f1638g;
            i12++;
            arrayList3 = arrayList;
            iVar3 = iVar2;
        }
    }

    public final void x(ArrayList arrayList, ArrayList arrayList2) {
    }

    public final u y(int i9) {
        i iVar = this.c;
        ArrayList arrayList = (ArrayList) iVar.f1676a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u uVar = (u) arrayList.get(size);
            if (uVar != null && uVar.B == i9) {
                return uVar;
            }
        }
        for (p0 p0Var : ((HashMap) iVar.f1677b).values()) {
            if (p0Var != null) {
                u uVar2 = p0Var.c;
                if (uVar2.B == i9) {
                    return uVar2;
                }
            }
        }
        return null;
    }

    public final u z(String str) {
        i iVar = this.c;
        ArrayList arrayList = (ArrayList) iVar.f1676a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u uVar = (u) arrayList.get(size);
            if (uVar != null && str.equals(uVar.D)) {
                return uVar;
            }
        }
        for (p0 p0Var : ((HashMap) iVar.f1677b).values()) {
            if (p0Var != null) {
                u uVar2 = p0Var.c;
                if (str.equals(uVar2.D)) {
                    return uVar2;
                }
            }
        }
        return null;
    }
}
