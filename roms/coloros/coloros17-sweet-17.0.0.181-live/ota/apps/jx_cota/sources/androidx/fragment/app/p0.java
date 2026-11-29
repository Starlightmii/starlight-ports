package androidx.fragment.app;

import android.content.res.Configuration;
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
import com.heytap.mcssdk.constant.MessageConstant;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public androidx.activity.result.d A;
    public androidx.activity.result.d B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public r0 L;
    public final f M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1567b;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1569e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.activity.q f1571g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f1575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f1576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g0 f1577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g0 f1578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g0 f1579p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final g0 f1580q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i0 f1581r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1582s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d0 f1583t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c0 f1584u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Fragment f1585v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Fragment f1586w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j0 f1587x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k0 f1588y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.activity.result.d f1589z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1566a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f1568c = new v0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f1570f = new f0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a8.a f1572h = new a8.a(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1573i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f1574k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.fragment.app.g0] */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.fragment.app.g0] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.g0] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.g0] */
    public p0() {
        Collections.synchronizedMap(new HashMap());
        this.f1575l = new e(this);
        this.f1576m = new CopyOnWriteArrayList();
        final int i7 = 0;
        this.f1577n = new h0.a(this) { // from class: androidx.fragment.app.g0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p0 f1521b;

            {
                this.f1521b = this;
            }

            @Override // h0.a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        p0 p0Var = this.f1521b;
                        if (p0Var.I()) {
                            p0Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        p0 p0Var2 = this.f1521b;
                        if (p0Var2.I() && num.intValue() == 80) {
                            p0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        w.i iVar = (w.i) obj;
                        p0 p0Var3 = this.f1521b;
                        if (p0Var3.I()) {
                            p0Var3.m(iVar.f9890a, false);
                        }
                        break;
                    default:
                        w.l lVar = (w.l) obj;
                        p0 p0Var4 = this.f1521b;
                        if (p0Var4.I()) {
                            p0Var4.r(lVar.f9891a, false);
                        }
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f1578o = new h0.a(this) { // from class: androidx.fragment.app.g0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p0 f1521b;

            {
                this.f1521b = this;
            }

            @Override // h0.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        p0 p0Var = this.f1521b;
                        if (p0Var.I()) {
                            p0Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        p0 p0Var2 = this.f1521b;
                        if (p0Var2.I() && num.intValue() == 80) {
                            p0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        w.i iVar = (w.i) obj;
                        p0 p0Var3 = this.f1521b;
                        if (p0Var3.I()) {
                            p0Var3.m(iVar.f9890a, false);
                        }
                        break;
                    default:
                        w.l lVar = (w.l) obj;
                        p0 p0Var4 = this.f1521b;
                        if (p0Var4.I()) {
                            p0Var4.r(lVar.f9891a, false);
                        }
                        break;
                }
            }
        };
        final int i11 = 2;
        this.f1579p = new h0.a(this) { // from class: androidx.fragment.app.g0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p0 f1521b;

            {
                this.f1521b = this;
            }

            @Override // h0.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        p0 p0Var = this.f1521b;
                        if (p0Var.I()) {
                            p0Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        p0 p0Var2 = this.f1521b;
                        if (p0Var2.I() && num.intValue() == 80) {
                            p0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        w.i iVar = (w.i) obj;
                        p0 p0Var3 = this.f1521b;
                        if (p0Var3.I()) {
                            p0Var3.m(iVar.f9890a, false);
                        }
                        break;
                    default:
                        w.l lVar = (w.l) obj;
                        p0 p0Var4 = this.f1521b;
                        if (p0Var4.I()) {
                            p0Var4.r(lVar.f9891a, false);
                        }
                        break;
                }
            }
        };
        final int i12 = 3;
        this.f1580q = new h0.a(this) { // from class: androidx.fragment.app.g0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p0 f1521b;

            {
                this.f1521b = this;
            }

            @Override // h0.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        p0 p0Var = this.f1521b;
                        if (p0Var.I()) {
                            p0Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        p0 p0Var2 = this.f1521b;
                        if (p0Var2.I() && num.intValue() == 80) {
                            p0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        w.i iVar = (w.i) obj;
                        p0 p0Var3 = this.f1521b;
                        if (p0Var3.I()) {
                            p0Var3.m(iVar.f9890a, false);
                        }
                        break;
                    default:
                        w.l lVar = (w.l) obj;
                        p0 p0Var4 = this.f1521b;
                        if (p0Var4.I()) {
                            p0Var4.r(lVar.f9891a, false);
                        }
                        break;
                }
            }
        };
        this.f1581r = new i0(this);
        this.f1582s = -1;
        this.f1587x = new j0(this);
        this.f1588y = new k0();
        this.C = new ArrayDeque();
        this.M = new f(4, this);
    }

    public static boolean G(int i7) {
        return Log.isLoggable("FragmentManager", i7);
    }

    public static boolean H(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        ArrayList arrayListE = fragment.mChildFragmentManager.f1568c.e();
        int size = arrayListE.size();
        boolean zH = false;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                zH = H(fragment2);
            }
            if (zH) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        p0 p0Var = fragment.mFragmentManager;
        return fragment.equals(p0Var.f1586w) && J(p0Var.f1585v);
    }

    public static void Y(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final Fragment A(int i7) {
        v0 v0Var = this.f1568c;
        ArrayList arrayList = (ArrayList) v0Var.f1610a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i7) {
                return fragment;
            }
        }
        for (u0 u0Var : ((HashMap) v0Var.f1611b).values()) {
            if (u0Var != null) {
                Fragment fragment2 = u0Var.f1604c;
                if (fragment2.mFragmentId == i7) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void B() {
        for (m mVar : e()) {
            if (mVar.f1558e) {
                if (G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                mVar.f1558e = false;
                mVar.d();
            }
        }
    }

    public final ViewGroup C(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.f1584u.c()) {
            return null;
        }
        View viewB = this.f1584u.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public final j0 D() {
        Fragment fragment = this.f1585v;
        return fragment != null ? fragment.mFragmentManager.D() : this.f1587x;
    }

    public final k0 E() {
        Fragment fragment = this.f1585v;
        return fragment != null ? fragment.mFragmentManager.E() : this.f1588y;
    }

    public final void F(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        X(fragment);
    }

    public final boolean I() {
        Fragment fragment = this.f1585v;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f1585v.getParentFragmentManager().I();
    }

    public final void K(int i7, boolean z10) {
        HashMap map;
        d0 d0Var;
        if (this.f1583t == null && i7 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i7 != this.f1582s) {
            this.f1582s = i7;
            v0 v0Var = this.f1568c;
            ArrayList arrayList = (ArrayList) v0Var.f1610a;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                map = (HashMap) v0Var.f1611b;
                if (i10 >= size) {
                    break;
                }
                Object obj = arrayList.get(i10);
                i10++;
                u0 u0Var = (u0) map.get(((Fragment) obj).mWho);
                if (u0Var != null) {
                    u0Var.j();
                }
            }
            for (u0 u0Var2 : map.values()) {
                if (u0Var2 != null) {
                    u0Var2.j();
                    Fragment fragment = u0Var2.f1604c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !((HashMap) v0Var.f1612c).containsKey(fragment.mWho)) {
                            u0Var2.m();
                        }
                        v0Var.h(u0Var2);
                    }
                }
            }
            ArrayList arrayListD = v0Var.d();
            int size2 = arrayListD.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayListD.get(i11);
                i11++;
                u0 u0Var3 = (u0) obj2;
                Fragment fragment2 = u0Var3.f1604c;
                if (fragment2.mDeferStart) {
                    if (this.f1567b) {
                        this.H = true;
                    } else {
                        fragment2.mDeferStart = false;
                        u0Var3.j();
                    }
                }
            }
            if (this.D && (d0Var = this.f1583t) != null && this.f1582s == 7) {
                ((a0) d0Var).f1481e.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void L() {
        if (this.f1583t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.f1596i = false;
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean M() {
        return N(-1, 0);
    }

    public final boolean N(int i7, int i10) {
        x(false);
        w(true);
        Fragment fragment = this.f1586w;
        if (fragment != null && i7 < 0 && fragment.getChildFragmentManager().M()) {
            return true;
        }
        boolean zO = O(this.I, this.J, i7, i10);
        if (zO) {
            this.f1567b = true;
            try {
                Q(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        a0();
        boolean z10 = this.H;
        v0 v0Var = this.f1568c;
        if (z10) {
            this.H = false;
            ArrayList arrayListD = v0Var.d();
            int size = arrayListD.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListD.get(i11);
                i11++;
                u0 u0Var = (u0) obj;
                Fragment fragment2 = u0Var.f1604c;
                if (fragment2.mDeferStart) {
                    if (this.f1567b) {
                        this.H = true;
                    } else {
                        fragment2.mDeferStart = false;
                        u0Var.j();
                    }
                }
            }
        }
        ((HashMap) v0Var.f1611b).values().removeAll(Collections.singleton(null));
        return zO;
    }

    public final boolean O(ArrayList arrayList, ArrayList arrayList2, int i7, int i10) {
        boolean z10 = (i10 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i7 < 0) {
                size = z10 ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    a aVar = (a) this.d.get(size2);
                    if (i7 >= 0 && i7 == aVar.f1480s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z10) {
                    size = size2;
                    while (size > 0) {
                        a aVar2 = (a) this.d.get(size - 1);
                        if (i7 < 0 || i7 != aVar2.f1480s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((a) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void P(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        v0 v0Var = this.f1568c;
        synchronized (((ArrayList) v0Var.f1610a)) {
            ((ArrayList) v0Var.f1610a).remove(fragment);
        }
        fragment.mAdded = false;
        if (H(fragment)) {
            this.D = true;
        }
        fragment.mRemoving = true;
        X(fragment);
    }

    public final void Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i7 < size) {
            if (!((a) arrayList.get(i7)).f1651p) {
                if (i10 != i7) {
                    z(arrayList, arrayList2, i10, i7);
                }
                i10 = i7 + 1;
                if (((Boolean) arrayList2.get(i7)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((a) arrayList.get(i10)).f1651p) {
                        i10++;
                    }
                }
                z(arrayList, arrayList2, i7, i10);
                i7 = i10 - 1;
            }
            i7++;
        }
        if (i10 != size) {
            z(arrayList, arrayList2, i10, size);
        }
    }

    public final void R(Parcelable parcelable) {
        int i7;
        e eVar;
        int i10;
        u0 u0Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f1583t.f1503b.getClassLoader());
                this.f1574k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f1583t.f1503b.getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        v0 v0Var = this.f1568c;
        HashMap map = (HashMap) v0Var.f1612c;
        map.clear();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            FragmentState fragmentState = (FragmentState) obj;
            map.put(fragmentState.f1464b, fragmentState);
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        HashMap map2 = (HashMap) v0Var.f1611b;
        map2.clear();
        ArrayList arrayList2 = fragmentManagerState.f1456a;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (true) {
            i7 = 2;
            eVar = this.f1575l;
            if (i12 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i12);
            i12++;
            FragmentState fragmentState2 = (FragmentState) ((HashMap) v0Var.f1612c).remove((String) obj2);
            if (fragmentState2 != null) {
                Fragment fragment = (Fragment) this.L.d.get(fragmentState2.f1464b);
                if (fragment != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    u0Var = new u0(eVar, v0Var, fragment, fragmentState2);
                } else {
                    u0Var = new u0(this.f1575l, this.f1568c, this.f1583t.f1503b.getClassLoader(), D(), fragmentState2);
                }
                Fragment fragment2 = u0Var.f1604c;
                fragment2.mFragmentManager = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                u0Var.k(this.f1583t.f1503b.getClassLoader());
                v0Var.g(u0Var);
                u0Var.f1605e = this.f1582s;
            }
        }
        r0 r0Var = this.L;
        r0Var.getClass();
        ArrayList arrayList3 = new ArrayList(r0Var.d.values());
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList3.get(i13);
            i13++;
            Fragment fragment3 = (Fragment) obj3;
            if (map2.get(fragment3.mWho) == null) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.f1456a);
                }
                this.L.f(fragment3);
                fragment3.mFragmentManager = this;
                u0 u0Var2 = new u0(eVar, v0Var, fragment3);
                u0Var2.f1605e = 1;
                u0Var2.j();
                fragment3.mRemoving = true;
                u0Var2.j();
            }
        }
        ArrayList arrayList4 = fragmentManagerState.f1457b;
        ((ArrayList) v0Var.f1610a).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = arrayList4.get(i14);
                i14++;
                String str3 = (String) obj4;
                Fragment fragmentB = v0Var.b(str3);
                if (fragmentB == null) {
                    throw new IllegalStateException(a0.c.o("No instantiated fragment for (", str3, ")"));
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentB);
                }
                v0Var.a(fragmentB);
            }
        }
        if (fragmentManagerState.f1458c != null) {
            this.d = new ArrayList(fragmentManagerState.f1458c.length);
            int i15 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f1458c;
                if (i15 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i15];
                backStackRecordState.getClass();
                a aVar = new a(this);
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    int[] iArr = backStackRecordState.f1429a;
                    if (i16 >= iArr.length) {
                        break;
                    }
                    x0 x0Var = new x0();
                    int i18 = i16 + 1;
                    int i19 = i7;
                    x0Var.f1630a = iArr[i16];
                    if (G(i19)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i17 + " base fragment #" + iArr[i18]);
                    }
                    x0Var.f1636h = androidx.lifecycle.n.values()[backStackRecordState.f1431c[i17]];
                    x0Var.f1637i = androidx.lifecycle.n.values()[backStackRecordState.d[i17]];
                    int i20 = i16 + 2;
                    x0Var.f1632c = iArr[i18] != 0;
                    int i21 = iArr[i20];
                    x0Var.d = i21;
                    int i22 = iArr[i16 + 3];
                    x0Var.f1633e = i22;
                    int i23 = i16 + 5;
                    int i24 = iArr[i16 + 4];
                    x0Var.f1634f = i24;
                    i16 += 6;
                    int i25 = iArr[i23];
                    x0Var.f1635g = i25;
                    aVar.f1639b = i21;
                    aVar.f1640c = i22;
                    aVar.d = i24;
                    aVar.f1641e = i25;
                    aVar.b(x0Var);
                    i17++;
                    i7 = i19;
                }
                int i26 = i7;
                aVar.f1642f = backStackRecordState.f1432e;
                aVar.f1645i = backStackRecordState.f1433f;
                aVar.f1643g = true;
                aVar.j = backStackRecordState.f1435h;
                aVar.f1646k = backStackRecordState.f1436i;
                aVar.f1647l = backStackRecordState.j;
                aVar.f1648m = backStackRecordState.f1437k;
                aVar.f1649n = backStackRecordState.f1438l;
                aVar.f1650o = backStackRecordState.f1439m;
                aVar.f1651p = backStackRecordState.f1440n;
                aVar.f1480s = backStackRecordState.f1434g;
                int i27 = 0;
                while (true) {
                    ArrayList arrayList5 = backStackRecordState.f1430b;
                    if (i27 >= arrayList5.size()) {
                        break;
                    }
                    String str4 = (String) arrayList5.get(i27);
                    if (str4 != null) {
                        ((x0) aVar.f1638a.get(i27)).f1631b = v0Var.b(str4);
                    }
                    i27++;
                }
                aVar.d(1);
                if (G(i26)) {
                    StringBuilder sbS = a0.c.s("restoreAllState: back stack #", i15, " (index ");
                    sbS.append(aVar.f1480s);
                    sbS.append("): ");
                    sbS.append(aVar);
                    Log.v("FragmentManager", sbS.toString());
                    PrintWriter printWriter = new PrintWriter(new i1());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVar);
                i15++;
                i7 = i26;
            }
            i10 = 0;
        } else {
            i10 = 0;
            this.d = null;
        }
        this.f1573i.set(fragmentManagerState.d);
        String str5 = fragmentManagerState.f1459e;
        if (str5 != null) {
            Fragment fragmentB2 = v0Var.b(str5);
            this.f1586w = fragmentB2;
            q(fragmentB2);
        }
        ArrayList arrayList6 = fragmentManagerState.f1460f;
        if (arrayList6 != null) {
            while (i10 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i10), (BackStackState) fragmentManagerState.f1461g.get(i10));
                i10++;
            }
        }
        this.C = new ArrayDeque(fragmentManagerState.f1462h);
    }

    public final Bundle S() {
        int i7;
        ArrayList arrayList;
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        B();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((m) it.next()).g();
        }
        x(true);
        this.E = true;
        this.L.f1596i = true;
        v0 v0Var = this.f1568c;
        v0Var.getClass();
        HashMap map = (HashMap) v0Var.f1611b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (u0 u0Var : map.values()) {
            if (u0Var != null) {
                u0Var.m();
                Fragment fragment = u0Var.f1604c;
                arrayList2.add(fragment.mWho);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        v0 v0Var2 = this.f1568c;
        v0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) v0Var2.f1612c).values());
        if (!arrayList3.isEmpty()) {
            v0 v0Var3 = this.f1568c;
            synchronized (((ArrayList) v0Var3.f1610a)) {
                try {
                    i7 = 0;
                    if (((ArrayList) v0Var3.f1610a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) v0Var3.f1610a).size());
                        ArrayList arrayList4 = (ArrayList) v0Var3.f1610a;
                        int size2 = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList4.get(i10);
                            i10++;
                            Fragment fragment2 = (Fragment) obj;
                            arrayList.add(fragment2.mWho);
                            if (G(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i11 = 0; i11 < size; i11++) {
                    backStackRecordStateArr[i11] = new BackStackRecordState((a) this.d.get(i11));
                    if (G(2)) {
                        StringBuilder sbS = a0.c.s("saveAllState: adding back stack #", i11, ": ");
                        sbS.append(this.d.get(i11));
                        Log.v("FragmentManager", sbS.toString());
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f1459e = null;
            ArrayList arrayList6 = new ArrayList();
            fragmentManagerState.f1460f = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            fragmentManagerState.f1461g = arrayList7;
            fragmentManagerState.f1456a = arrayList2;
            fragmentManagerState.f1457b = arrayList;
            fragmentManagerState.f1458c = backStackRecordStateArr;
            fragmentManagerState.d = this.f1573i.get();
            Fragment fragment3 = this.f1586w;
            if (fragment3 != null) {
                fragmentManagerState.f1459e = fragment3.mWho;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            fragmentManagerState.f1462h = new ArrayList(this.C);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f1574k.keySet()) {
                bundle.putBundle(okio.a.k("result_", str), (Bundle) this.f1574k.get(str));
            }
            int size3 = arrayList3.size();
            while (i7 < size3) {
                Object obj2 = arrayList3.get(i7);
                i7++;
                FragmentState fragmentState = (FragmentState) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", fragmentState);
                bundle.putBundle("fragment_" + fragmentState.f1464b, bundle2);
            }
        } else if (G(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void T() {
        synchronized (this.f1566a) {
            try {
                if (this.f1566a.size() == 1) {
                    this.f1583t.f1504c.removeCallbacks(this.M);
                    this.f1583t.f1504c.post(this.M);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void U(Fragment fragment, boolean z10) {
        ViewGroup viewGroupC = C(fragment);
        if (viewGroupC == null || !(viewGroupC instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupC).setDrawDisappearingViewsLast(!z10);
    }

    public final void V(Fragment fragment, androidx.lifecycle.n nVar) {
        if (fragment.equals(this.f1568c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = nVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void W(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f1568c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f1586w;
        this.f1586w = fragment;
        q(fragment2);
        q(this.f1586w);
    }

    public final void X(Fragment fragment) {
        ViewGroup viewGroupC = C(fragment);
        if (viewGroupC != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                int i7 = R$id.visible_removing_fragment_view_tag;
                if (viewGroupC.getTag(i7) == null) {
                    viewGroupC.setTag(i7, fragment);
                }
                ((Fragment) viewGroupC.getTag(i7)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final void Z(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new i1());
        d0 d0Var = this.f1583t;
        if (d0Var == null) {
            try {
                u("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            ((a0) d0Var).f1481e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    public final u0 a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            u0.d.c(fragment, str);
        }
        if (G(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        u0 u0VarF = f(fragment);
        fragment.mFragmentManager = this;
        v0 v0Var = this.f1568c;
        v0Var.g(u0VarF);
        if (!fragment.mDetached) {
            v0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (H(fragment)) {
                this.D = true;
            }
        }
        return u0VarF;
    }

    public final void a0() {
        synchronized (this.f1566a) {
            try {
                if (!this.f1566a.isEmpty()) {
                    this.f1572h.c(true);
                    return;
                }
                a8.a aVar = this.f1572h;
                ArrayList arrayList = this.d;
                aVar.c((arrayList != null ? arrayList.size() : 0) > 0 && J(this.f1585v));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(d0 d0Var, c0 c0Var, Fragment fragment) {
        androidx.lifecycle.u uVar;
        if (this.f1583t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1583t = d0Var;
        this.f1584u = c0Var;
        this.f1585v = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1576m;
        if (fragment != null) {
            copyOnWriteArrayList.add(new l0(fragment));
        } else if (d0Var instanceof s0) {
            copyOnWriteArrayList.add((s0) d0Var);
        }
        if (this.f1585v != null) {
            a0();
        }
        if (d0Var instanceof androidx.activity.r) {
            androidx.activity.r rVar = (androidx.activity.r) d0Var;
            androidx.activity.q onBackPressedDispatcher = rVar.getOnBackPressedDispatcher();
            this.f1571g = onBackPressedDispatcher;
            if (fragment != null) {
                uVar = rVar;
                uVar = fragment;
            }
            uVar = rVar;
            onBackPressedDispatcher.a(uVar, this.f1572h);
        }
        if (fragment != null) {
            r0 r0Var = fragment.mFragmentManager.L;
            HashMap map = r0Var.f1592e;
            r0 r0Var2 = (r0) map.get(fragment.mWho);
            if (r0Var2 == null) {
                r0Var2 = new r0(r0Var.f1594g);
                map.put(fragment.mWho, r0Var2);
            }
            this.L = r0Var2;
        } else if (d0Var instanceof androidx.lifecycle.a1) {
            t8.a aVar = new t8.a(((androidx.lifecycle.a1) d0Var).getViewModelStore(), r0.j);
            String canonicalName = r0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.L = (r0) aVar.k(r0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            this.L = new r0(false);
        }
        r0 r0Var3 = this.L;
        r0Var3.f1596i = this.E || this.F;
        this.f1568c.d = r0Var3;
        Object obj = this.f1583t;
        if ((obj instanceof z0.f) && fragment == null) {
            z0.d savedStateRegistry = ((z0.f) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new androidx.activity.d(2, this));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                R(bundleA);
            }
        }
        Object obj2 = this.f1583t;
        if (obj2 instanceof androidx.activity.result.h) {
            androidx.activity.result.g gVarJ = ((androidx.activity.result.h) obj2).j();
            String strK = okio.a.k("FragmentManager:", fragment != null ? a0.c.q(new StringBuilder(), fragment.mWho, ":") : "");
            this.f1589z = gVarJ.d(a0.c.n(strK, "StartActivityForResult"), new m0(2), new h0(this, 1));
            this.A = gVarJ.d(a0.c.n(strK, "StartIntentSenderForResult"), new m0(0), new h0(this, 2));
            this.B = gVarJ.d(a0.c.n(strK, "RequestPermissions"), new m0(1), new h0(this, 0));
        }
        Object obj3 = this.f1583t;
        if (obj3 instanceof y.f) {
            ((y.f) obj3).h(this.f1577n);
        }
        Object obj4 = this.f1583t;
        if (obj4 instanceof y.g) {
            ((y.g) obj4).k(this.f1578o);
        }
        Object obj5 = this.f1583t;
        if (obj5 instanceof w.j) {
            ((w.j) obj5).n(this.f1579p);
        }
        Object obj6 = this.f1583t;
        if (obj6 instanceof w.k) {
            ((w.k) obj6).l(this.f1580q);
        }
        Object obj7 = this.f1583t;
        if ((obj7 instanceof i0.i) && fragment == null) {
            ((i0.i) obj7).addMenuProvider(this.f1581r);
        }
    }

    public final void c(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f1568c.a(fragment);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (H(fragment)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.f1567b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListD = this.f1568c.d();
        int size = arrayListD.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListD.get(i7);
            i7++;
            ViewGroup viewGroup = ((u0) obj).f1604c.mContainer;
            if (viewGroup != null) {
                hashSet.add(m.h(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final u0 f(Fragment fragment) {
        String str = fragment.mWho;
        v0 v0Var = this.f1568c;
        u0 u0Var = (u0) ((HashMap) v0Var.f1611b).get(str);
        if (u0Var != null) {
            return u0Var;
        }
        u0 u0Var2 = new u0(this.f1575l, v0Var, fragment);
        u0Var2.k(this.f1583t.f1503b.getClassLoader());
        u0Var2.f1605e = this.f1582s;
        return u0Var2;
    }

    public final void g(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            v0 v0Var = this.f1568c;
            synchronized (((ArrayList) v0Var.f1610a)) {
                ((ArrayList) v0Var.f1610a).remove(fragment);
            }
            fragment.mAdded = false;
            if (H(fragment)) {
                this.D = true;
            }
            X(fragment);
        }
    }

    public final void h(boolean z10, Configuration configuration) {
        if (z10 && (this.f1583t instanceof y.f)) {
            Z(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.h(true, configuration);
                }
            }
        }
    }

    public final boolean i(MenuItem menuItem) {
        if (this.f1582s < 1) {
            return false;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        if (this.f1582s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f1569e != null) {
            for (int i7 = 0; i7 < this.f1569e.size(); i7++) {
                Fragment fragment2 = (Fragment) this.f1569e.get(i7);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1569e = arrayList;
        return z10;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        x(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((m) it.next()).g();
        }
        d0 d0Var = this.f1583t;
        boolean z10 = d0Var instanceof androidx.lifecycle.a1;
        v0 v0Var = this.f1568c;
        if (z10) {
            zIsChangingConfigurations = ((r0) v0Var.d).f1595h;
        } else {
            FragmentActivity fragmentActivity = d0Var.f1503b;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((BackStackState) it2.next()).f1441a;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    String str = (String) obj;
                    r0 r0Var = (r0) v0Var.d;
                    r0Var.getClass();
                    if (G(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    r0Var.e(str);
                }
            }
        }
        t(-1);
        Object obj2 = this.f1583t;
        if (obj2 instanceof y.g) {
            ((y.g) obj2).f(this.f1578o);
        }
        Object obj3 = this.f1583t;
        if (obj3 instanceof y.f) {
            ((y.f) obj3).i(this.f1577n);
        }
        Object obj4 = this.f1583t;
        if (obj4 instanceof w.j) {
            ((w.j) obj4).m(this.f1579p);
        }
        Object obj5 = this.f1583t;
        if (obj5 instanceof w.k) {
            ((w.k) obj5).g(this.f1580q);
        }
        Object obj6 = this.f1583t;
        if (obj6 instanceof i0.i) {
            ((i0.i) obj6).removeMenuProvider(this.f1581r);
        }
        this.f1583t = null;
        this.f1584u = null;
        this.f1585v = null;
        if (this.f1571g != null) {
            this.f1572h.b();
            this.f1571g = null;
        }
        androidx.activity.result.d dVar = this.f1589z;
        if (dVar != null) {
            dVar.b();
            this.A.b();
            this.B.b();
        }
    }

    public final void l(boolean z10) {
        if (z10 && (this.f1583t instanceof y.g)) {
            Z(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.l(true);
                }
            }
        }
    }

    public final void m(boolean z10, boolean z11) {
        if (z11 && (this.f1583t instanceof w.j)) {
            Z(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m(z10, true);
                }
            }
        }
    }

    public final void n() {
        ArrayList arrayListE = this.f1568c.e();
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.n();
            }
        }
    }

    public final boolean o(MenuItem menuItem) {
        if (this.f1582s < 1) {
            return false;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p(Menu menu) {
        if (this.f1582s < 1) {
            return;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void q(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f1568c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void r(boolean z10, boolean z11) {
        if (z11 && (this.f1583t instanceof w.k)) {
            Z(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.r(z10, true);
                }
            }
        }
    }

    public final boolean s(Menu menu) {
        boolean z10 = false;
        if (this.f1582s < 1) {
            return false;
        }
        for (Fragment fragment : this.f1568c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final void t(int i7) {
        try {
            this.f1567b = true;
            for (u0 u0Var : ((HashMap) this.f1568c.f1611b).values()) {
                if (u0Var != null) {
                    u0Var.f1605e = i7;
                }
            }
            K(i7, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((m) it.next()).g();
            }
            this.f1567b = false;
            x(true);
        } catch (Throwable th) {
            this.f1567b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f1585v;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1585v)));
            sb.append("}");
        } else {
            d0 d0Var = this.f1583t;
            if (d0Var != null) {
                sb.append(d0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1583t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strN = a0.c.n(str, "    ");
        v0 v0Var = this.f1568c;
        v0Var.getClass();
        String str2 = str + "    ";
        HashMap map = (HashMap) v0Var.f1611b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (u0 u0Var : map.values()) {
                printWriter.print(str);
                if (u0Var != null) {
                    Fragment fragment = u0Var.f1604c;
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) v0Var.f1610a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i7 = 0; i7 < size3; i7++) {
                Fragment fragment2 = (Fragment) arrayList.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.f1569e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                Fragment fragment3 = (Fragment) this.f1569e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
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
                aVar.f(strN, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1573i.get());
        synchronized (this.f1566a) {
            try {
                int size4 = this.f1566a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (n0) this.f1566a.get(i12);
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
        printWriter.println(this.f1583t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1584u);
        if (this.f1585v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1585v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1582s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void v(n0 n0Var, boolean z10) {
        if (!z10) {
            if (this.f1583t == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.E || this.F) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1566a) {
            try {
                if (this.f1583t == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1566a.add(n0Var);
                    T();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(boolean z10) {
        if (this.f1567b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1583t == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1583t.f1504c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && (this.E || this.F)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean x(boolean z10) {
        boolean zA;
        w(z10);
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.f1566a) {
                if (this.f1566a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f1566a.size();
                        zA = false;
                        for (int i7 = 0; i7 < size; i7++) {
                            zA |= ((n0) this.f1566a.get(i7)).a(arrayList, arrayList2);
                        }
                        this.f1566a.clear();
                        this.f1583t.f1504c.removeCallbacks(this.M);
                    } catch (Throwable th) {
                        this.f1566a.clear();
                        this.f1583t.f1504c.removeCallbacks(this.M);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.f1567b = true;
            try {
                Q(this.I, this.J);
                d();
                z11 = true;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        a0();
        if (this.H) {
            this.H = false;
            ArrayList arrayListD = this.f1568c.d();
            int size2 = arrayListD.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj = arrayListD.get(i10);
                i10++;
                u0 u0Var = (u0) obj;
                Fragment fragment = u0Var.f1604c;
                if (fragment.mDeferStart) {
                    if (this.f1567b) {
                        this.H = true;
                    } else {
                        fragment.mDeferStart = false;
                        u0Var.j();
                    }
                }
            }
        }
        ((HashMap) this.f1568c.f1611b).values().removeAll(Collections.singleton(null));
        return z11;
    }

    public final void y(a aVar, boolean z10) {
        if (z10 && (this.f1583t == null || this.G)) {
            return;
        }
        w(z10);
        aVar.a(this.I, this.J);
        this.f1567b = true;
        try {
            Q(this.I, this.J);
            d();
            a0();
            boolean z11 = this.H;
            v0 v0Var = this.f1568c;
            if (z11) {
                this.H = false;
                ArrayList arrayListD = v0Var.d();
                int size = arrayListD.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayListD.get(i7);
                    i7++;
                    u0 u0Var = (u0) obj;
                    Fragment fragment = u0Var.f1604c;
                    if (fragment.mDeferStart) {
                        if (this.f1567b) {
                            this.H = true;
                        } else {
                            fragment.mDeferStart = false;
                            u0Var.j();
                        }
                    }
                }
            }
            ((HashMap) v0Var.f1611b).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0224 A[PHI: r13
      0x0224: PHI (r13v10 int) = (r13v9 int), (r13v11 int) binds: [B:101:0x0214, B:106:0x0220] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i7, int i10) {
        ViewGroup viewGroup;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        boolean z13;
        int i14;
        boolean z14 = ((a) arrayList.get(i7)).f1651p;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.K;
        v0 v0Var = this.f1568c;
        arrayList4.addAll(v0Var.f());
        Fragment fragment = this.f1586w;
        int i15 = i7;
        boolean z15 = false;
        while (true) {
            int i16 = 1;
            if (i15 >= i10) {
                boolean z16 = z14;
                this.K.clear();
                if (!z16 && this.f1582s >= 1) {
                    for (int i17 = i7; i17 < i10; i17++) {
                        ArrayList arrayList5 = ((a) arrayList.get(i17)).f1638a;
                        int size = arrayList5.size();
                        int i18 = 0;
                        while (i18 < size) {
                            Object obj = arrayList5.get(i18);
                            i18++;
                            Fragment fragment2 = ((x0) obj).f1631b;
                            if (fragment2 != null && fragment2.mFragmentManager != null) {
                                v0Var.g(f(fragment2));
                            }
                        }
                    }
                }
                for (int i19 = i7; i19 < i10; i19++) {
                    a aVar = (a) arrayList.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue()) {
                        aVar.d(-1);
                        ArrayList arrayList6 = aVar.f1638a;
                        boolean z17 = true;
                        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                            x0 x0Var = (x0) arrayList6.get(size2);
                            Fragment fragment3 = x0Var.f1631b;
                            if (fragment3 != null) {
                                fragment3.mBeingSaved = false;
                                fragment3.setPopDirection(z17);
                                int i20 = aVar.f1642f;
                                int i21 = 8194;
                                int i22 = MessageConstant.MessageType.MESSAGE_NOTIFICATION;
                                if (i20 != 4097) {
                                    if (i20 != 8194) {
                                        i21 = MessageConstant.MessageType.MESSAGE_ALARM;
                                        i22 = 8197;
                                        if (i20 != 8197) {
                                            if (i20 == 4099) {
                                                i21 = 4099;
                                            } else if (i20 != 4100) {
                                                i21 = 0;
                                            } else {
                                                i21 = i22;
                                            }
                                        }
                                    } else {
                                        i21 = i22;
                                    }
                                }
                                fragment3.setNextTransition(i21);
                                fragment3.setSharedElementNames(aVar.f1650o, aVar.f1649n);
                            }
                            int i23 = x0Var.f1630a;
                            p0 p0Var = aVar.f1478q;
                            switch (i23) {
                                case 1:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    z17 = true;
                                    p0Var.U(fragment3, true);
                                    p0Var.P(fragment3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + x0Var.f1630a);
                                case 3:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    p0Var.a(fragment3);
                                    z17 = true;
                                    break;
                                case 4:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    p0Var.getClass();
                                    Y(fragment3);
                                    z17 = true;
                                    break;
                                case 5:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    p0Var.U(fragment3, true);
                                    p0Var.F(fragment3);
                                    z17 = true;
                                    break;
                                case 6:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    p0Var.c(fragment3);
                                    z17 = true;
                                    break;
                                case 7:
                                    fragment3.setAnimations(x0Var.d, x0Var.f1633e, x0Var.f1634f, x0Var.f1635g);
                                    p0Var.U(fragment3, true);
                                    p0Var.g(fragment3);
                                    z17 = true;
                                    break;
                                case 8:
                                    p0Var.W(null);
                                    z17 = true;
                                    break;
                                case 9:
                                    p0Var.W(fragment3);
                                    z17 = true;
                                    break;
                                case 10:
                                    p0Var.V(fragment3, x0Var.f1636h);
                                    z17 = true;
                                    break;
                            }
                        }
                    } else {
                        aVar.d(1);
                        ArrayList arrayList7 = aVar.f1638a;
                        int size3 = arrayList7.size();
                        for (int i24 = 0; i24 < size3; i24++) {
                            x0 x0Var2 = (x0) arrayList7.get(i24);
                            Fragment fragment4 = x0Var2.f1631b;
                            if (fragment4 != null) {
                                fragment4.mBeingSaved = false;
                                fragment4.setPopDirection(false);
                                fragment4.setNextTransition(aVar.f1642f);
                                fragment4.setSharedElementNames(aVar.f1649n, aVar.f1650o);
                            }
                            int i25 = x0Var2.f1630a;
                            p0 p0Var2 = aVar.f1478q;
                            switch (i25) {
                                case 1:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.U(fragment4, false);
                                    p0Var2.a(fragment4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + x0Var2.f1630a);
                                case 3:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.P(fragment4);
                                    break;
                                case 4:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.F(fragment4);
                                    break;
                                case 5:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.U(fragment4, false);
                                    Y(fragment4);
                                    break;
                                case 6:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.g(fragment4);
                                    break;
                                case 7:
                                    fragment4.setAnimations(x0Var2.d, x0Var2.f1633e, x0Var2.f1634f, x0Var2.f1635g);
                                    p0Var2.U(fragment4, false);
                                    p0Var2.c(fragment4);
                                    break;
                                case 8:
                                    p0Var2.W(fragment4);
                                    break;
                                case 9:
                                    p0Var2.W(null);
                                    break;
                                case 10:
                                    p0Var2.V(fragment4, x0Var2.f1637i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                for (int i26 = i7; i26 < i10; i26++) {
                    a aVar2 = (a) arrayList.get(i26);
                    if (zBooleanValue) {
                        for (int size4 = aVar2.f1638a.size() - 1; size4 >= 0; size4--) {
                            Fragment fragment5 = ((x0) aVar2.f1638a.get(size4)).f1631b;
                            if (fragment5 != null) {
                                f(fragment5).j();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = aVar2.f1638a;
                        int size5 = arrayList8.size();
                        int i27 = 0;
                        while (i27 < size5) {
                            Object obj2 = arrayList8.get(i27);
                            i27++;
                            Fragment fragment6 = ((x0) obj2).f1631b;
                            if (fragment6 != null) {
                                f(fragment6).j();
                            }
                        }
                    }
                }
                K(this.f1582s, true);
                HashSet<m> hashSet = new HashSet();
                for (int i28 = i7; i28 < i10; i28++) {
                    ArrayList arrayList9 = ((a) arrayList.get(i28)).f1638a;
                    int size6 = arrayList9.size();
                    int i29 = 0;
                    while (i29 < size6) {
                        Object obj3 = arrayList9.get(i29);
                        i29++;
                        Fragment fragment7 = ((x0) obj3).f1631b;
                        if (fragment7 != null && (viewGroup = fragment7.mContainer) != null) {
                            hashSet.add(m.h(viewGroup, E()));
                        }
                    }
                }
                for (m mVar : hashSet) {
                    mVar.d = zBooleanValue;
                    mVar.j();
                    mVar.d();
                }
                for (int i30 = i7; i30 < i10; i30++) {
                    a aVar3 = (a) arrayList.get(i30);
                    if (((Boolean) arrayList2.get(i30)).booleanValue() && aVar3.f1480s >= 0) {
                        aVar3.f1480s = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList.get(i15);
            if (((Boolean) arrayList2.get(i15)).booleanValue()) {
                z10 = z14;
                i11 = i15;
                z11 = z15;
                int i31 = 1;
                ArrayList arrayList10 = this.K;
                ArrayList arrayList11 = aVar4.f1638a;
                int size7 = arrayList11.size() - 1;
                while (size7 >= 0) {
                    x0 x0Var3 = (x0) arrayList11.get(size7);
                    int i32 = x0Var3.f1630a;
                    if (i32 != i31) {
                        if (i32 != 3) {
                            switch (i32) {
                                case 6:
                                    arrayList10.add(x0Var3.f1631b);
                                    break;
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = x0Var3.f1631b;
                                    break;
                                case 10:
                                    x0Var3.f1637i = x0Var3.f1636h;
                                    break;
                            }
                        } else {
                            arrayList10.add(x0Var3.f1631b);
                        }
                        size7--;
                        i31 = 1;
                    }
                    arrayList10.remove(x0Var3.f1631b);
                    size7--;
                    i31 = 1;
                }
            } else {
                ArrayList arrayList12 = this.K;
                int i33 = 0;
                while (true) {
                    ArrayList arrayList13 = aVar4.f1638a;
                    if (i33 < arrayList13.size()) {
                        x0 x0Var4 = (x0) arrayList13.get(i33);
                        int i34 = x0Var4.f1630a;
                        if (i34 != i16) {
                            z12 = z14;
                            if (i34 != 2) {
                                if (i34 == 3 || i34 == 6) {
                                    arrayList12.remove(x0Var4.f1631b);
                                    Fragment fragment8 = x0Var4.f1631b;
                                    if (fragment8 == fragment) {
                                        arrayList13.add(i33, new x0(fragment8, 9));
                                        i33++;
                                        i13 = i15;
                                        z13 = z15;
                                        i12 = 1;
                                        fragment = null;
                                    }
                                } else if (i34 == 7) {
                                    i12 = 1;
                                } else if (i34 == 8) {
                                    arrayList13.add(i33, new x0(9, fragment, 0));
                                    x0Var4.f1632c = true;
                                    i33++;
                                    fragment = x0Var4.f1631b;
                                }
                                i13 = i15;
                                z13 = z15;
                                i12 = 1;
                            } else {
                                Fragment fragment9 = x0Var4.f1631b;
                                int i35 = fragment9.mContainerId;
                                int size8 = arrayList12.size() - 1;
                                boolean z18 = false;
                                while (size8 >= 0) {
                                    int i36 = size8;
                                    Fragment fragment10 = (Fragment) arrayList12.get(size8);
                                    int i37 = i15;
                                    if (fragment10.mContainerId != i35) {
                                        z15 = z15;
                                    } else if (fragment10 == fragment9) {
                                        z15 = z15;
                                        z18 = true;
                                    } else {
                                        if (fragment10 == fragment) {
                                            i14 = 0;
                                            arrayList13.add(i33, new x0(9, fragment10, 0));
                                            i33++;
                                            fragment = null;
                                        } else {
                                            i14 = 0;
                                        }
                                        x0 x0Var5 = new x0(3, fragment10, i14);
                                        x0Var5.d = x0Var4.d;
                                        x0Var5.f1634f = x0Var4.f1634f;
                                        x0Var5.f1633e = x0Var4.f1633e;
                                        x0Var5.f1635g = x0Var4.f1635g;
                                        arrayList13.add(i33, x0Var5);
                                        arrayList12.remove(fragment10);
                                        i33++;
                                        fragment = fragment;
                                    }
                                    size8 = i36 - 1;
                                    z15 = z15;
                                    i15 = i37;
                                }
                                i13 = i15;
                                z13 = z15;
                                i12 = 1;
                                if (z18) {
                                    arrayList13.remove(i33);
                                    i33--;
                                } else {
                                    x0Var4.f1630a = 1;
                                    x0Var4.f1632c = true;
                                    arrayList12.add(fragment9);
                                }
                            }
                            i33 += i12;
                            i16 = i12;
                            z14 = z12;
                            z15 = z13;
                            i15 = i13;
                        } else {
                            z12 = z14;
                            i12 = i16;
                        }
                        i13 = i15;
                        z13 = z15;
                        arrayList12.add(x0Var4.f1631b);
                        i33 += i12;
                        i16 = i12;
                        z14 = z12;
                        z15 = z13;
                        i15 = i13;
                    } else {
                        z10 = z14;
                        i11 = i15;
                        z11 = z15;
                    }
                }
            }
            z15 = z11 || aVar4.f1643g;
            i15 = i11 + 1;
            z14 = z10;
        }
    }
}
