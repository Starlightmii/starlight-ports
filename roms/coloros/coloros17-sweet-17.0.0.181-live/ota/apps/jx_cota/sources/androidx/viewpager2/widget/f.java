package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.f1;
import com.coui.appcompat.viewpager.COUIViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2295a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutManager f2296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2297c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2302i;
    public l j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewGroup f2303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RecyclerView f2304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2305m;

    public f(ViewPager2 viewPager2) {
        this.f2303k = viewPager2;
        o oVar = viewPager2.j;
        this.f2304l = oVar;
        this.f2296b = (LinearLayoutManager) oVar.getLayoutManager();
        this.f2305m = new e();
        c();
    }

    public void a(int i7) {
        if ((this.f2297c == 3 && this.d == 0) || this.d == i7) {
            return;
        }
        this.d = i7;
        c cVar = (c) this.j;
        if (cVar != null) {
            cVar.a(i7);
        }
    }

    public void b(int i7) {
        if ((this.f2297c == 3 && this.d == 0) || this.d == i7) {
            return;
        }
        this.d = i7;
        c cVar = (c) this.j;
        if (cVar != null) {
            cVar.a(i7);
        }
    }

    public void c() {
        this.f2297c = 0;
        this.d = 0;
        e eVar = (e) this.f2305m;
        eVar.f2292a = -1;
        eVar.f2293b = 0.0f;
        eVar.f2294c = 0;
        this.f2298e = -1;
        this.f2299f = -1;
        this.f2300g = false;
        this.f2301h = false;
        this.f2302i = false;
    }

    public void d() {
        this.f2297c = 0;
        this.d = 0;
        e eVar = (e) this.f2305m;
        eVar.f2292a = -1;
        eVar.f2293b = 0.0f;
        eVar.f2294c = 0;
        this.f2298e = -1;
        this.f2299f = -1;
        this.f2300g = false;
        this.f2301h = false;
        this.f2302i = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f A[LOOP:2: B:64:0x0143->B:67:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0152 A[SYNTHETIC] */
    public void e() {
        int top;
        int iV;
        int top2;
        int i7;
        int bottom;
        int i10;
        LinearLayoutManager linearLayoutManager = this.f2296b;
        int iO0 = linearLayoutManager.O0();
        e eVar = (e) this.f2305m;
        eVar.f2292a = iO0;
        if (iO0 == -1) {
            eVar.f2292a = -1;
            eVar.f2293b = 0.0f;
            eVar.f2294c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iO0);
        if (viewQ == null) {
            eVar.f2292a = -1;
            eVar.f2293b = 0.0f;
            eVar.f2294c = 0;
            return;
        }
        int i11 = ((b1) viewQ.getLayoutParams()).f1861b.left;
        int i12 = ((b1) viewQ.getLayoutParams()).f1861b.right;
        int i13 = ((b1) viewQ.getLayoutParams()).f1861b.top;
        int i14 = ((b1) viewQ.getLayoutParams()).f1861b.bottom;
        ViewGroup.LayoutParams layoutParams = viewQ.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i11 += marginLayoutParams.leftMargin;
            i12 += marginLayoutParams.rightMargin;
            i13 += marginLayoutParams.topMargin;
            i14 += marginLayoutParams.bottomMargin;
        }
        int height = viewQ.getHeight() + i13 + i14;
        int width = viewQ.getWidth() + i11 + i12;
        int i15 = linearLayoutManager.f1799p;
        o oVar = (o) this.f2304l;
        if (i15 == 0) {
            top = (viewQ.getLeft() - i11) - oVar.getPaddingLeft();
            if (((ViewPager2) this.f2303k).f2271g.E() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i13) - oVar.getPaddingTop();
        }
        int i16 = -top;
        eVar.f2294c = i16;
        if (i16 >= 0) {
            eVar.f2293b = height != 0 ? i16 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z10 = linearLayoutManager.f1799p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i17 = 0; i17 < iV2; i17++) {
                View viewU = linearLayoutManager.u(i17);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : b.f2288a;
                int[] iArr2 = iArr[i17];
                if (z10) {
                    top2 = viewU.getLeft();
                    i7 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i7 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i7;
                int[] iArr3 = iArr[i17];
                if (z10) {
                    bottom = viewU.getRight();
                    i10 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewU.getBottom();
                    i10 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i10;
            }
            Arrays.sort(iArr, new a(0));
            int i18 = 1;
            while (true) {
                if (i18 >= iV2) {
                    int[] iArr4 = iArr[0];
                    int i19 = iArr4[1];
                    int i20 = iArr4[0];
                    int i21 = i19 - i20;
                    if (i20 <= 0 && iArr[iV2 - 1][1] >= i21) {
                        if (linearLayoutManager.v() <= 1) {
                        }
                    }
                } else if (iArr[i18 - 1][1] == iArr[i18][0]) {
                    i18++;
                }
                iV = linearLayoutManager.v();
                for (int i22 = 0; i22 < iV; i22++) {
                    if (!b.a(linearLayoutManager.u(i22))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.v() <= 1) {
            iV = linearLayoutManager.v();
            while (i22 < iV) {
                if (!b.a(linearLayoutManager.u(i22))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(okio.a.f(eVar.f2294c, "Page can only be offset by a positive amount, not by "));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152 A[LOOP:2: B:67:0x0146->B:70:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0155 A[SYNTHETIC] */
    public void f() {
        int top;
        int iV;
        int top2;
        int i7;
        int bottom;
        int i10;
        LinearLayoutManager linearLayoutManager = this.f2296b;
        int iO0 = linearLayoutManager.O0();
        e eVar = (e) this.f2305m;
        eVar.f2292a = iO0;
        if (iO0 == -1) {
            eVar.f2292a = -1;
            eVar.f2293b = 0.0f;
            eVar.f2294c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iO0);
        if (viewQ == null) {
            eVar.f2292a = -1;
            eVar.f2293b = 0.0f;
            eVar.f2294c = 0;
            return;
        }
        int i11 = ((b1) viewQ.getLayoutParams()).f1861b.left;
        int i12 = ((b1) viewQ.getLayoutParams()).f1861b.right;
        int i13 = ((b1) viewQ.getLayoutParams()).f1861b.top;
        int i14 = ((b1) viewQ.getLayoutParams()).f1861b.bottom;
        ViewGroup.LayoutParams layoutParams = viewQ.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i11 += marginLayoutParams.leftMargin;
            i12 += marginLayoutParams.rightMargin;
            i13 += marginLayoutParams.topMargin;
            i14 += marginLayoutParams.bottomMargin;
        }
        int height = viewQ.getHeight() + i13 + i14;
        int width = viewQ.getWidth() + i11 + i12;
        int i15 = linearLayoutManager.f1799p;
        com.coui.appcompat.viewpager.h hVar = (com.coui.appcompat.viewpager.h) this.f2304l;
        if (i15 == 0) {
            top = (viewQ.getLeft() - i11) - hVar.getPaddingLeft();
            k kVar = ((COUIViewPager2) this.f2303k).f4093k;
            if (kVar != null && kVar.E() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i13) - hVar.getPaddingTop();
        }
        int i16 = -top;
        eVar.f2294c = i16;
        if (i16 >= 0) {
            eVar.f2293b = height != 0 ? i16 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z10 = linearLayoutManager.f1799p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i17 = 0; i17 < iV2; i17++) {
                View viewU = linearLayoutManager.u(i17);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : com.coui.appcompat.viewpager.a.f4112a;
                int[] iArr2 = iArr[i17];
                if (z10) {
                    top2 = viewU.getLeft();
                    i7 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i7 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i7;
                int[] iArr3 = iArr[i17];
                if (z10) {
                    bottom = viewU.getRight();
                    i10 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewU.getBottom();
                    i10 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i10;
            }
            Arrays.sort(iArr, new a(2));
            int i18 = 1;
            while (true) {
                if (i18 >= iV2) {
                    int[] iArr4 = iArr[0];
                    int i19 = iArr4[1];
                    int i20 = iArr4[0];
                    int i21 = i19 - i20;
                    if (i20 <= 0 && iArr[iV2 - 1][1] >= i21) {
                        if (linearLayoutManager.v() <= 1) {
                        }
                    }
                } else if (iArr[i18 - 1][1] == iArr[i18][0]) {
                    i18++;
                }
                iV = linearLayoutManager.v();
                for (int i22 = 0; i22 < iV; i22++) {
                    if (!com.coui.appcompat.viewpager.a.a(linearLayoutManager.u(i22))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.v() <= 1) {
            iV = linearLayoutManager.v();
            while (i22 < iV) {
                if (!com.coui.appcompat.viewpager.a.a(linearLayoutManager.u(i22))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(okio.a.f(eVar.f2294c, "Page can only be offset by a positive amount, not by "));
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i7) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        switch (this.f2295a) {
            case 0:
                int i10 = this.f2297c;
                boolean z10 = true;
                if ((i10 != 1 || this.d != 1) && i7 == 1) {
                    this.f2297c = 1;
                    int i11 = this.f2299f;
                    if (i11 != -1) {
                        this.f2298e = i11;
                        this.f2299f = -1;
                    } else if (this.f2298e == -1) {
                        this.f2298e = this.f2296b.O0();
                    }
                    a(1);
                    break;
                } else if ((i10 == 1 || i10 == 4) && i7 == 2) {
                    if (this.f2301h) {
                        a(2);
                        this.f2300g = true;
                    }
                    break;
                } else {
                    if (i10 != 1 && i10 != 4) {
                        z10 = false;
                    }
                    e eVar = (e) this.f2305m;
                    if (z10 && i7 == 0) {
                        e();
                        if (!this.f2301h) {
                            int i12 = eVar.f2292a;
                            if (i12 != -1 && (cVar2 = (c) this.j) != null) {
                                cVar2.b(i12, 0, 0.0f);
                            }
                        } else if (eVar.f2294c == 0) {
                            int i13 = this.f2298e;
                            int i14 = eVar.f2292a;
                            if (i13 != i14 && (cVar = (c) this.j) != null) {
                                cVar.c(i14);
                            }
                        }
                        a(0);
                        c();
                    }
                    if (this.f2297c == 2 && i7 == 0 && this.f2302i) {
                        e();
                        if (eVar.f2294c == 0) {
                            int i15 = this.f2299f;
                            int i16 = eVar.f2292a;
                            if (i15 != i16) {
                                if (i16 == -1) {
                                    i16 = 0;
                                }
                                c cVar5 = (c) this.j;
                                if (cVar5 != null) {
                                    cVar5.c(i16);
                                }
                            }
                            a(0);
                            c();
                        }
                        break;
                    }
                }
                break;
            default:
                int i17 = this.f2297c;
                boolean z11 = true;
                if ((i17 != 1 || this.d != 1) && i7 == 1) {
                    this.f2297c = 1;
                    int i18 = this.f2299f;
                    if (i18 != -1) {
                        this.f2298e = i18;
                        this.f2299f = -1;
                    } else if (this.f2298e == -1) {
                        this.f2298e = this.f2296b.O0();
                    }
                    b(1);
                    break;
                } else if ((i17 == 1 || i17 == 4) && i7 == 2) {
                    if (this.f2301h) {
                        b(2);
                        this.f2300g = true;
                    }
                    break;
                } else {
                    if (i17 != 1 && i17 != 4) {
                        z11 = false;
                    }
                    e eVar2 = (e) this.f2305m;
                    if (z11 && i7 == 0) {
                        f();
                        if (!this.f2301h) {
                            int i19 = eVar2.f2292a;
                            if (i19 != -1 && (cVar4 = (c) this.j) != null) {
                                cVar4.b(i19, 0, 0.0f);
                            }
                        } else if (eVar2.f2294c == 0) {
                            int i20 = this.f2298e;
                            int i21 = eVar2.f2292a;
                            if (i20 != i21 && (cVar3 = (c) this.j) != null) {
                                cVar3.c(i21);
                            }
                        }
                        b(0);
                        d();
                    }
                    if (this.f2297c == 2 && i7 == 0 && this.f2302i) {
                        f();
                        if (eVar2.f2294c == 0) {
                            int i22 = this.f2299f;
                            int i23 = eVar2.f2292a;
                            if (i22 != i23) {
                                if (i23 == -1) {
                                    i23 = 0;
                                }
                                c cVar6 = (c) this.j;
                                if (cVar6 != null) {
                                    cVar6.c(i23);
                                }
                            }
                            b(0);
                            d();
                        }
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    @Override // androidx.recyclerview.widget.f1
    public final void onScrolled(RecyclerView recyclerView, int i7, int i10) {
        int i11;
        c cVar;
        int i12;
        c cVar2;
        switch (this.f2295a) {
            case 0:
                this.f2301h = true;
                e();
                boolean z10 = this.f2300g;
                e eVar = (e) this.f2305m;
                if (z10) {
                    this.f2300g = false;
                    if (i10 <= 0) {
                        if (i10 == 0) {
                            if ((i7 < 0) == (((ViewPager2) this.f2303k).f2271g.E() == 1)) {
                                if (eVar.f2294c != 0) {
                                    i11 = eVar.f2292a + 1;
                                }
                            }
                        }
                        i11 = eVar.f2292a;
                    } else if (eVar.f2294c != 0) {
                        i11 = eVar.f2292a + 1;
                    } else {
                        i11 = eVar.f2292a;
                    }
                    this.f2299f = i11;
                    if (this.f2298e != i11 && (cVar = (c) this.j) != null) {
                        cVar.c(i11);
                    }
                } else if (this.f2297c == 0) {
                    int i13 = eVar.f2292a;
                    if (i13 == -1) {
                        i13 = 0;
                    }
                    c cVar3 = (c) this.j;
                    if (cVar3 != null) {
                        cVar3.c(i13);
                    }
                }
                int i14 = eVar.f2292a;
                if (i14 == -1) {
                    i14 = 0;
                }
                float f2 = eVar.f2293b;
                int i15 = eVar.f2294c;
                c cVar4 = (c) this.j;
                if (cVar4 != null) {
                    cVar4.b(i14, i15, f2);
                }
                int i16 = eVar.f2292a;
                int i17 = this.f2299f;
                if ((i16 == i17 || i17 == -1) && eVar.f2294c == 0 && this.d != 1) {
                    a(0);
                    c();
                }
                break;
            default:
                this.f2301h = true;
                f();
                boolean z11 = this.f2300g;
                e eVar2 = (e) this.f2305m;
                if (z11) {
                    this.f2300g = false;
                    if (i10 <= 0) {
                        if (i10 == 0) {
                            boolean z12 = i7 < 0;
                            k kVar = ((COUIViewPager2) this.f2303k).f4093k;
                            if (z12 == (kVar != null && kVar.E() == 1)) {
                                if (eVar2.f2294c != 0) {
                                    i12 = eVar2.f2292a + 1;
                                }
                            }
                        }
                        i12 = eVar2.f2292a;
                    } else if (eVar2.f2294c != 0) {
                        i12 = eVar2.f2292a + 1;
                    } else {
                        i12 = eVar2.f2292a;
                    }
                    this.f2299f = i12;
                    if (this.f2298e != i12 && (cVar2 = (c) this.j) != null) {
                        cVar2.c(i12);
                    }
                } else if (this.f2297c == 0) {
                    int i18 = eVar2.f2292a;
                    if (i18 == -1) {
                        i18 = 0;
                    }
                    c cVar5 = (c) this.j;
                    if (cVar5 != null) {
                        cVar5.c(i18);
                    }
                }
                int i19 = eVar2.f2292a;
                if (i19 == -1) {
                    i19 = 0;
                }
                float f10 = eVar2.f2293b;
                int i20 = eVar2.f2294c;
                c cVar6 = (c) this.j;
                if (cVar6 != null) {
                    cVar6.b(i19, i20, f10);
                }
                int i21 = eVar2.f2292a;
                int i22 = this.f2299f;
                if ((i21 == i22 || i22 == -1) && eVar2.f2294c == 0 && this.d != 1) {
                    b(0);
                    d();
                }
                break;
        }
    }

    public f(COUIViewPager2 cOUIViewPager2) {
        this.f2303k = cOUIViewPager2;
        com.coui.appcompat.viewpager.h hVar = cOUIViewPager2.f4088e;
        this.f2304l = hVar;
        this.f2296b = (LinearLayoutManager) hVar.getLayoutManager();
        this.f2305m = new e();
        d();
    }
}
