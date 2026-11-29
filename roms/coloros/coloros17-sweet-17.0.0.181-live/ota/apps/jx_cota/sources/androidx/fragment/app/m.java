package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.R$id;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1556b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1557c = new ArrayList();
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1558e = false;

    public m(ViewGroup viewGroup) {
        this.f1555a = viewGroup;
    }

    public static void a(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (i0.s0.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt.getVisibility() == 0) {
                a(childAt, arrayList);
            }
        }
    }

    public static void e(l.b bVar, View view) {
        WeakHashMap weakHashMap = i0.o0.f6329a;
        String strK = i0.f0.k(view);
        if (strK != null) {
            bVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt.getVisibility() == 0) {
                    e(bVar, childAt);
                }
            }
        }
    }

    public static m h(ViewGroup viewGroup, k0 k0Var) {
        int i7 = R$id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i7);
        if (tag instanceof m) {
            return (m) tag;
        }
        k0Var.getClass();
        m mVar = new m(viewGroup);
        viewGroup.setTag(i7, mVar);
        return mVar;
    }

    public static m i(ViewGroup viewGroup, p0 p0Var) {
        return h(viewGroup, p0Var.E());
    }

    public static void k(l.b bVar, Collection collection) {
        Iterator it = ((l.h) bVar.entrySet()).iterator();
        while (true) {
            l.i iVar = (l.i) it;
            if (!iVar.hasNext()) {
                return;
            }
            iVar.next();
            View view = (View) iVar.getValue();
            WeakHashMap weakHashMap = i0.o0.f6329a;
            if (!collection.contains(i0.f0.k(view))) {
                iVar.remove();
            }
        }
    }

    public final void b(int i7, int i10, u0 u0Var) {
        synchronized (this.f1556b) {
            try {
                e0.e eVar = new e0.e();
                k1 k1VarF = f(u0Var.f1604c);
                if (k1VarF != null) {
                    k1VarF.c(i7, i10);
                    return;
                }
                k1 k1Var = new k1(i7, i10, u0Var, eVar);
                this.f1556b.add(k1Var);
                k1Var.d.add(new j1(this, k1Var, 0));
                k1Var.d.add(new j1(this, k1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:216:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:219:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:222:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:225:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:229:0x070c  */
    /* JADX WARN: Code duplicated, block: B:234:0x072c  */
    /* JADX WARN: Code duplicated, block: B:235:0x072f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0735  */
    /* JADX WARN: Code duplicated, block: B:241:0x075d  */
    /* JADX WARN: Code duplicated, block: B:245:0x078a  */
    /* JADX WARN: Code duplicated, block: B:249:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:254:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:258:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:259:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:261:0x0819  */
    /* JADX WARN: Code duplicated, block: B:265:0x0844 A[LOOP:7: B:264:0x0842->B:265:0x0844, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:268:0x0863  */
    /* JADX WARN: Code duplicated, block: B:298:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0704 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x06e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x06f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x07bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x079c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x07de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x07be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:229:0x070c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:241:0x075d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:249:0x07a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:254:0x07c6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:261:0x0819, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:268:0x0863, please report this as an issue */
    public final void c(ArrayList arrayList, boolean z10) {
        ArrayList arrayList2;
        HashMap map;
        k1 k1Var;
        boolean z11;
        ArrayList arrayList3;
        l.l lVar;
        ArrayList arrayList4;
        int i7;
        String str;
        k1 k1Var2;
        Object obj;
        View view;
        View view2;
        int i10;
        ArrayList arrayList5;
        HashMap map2;
        boolean z12;
        View view3;
        View view4;
        boolean zContainsValue;
        Context context;
        ArrayList arrayList6;
        boolean z13;
        ArrayList arrayList7;
        int size;
        int i11;
        int size2;
        int i12;
        j jVar;
        k1 k1Var3;
        Fragment fragment;
        View view5;
        Animation animation;
        e eVarC;
        Animator animator;
        k1 k1Var4;
        boolean zEquals;
        Fragment fragment2;
        boolean z14;
        ArrayList arrayList8;
        int size3 = arrayList.size();
        k1 k1Var5 = null;
        k1 k1Var6 = null;
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            k1 k1Var7 = (k1) obj2;
            int iD = a0.c.d(k1Var7.f1547c.mView);
            int iC = n.f.c(k1Var7.f1545a);
            if (iC != 0) {
                if (iC != 1) {
                    if (iC == 2 || iC == 3) {
                    }
                } else if (iD != 2) {
                    k1Var6 = k1Var7;
                }
            }
            if (iD == 2 && k1Var5 == null) {
                k1Var5 = k1Var7;
            }
        }
        String str2 = " to ";
        String str3 = "FragmentManager";
        if (p0.G(2)) {
            Log.v("FragmentManager", "Executing operations from " + k1Var5 + " to " + k1Var6);
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList(arrayList);
        int i14 = 2;
        Fragment fragment3 = ((k1) arrayList.get(arrayList.size() - 1)).f1547c;
        int i15 = 1;
        int size4 = arrayList.size();
        int i16 = 0;
        while (i16 < size4) {
            Object obj3 = arrayList.get(i16);
            i16++;
            w wVar = ((k1) obj3).f1547c.mAnimationInfo;
            w wVar2 = fragment3.mAnimationInfo;
            wVar.f1614b = wVar2.f1614b;
            wVar.f1615c = wVar2.f1615c;
            wVar.d = wVar2.d;
            wVar.f1616e = wVar2.f1616e;
        }
        int size5 = arrayList.size();
        int i17 = 0;
        while (i17 < size5) {
            Object obj4 = arrayList.get(i17);
            i17++;
            k1 k1Var8 = (k1) obj4;
            e0.e eVar = new e0.e();
            k1Var8.d();
            HashSet hashSet = k1Var8.f1548e;
            hashSet.add(eVar);
            j jVar2 = new j(k1Var8, eVar);
            jVar2.d = false;
            jVar2.f1536c = z10;
            arrayList9.add(jVar2);
            e0.e eVar2 = new e0.e();
            k1Var8.d();
            hashSet.add(eVar2);
            arrayList10.add(new l(k1Var8, eVar2, z10, !z10 ? k1Var8 != k1Var6 : k1Var8 != k1Var5));
            k1Var8.d.add(new c(this, arrayList11, k1Var8));
        }
        HashMap map3 = new HashMap();
        int size6 = arrayList10.size();
        g1 g1Var = null;
        int i18 = 0;
        while (i18 < size6) {
            Object obj5 = arrayList10.get(i18);
            i18++;
            l lVar2 = (l) obj5;
            if (!lVar2.b()) {
                Object obj6 = lVar2.f1552c;
                g1 g1VarC = lVar2.c(obj6);
                int i19 = size6;
                Object obj7 = lVar2.f1553e;
                ArrayList arrayList12 = arrayList9;
                g1 g1VarC2 = lVar2.c(obj7);
                String str4 = str2;
                Fragment fragment4 = lVar2.f1543a.f1547c;
                if (g1VarC != null && g1VarC2 != null && g1VarC != g1VarC2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + fragment4 + " returned Transition " + obj6 + " which uses a different Transition  type than its shared element transition " + obj7);
                }
                if (g1VarC == null) {
                    g1VarC = g1VarC2;
                }
                if (g1Var == null) {
                    g1Var = g1VarC;
                } else if (g1VarC != null && g1Var != g1VarC) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + fragment4 + " returned Transition " + obj6 + " which uses a different Transition  type than other Fragments.");
                }
                size6 = i19;
                i18 = i18;
                arrayList9 = arrayList12;
                str2 = str4;
            }
        }
        ArrayList<j> arrayList13 = arrayList9;
        String str5 = str2;
        ViewGroup viewGroup = this.f1555a;
        if (g1Var == null) {
            int size7 = arrayList10.size();
            int i20 = 0;
            while (i20 < size7) {
                Object obj8 = arrayList10.get(i20);
                i20++;
                l lVar3 = (l) obj8;
                map3.put(lVar3.f1543a, Boolean.FALSE);
                lVar3.a();
            }
            map = map3;
            k1Var = k1Var6;
            arrayList2 = arrayList11;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect = new Rect();
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            l.b bVar = new l.b();
            int size8 = arrayList10.size();
            arrayList2 = arrayList11;
            boolean z15 = false;
            int i21 = 0;
            Object obj9 = null;
            View view7 = null;
            while (i21 < size8) {
                Object obj10 = arrayList10.get(i21);
                int i22 = i21 + 1;
                int i23 = size8;
                Object obj11 = ((l) obj10).f1553e;
                if (obj11 == null || k1Var5 == null || k1Var6 == null) {
                    i10 = i22;
                    arrayList5 = arrayList10;
                    map2 = map3;
                    z12 = z15;
                } else {
                    Object objR = g1Var.r(g1Var.f(obj11));
                    Fragment fragment5 = k1Var6.f1547c;
                    i10 = i22;
                    ArrayList<String> sharedElementSourceNames = fragment5.getSharedElementSourceNames();
                    arrayList5 = arrayList10;
                    Fragment fragment6 = k1Var5.f1547c;
                    HashMap map4 = map3;
                    ArrayList<String> sharedElementSourceNames2 = fragment6.getSharedElementSourceNames();
                    View view8 = view6;
                    ArrayList<String> sharedElementTargetNames = fragment6.getSharedElementTargetNames();
                    Rect rect2 = rect;
                    ArrayList arrayList16 = arrayList15;
                    int i24 = 0;
                    while (i24 < sharedElementTargetNames.size()) {
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i24));
                        ArrayList<String> arrayList17 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i24));
                        }
                        i24++;
                        sharedElementTargetNames = arrayList17;
                    }
                    ArrayList<String> sharedElementTargetNames2 = fragment5.getSharedElementTargetNames();
                    if (z10) {
                        fragment6.getEnterTransitionCallback();
                        fragment5.getExitTransitionCallback();
                    } else {
                        fragment6.getExitTransitionCallback();
                        fragment5.getEnterTransitionCallback();
                    }
                    int i25 = 0;
                    for (int size9 = sharedElementSourceNames.size(); i25 < size9; size9 = size9) {
                        bVar.put(sharedElementSourceNames.get(i25), sharedElementTargetNames2.get(i25));
                        i25++;
                    }
                    if (p0.G(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        int i26 = 0;
                        for (int size10 = sharedElementTargetNames2.size(); i26 < size10; size10 = size10) {
                            String str6 = sharedElementTargetNames2.get(i26);
                            Log.v("FragmentManager", "Name: " + str6);
                            i26++;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        int i27 = 0;
                        for (int size11 = sharedElementSourceNames.size(); i27 < size11; size11 = size11) {
                            String str7 = sharedElementSourceNames.get(i27);
                            Log.v("FragmentManager", "Name: " + str7);
                            i27++;
                        }
                    }
                    l.b bVar2 = new l.b();
                    e(bVar2, fragment6.mView);
                    l.k.o(bVar2, sharedElementSourceNames);
                    l.k.o(bVar, bVar2.keySet());
                    l.b bVar3 = new l.b();
                    e(bVar3, fragment5.mView);
                    l.k.o(bVar3, sharedElementTargetNames2);
                    l.k.o(bVar3, bVar.values());
                    e1 e1Var = z0.f1654a;
                    int i28 = bVar.f6872c - 1;
                    while (i28 >= 0) {
                        Fragment fragment7 = fragment6;
                        if (!bVar3.containsKey((String) bVar.l(i28))) {
                            bVar.j(i28);
                        }
                        i28--;
                        fragment6 = fragment7;
                    }
                    Fragment fragment8 = fragment6;
                    k(bVar2, bVar.keySet());
                    k(bVar3, bVar.values());
                    if (bVar.isEmpty()) {
                        arrayList14.clear();
                        arrayList16.clear();
                        z12 = z15;
                        arrayList15 = arrayList16;
                        view6 = view8;
                        rect = rect2;
                        map2 = map4;
                        obj9 = null;
                    } else {
                        if (z10) {
                            fragment8.getEnterTransitionCallback();
                        } else {
                            fragment5.getEnterTransitionCallback();
                        }
                        i0.v.a(viewGroup, new h(k1Var6, k1Var5, z10, bVar3));
                        arrayList14.addAll(bVar2.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            view3 = view7;
                        } else {
                            view3 = (View) bVar2.getOrDefault(sharedElementSourceNames.get(0), null);
                            g1Var.m(view3, objR);
                        }
                        arrayList15 = arrayList16;
                        arrayList15.addAll(bVar3.values());
                        if (sharedElementTargetNames2.isEmpty() || (view4 = (View) bVar3.getOrDefault(sharedElementTargetNames2.get(0), null)) == null) {
                            rect = rect2;
                            z12 = z15;
                        } else {
                            rect = rect2;
                            i0.v.a(viewGroup, new i(g1Var, view4, rect));
                            z12 = true;
                        }
                        view6 = view8;
                        g1Var.p(objR, view6, arrayList14);
                        g1Var.l(objR, null, null, objR, arrayList15);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        map2.put(k1Var5, bool);
                        map2.put(k1Var6, bool);
                        view7 = view3;
                        obj9 = objR;
                    }
                }
                size8 = i23;
                z15 = z12;
                map3 = map2;
                i21 = i10;
                arrayList10 = arrayList5;
            }
            ArrayList arrayList18 = arrayList10;
            map = map3;
            ArrayList arrayList19 = new ArrayList();
            int size12 = arrayList18.size();
            l.l lVar4 = bVar;
            Object objJ = null;
            int i29 = 0;
            Object objJ2 = null;
            while (i29 < size12) {
                size12 = size12;
                arrayList18 = arrayList18;
                i29++;
                l lVar5 = (l) arrayList18.get(i29);
                boolean zB = lVar5.b();
                str3 = str3;
                k1 k1Var9 = lVar5.f1543a;
                if (zB) {
                    map.put(k1Var9, Boolean.FALSE);
                    lVar5.a();
                } else {
                    Object objF = g1Var.f(lVar5.f1552c);
                    int i30 = (obj9 == null || !(k1Var9 == k1Var5 || k1Var9 == k1Var6)) ? 0 : i15;
                    if (objF == null) {
                        if (i30 == 0) {
                            map.put(k1Var9, Boolean.FALSE);
                            lVar5.a();
                        }
                        view = view6;
                        k1Var2 = k1Var6;
                        obj = obj9;
                        view2 = view7;
                    } else {
                        k1Var2 = k1Var6;
                        ArrayList arrayList20 = new ArrayList();
                        obj = obj9;
                        Fragment fragment9 = k1Var9.f1547c;
                        Object obj12 = objJ;
                        a(fragment9.mView, arrayList20);
                        if (i30 != 0) {
                            if (k1Var9 == k1Var5) {
                                arrayList20.removeAll(arrayList14);
                            } else {
                                arrayList20.removeAll(arrayList15);
                            }
                        }
                        if (arrayList20.isEmpty()) {
                            g1Var.a(view6, objF);
                            view = view6;
                        } else {
                            g1Var.b(objF, arrayList20);
                            g1Var.l(objF, objF, arrayList20, null, null);
                            view = view6;
                            if (k1Var9.f1545a == 3) {
                                arrayList2.remove(k1Var9);
                                ArrayList arrayList21 = new ArrayList(arrayList20);
                                arrayList21.remove(fragment9.mView);
                                g1Var.k(objF, fragment9.mView, arrayList21);
                                i0.v.a(viewGroup, new f(i15, arrayList20));
                            }
                        }
                        if (k1Var9.f1545a == i14) {
                            arrayList19.addAll(arrayList20);
                            if (z15) {
                                g1Var.n(objF, rect);
                            }
                            view2 = view7;
                        } else {
                            view2 = view7;
                            g1Var.m(view2, objF);
                        }
                        map.put(k1Var9, Boolean.TRUE);
                        if (lVar5.d) {
                            objJ2 = g1Var.j(objJ2, objF);
                            objJ = obj12;
                        } else {
                            objJ = g1Var.j(obj12, objF);
                        }
                    }
                    view7 = view2;
                    view6 = view;
                    obj9 = obj;
                    k1Var6 = k1Var2;
                    i15 = 1;
                    i14 = 2;
                }
            }
            k1 k1Var10 = k1Var6;
            String str8 = str3;
            Object objI = g1Var.i(objJ2, objJ, obj9);
            if (objI != null) {
                int size13 = arrayList18.size();
                int i31 = 0;
                while (i31 < size13) {
                    arrayList18 = arrayList18;
                    Object obj13 = arrayList18.get(i31);
                    i31++;
                    l lVar6 = (l) obj13;
                    if (!lVar6.b()) {
                        k1 k1Var11 = lVar6.f1543a;
                        k1 k1Var12 = k1Var10;
                        boolean z16 = obj9 != null && (k1Var11 == k1Var5 || k1Var11 == k1Var12);
                        int i32 = size13;
                        if (lVar6.f1552c != null || z16) {
                            WeakHashMap weakHashMap = i0.o0.f6329a;
                            if (viewGroup.isLaidOut()) {
                                str = str8;
                                g1Var.o(objI, lVar6.f1544b, new i(lVar6, k1Var11));
                            } else {
                                if (p0.G(2)) {
                                    str = str8;
                                    Log.v(str, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + k1Var11);
                                } else {
                                    str = str8;
                                }
                                lVar6.a();
                            }
                        } else {
                            str = str8;
                        }
                        size13 = i32;
                        k1Var10 = k1Var12;
                        str8 = str;
                    }
                }
                str3 = str8;
                k1Var = k1Var10;
                WeakHashMap weakHashMap2 = i0.o0.f6329a;
                if (viewGroup.isLaidOut()) {
                    z0.a(arrayList19, 4);
                    ArrayList arrayList22 = new ArrayList();
                    int size14 = arrayList15.size();
                    for (int i33 = 0; i33 < size14; i33++) {
                        View view9 = (View) arrayList15.get(i33);
                        WeakHashMap weakHashMap3 = i0.o0.f6329a;
                        arrayList22.add(i0.f0.k(view9));
                        i0.f0.v(view9, null);
                    }
                    if (p0.G(2)) {
                        Log.v(str3, ">>>>> Beginning transition <<<<<");
                        Log.v(str3, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size15 = arrayList14.size();
                        for (int i34 = 0; i34 < size15; i34++) {
                            Object obj14 = arrayList14.get(i34);
                            int i35 = size15;
                            View view10 = (View) obj14;
                            Log.v(str3, "View: " + view10 + " Name: " + i0.f0.k(view10));
                            size15 = i35;
                        }
                        Log.v(str3, ">>>>> SharedElementLastInViews <<<<<");
                        int size16 = arrayList15.size();
                        for (int i36 = 0; i36 < size16; i36++) {
                            Object obj15 = arrayList15.get(i36);
                            int i37 = size16;
                            View view11 = (View) obj15;
                            Log.v(str3, "View: " + view11 + " Name: " + i0.f0.k(view11));
                            size16 = i37;
                        }
                    }
                    g1Var.c(viewGroup, objI);
                    int size17 = arrayList15.size();
                    ArrayList arrayList23 = new ArrayList();
                    int i38 = 0;
                    while (i38 < size17) {
                        View view12 = (View) arrayList14.get(i38);
                        WeakHashMap weakHashMap4 = i0.o0.f6329a;
                        String strK = i0.f0.k(view12);
                        arrayList23.add(strK);
                        if (strK == null) {
                            lVar = lVar4;
                            i7 = size17;
                            arrayList3 = arrayList23;
                            arrayList4 = arrayList14;
                        } else {
                            arrayList3 = arrayList23;
                            i0.f0.v(view12, null);
                            lVar = lVar4;
                            String str9 = (String) lVar.getOrDefault(strK, null);
                            arrayList4 = arrayList14;
                            int i39 = 0;
                            while (true) {
                                i7 = size17;
                                if (i39 >= size17) {
                                    break;
                                }
                                if (str9.equals(arrayList22.get(i39))) {
                                    i0.f0.v((View) arrayList15.get(i39), strK);
                                    break;
                                } else {
                                    i39++;
                                    size17 = i7;
                                }
                            }
                        }
                        i38++;
                        lVar4 = lVar;
                        size17 = i7;
                        arrayList14 = arrayList4;
                        arrayList23 = arrayList3;
                    }
                    ArrayList arrayList24 = arrayList14;
                    i0.v.a(viewGroup, new f1(size17, arrayList15, arrayList22, arrayList24, arrayList23));
                    z11 = false;
                    z0.a(arrayList19, 0);
                    g1Var.q(obj9, arrayList24, arrayList15);
                }
                zContainsValue = map.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList6 = new ArrayList();
                z13 = z11;
                for (j jVar3 : arrayList13) {
                    if (jVar3.b()) {
                        jVar3.a();
                    } else {
                        eVarC = jVar3.c(context);
                        if (eVarC == null) {
                            jVar3.a();
                        } else {
                            animator = (Animator) eVarC.f1506a;
                            if (animator == null) {
                                arrayList6.add(jVar3);
                            } else {
                                k1Var4 = jVar3.f1543a;
                                zEquals = Boolean.TRUE.equals(map.get(k1Var4));
                                fragment2 = k1Var4.f1547c;
                                if (zEquals) {
                                    if (p0.G(2)) {
                                        Log.v(str3, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                                    }
                                    jVar3.a();
                                } else {
                                    if (k1Var4.f1545a == 3) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    arrayList8 = arrayList2;
                                    if (z14) {
                                        arrayList8.remove(k1Var4);
                                    }
                                    View view13 = fragment2.mView;
                                    viewGroup.startViewTransition(view13);
                                    animator.addListener(new d(viewGroup, view13, z14, k1Var4, jVar3));
                                    animator.setTarget(view13);
                                    animator.start();
                                    if (p0.G(2)) {
                                        Log.v(str3, "Animator from operation " + k1Var4 + " has started.");
                                    }
                                    jVar3.f1544b.a(new e(animator, k1Var4));
                                    arrayList2 = arrayList8;
                                    z13 = true;
                                }
                            }
                        }
                    }
                }
                arrayList7 = arrayList2;
                size = arrayList6.size();
                i11 = 0;
                while (i11 < size) {
                    Object obj16 = arrayList6.get(i11);
                    i11++;
                    jVar = (j) obj16;
                    k1Var3 = jVar.f1543a;
                    fragment = k1Var3.f1547c;
                    if (zContainsValue) {
                        if (p0.G(2)) {
                            Log.v(str3, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                        }
                        jVar.a();
                    } else if (z13) {
                        if (p0.G(2)) {
                            Log.v(str3, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                        }
                        jVar.a();
                    } else {
                        view5 = fragment.mView;
                        e eVarC2 = jVar.c(context);
                        eVarC2.getClass();
                        animation = (Animation) eVarC2.f1507b;
                        animation.getClass();
                        boolean z17 = zContainsValue;
                        Context context2 = context;
                        if (k1Var3.f1545a != 1) {
                            view5.startAnimation(animation);
                            jVar.a();
                        } else {
                            viewGroup.startViewTransition(view5);
                            b0 b0Var = new b0(animation, viewGroup, view5);
                            b0Var.setAnimationListener(new g(view5, viewGroup, jVar, k1Var3));
                            view5.startAnimation(b0Var);
                            if (p0.G(2)) {
                                Log.v(str3, "Animation from operation " + k1Var3 + " has started.");
                            }
                        }
                        jVar.f1544b.a(new v0(view5, viewGroup, jVar, k1Var3));
                        zContainsValue = z17;
                        context = context2;
                    }
                }
                size2 = arrayList7.size();
                i12 = 0;
                while (i12 < size2) {
                    Object obj17 = arrayList7.get(i12);
                    i12++;
                    k1 k1Var13 = (k1) obj17;
                    a0.c.a(k1Var13.f1547c.mView, k1Var13.f1545a);
                }
                arrayList7.clear();
                if (p0.G(2)) {
                    Log.v(str3, "Completed executing operations from " + k1Var5 + str5 + k1Var);
                }
            }
            str3 = str8;
            k1Var = k1Var10;
        }
        z11 = false;
        zContainsValue = map.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList6 = new ArrayList();
        z13 = z11;
        while (r5.hasNext()) {
            if (jVar3.b()) {
                jVar3.a();
            } else {
                eVarC = jVar3.c(context);
                if (eVarC == null) {
                    jVar3.a();
                } else {
                    animator = (Animator) eVarC.f1506a;
                    if (animator == null) {
                        arrayList6.add(jVar3);
                    } else {
                        k1Var4 = jVar3.f1543a;
                        zEquals = Boolean.TRUE.equals(map.get(k1Var4));
                        fragment2 = k1Var4.f1547c;
                        if (zEquals) {
                            if (p0.G(2)) {
                                Log.v(str3, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                            }
                            jVar3.a();
                        } else {
                            if (k1Var4.f1545a == 3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            arrayList8 = arrayList2;
                            if (z14) {
                                arrayList8.remove(k1Var4);
                            }
                            View view14 = fragment2.mView;
                            viewGroup.startViewTransition(view14);
                            animator.addListener(new d(viewGroup, view14, z14, k1Var4, jVar3));
                            animator.setTarget(view14);
                            animator.start();
                            if (p0.G(2)) {
                                Log.v(str3, "Animator from operation " + k1Var4 + " has started.");
                            }
                            jVar3.f1544b.a(new e(animator, k1Var4));
                            arrayList2 = arrayList8;
                            z13 = true;
                        }
                    }
                }
            }
        }
        arrayList7 = arrayList2;
        size = arrayList6.size();
        i11 = 0;
        while (i11 < size) {
            Object obj18 = arrayList6.get(i11);
            i11++;
            jVar = (j) obj18;
            k1Var3 = jVar.f1543a;
            fragment = k1Var3.f1547c;
            if (zContainsValue) {
                if (p0.G(2)) {
                    Log.v(str3, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                }
                jVar.a();
            } else if (z13) {
                if (p0.G(2)) {
                    Log.v(str3, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                }
                jVar.a();
            } else {
                view5 = fragment.mView;
                e eVarC3 = jVar.c(context);
                eVarC3.getClass();
                animation = (Animation) eVarC3.f1507b;
                animation.getClass();
                boolean z18 = zContainsValue;
                Context context3 = context;
                if (k1Var3.f1545a != 1) {
                    view5.startAnimation(animation);
                    jVar.a();
                } else {
                    viewGroup.startViewTransition(view5);
                    b0 b0Var2 = new b0(animation, viewGroup, view5);
                    b0Var2.setAnimationListener(new g(view5, viewGroup, jVar, k1Var3));
                    view5.startAnimation(b0Var2);
                    if (p0.G(2)) {
                        Log.v(str3, "Animation from operation " + k1Var3 + " has started.");
                    }
                }
                jVar.f1544b.a(new v0(view5, viewGroup, jVar, k1Var3));
                zContainsValue = z18;
                context = context3;
            }
        }
        size2 = arrayList7.size();
        i12 = 0;
        while (i12 < size2) {
            Object obj19 = arrayList7.get(i12);
            i12++;
            k1 k1Var14 = (k1) obj19;
            a0.c.a(k1Var14.f1547c.mView, k1Var14.f1545a);
        }
        arrayList7.clear();
        if (p0.G(2)) {
            Log.v(str3, "Completed executing operations from " + k1Var5 + str5 + k1Var);
        }
    }

    public final void d() {
        if (this.f1558e) {
            return;
        }
        ViewGroup viewGroup = this.f1555a;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        if (!viewGroup.isAttachedToWindow()) {
            g();
            this.d = false;
            return;
        }
        synchronized (this.f1556b) {
            try {
                if (!this.f1556b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f1557c);
                    this.f1557c.clear();
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        k1 k1Var = (k1) obj;
                        if (p0.G(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + k1Var);
                        }
                        k1Var.a();
                        if (!k1Var.f1550g) {
                            this.f1557c.add(k1Var);
                        }
                    }
                    l();
                    ArrayList arrayList2 = new ArrayList(this.f1556b);
                    this.f1556b.clear();
                    this.f1557c.addAll(arrayList2);
                    if (p0.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        ((k1) obj2).d();
                    }
                    c(arrayList2, this.d);
                    this.d = false;
                    if (p0.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k1 f(Fragment fragment) {
        ArrayList arrayList = this.f1556b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            k1 k1Var = (k1) obj;
            if (k1Var.f1547c.equals(fragment) && !k1Var.f1549f) {
                return k1Var;
            }
        }
        return null;
    }

    public final void g() {
        String str;
        String str2;
        if (p0.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f1555a;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1556b) {
            try {
                l();
                ArrayList arrayList = this.f1556b;
                int size = arrayList.size();
                int i7 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((k1) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.f1557c);
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    k1 k1Var = (k1) obj2;
                    if (p0.G(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f1555a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(k1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    k1Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.f1556b);
                int size3 = arrayList3.size();
                while (i7 < size3) {
                    Object obj3 = arrayList3.get(i7);
                    i7++;
                    k1 k1Var2 = (k1) obj3;
                    if (p0.G(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f1555a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(k1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    k1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.f1556b) {
            try {
                l();
                this.f1558e = false;
                for (int size = this.f1556b.size() - 1; size >= 0; size--) {
                    k1 k1Var = (k1) this.f1556b.get(size);
                    int iD = a0.c.d(k1Var.f1547c.mView);
                    if (k1Var.f1545a == 2 && iD != 2) {
                        this.f1558e = k1Var.f1547c.isPostponed();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        ArrayList arrayList = this.f1556b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            k1 k1Var = (k1) obj;
            if (k1Var.f1546b == 2) {
                k1Var.c(a0.c.c(k1Var.f1547c.requireView().getVisibility()), 1);
            }
        }
    }
}
