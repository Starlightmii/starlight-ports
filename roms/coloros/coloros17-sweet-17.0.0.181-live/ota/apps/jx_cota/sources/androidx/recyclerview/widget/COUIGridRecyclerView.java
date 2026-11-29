package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.grid.R$styleable;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUIGridRecyclerView extends COUIPercentWidthRecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1790c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1795i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1798m;

    public class COUIGridLayoutManager extends GridLayoutManager {
        public COUIGridLayoutManager() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v5, types: [android.graphics.Rect] */
        /* JADX WARN: Type inference failed for: r15v2, types: [int] */
        /* JADX WARN: Type inference failed for: r19v0, types: [androidx.recyclerview.widget.COUIGridRecyclerView$COUIGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1] */
        /* JADX WARN: Type inference failed for: r3v17, types: [int] */
        /* JADX WARN: Type inference failed for: r3v33 */
        /* JADX WARN: Type inference failed for: r3v34 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r5v5 */
        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public final void Y0(i1 i1Var, p1 p1Var, f0 f0Var, e0 e0Var) {
            int paddingStart;
            int i7;
            int iD;
            int iD2;
            int i10;
            int i11;
            View viewC;
            boolean z10 = true;
            RecyclerView recyclerView = this.f1843b;
            ?? r5 = 0;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = i0.o0.f6329a;
                paddingStart = recyclerView.getPaddingStart();
            } else {
                paddingStart = 0;
            }
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i12 = paddingStart + cOUIGridRecyclerView.f1797l;
            View[] viewArr = this.H;
            if (viewArr == null || viewArr.length != cOUIGridRecyclerView.f1794h) {
                this.H = new View[cOUIGridRecyclerView.f1794h];
            }
            int i13 = 0;
            while (i13 < cOUIGridRecyclerView.f1794h && f0Var.b(p1Var) && (viewC = f0Var.c(i1Var)) != null) {
                this.H[i13] = viewC;
                i13++;
            }
            if (i13 == 0) {
                e0Var.f1910b = true;
                return;
            }
            boolean z11 = f0Var.f1915e == 1;
            int i14 = 0;
            int i15 = 0;
            float f2 = 0.0f;
            while (i14 < cOUIGridRecyclerView.f1794h) {
                View view = this.H[i14];
                if (view != null) {
                    if (f0Var.f1920k == null) {
                        if (z11) {
                            b(view, -1, r5);
                        } else {
                            b(view, r5, r5);
                        }
                    } else if (z11) {
                        b(view, -1, z10);
                    } else {
                        b(view, r5, z10);
                    }
                    RecyclerView recyclerView2 = this.f1843b;
                    ?? r14 = this.L;
                    if (recyclerView2 == null) {
                        r14.set(r5, r5, r5, r5);
                    } else {
                        r14.set(recyclerView2.getItemDecorInsetsForChild(view));
                    }
                    z zVar = (z) view.getLayoutParams();
                    Rect rect = zVar.f1861b;
                    int i16 = rect.top + rect.bottom;
                    boolean z12 = cOUIGridRecyclerView.f1798m;
                    ?? r15 = i16 + (z12 ? r5 : ((ViewGroup.MarginLayoutParams) zVar).topMargin + ((ViewGroup.MarginLayoutParams) zVar).bottomMargin);
                    int i17 = rect.left + rect.right + (z12 ? 0 : ((ViewGroup.MarginLayoutParams) zVar).leftMargin + ((ViewGroup.MarginLayoutParams) zVar).rightMargin);
                    if (cOUIGridRecyclerView.f1792f == 0.0f) {
                        cOUIGridRecyclerView.f1792f = ((ViewGroup.MarginLayoutParams) zVar).height;
                    }
                    float fRound = Math.round(f2 + cOUIGridRecyclerView.f1793g);
                    float f10 = cOUIGridRecyclerView.f1793g - fRound;
                    int iW = a1.w((int) (fRound + rect.left + rect.right), this.f1801r.j(), i17, ((ViewGroup.MarginLayoutParams) zVar).width, false);
                    view.measure(iW, a1.w(this.f1801r.l(), this.f1852m, r15, (int) cOUIGridRecyclerView.f1792f, true));
                    int iC = this.f1801r.c(view);
                    Log.d("COUIGridRecyclerView", "childWidthSpec = " + View.MeasureSpec.getSize(iW) + " horizontalInsets = " + i17 + " lp.leftMargin = " + ((ViewGroup.MarginLayoutParams) zVar).leftMargin + "  lp.rightMargin = " + ((ViewGroup.MarginLayoutParams) zVar).rightMargin + " decorInsets = " + rect.left + " - " + rect.right + " mCurrentPosition = " + f0Var.d + " x = " + i12);
                    if (iC > i15) {
                        i15 = iC;
                    }
                    f2 = f10;
                }
                i14++;
                z11 = z11;
                z10 = true;
                r5 = 0;
            }
            e0Var.f1909a = i15;
            float f11 = 0.0f;
            float f12 = 0.0f;
            int i18 = 0;
            while (i18 < cOUIGridRecyclerView.f1794h) {
                View view2 = this.H[i18];
                if (view2 != null) {
                    z zVar2 = (z) view2.getLayoutParams();
                    if (X0()) {
                        iD = this.f1853n - i12;
                        iD2 = iD - this.f1801r.d(view2);
                    } else {
                        iD = this.f1801r.d(view2) + i12;
                        iD2 = i12;
                    }
                    if (f0Var.f1916f == -1) {
                        i11 = f0Var.f1913b;
                        i10 = i11 - e0Var.f1909a;
                    } else {
                        i10 = f0Var.f1913b;
                        i11 = e0Var.f1909a + i10;
                    }
                    a1.P(view2, iD2, i10, iD, i11);
                    int iRound = Math.round(f12 + cOUIGridRecyclerView.f1793g);
                    float f13 = cOUIGridRecyclerView.f1793g - iRound;
                    int iRound2 = Math.round(f11 + cOUIGridRecyclerView.f1788a);
                    float f14 = cOUIGridRecyclerView.f1788a - iRound2;
                    i12 = i12 + iRound2 + iRound;
                    if (zVar2.f1860a.isRemoved() || zVar2.f1860a.isUpdated()) {
                        i7 = 1;
                        e0Var.f1911c = true;
                    } else {
                        i7 = 1;
                    }
                    e0Var.d |= view2.hasFocusable();
                    f12 = f13;
                    f11 = f14;
                } else {
                    i7 = 1;
                }
                i18 += i7;
            }
            Arrays.fill(this.H, (Object) null);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
        public final void e0(i1 i1Var, p1 p1Var) {
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i7 = cOUIGridRecyclerView.f1796k;
            if (i7 == 0) {
                MarginType marginType = cOUIGridRecyclerView.j == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
                ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(cOUIGridRecyclerView.getContext(), cOUIGridRecyclerView.getMeasuredWidth(), v5.f.h(cOUIGridRecyclerView.getContext())).chooseMargin(marginType);
                responsiveUIModelChooseMargin.chooseMargin(marginType);
                cOUIGridRecyclerView.f1793g = responsiveUIModelChooseMargin.width(0, cOUIGridRecyclerView.f1795i - 1);
                cOUIGridRecyclerView.f1788a = responsiveUIModelChooseMargin.gutter();
                cOUIGridRecyclerView.f1797l = responsiveUIModelChooseMargin.margin();
                cOUIGridRecyclerView.f1794h = responsiveUIModelChooseMargin.columnCount() / cOUIGridRecyclerView.f1795i;
                Log.d("COUIGridRecyclerView", "mChildWidth = " + cOUIGridRecyclerView.f1793g + " mHorizontalGap = " + cOUIGridRecyclerView.f1788a + " mColumn = " + cOUIGridRecyclerView.f1794h + " mGridPadding = " + cOUIGridRecyclerView.f1797l + " getWidthWithoutPadding() = " + s1());
            } else if (i7 == 1) {
                float fS1 = s1();
                float f2 = cOUIGridRecyclerView.f1788a;
                cOUIGridRecyclerView.f1794h = Math.max(1, (int) ((fS1 + f2) / (f2 + cOUIGridRecyclerView.d)));
                float fS2 = s1();
                float f10 = cOUIGridRecyclerView.f1788a;
                int i10 = cOUIGridRecyclerView.f1794h;
                float f11 = (fS2 - (f10 * (i10 - 1))) / i10;
                cOUIGridRecyclerView.f1793g = f11;
                float f12 = cOUIGridRecyclerView.f1792f;
                if (f12 == 0.0f) {
                    float f13 = cOUIGridRecyclerView.f1791e;
                    f12 = f13 == 0.0f ? 0.0f : (f13 / cOUIGridRecyclerView.d) * f11;
                }
                cOUIGridRecyclerView.f1792f = f12;
            } else if (i7 == 2) {
                float fS3 = s1();
                float f14 = cOUIGridRecyclerView.f1789b;
                cOUIGridRecyclerView.f1794h = Math.max(1, (int) ((fS3 + f14) / (f14 + cOUIGridRecyclerView.f1793g)));
                float fS4 = s1();
                float f15 = cOUIGridRecyclerView.f1793g;
                int i11 = cOUIGridRecyclerView.f1794h;
                cOUIGridRecyclerView.f1788a = (fS4 - (f15 * i11)) / (i11 - 1);
            }
            int i12 = cOUIGridRecyclerView.f1794h;
            if (i12 > 0 && this.F != i12) {
                q1(i12);
            }
            super.e0(i1Var, p1Var);
        }

        public final int s1() {
            int paddingStart;
            int i7 = this.f1853n;
            RecyclerView recyclerView = this.f1843b;
            int paddingEnd = 0;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = i0.o0.f6329a;
                paddingStart = recyclerView.getPaddingStart();
            } else {
                paddingStart = 0;
            }
            int i10 = i7 - paddingStart;
            RecyclerView recyclerView2 = this.f1843b;
            if (recyclerView2 != null) {
                WeakHashMap weakHashMap2 = i0.o0.f6329a;
                paddingEnd = recyclerView2.getPaddingEnd();
            }
            return i10 - paddingEnd;
        }
    }

    public COUIGridRecyclerView(Context context) {
        super(context);
        this.f1798m = true;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthRecyclerView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        invalidateItemDecorations();
    }

    public void setChildGridNumber(int i7) {
        this.f1795i = i7;
        requestLayout();
    }

    public void setChildHeight(float f2) {
        this.f1792f = f2;
        requestLayout();
    }

    public void setChildMinHeight(float f2) {
        this.f1791e = f2;
        requestLayout();
    }

    public void setChildMinWidth(float f2) {
        this.d = f2;
        requestLayout();
    }

    public void setChildWidth(float f2) {
        this.f1793g = f2;
        requestLayout();
    }

    public void setGridMarginType(int i7) {
        this.j = i7;
        requestLayout();
    }

    public void setHorizontalGap(float f2) {
        this.f1788a = f2;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z10) {
        this.f1798m = z10;
    }

    public void setMinHorizontalGap(float f2) {
        this.f1789b = f2;
        requestLayout();
    }

    public void setType(int i7) {
        this.f1796k = i7;
        requestLayout();
    }

    public void setVerticalGap(float f2) {
        this.f1790c = f2;
        requestLayout();
    }

    public final void u(AttributeSet attributeSet, int i7) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridRecyclerView, i7, 0);
            this.f1788a = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiHorizontalGap, 0.0f);
            this.f1789b = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_minHorizontalGap, 0.0f);
            this.f1790c = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiVerticalGap, 0.0f);
            this.d = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinWidth, 0.0f);
            this.f1791e = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinHeight, 0.0f);
            this.f1792f = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childHeight, 0.0f);
            this.f1793g = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childWidth, 0.0f);
            this.f1795i = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_childGridNumber, 0);
            this.j = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_gridMarginType, 1);
            this.f1796k = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_specificType, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1798m = true;
        u(attributeSet, 0);
        getContext();
        setLayoutManager(new COUIGridLayoutManager());
        addItemDecoration(new c(this));
        setPercentIndentEnabled(false);
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1798m = true;
        u(attributeSet, i7);
        getContext();
        setLayoutManager(new COUIGridLayoutManager());
        addItemDecoration(new c(this));
        setPercentIndentEnabled(false);
    }
}
