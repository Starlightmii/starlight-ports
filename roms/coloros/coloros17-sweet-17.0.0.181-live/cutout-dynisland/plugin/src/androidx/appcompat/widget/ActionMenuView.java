package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.oplus.systemui.plugins.r8.AbstractC0624ve;
import com.oplus.systemui.plugins.r8.AbstractC0664wq;
import com.oplus.systemui.plugins.r8.C0136e0;
import com.oplus.systemui.plugins.r8.C0180fg;
import com.oplus.systemui.plugins.r8.C0220h0;
import com.oplus.systemui.plugins.r8.C0275j0;
import com.oplus.systemui.plugins.r8.C0331l0;
import com.oplus.systemui.plugins.r8.C0596ue;
import com.oplus.systemui.plugins.r8.InterfaceC0041ag;
import com.oplus.systemui.plugins.r8.InterfaceC0303k0;
import com.oplus.systemui.plugins.r8.InterfaceC0359m0;
import com.oplus.systemui.plugins.r8.InterfaceC0654wg;
import com.oplus.systemui.plugins.r8.MenuC0069bg;
import com.oplus.systemui.plugins.r8.P3;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Wg;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuView extends AbstractC0624ve implements InterfaceC0041ag, InterfaceC0654wg {
    public InterfaceC0359m0 A;
    public MenuC0069bg q;
    public Context r;
    public int s;
    public boolean t;
    public C0275j0 u;
    public Wg v;
    public boolean w;
    public int x;
    public final int y;
    public final int z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.y = (int) (56.0f * f);
        this.z = (int) (f * 4.0f);
        this.r = context;
        this.s = 0;
    }

    public static C0331l0 k() {
        C0331l0 c0331l0 = new C0331l0(-2, -2);
        c0331l0.a = false;
        ((LinearLayout.LayoutParams) c0331l0).gravity = 16;
        return c0331l0;
    }

    public static C0331l0 l(ViewGroup.LayoutParams layoutParams) {
        C0331l0 c0331l0;
        if (layoutParams == null) {
            return k();
        }
        if (layoutParams instanceof C0331l0) {
            C0331l0 c0331l1 = (C0331l0) layoutParams;
            c0331l0 = new C0331l0(c0331l1);
            c0331l0.a = c0331l1.a;
        } else {
            c0331l0 = new C0331l0(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0331l0).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0331l0).gravity = 16;
        }
        return c0331l0;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0041ag
    public final boolean b(C0180fg c0180fg) {
        return this.q.q(c0180fg, null, 0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0654wg
    public final void c(MenuC0069bg menuC0069bg) {
        this.q = menuC0069bg;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0331l0;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ C0596ue generateDefaultLayoutParams() {
        return k();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return k();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }

    public Menu getMenu() {
        if (this.q == null) {
            Context context = getContext();
            MenuC0069bg menuC0069bg = new MenuC0069bg(context);
            this.q = menuC0069bg;
            menuC0069bg.e = new Vg(2, this);
            C0275j0 c0275j0 = new C0275j0(context);
            this.u = c0275j0;
            c0275j0.m = true;
            c0275j0.n = true;
            c0275j0.f = new P3(11);
            this.q.b(c0275j0, this.r);
            C0275j0 c0275j1 = this.u;
            c0275j1.i = this;
            this.q = c0275j1.d;
        }
        return this.q;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0275j0 c0275j0 = this.u;
        C0220h0 c0220h0 = c0275j0.j;
        if (c0220h0 != null) {
            return c0220h0.getDrawable();
        }
        if (c0275j0.l) {
            return c0275j0.k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve
    /* JADX INFO: renamed from: h */
    public final C0596ue generateLayoutParams(AttributeSet attributeSet) {
        return new C0331l0(getContext(), attributeSet);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve
    /* JADX INFO: renamed from: i */
    public final /* bridge */ /* synthetic */ C0596ue generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }

    public final boolean m(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0303k0)) {
            zB = ((InterfaceC0303k0) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0303k0)) ? zB : ((InterfaceC0303k0) childAt2).c() | zB;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0275j0 c0275j0 = this.u;
        if (c0275j0 != null) {
            c0275j0.c();
            if (this.u.f()) {
                this.u.d();
                this.u.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0275j0 c0275j0 = this.u;
        if (c0275j0 != null) {
            c0275j0.d();
            C0136e0 c0136e0 = c0275j0.u;
            if (c0136e0 == null || !c0136e0.b()) {
                return;
            }
            c0136e0.i.dismiss();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zA = AbstractC0664wq.a(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0331l0 c0331l0 = (C0331l0) childAt.getLayoutParams();
                if (c0331l0.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0331l0).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0331l0).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0331l0).leftMargin) + ((LinearLayout.LayoutParams) c0331l0).rightMargin;
                    m(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C0331l0 c0331l1 = (C0331l0) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0331l1.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c0331l1).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0331l1).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C0331l0 c0331l2 = (C0331l0) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0331l2.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c0331l2).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0331l2).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v40 */
    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        MenuC0069bg menuC0069bg;
        boolean z = this.w;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.w = z2;
        if (z != z2) {
            this.x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.w && (menuC0069bg = this.q) != null && size != this.x) {
            this.x = size;
            menuC0069bg.p(true);
        }
        int childCount = getChildCount();
        if (!this.w || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                C0331l0 c0331l0 = (C0331l0) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) c0331l0).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0331l0).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.y;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.z;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C0331l0 c0331l1 = (C0331l0) childAt.getLayoutParams();
                c0331l1.f = false;
                c0331l1.c = 0;
                c0331l1.b = 0;
                c0331l1.d = false;
                ((LinearLayout.LayoutParams) c0331l1).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0331l1).rightMargin = 0;
                c0331l1.e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = c0331l1.a ? 1 : i10;
                C0331l0 c0331l2 = (C0331l0) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                c0331l2.d = !c0331l2.a && z6;
                c0331l2.b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (c0331l1.d) {
                    i15++;
                }
                if (c0331l1.a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = IntCompanionObject.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                boolean z9 = z7;
                C0331l0 c0331l3 = (C0331l0) getChildAt(i26).getLayoutParams();
                int i27 = iMax;
                if (c0331l3.d) {
                    int i28 = c0331l3.b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                iMax = i27;
                z7 = z9;
            }
            boolean z10 = z7;
            i4 = iMax;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                C0331l0 c0331l4 = (C0331l0) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && c0331l4.e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0331l4.b += r11;
                    c0331l4.f = r11;
                    i23--;
                } else if (c0331l4.b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            iMax = i4;
            z7 = z10;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C0331l0) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((C0331l0) getChildAt(i31).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    C0331l0 c0331l5 = (C0331l0) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0331l5.c = i32;
                        c0331l5.f = true;
                        if (i33 == 0 && !c0331l5.e) {
                            ((LinearLayout.LayoutParams) c0331l5).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (c0331l5.a) {
                        c0331l5.c = i32;
                        c0331l5.f = true;
                        ((LinearLayout.LayoutParams) c0331l5).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) c0331l5).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0331l5).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                C0331l0 c0331l6 = (C0331l0) childAt4.getLayoutParams();
                if (c0331l6.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0331l6.b * i22) + c0331l6.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.u.r = z;
    }

    public void setOnMenuItemClickListener(InterfaceC0359m0 interfaceC0359m0) {
        this.A = interfaceC0359m0;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0275j0 c0275j0 = this.u;
        C0220h0 c0220h0 = c0275j0.j;
        if (c0220h0 != null) {
            c0220h0.setImageDrawable(drawable);
        } else {
            c0275j0.l = true;
            c0275j0.k = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.t = z;
    }

    public void setPopupTheme(int i) {
        if (this.s != i) {
            this.s = i;
            if (i == 0) {
                this.r = getContext();
            } else {
                this.r = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0275j0 c0275j0) {
        this.u = c0275j0;
        c0275j0.i = this;
        this.q = c0275j0.d;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0624ve, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0331l0(getContext(), attributeSet);
    }
}
