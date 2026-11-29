package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0658wk extends RecyclerView.OnScrollListener {
    public Y6 a;
    public final ViewPager2 b;
    public final C0441oq c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final C0630vk g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public C0658wk(ViewPager2 viewPager2) {
        this.b = viewPager2;
        C0441oq c0441oq = viewPager2.k;
        this.c = c0441oq;
        this.d = (LinearLayoutManager) c0441oq.getLayoutManager();
        this.g = new C0630vk();
        b();
    }

    public final void a(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        Y6 y6 = this.a;
        if (y6 != null) {
            y6.a(i);
        }
    }

    public final void b() {
        this.e = 0;
        this.f = 0;
        C0630vk c0630vk = this.g;
        c0630vk.a = -1;
        c0630vk.b = 0.0f;
        c0630vk.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135 A[LOOP:2: B:64:0x0129->B:67:0x0135, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0138 A[SYNTHETIC] */
    public final void c() {
        int top;
        int childCount;
        int top2;
        int i;
        int bottom;
        int i2;
        LinearLayoutManager linearLayoutManager = this.d;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        C0630vk c0630vk = this.g;
        c0630vk.a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            c0630vk.a = -1;
            c0630vk.b = 0.0f;
            c0630vk.c = 0;
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            c0630vk.a = -1;
            c0630vk.b = 0.0f;
            c0630vk.c = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        int orientation = linearLayoutManager.getOrientation();
        C0441oq c0441oq = this.c;
        if (orientation == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - c0441oq.getPaddingLeft();
            if (this.b.h.getLayoutDirection() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - c0441oq.getPaddingTop();
        }
        int i3 = -top;
        c0630vk.c = i3;
        if (i3 >= 0) {
            c0630vk.b = height != 0 ? i3 / height : 0.0f;
            return;
        }
        int childCount2 = linearLayoutManager.getChildCount();
        if (childCount2 != 0) {
            boolean z = linearLayoutManager.getOrientation() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount2, 2);
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt = linearLayoutManager.getChildAt(i4);
                if (childAt == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : O0.a;
                int[] iArr2 = iArr[i4];
                if (z) {
                    top2 = childAt.getLeft();
                    i = marginLayoutParams2.leftMargin;
                } else {
                    top2 = childAt.getTop();
                    i = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i;
                int[] iArr3 = iArr[i4];
                if (z) {
                    bottom = childAt.getRight();
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = childAt.getBottom();
                    i2 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i2;
            }
            Arrays.sort(iArr, new N0(0));
            int i5 = 1;
            while (true) {
                if (i5 >= childCount2) {
                    int[] iArr4 = iArr[0];
                    int i6 = iArr4[1];
                    int i7 = iArr4[0];
                    int i8 = i6 - i7;
                    if (i7 <= 0 && iArr[childCount2 - 1][1] >= i8) {
                        if (linearLayoutManager.getChildCount() <= 1) {
                        }
                    }
                } else if (iArr[i5 - 1][1] == iArr[i5][0]) {
                    i5++;
                }
                childCount = linearLayoutManager.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    if (!O0.a(linearLayoutManager.getChildAt(i9))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.getChildCount() <= 1) {
            childCount = linearLayoutManager.getChildCount();
            while (i9 < childCount) {
                if (!O0.a(linearLayoutManager.getChildAt(i9))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(AbstractC0517rj.h(c0630vk.c, "Page can only be offset by a positive amount, not by "));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Y6 y6;
        Y6 y7;
        int i2 = this.e;
        boolean z = true;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.findFirstVisibleItemPosition();
            }
            a(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.k) {
                a(2);
                this.j = true;
                return;
            }
            return;
        }
        if (i2 != 1 && i2 != 4) {
            z = false;
        }
        C0630vk c0630vk = this.g;
        if (z && i == 0) {
            c();
            if (!this.k) {
                int i4 = c0630vk.a;
                if (i4 != -1 && (y7 = this.a) != null) {
                    y7.b(0.0f, i4, 0);
                }
            } else if (c0630vk.c == 0) {
                int i5 = this.h;
                int i6 = c0630vk.a;
                if (i5 != i6 && (y6 = this.a) != null) {
                    y6.c(i6);
                }
            }
            a(0);
            b();
        }
        if (this.e == 2 && i == 0 && this.l) {
            c();
            if (c0630vk.c == 0) {
                int i7 = this.i;
                int i8 = c0630vk.a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    Y6 y8 = this.a;
                    if (y8 != null) {
                        y8.c(i8);
                    }
                }
                a(0);
                b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Y6 y6;
        this.k = true;
        c();
        boolean z = this.j;
        C0630vk c0630vk = this.g;
        if (z) {
            this.j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0) == (this.b.h.getLayoutDirection() == 1)) {
                        if (c0630vk.c != 0) {
                            i3 = c0630vk.a + 1;
                        }
                    }
                }
                i3 = c0630vk.a;
            } else if (c0630vk.c != 0) {
                i3 = c0630vk.a + 1;
            } else {
                i3 = c0630vk.a;
            }
            this.i = i3;
            if (this.h != i3 && (y6 = this.a) != null) {
                y6.c(i3);
            }
        } else if (this.e == 0) {
            int i4 = c0630vk.a;
            if (i4 == -1) {
                i4 = 0;
            }
            Y6 y7 = this.a;
            if (y7 != null) {
                y7.c(i4);
            }
        }
        int i5 = c0630vk.a;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = c0630vk.b;
        int i6 = c0630vk.c;
        Y6 y8 = this.a;
        if (y8 != null) {
            y8.b(f, i5, i6);
        }
        int i7 = c0630vk.a;
        int i8 = this.i;
        if ((i7 == i8 || i8 == -1) && c0630vk.c == 0 && this.f != 1) {
            a(0);
            b();
        }
    }
}
