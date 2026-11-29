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
    public float f1977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1978b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1984j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1985p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1986r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1987s;

    public class COUIGridLayoutManager extends GridLayoutManager {
        public COUIGridLayoutManager() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r5v5 */
        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public final void Y0(m1 m1Var, t1 t1Var, j0 j0Var, i0 i0Var) {
            int iF;
            int i9;
            int iD;
            int iD2;
            int i10;
            int i11;
            View viewC;
            boolean z10 = true;
            RecyclerView recyclerView = this.f2081b;
            ?? r6 = 0;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                iF = androidx.core.view.f0.f(recyclerView);
            } else {
                iF = 0;
            }
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i12 = iF + cOUIGridRecyclerView.f1986r;
            View[] viewArr = this.H;
            if (viewArr == null || viewArr.length != cOUIGridRecyclerView.f1982h) {
                this.H = new View[cOUIGridRecyclerView.f1982h];
            }
            int i13 = 0;
            while (i13 < cOUIGridRecyclerView.f1982h && j0Var.b(t1Var) && (viewC = j0Var.c(m1Var)) != null) {
                this.H[i13] = viewC;
                i13++;
            }
            if (i13 == 0) {
                i0Var.f2129b = true;
                return;
            }
            int i14 = 0;
            int i15 = 0;
            float f3 = 0.0f;
            boolean z11 = j0Var.f2132e == 1;
            while (i14 < cOUIGridRecyclerView.f1982h) {
                View view = this.H[i14];
                if (view != null) {
                    if (j0Var.f2138k == null) {
                        if (z11) {
                            b(view, -1, r6);
                        } else {
                            b(view, r6, r6);
                        }
                    } else if (z11) {
                        b(view, -1, z10);
                    } else {
                        b(view, r6, z10);
                    }
                    RecyclerView recyclerView2 = this.f2081b;
                    Rect rect = this.L;
                    if (recyclerView2 == null) {
                        rect.set(r6, r6, r6, r6);
                    } else {
                        rect.set(recyclerView2.getItemDecorInsetsForChild(view));
                    }
                    d0 d0Var = (d0) view.getLayoutParams();
                    Rect rect2 = d0Var.f2096b;
                    int i16 = rect2.top + rect2.bottom;
                    boolean z12 = cOUIGridRecyclerView.f1987s;
                    int i17 = r6;
                    if (!z12) {
                        i17 = ((ViewGroup.MarginLayoutParams) d0Var).topMargin + ((ViewGroup.MarginLayoutParams) d0Var).bottomMargin;
                    }
                    int i18 = i16 + i17;
                    int i19 = rect2.left + rect2.right + (z12 ? 0 : ((ViewGroup.MarginLayoutParams) d0Var).leftMargin + ((ViewGroup.MarginLayoutParams) d0Var).rightMargin);
                    if (cOUIGridRecyclerView.f1980f == 0.0f) {
                        cOUIGridRecyclerView.f1980f = ((ViewGroup.MarginLayoutParams) d0Var).height;
                    }
                    float fRound = Math.round(f3 + cOUIGridRecyclerView.f1981g);
                    float f10 = cOUIGridRecyclerView.f1981g - fRound;
                    int iW = e1.w((int) (fRound + rect2.left + rect2.right), this.f1991r.j(), i19, ((ViewGroup.MarginLayoutParams) d0Var).width, false);
                    view.measure(iW, e1.w(this.f1991r.l(), this.f2090m, i18, (int) cOUIGridRecyclerView.f1980f, true));
                    int iC = this.f1991r.c(view);
                    Log.d("COUIGridRecyclerView", "childWidthSpec = " + View.MeasureSpec.getSize(iW) + " horizontalInsets = " + i19 + " lp.leftMargin = " + ((ViewGroup.MarginLayoutParams) d0Var).leftMargin + "  lp.rightMargin = " + ((ViewGroup.MarginLayoutParams) d0Var).rightMargin + " decorInsets = " + rect2.left + " - " + rect2.right + " mCurrentPosition = " + j0Var.d + " x = " + i12);
                    if (iC > i15) {
                        i15 = iC;
                    }
                    f3 = f10;
                    z10 = true;
                }
                i14 += z10 ? 1 : 0;
                z11 = z11;
                cOUIGridRecyclerView = cOUIGridRecyclerView;
                r6 = 0;
            }
            i0Var.f2128a = i15;
            float f11 = 0.0f;
            int i20 = 0;
            float f12 = 0.0f;
            while (i20 < cOUIGridRecyclerView.f1982h) {
                View view2 = this.H[i20];
                if (view2 != null) {
                    d0 d0Var2 = (d0) view2.getLayoutParams();
                    if (X0()) {
                        iD = this.f2091n - i12;
                        iD2 = iD - this.f1991r.d(view2);
                    } else {
                        iD = this.f1991r.d(view2) + i12;
                        iD2 = i12;
                    }
                    if (j0Var.f2133f == -1) {
                        i11 = j0Var.f2131b;
                        i10 = i11 - i0Var.f2128a;
                    } else {
                        i10 = j0Var.f2131b;
                        i11 = i0Var.f2128a + i10;
                    }
                    e1.P(view2, iD2, i10, iD, i11);
                    int iRound = Math.round(f12 + cOUIGridRecyclerView.f1981g);
                    float f13 = cOUIGridRecyclerView.f1981g - iRound;
                    int iRound2 = Math.round(f11 + cOUIGridRecyclerView.f1977a);
                    float f14 = cOUIGridRecyclerView.f1977a - iRound2;
                    i12 = i12 + iRound2 + iRound;
                    if (d0Var2.f2095a.isRemoved() || d0Var2.f2095a.isUpdated()) {
                        i9 = 1;
                        i0Var.c = true;
                    } else {
                        i9 = 1;
                    }
                    i0Var.d |= view2.hasFocusable();
                    f12 = f13;
                    f11 = f14;
                } else {
                    i9 = 1;
                }
                i20 += i9;
            }
            Arrays.fill(this.H, (Object) null);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
        public final void e0(m1 m1Var, t1 t1Var) {
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i9 = cOUIGridRecyclerView.f1985p;
            if (i9 == 0) {
                MarginType marginType = cOUIGridRecyclerView.f1984j == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
                ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(cOUIGridRecyclerView.getContext(), cOUIGridRecyclerView.getMeasuredWidth(), b3.d.f(cOUIGridRecyclerView.getContext())).chooseMargin(marginType);
                responsiveUIModelChooseMargin.chooseMargin(marginType);
                cOUIGridRecyclerView.f1981g = responsiveUIModelChooseMargin.width(0, cOUIGridRecyclerView.f1983i - 1);
                cOUIGridRecyclerView.f1977a = responsiveUIModelChooseMargin.gutter();
                cOUIGridRecyclerView.f1986r = responsiveUIModelChooseMargin.margin();
                cOUIGridRecyclerView.f1982h = responsiveUIModelChooseMargin.columnCount() / cOUIGridRecyclerView.f1983i;
                Log.d("COUIGridRecyclerView", "mChildWidth = " + cOUIGridRecyclerView.f1981g + " mHorizontalGap = " + cOUIGridRecyclerView.f1977a + " mColumn = " + cOUIGridRecyclerView.f1982h + " mGridPadding = " + cOUIGridRecyclerView.f1986r + " getWidthWithoutPadding() = " + s1());
            } else if (i9 == 1) {
                float fS1 = s1();
                float f3 = cOUIGridRecyclerView.f1977a;
                cOUIGridRecyclerView.f1982h = Math.max(1, (int) ((fS1 + f3) / (f3 + cOUIGridRecyclerView.d)));
                float fS2 = s1();
                float f10 = cOUIGridRecyclerView.f1977a;
                int i10 = cOUIGridRecyclerView.f1982h;
                float f11 = (fS2 - (f10 * (i10 - 1))) / i10;
                cOUIGridRecyclerView.f1981g = f11;
                float f12 = cOUIGridRecyclerView.f1980f;
                if (f12 == 0.0f) {
                    float f13 = cOUIGridRecyclerView.f1979e;
                    f12 = f13 == 0.0f ? 0.0f : (f13 / cOUIGridRecyclerView.d) * f11;
                }
                cOUIGridRecyclerView.f1980f = f12;
            } else if (i9 == 2) {
                float fS3 = s1();
                float f14 = cOUIGridRecyclerView.f1978b;
                cOUIGridRecyclerView.f1982h = Math.max(1, (int) ((fS3 + f14) / (f14 + cOUIGridRecyclerView.f1981g)));
                float fS4 = s1();
                float f15 = cOUIGridRecyclerView.f1981g;
                int i11 = cOUIGridRecyclerView.f1982h;
                cOUIGridRecyclerView.f1977a = (fS4 - (f15 * i11)) / (i11 - 1);
            }
            int i12 = cOUIGridRecyclerView.f1982h;
            if (i12 > 0 && this.F != i12) {
                q1(i12);
            }
            super.e0(m1Var, t1Var);
        }

        public final int s1() {
            int iF;
            int i9 = this.f2091n;
            RecyclerView recyclerView = this.f2081b;
            int iE = 0;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                iF = androidx.core.view.f0.f(recyclerView);
            } else {
                iF = 0;
            }
            int i10 = i9 - iF;
            RecyclerView recyclerView2 = this.f2081b;
            if (recyclerView2 != null) {
                WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                iE = androidx.core.view.f0.e(recyclerView2);
            }
            return i10 - iE;
        }
    }

    public COUIGridRecyclerView(Context context) {
        super(context);
        this.f1987s = true;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthRecyclerView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        invalidateItemDecorations();
    }

    public void setChildGridNumber(int i9) {
        this.f1983i = i9;
        requestLayout();
    }

    public void setChildHeight(float f3) {
        this.f1980f = f3;
        requestLayout();
    }

    public void setChildMinHeight(float f3) {
        this.f1979e = f3;
        requestLayout();
    }

    public void setChildMinWidth(float f3) {
        this.d = f3;
        requestLayout();
    }

    public void setChildWidth(float f3) {
        this.f1981g = f3;
        requestLayout();
    }

    public void setGridMarginType(int i9) {
        this.f1984j = i9;
        requestLayout();
    }

    public void setHorizontalGap(float f3) {
        this.f1977a = f3;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z10) {
        this.f1987s = z10;
    }

    public void setMinHorizontalGap(float f3) {
        this.f1978b = f3;
        requestLayout();
    }

    public void setType(int i9) {
        this.f1985p = i9;
        requestLayout();
    }

    public void setVerticalGap(float f3) {
        this.c = f3;
        requestLayout();
    }

    public final void w(AttributeSet attributeSet, int i9) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridRecyclerView, i9, 0);
            this.f1977a = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiHorizontalGap, 0.0f);
            this.f1978b = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_minHorizontalGap, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiVerticalGap, 0.0f);
            this.d = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinWidth, 0.0f);
            this.f1979e = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinHeight, 0.0f);
            this.f1980f = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childHeight, 0.0f);
            this.f1981g = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childWidth, 0.0f);
            this.f1983i = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_childGridNumber, 0);
            this.f1984j = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_gridMarginType, 1);
            this.f1985p = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_specificType, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1987s = true;
        w(attributeSet, 0);
        getContext();
        setLayoutManager(new COUIGridLayoutManager());
        addItemDecoration(new c(this));
        setPercentIndentEnabled(false);
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1987s = true;
        w(attributeSet, i9);
        getContext();
        setLayoutManager(new COUIGridLayoutManager());
        addItemDecoration(new c(this));
        setPercentIndentEnabled(false);
    }
}
