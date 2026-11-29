package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.j1;
import com.coui.appcompat.viewpager.COUIViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2396a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutManager f2397b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f2403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewGroup f2404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RecyclerView f2405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2406m;

    public e(ViewPager2 viewPager2) {
        this.f2404k = viewPager2;
        n nVar = viewPager2.f2378j;
        this.f2405l = nVar;
        this.f2397b = (LinearLayoutManager) nVar.getLayoutManager();
        this.f2406m = new d();
        c();
    }

    public void a(int i9) {
        if ((this.c == 3 && this.d == 0) || this.d == i9) {
            return;
        }
        this.d = i9;
        b bVar = (b) this.f2403j;
        if (bVar != null) {
            bVar.a(i9);
        }
    }

    public void b(int i9) {
        if ((this.c == 3 && this.d == 0) || this.d == i9) {
            return;
        }
        this.d = i9;
        b bVar = (b) this.f2403j;
        if (bVar != null) {
            bVar.a(i9);
        }
    }

    public void c() {
        this.c = 0;
        this.d = 0;
        d dVar = (d) this.f2406m;
        dVar.f2394a = -1;
        dVar.f2395b = 0.0f;
        dVar.c = 0;
        this.f2398e = -1;
        this.f2399f = -1;
        this.f2400g = false;
        this.f2401h = false;
        this.f2402i = false;
    }

    public void d() {
        this.c = 0;
        this.d = 0;
        d dVar = (d) this.f2406m;
        dVar.f2394a = -1;
        dVar.f2395b = 0.0f;
        dVar.c = 0;
        this.f2398e = -1;
        this.f2399f = -1;
        this.f2400g = false;
        this.f2401h = false;
        this.f2402i = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f A[LOOP:2: B:64:0x0143->B:67:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0152 A[SYNTHETIC] */
    public void e() {
        int top;
        int iV;
        int top2;
        int i9;
        int bottom;
        int i10;
        LinearLayoutManager linearLayoutManager = this.f2397b;
        int iO0 = linearLayoutManager.O0();
        d dVar = (d) this.f2406m;
        dVar.f2394a = iO0;
        if (iO0 == -1) {
            dVar.f2394a = -1;
            dVar.f2395b = 0.0f;
            dVar.c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iO0);
        if (viewQ == null) {
            dVar.f2394a = -1;
            dVar.f2395b = 0.0f;
            dVar.c = 0;
            return;
        }
        int i11 = ((f1) viewQ.getLayoutParams()).f2096b.left;
        int i12 = ((f1) viewQ.getLayoutParams()).f2096b.right;
        int i13 = ((f1) viewQ.getLayoutParams()).f2096b.top;
        int i14 = ((f1) viewQ.getLayoutParams()).f2096b.bottom;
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
        int i15 = linearLayoutManager.f1989p;
        n nVar = (n) this.f2405l;
        if (i15 == 0) {
            top = (viewQ.getLeft() - i11) - nVar.getPaddingLeft();
            if (((ViewPager2) this.f2404k).f2375g.E() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i13) - nVar.getPaddingTop();
        }
        int i16 = -top;
        dVar.c = i16;
        if (i16 >= 0) {
            dVar.f2395b = height != 0 ? i16 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z10 = linearLayoutManager.f1989p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i17 = 0; i17 < iV2; i17++) {
                View viewU = linearLayoutManager.u(i17);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : a.f2390a;
                int[] iArr2 = iArr[i17];
                if (z10) {
                    top2 = viewU.getLeft();
                    i9 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i9 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i9;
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
            Arrays.sort(iArr, new androidx.constraintlayout.motion.widget.d(1));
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
                    if (!a.a(linearLayoutManager.u(i22))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.v() <= 1) {
            iV = linearLayoutManager.v();
            while (i22 < iV) {
                if (!a.a(linearLayoutManager.u(i22))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(androidx.view.e.f(dVar.c, "Page can only be offset by a positive amount, not by "));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152 A[LOOP:2: B:67:0x0146->B:70:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0155 A[SYNTHETIC] */
    public void f() {
        int top;
        int iV;
        int top2;
        int i9;
        int bottom;
        int i10;
        LinearLayoutManager linearLayoutManager = this.f2397b;
        int iO0 = linearLayoutManager.O0();
        d dVar = (d) this.f2406m;
        dVar.f2394a = iO0;
        if (iO0 == -1) {
            dVar.f2394a = -1;
            dVar.f2395b = 0.0f;
            dVar.c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iO0);
        if (viewQ == null) {
            dVar.f2394a = -1;
            dVar.f2395b = 0.0f;
            dVar.c = 0;
            return;
        }
        int i11 = ((f1) viewQ.getLayoutParams()).f2096b.left;
        int i12 = ((f1) viewQ.getLayoutParams()).f2096b.right;
        int i13 = ((f1) viewQ.getLayoutParams()).f2096b.top;
        int i14 = ((f1) viewQ.getLayoutParams()).f2096b.bottom;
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
        int i15 = linearLayoutManager.f1989p;
        com.coui.appcompat.viewpager.i iVar = (com.coui.appcompat.viewpager.i) this.f2405l;
        if (i15 == 0) {
            top = (viewQ.getLeft() - i11) - iVar.getPaddingLeft();
            j jVar = ((COUIViewPager2) this.f2404k).f4827p;
            if (jVar != null && jVar.E() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i13) - iVar.getPaddingTop();
        }
        int i16 = -top;
        dVar.c = i16;
        if (i16 >= 0) {
            dVar.f2395b = height != 0 ? i16 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z10 = linearLayoutManager.f1989p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i17 = 0; i17 < iV2; i17++) {
                View viewU = linearLayoutManager.u(i17);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : com.coui.appcompat.viewpager.a.f4838a;
                int[] iArr2 = iArr[i17];
                if (z10) {
                    top2 = viewU.getLeft();
                    i9 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i9 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i9;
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
            Arrays.sort(iArr, new androidx.constraintlayout.motion.widget.d(2));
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
        throw new IllegalStateException(androidx.view.e.f(dVar.c, "Page can only be offset by a positive amount, not by "));
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i9) {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        switch (this.f2396a) {
            case 0:
                int i10 = this.c;
                boolean z10 = true;
                if ((i10 != 1 || this.d != 1) && i9 == 1) {
                    this.c = 1;
                    int i11 = this.f2399f;
                    if (i11 != -1) {
                        this.f2398e = i11;
                        this.f2399f = -1;
                    } else if (this.f2398e == -1) {
                        this.f2398e = this.f2397b.O0();
                    }
                    a(1);
                    break;
                } else if ((i10 == 1 || i10 == 4) && i9 == 2) {
                    if (this.f2401h) {
                        a(2);
                        this.f2400g = true;
                    }
                    break;
                } else {
                    if (i10 != 1 && i10 != 4) {
                        z10 = false;
                    }
                    d dVar = (d) this.f2406m;
                    if (z10 && i9 == 0) {
                        e();
                        if (!this.f2401h) {
                            int i12 = dVar.f2394a;
                            if (i12 != -1 && (bVar2 = (b) this.f2403j) != null) {
                                bVar2.b(i12, 0, 0.0f);
                            }
                        } else if (dVar.c == 0) {
                            int i13 = this.f2398e;
                            int i14 = dVar.f2394a;
                            if (i13 != i14 && (bVar = (b) this.f2403j) != null) {
                                bVar.c(i14);
                            }
                        }
                        a(0);
                        c();
                    }
                    if (this.c == 2 && i9 == 0 && this.f2402i) {
                        e();
                        if (dVar.c == 0) {
                            int i15 = this.f2399f;
                            int i16 = dVar.f2394a;
                            if (i15 != i16) {
                                if (i16 == -1) {
                                    i16 = 0;
                                }
                                b bVar5 = (b) this.f2403j;
                                if (bVar5 != null) {
                                    bVar5.c(i16);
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
                int i17 = this.c;
                boolean z11 = true;
                if ((i17 != 1 || this.d != 1) && i9 == 1) {
                    this.c = 1;
                    int i18 = this.f2399f;
                    if (i18 != -1) {
                        this.f2398e = i18;
                        this.f2399f = -1;
                    } else if (this.f2398e == -1) {
                        this.f2398e = this.f2397b.O0();
                    }
                    b(1);
                    break;
                } else if ((i17 == 1 || i17 == 4) && i9 == 2) {
                    if (this.f2401h) {
                        b(2);
                        this.f2400g = true;
                    }
                    break;
                } else {
                    if (i17 != 1 && i17 != 4) {
                        z11 = false;
                    }
                    d dVar2 = (d) this.f2406m;
                    if (z11 && i9 == 0) {
                        f();
                        if (!this.f2401h) {
                            int i19 = dVar2.f2394a;
                            if (i19 != -1 && (bVar4 = (b) this.f2403j) != null) {
                                bVar4.b(i19, 0, 0.0f);
                            }
                        } else if (dVar2.c == 0) {
                            int i20 = this.f2398e;
                            int i21 = dVar2.f2394a;
                            if (i20 != i21 && (bVar3 = (b) this.f2403j) != null) {
                                bVar3.c(i21);
                            }
                        }
                        b(0);
                        d();
                    }
                    if (this.c == 2 && i9 == 0 && this.f2402i) {
                        f();
                        if (dVar2.c == 0) {
                            int i22 = this.f2399f;
                            int i23 = dVar2.f2394a;
                            if (i22 != i23) {
                                if (i23 == -1) {
                                    i23 = 0;
                                }
                                b bVar6 = (b) this.f2403j;
                                if (bVar6 != null) {
                                    bVar6.c(i23);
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

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    @Override // androidx.recyclerview.widget.j1
    public final void onScrolled(RecyclerView recyclerView, int i9, int i10) {
        int i11;
        b bVar;
        int i12;
        b bVar2;
        switch (this.f2396a) {
            case 0:
                this.f2401h = true;
                e();
                boolean z10 = this.f2400g;
                d dVar = (d) this.f2406m;
                if (z10) {
                    this.f2400g = false;
                    if (i10 <= 0) {
                        if (i10 == 0) {
                            if ((i9 < 0) == (((ViewPager2) this.f2404k).f2375g.E() == 1)) {
                                if (dVar.c != 0) {
                                    i11 = dVar.f2394a + 1;
                                }
                            }
                        }
                        i11 = dVar.f2394a;
                    } else if (dVar.c != 0) {
                        i11 = dVar.f2394a + 1;
                    } else {
                        i11 = dVar.f2394a;
                    }
                    this.f2399f = i11;
                    if (this.f2398e != i11 && (bVar = (b) this.f2403j) != null) {
                        bVar.c(i11);
                    }
                } else if (this.c == 0) {
                    int i13 = dVar.f2394a;
                    if (i13 == -1) {
                        i13 = 0;
                    }
                    b bVar3 = (b) this.f2403j;
                    if (bVar3 != null) {
                        bVar3.c(i13);
                    }
                }
                int i14 = dVar.f2394a;
                if (i14 == -1) {
                    i14 = 0;
                }
                float f3 = dVar.f2395b;
                int i15 = dVar.c;
                b bVar4 = (b) this.f2403j;
                if (bVar4 != null) {
                    bVar4.b(i14, i15, f3);
                }
                int i16 = dVar.f2394a;
                int i17 = this.f2399f;
                if ((i16 == i17 || i17 == -1) && dVar.c == 0 && this.d != 1) {
                    a(0);
                    c();
                }
                break;
            default:
                this.f2401h = true;
                f();
                boolean z11 = this.f2400g;
                d dVar2 = (d) this.f2406m;
                if (z11) {
                    this.f2400g = false;
                    if (i10 <= 0) {
                        if (i10 == 0) {
                            boolean z12 = i9 < 0;
                            j jVar = ((COUIViewPager2) this.f2404k).f4827p;
                            if (z12 == (jVar != null && jVar.E() == 1)) {
                                if (dVar2.c != 0) {
                                    i12 = dVar2.f2394a + 1;
                                }
                            }
                        }
                        i12 = dVar2.f2394a;
                    } else if (dVar2.c != 0) {
                        i12 = dVar2.f2394a + 1;
                    } else {
                        i12 = dVar2.f2394a;
                    }
                    this.f2399f = i12;
                    if (this.f2398e != i12 && (bVar2 = (b) this.f2403j) != null) {
                        bVar2.c(i12);
                    }
                } else if (this.c == 0) {
                    int i18 = dVar2.f2394a;
                    if (i18 == -1) {
                        i18 = 0;
                    }
                    b bVar5 = (b) this.f2403j;
                    if (bVar5 != null) {
                        bVar5.c(i18);
                    }
                }
                int i19 = dVar2.f2394a;
                if (i19 == -1) {
                    i19 = 0;
                }
                float f10 = dVar2.f2395b;
                int i20 = dVar2.c;
                b bVar6 = (b) this.f2403j;
                if (bVar6 != null) {
                    bVar6.b(i19, i20, f10);
                }
                int i21 = dVar2.f2394a;
                int i22 = this.f2399f;
                if ((i21 == i22 || i22 == -1) && dVar2.c == 0 && this.d != 1) {
                    b(0);
                    d();
                }
                break;
        }
    }

    public e(COUIViewPager2 cOUIViewPager2) {
        this.f2404k = cOUIViewPager2;
        com.coui.appcompat.viewpager.i iVar = cOUIViewPager2.f4821e;
        this.f2405l = iVar;
        this.f2397b = (LinearLayoutManager) iVar.getLayoutManager();
        this.f2406m = new d();
        d();
    }
}
