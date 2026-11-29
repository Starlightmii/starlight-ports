package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar$LayoutParams;
import androidx.customview.view.AbsSavedState;
import com.oplus.romupdate.R;
import defpackage.ac;
import defpackage.ba;
import defpackage.cf;
import defpackage.da;
import defpackage.df;
import defpackage.i1;
import defpackage.mg;
import defpackage.ng;
import defpackage.oe;
import defpackage.u0;
import defpackage.w3;
import defpackage.wg;
import defpackage.zc;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final i1 G;
    public j H;
    public b I;
    public h J;
    public final w3 K;
    public ActionMenuView a;
    public AppCompatTextView b;
    public AppCompatTextView c;
    public AppCompatImageButton d;
    public AppCompatImageView e;
    public final Drawable f;
    public final CharSequence g;
    public AppCompatImageButton h;
    public View i;
    public Context j;
    public int k;
    public int l;
    public int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public zc t;
    public final int u;
    public final int v;
    public final int w;
    public CharSequence x;
    public CharSequence y;
    public final ColorStateList z;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class LayoutParams extends ActionBar$LayoutParams {
        public int b;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();
        public int c;
        public boolean d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
            this.d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        i1 i1Var = new i1(15);
        VarHandle.storeStoreFence();
        this.G = i1Var;
        w3 w3Var = new w3(4);
        w3Var.b = this;
        VarHandle.storeStoreFence();
        this.K = w3Var;
        Context context2 = getContext();
        int[] iArr = ac.z;
        cf cfVarE = cf.e(context2, attributeSet, iArr, i);
        TypedArray typedArray = cfVarE.b;
        WeakHashMap weakHashMap = ng.a;
        mg.a(this, context, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = cfVarE.b;
        this.l = typedArray2.getResourceId(28, 0);
        this.m = typedArray2.getResourceId(19, 0);
        this.w = typedArray2.getInteger(0, 8388627);
        this.n = typedArray2.getInteger(2, 48);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray2.hasValue(27) ? typedArray2.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        this.r = dimensionPixelOffset;
        this.q = dimensionPixelOffset;
        this.p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.s = dimensionPixelOffset5;
        }
        this.o = typedArray2.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(8, 0);
        c();
        zc zcVar = this.t;
        zcVar.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            zcVar.e = dimensionPixelSize;
            zcVar.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            zcVar.f = dimensionPixelSize2;
            zcVar.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            zcVar.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.u = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.v = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f = cfVarE.b(4);
        this.g = typedArray2.getText(3);
        CharSequence text = typedArray2.getText(21);
        if (!TextUtils.isEmpty(text)) {
            w(text);
        }
        CharSequence text2 = typedArray2.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            v(text2);
        }
        this.j = getContext();
        int resourceId = typedArray2.getResourceId(17, 0);
        if (this.k != resourceId) {
            this.k = resourceId;
            if (resourceId == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), resourceId);
            }
        }
        Drawable drawableB = cfVarE.b(16);
        if (drawableB != null) {
            u(drawableB);
        }
        CharSequence text3 = typedArray2.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            t(text3);
        }
        Drawable drawableB2 = cfVarE.b(11);
        if (drawableB2 != null) {
            s(drawableB2);
        }
        CharSequence text4 = typedArray2.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            if (!TextUtils.isEmpty(text4) && this.e == null) {
                this.e = new AppCompatImageView(getContext(), null);
            }
            AppCompatImageView appCompatImageView = this.e;
            if (appCompatImageView != null) {
                appCompatImageView.setContentDescription(text4);
            }
        }
        if (typedArray2.hasValue(29)) {
            ColorStateList colorStateListA = cfVarE.a(29);
            this.z = colorStateListA;
            AppCompatTextView appCompatTextView = this.b;
            if (appCompatTextView != null) {
                appCompatTextView.setTextColor(colorStateListA);
            }
        }
        if (typedArray2.hasValue(20)) {
            ColorStateList colorStateListA2 = cfVarE.a(20);
            this.A = colorStateListA2;
            AppCompatTextView appCompatTextView2 = this.c;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextColor(colorStateListA2);
            }
        }
        if (typedArray2.hasValue(14)) {
            int resourceId2 = typedArray2.getResourceId(14, 0);
            oe oeVar = new oe(getContext());
            d();
            ActionMenuView actionMenuView = this.a;
            if (actionMenuView.p == null) {
                ba baVarK = actionMenuView.k();
                if (this.J == null) {
                    this.J = new h(this);
                }
                this.a.t.o = true;
                baVarK.b(this.J, this.j);
            }
            oeVar.inflate(resourceId2, this.a.k());
        }
        cfVarE.f();
    }

    public static LayoutParams f() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.b = 0;
        layoutParams.a = 8388627;
        return layoutParams;
    }

    public static LayoutParams g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            layoutParams3.b = 0;
            layoutParams3.b = layoutParams2.b;
            return layoutParams3;
        }
        if (layoutParams instanceof ActionBar$LayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ActionBar$LayoutParams) layoutParams);
            layoutParams4.b = 0;
            return layoutParams4;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            LayoutParams layoutParams5 = new LayoutParams(layoutParams);
            layoutParams5.b = 0;
            return layoutParams5;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        LayoutParams layoutParams6 = new LayoutParams(marginLayoutParams);
        layoutParams6.b = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = marginLayoutParams.bottomMargin;
        return layoutParams6;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        WeakHashMap weakHashMap = ng.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.b == 0 && x(childAt)) {
                    int i3 = layoutParams.a;
                    WeakHashMap weakHashMap2 = ng.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.b == 0 && x(childAt2)) {
                int i5 = layoutParams2.a;
                WeakHashMap weakHashMap3 = ng.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        LayoutParams layoutParamsG;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsG = f();
        } else {
            layoutParamsG = !checkLayoutParams(layoutParams) ? g(layoutParams) : (LayoutParams) layoutParams;
        }
        layoutParamsG.b = 1;
        if (!z || this.i == null) {
            addView(view, layoutParamsG);
        } else {
            view.setLayoutParams(layoutParamsG);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.t == null) {
            zc zcVar = new zc();
            zcVar.a = 0;
            zcVar.b = 0;
            zcVar.c = Integer.MIN_VALUE;
            zcVar.d = Integer.MIN_VALUE;
            zcVar.e = 0;
            zcVar.f = 0;
            zcVar.g = false;
            zcVar.h = false;
            this.t = zcVar;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public final void d() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.a = actionMenuView;
            int i = this.k;
            if (actionMenuView.r != i) {
                actionMenuView.r = i;
                if (i == 0) {
                    actionMenuView.q = actionMenuView.getContext();
                } else {
                    actionMenuView.q = new ContextThemeWrapper(actionMenuView.getContext(), i);
                }
            }
            this.a.getClass();
            LayoutParams layoutParamsF = f();
            layoutParamsF.a = (this.n & 112) | 8388613;
            this.a.setLayoutParams(layoutParamsF);
            b(this.a, false);
        }
    }

    public final void e() {
        if (this.d == null) {
            this.d = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            LayoutParams layoutParamsF = f();
            layoutParamsF.a = (this.n & 112) | 8388611;
            this.d.setLayoutParams(layoutParamsF);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public final int h(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = layoutParams.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.w & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final int i() {
        ba baVar;
        int i;
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView == null || (baVar = actionMenuView.p) == null || !baVar.hasVisibleItems()) {
            zc zcVar = this.t;
            if (zcVar != null) {
                return zcVar.g ? zcVar.a : zcVar.b;
            }
            return 0;
        }
        zc zcVar2 = this.t;
        if (zcVar2 != null) {
            i = zcVar2.g ? zcVar2.a : zcVar2.b;
        } else {
            i = 0;
        }
        return Math.max(i, Math.max(this.v, 0));
    }

    public final int j() {
        int i;
        AppCompatImageButton appCompatImageButton = this.d;
        Drawable drawable = appCompatImageButton != null ? appCompatImageButton.getDrawable() : null;
        zc zcVar = this.t;
        if (drawable == null) {
            if (zcVar != null) {
                return zcVar.g ? zcVar.b : zcVar.a;
            }
            return 0;
        }
        if (zcVar != null) {
            i = zcVar.g ? zcVar.b : zcVar.a;
        } else {
            i = 0;
        }
        return Math.max(i, Math.max(this.u, 0));
    }

    public final j m() {
        Drawable drawable;
        if (this.H == null) {
            j jVar = new j();
            jVar.n = 0;
            jVar.a = this;
            CharSequence charSequence = this.x;
            jVar.h = charSequence;
            jVar.i = this.y;
            jVar.g = charSequence != null;
            AppCompatImageButton appCompatImageButton = this.d;
            jVar.f = appCompatImageButton != null ? appCompatImageButton.getDrawable() : null;
            cf cfVarE = cf.e(getContext(), null, ac.a, R.attr.actionBarStyle);
            TypedArray typedArray = cfVarE.b;
            jVar.o = cfVarE.b(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                jVar.g = true;
                jVar.h = text;
                if ((jVar.b & 8) != 0) {
                    w(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                jVar.i = text2;
                if ((jVar.b & 8) != 0) {
                    v(text2);
                }
            }
            Drawable drawableB = cfVarE.b(20);
            if (drawableB != null) {
                jVar.e = drawableB;
                jVar.d();
            }
            Drawable drawableB2 = cfVarE.b(17);
            if (drawableB2 != null) {
                jVar.d = drawableB2;
                jVar.d();
            }
            if (jVar.f == null && (drawable = jVar.o) != null) {
                jVar.f = drawable;
                if ((jVar.b & 4) != 0) {
                    u(drawable);
                } else {
                    u(null);
                }
            }
            jVar.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = jVar.c;
                if (view != null && (jVar.b & 16) != 0) {
                    removeView(view);
                }
                jVar.c = viewInflate;
                if (viewInflate != null && (jVar.b & 16) != 0) {
                    addView(viewInflate);
                }
                jVar.a(jVar.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                c();
                this.t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.l = resourceId2;
                AppCompatTextView appCompatTextView = this.b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.m = resourceId3;
                AppCompatTextView appCompatTextView2 = this.c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0 && this.k != resourceId4) {
                this.k = resourceId4;
                if (resourceId4 == 0) {
                    this.j = getContext();
                } else {
                    this.j = new ContextThemeWrapper(getContext(), resourceId4);
                }
            }
            cfVarE.f();
            if (R.string.abc_action_bar_up_description != jVar.n) {
                jVar.n = R.string.abc_action_bar_up_description;
                AppCompatImageButton appCompatImageButton2 = this.d;
                if (TextUtils.isEmpty(appCompatImageButton2 != null ? appCompatImageButton2.getContentDescription() : null)) {
                    int i = jVar.n;
                    jVar.j = i == 0 ? null : getContext().getString(i);
                    jVar.c();
                }
            }
            AppCompatImageButton appCompatImageButton3 = this.d;
            jVar.j = appCompatImageButton3 != null ? appCompatImageButton3.getContentDescription() : null;
            df dfVar = new df();
            dfVar.b = jVar;
            Context context3 = getContext();
            CharSequence charSequence2 = jVar.h;
            u0 u0Var = new u0();
            u0Var.e = 4096;
            u0Var.g = 4096;
            u0Var.l = null;
            u0Var.m = null;
            u0Var.n = false;
            u0Var.o = false;
            u0Var.p = 16;
            u0Var.i = context3;
            u0Var.a = charSequence2;
            VarHandle.storeStoreFence();
            dfVar.a = u0Var;
            VarHandle.storeStoreFence();
            e();
            this.d.setOnClickListener(dfVar);
            this.H = jVar;
        }
        return this.H;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iH = h(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.K);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.C = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x021b  */
    /* JADX WARN: Code duplicated, block: B:104:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x022d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0241  */
    /* JADX WARN: Code duplicated, block: B:113:0x0262  */
    /* JADX WARN: Code duplicated, block: B:115:0x0265  */
    /* JADX WARN: Code duplicated, block: B:116:0x0285  */
    /* JADX WARN: Code duplicated, block: B:118:0x0288  */
    /* JADX WARN: Code duplicated, block: B:119:0x028f  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a0 A[LOOP:0: B:121:0x029e->B:122:0x02a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x02b9 A[LOOP:1: B:124:0x02b7->B:125:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x02da A[LOOP:2: B:127:0x02d8->B:128:0x02da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x031c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0320  */
    /* JADX WARN: Code duplicated, block: B:137:0x0328 A[LOOP:3: B:136:0x0326->B:137:0x0328, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0179  */
    /* JADX WARN: Code duplicated, block: B:82:0x0181  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0198  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f6  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iO;
        int iP;
        int iJ;
        int i5;
        boolean z2;
        int iMax;
        int iMin;
        boolean zX;
        boolean zX2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int paddingTop;
        int i10;
        int i11;
        int iMax2;
        int i12;
        int i13;
        int iMax3;
        int iMax4;
        int i14;
        int i15;
        int i16;
        int iMax5;
        int i17;
        int i18;
        ArrayList arrayList;
        int size;
        int iO2;
        int i19;
        int size2;
        int iP2;
        int i20;
        int size3;
        int i21;
        int i22;
        int i23;
        int measuredWidth;
        int i24;
        int i25;
        int size4;
        int i26;
        AppCompatImageView appCompatImageView;
        View view;
        ActionMenuView actionMenuView;
        AppCompatImageButton appCompatImageButton;
        WeakHashMap weakHashMap = ng.a;
        boolean z4 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (x(this.d)) {
            AppCompatImageButton appCompatImageButton2 = this.d;
            if (z4) {
                iP = p(appCompatImageButton2, i27, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(appCompatImageButton2, paddingLeft, iMin2, iArr);
            }
            if (x(this.h)) {
                appCompatImageButton = this.h;
                if (z4) {
                    iP = p(appCompatImageButton, iP, iMin2, iArr);
                } else {
                    iO = o(appCompatImageButton, iO, iMin2, iArr);
                }
            }
            if (x(this.a)) {
                actionMenuView = this.a;
                if (z4) {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                } else {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                }
            }
            if (getLayoutDirection() == 1) {
                iJ = i();
            } else {
                iJ = j();
            }
            if (getLayoutDirection() == 1) {
                i5 = j();
            } else {
                i5 = i();
            }
            z2 = z4;
            iArr[0] = Math.max(0, iJ - iO);
            iArr[1] = Math.max(0, i5 - (i27 - iP));
            iMax = Math.max(iO, iJ);
            iMin = Math.min(iP, i27 - i5);
            if (x(this.i)) {
                view = this.i;
                if (z2) {
                    iMin = p(view, iMin, iMin2, iArr);
                } else {
                    iMax = o(view, iMax, iMin2, iArr);
                }
            }
            if (x(this.e)) {
                appCompatImageView = this.e;
                if (z2) {
                    iMin = p(appCompatImageView, iMin, iMin2, iArr);
                } else {
                    iMax = o(appCompatImageView, iMax, iMin2, iArr);
                }
            }
            zX = x(this.b);
            zX2 = x(this.c);
            if (zX) {
                LayoutParams layoutParams3 = (LayoutParams) this.b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zX2) {
                LayoutParams layoutParams4 = (LayoutParams) this.c.getLayoutParams();
                measuredHeight += this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
            }
            if (!zX || zX2) {
                if (zX) {
                    appCompatTextView = this.b;
                } else {
                    appCompatTextView = this.c;
                }
                if (zX2) {
                    appCompatTextView2 = this.c;
                } else {
                    appCompatTextView2 = this.b;
                }
                layoutParams = (LayoutParams) appCompatTextView.getLayoutParams();
                layoutParams2 = (LayoutParams) appCompatTextView2.getLayoutParams();
                z3 = (!zX && this.b.getMeasuredWidth() > 0) || (zX2 && this.c.getMeasuredWidth() > 0);
                i6 = iMin;
                i7 = this.w & 112;
                i8 = width;
                i9 = this.r;
                if (i7 != 48) {
                    i16 = this.s;
                    if (i7 != 80) {
                        iMax5 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        i17 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
                        if (iMax5 < i17) {
                            iMax5 = i17;
                        } else {
                            i18 = (((height - paddingBottom) - measuredHeight) - iMax5) - paddingTop2;
                            if (i18 < ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i16) {
                                iMax5 = Math.max(0, iMax5 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i16) - i18));
                            }
                        }
                        paddingTop = paddingTop2 + iMax5;
                    } else {
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - i16) - measuredHeight;
                    }
                } else {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
                }
                i10 = this.p;
                i11 = this.q;
                if (z2) {
                    if (!z3) {
                        i10 = 0;
                    }
                    int i28 = i10 - iArr[1];
                    iMax4 = i6 - Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zX) {
                        LayoutParams layoutParams5 = (LayoutParams) this.b.getLayoutParams();
                        int measuredWidth2 = iMax4 - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth2, paddingTop, iMax4, measuredHeight2);
                        i14 = measuredWidth2 - i11;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin;
                    } else {
                        i14 = iMax4;
                    }
                    if (zX2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                        this.c.layout(iMax4 - this.c.getMeasuredWidth(), i29, iMax4, this.c.getMeasuredHeight() + i29);
                        i15 = iMax4 - i11;
                    } else {
                        i15 = iMax4;
                    }
                    if (z3) {
                        iMin = Math.min(i14, i15);
                    } else {
                        iMin = iMax4;
                    }
                    iMax3 = iMax;
                } else {
                    if (!z3) {
                        i10 = 0;
                    }
                    int i30 = i10 - iArr[0];
                    iMax2 = Math.max(0, i30) + iMax;
                    iArr[0] = Math.max(0, -i30);
                    if (zX) {
                        LayoutParams layoutParams6 = (LayoutParams) this.b.getLayoutParams();
                        int measuredWidth3 = this.b.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i12 = measuredWidth3 + i11;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin;
                    } else {
                        i12 = iMax2;
                    }
                    if (zX2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.c.getMeasuredWidth() + iMax2;
                        this.c.layout(iMax2, i31, measuredWidth4, this.c.getMeasuredHeight() + i31);
                        i13 = measuredWidth4 + i11;
                    } else {
                        i13 = iMax2;
                    }
                    if (z3) {
                        iMax3 = Math.max(i12, i13);
                        iMin = i6;
                    } else {
                        iMin = i6;
                        iMax3 = iMax2;
                    }
                }
            } else {
                iMax3 = iMax;
                i8 = width;
            }
            arrayList = this.D;
            a(arrayList, 3);
            size = arrayList.size();
            iO2 = iMax3;
            for (i19 = 0; i19 < size; i19++) {
                iO2 = o((View) arrayList.get(i19), iO2, iMin2, iArr);
            }
            a(arrayList, 5);
            size2 = arrayList.size();
            iP2 = iMin;
            for (i20 = 0; i20 < size2; i20++) {
                iP2 = p((View) arrayList.get(i20), iP2, iMin2, iArr);
            }
            a(arrayList, 1);
            int i32 = iArr[0];
            int i33 = iArr[1];
            size3 = arrayList.size();
            i21 = i33;
            i22 = i32;
            i23 = 0;
            measuredWidth = 0;
            while (i23 < size3) {
                View view2 = (View) arrayList.get(i23);
                LayoutParams layoutParams7 = (LayoutParams) view2.getLayoutParams();
                int i34 = ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin - i22;
                int i35 = ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin - i21;
                int iMax6 = Math.max(0, i34);
                int iMax7 = Math.max(0, i35);
                int iMax8 = Math.max(0, -i34);
                int iMax9 = Math.max(0, -i35);
                measuredWidth += view2.getMeasuredWidth() + iMax6 + iMax7;
                i23++;
                i21 = iMax9;
                i22 = iMax8;
            }
            i24 = ((((i8 - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iO2) {
                if (i25 > iP2) {
                    iO2 = i24 - (i25 - iP2);
                } else {
                    iO2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i26 = 0; i26 < size4; i26++) {
                iO2 = o((View) arrayList.get(i26), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i27;
        if (x(this.h)) {
            appCompatImageButton = this.h;
            if (z4) {
                iP = p(appCompatImageButton, iP, iMin2, iArr);
            } else {
                iO = o(appCompatImageButton, iO, iMin2, iArr);
            }
        }
        if (x(this.a)) {
            actionMenuView = this.a;
            if (z4) {
                iO = o(actionMenuView, iO, iMin2, iArr);
            } else {
                iP = p(actionMenuView, iP, iMin2, iArr);
            }
        }
        if (getLayoutDirection() == 1) {
            iJ = i();
        } else {
            iJ = j();
        }
        if (getLayoutDirection() == 1) {
            i5 = j();
        } else {
            i5 = i();
        }
        z2 = z4;
        iArr[0] = Math.max(0, iJ - iO);
        iArr[1] = Math.max(0, i5 - (i27 - iP));
        iMax = Math.max(iO, iJ);
        iMin = Math.min(iP, i27 - i5);
        if (x(this.i)) {
            view = this.i;
            if (z2) {
                iMin = p(view, iMin, iMin2, iArr);
            } else {
                iMax = o(view, iMax, iMin2, iArr);
            }
        }
        if (x(this.e)) {
            appCompatImageView = this.e;
            if (z2) {
                iMin = p(appCompatImageView, iMin, iMin2, iArr);
            } else {
                iMax = o(appCompatImageView, iMax, iMin2, iArr);
            }
        }
        zX = x(this.b);
        zX2 = x(this.c);
        if (zX) {
            LayoutParams layoutParams8 = (LayoutParams) this.b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zX2) {
            LayoutParams layoutParams9 = (LayoutParams) this.c.getLayoutParams();
            measuredHeight += this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin;
        }
        if (zX) {
            if (zX) {
                appCompatTextView = this.b;
            } else {
                appCompatTextView = this.c;
            }
            if (zX2) {
                appCompatTextView2 = this.c;
            } else {
                appCompatTextView2 = this.b;
            }
            layoutParams = (LayoutParams) appCompatTextView.getLayoutParams();
            layoutParams2 = (LayoutParams) appCompatTextView2.getLayoutParams();
            if (zX) {
            }
            i6 = iMin;
            i7 = this.w & 112;
            i8 = width;
            i9 = this.r;
            if (i7 != 48) {
                i16 = this.s;
                if (i7 != 80) {
                    iMax5 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i17 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
                    if (iMax5 < i17) {
                        iMax5 = i17;
                    } else {
                        i18 = (((height - paddingBottom) - measuredHeight) - iMax5) - paddingTop2;
                        if (i18 < ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i16) {
                            iMax5 = Math.max(0, iMax5 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i16) - i18));
                        }
                    }
                    paddingTop = paddingTop2 + iMax5;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - i16) - measuredHeight;
                }
            } else {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
            }
            i10 = this.p;
            i11 = this.q;
            if (z2) {
                if (!z3) {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMax4 = i6 - Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zX) {
                    LayoutParams layoutParams10 = (LayoutParams) this.b.getLayoutParams();
                    int measuredWidth5 = iMax4 - this.b.getMeasuredWidth();
                    int measuredHeight4 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth5, paddingTop, iMax4, measuredHeight4);
                    i14 = measuredWidth5 - i11;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
                } else {
                    i14 = iMax4;
                }
                if (zX2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMax4 - this.c.getMeasuredWidth(), i211, iMax4, this.c.getMeasuredHeight() + i211);
                    i15 = iMax4 - i11;
                } else {
                    i15 = iMax4;
                }
                if (z3) {
                    iMin = Math.min(i14, i15);
                } else {
                    iMin = iMax4;
                }
                iMax3 = iMax;
            } else {
                if (!z3) {
                    i10 = 0;
                }
                int i36 = i10 - iArr[0];
                iMax2 = Math.max(0, i36) + iMax;
                iArr[0] = Math.max(0, -i36);
                if (zX) {
                    LayoutParams layoutParams11 = (LayoutParams) this.b.getLayoutParams();
                    int measuredWidth6 = this.b.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i12 = measuredWidth6 + i11;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                } else {
                    i12 = iMax2;
                }
                if (zX2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.c.getMeasuredWidth() + iMax2;
                    this.c.layout(iMax2, i37, measuredWidth7, this.c.getMeasuredHeight() + i37);
                    i13 = measuredWidth7 + i11;
                } else {
                    i13 = iMax2;
                }
                if (z3) {
                    iMax3 = Math.max(i12, i13);
                    iMin = i6;
                } else {
                    iMin = i6;
                    iMax3 = iMax2;
                }
            }
        } else {
            if (zX) {
                appCompatTextView = this.b;
            } else {
                appCompatTextView = this.c;
            }
            if (zX2) {
                appCompatTextView2 = this.c;
            } else {
                appCompatTextView2 = this.b;
            }
            layoutParams = (LayoutParams) appCompatTextView.getLayoutParams();
            layoutParams2 = (LayoutParams) appCompatTextView2.getLayoutParams();
            if (zX) {
            }
            i6 = iMin;
            i7 = this.w & 112;
            i8 = width;
            i9 = this.r;
            if (i7 != 48) {
                i16 = this.s;
                if (i7 != 80) {
                    iMax5 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i17 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
                    if (iMax5 < i17) {
                        iMax5 = i17;
                    } else {
                        i18 = (((height - paddingBottom) - measuredHeight) - iMax5) - paddingTop2;
                        if (i18 < ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i16) {
                            iMax5 = Math.max(0, iMax5 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i16) - i18));
                        }
                    }
                    paddingTop = paddingTop2 + iMax5;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - i16) - measuredHeight;
                }
            } else {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i9;
            }
            i10 = this.p;
            i11 = this.q;
            if (z2) {
                if (!z3) {
                    i10 = 0;
                }
                int i212 = i10 - iArr[1];
                iMax4 = i6 - Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zX) {
                    LayoutParams layoutParams12 = (LayoutParams) this.b.getLayoutParams();
                    int measuredWidth8 = iMax4 - this.b.getMeasuredWidth();
                    int measuredHeight6 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth8, paddingTop, iMax4, measuredHeight6);
                    i14 = measuredWidth8 - i11;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin;
                } else {
                    i14 = iMax4;
                }
                if (zX2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMax4 - this.c.getMeasuredWidth(), i213, iMax4, this.c.getMeasuredHeight() + i213);
                    i15 = iMax4 - i11;
                } else {
                    i15 = iMax4;
                }
                if (z3) {
                    iMin = Math.min(i14, i15);
                } else {
                    iMin = iMax4;
                }
                iMax3 = iMax;
            } else {
                if (!z3) {
                    i10 = 0;
                }
                int i38 = i10 - iArr[0];
                iMax2 = Math.max(0, i38) + iMax;
                iArr[0] = Math.max(0, -i38);
                if (zX) {
                    LayoutParams layoutParams13 = (LayoutParams) this.b.getLayoutParams();
                    int measuredWidth9 = this.b.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i12 = measuredWidth9 + i11;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) layoutParams13).bottomMargin;
                } else {
                    i12 = iMax2;
                }
                if (zX2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.c.getMeasuredWidth() + iMax2;
                    this.c.layout(iMax2, i39, measuredWidth10, this.c.getMeasuredHeight() + i39);
                    i13 = measuredWidth10 + i11;
                } else {
                    i13 = iMax2;
                }
                if (z3) {
                    iMax3 = Math.max(i12, i13);
                    iMin = i6;
                } else {
                    iMin = i6;
                    iMax3 = iMax2;
                }
            }
        }
        arrayList = this.D;
        a(arrayList, 3);
        size = arrayList.size();
        iO2 = iMax3;
        while (i19 < size) {
            iO2 = o((View) arrayList.get(i19), iO2, iMin2, iArr);
        }
        a(arrayList, 5);
        size2 = arrayList.size();
        iP2 = iMin;
        while (i20 < size2) {
            iP2 = p((View) arrayList.get(i20), iP2, iMin2, iArr);
        }
        a(arrayList, 1);
        int i310 = iArr[0];
        int i311 = iArr[1];
        size3 = arrayList.size();
        i21 = i311;
        i22 = i310;
        i23 = 0;
        measuredWidth = 0;
        while (i23 < size3) {
            View view3 = (View) arrayList.get(i23);
            LayoutParams layoutParams14 = (LayoutParams) view3.getLayoutParams();
            int i312 = ((ViewGroup.MarginLayoutParams) layoutParams14).leftMargin - i22;
            int i313 = ((ViewGroup.MarginLayoutParams) layoutParams14).rightMargin - i21;
            int iMax10 = Math.max(0, i312);
            int iMax11 = Math.max(0, i313);
            int iMax12 = Math.max(0, -i312);
            int iMax13 = Math.max(0, -i313);
            measuredWidth += view3.getMeasuredWidth() + iMax10 + iMax11;
            i23++;
            i21 = iMax13;
            i22 = iMax12;
        }
        i24 = ((((i8 - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iO2) {
            if (i25 > iP2) {
                iO2 = i24 - (i25 - iP2);
            } else {
                iO2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i26 < size4) {
            iO2 = o((View) arrayList.get(i26), iO2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iCombineMeasuredStates2;
        int iL;
        boolean zA = wg.a(this);
        int i3 = !zA ? 1 : 0;
        int iMax2 = 0;
        if (x(this.d)) {
            r(this.d, i, 0, i2, this.o);
            iK = k(this.d) + this.d.getMeasuredWidth();
            iMax = Math.max(0, l(this.d) + this.d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (x(this.h)) {
            r(this.h, i, 0, i2, this.o);
            iK = k(this.h) + this.h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.h) + this.h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int iJ = j();
        int iMax3 = Math.max(iJ, iK);
        int iMax4 = Math.max(0, iJ - iK);
        int[] iArr = this.F;
        iArr[zA ? 1 : 0] = iMax4;
        if (x(this.a)) {
            r(this.a, i, iMax3, i2, this.o);
            iK2 = k(this.a) + this.a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.a) + this.a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int i4 = i();
        int iMax5 = iMax3 + Math.max(i4, iK2);
        iArr[i3] = Math.max(0, i4 - iK2);
        if (x(this.i)) {
            iMax5 += q(this.i, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        if (x(this.e)) {
            iMax5 += q(this.e, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.e) + this.e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((LayoutParams) childAt.getLayoutParams()).b == 0 && x(childAt)) {
                iMax5 += q(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i6 = iMax5;
        int i7 = this.r + this.s;
        int i8 = this.p + this.q;
        if (x(this.b)) {
            q(this.b, i, i6 + i8, i2, i7, iArr);
            iMax2 = k(this.b) + this.b.getMeasuredWidth();
            int measuredHeight = this.b.getMeasuredHeight() + l(this.b);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            iL = measuredHeight;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iL = 0;
        }
        if (x(this.c)) {
            iMax2 = Math.max(iMax2, q(this.c, i, i6 + i8, i2, i7 + iL, iArr));
            iL += l(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i6 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(iMax, iL), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a);
        ActionMenuView actionMenuView = this.a;
        ba baVar = actionMenuView != null ? actionMenuView.p : null;
        int i = savedState.c;
        if (i != 0 && this.J != null && baVar != null && (menuItemFindItem = baVar.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.d) {
            w3 w3Var = this.K;
            removeCallbacks(w3Var);
            post(w3Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        c();
        zc zcVar = this.t;
        boolean z = i == 1;
        if (z == zcVar.g) {
            return;
        }
        zcVar.g = z;
        if (!zcVar.h) {
            zcVar.a = zcVar.e;
            zcVar.b = zcVar.f;
            return;
        }
        if (z) {
            int i2 = zcVar.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = zcVar.e;
            }
            zcVar.a = i2;
            int i3 = zcVar.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = zcVar.f;
            }
            zcVar.b = i3;
            return;
        }
        int i4 = zcVar.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = zcVar.e;
        }
        zcVar.a = i4;
        int i5 = zcVar.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = zcVar.f;
        }
        zcVar.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar;
        da daVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        h hVar = this.J;
        if (hVar != null && (daVar = hVar.b) != null) {
            savedState.c = daVar.a;
        }
        ActionMenuView actionMenuView = this.a;
        savedState.d = (actionMenuView == null || (bVar = actionMenuView.t) == null || !bVar.h()) ? false : true;
        return savedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.B = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iH = h(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void s(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.e;
        if (drawable != null) {
            if (appCompatImageView == null) {
                this.e = new AppCompatImageView(getContext(), null);
            }
            if (!n(this.e)) {
                b(this.e, true);
            }
        } else if (appCompatImageView != null && n(appCompatImageView)) {
            removeView(this.e);
            this.E.remove(this.e);
        }
        AppCompatImageView appCompatImageView2 = this.e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public final void t(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            e();
        }
        AppCompatImageButton appCompatImageButton = this.d;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public final void u(Drawable drawable) {
        if (drawable != null) {
            e();
            if (!n(this.d)) {
                b(this.d, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.d;
            if (appCompatImageButton != null && n(appCompatImageButton)) {
                removeView(this.d);
                this.E.remove(this.d);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.d;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public final void v(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        AppCompatTextView appCompatTextView = this.c;
        if (!zIsEmpty) {
            if (appCompatTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!n(this.c)) {
                b(this.c, true);
            }
        } else if (appCompatTextView != null && n(appCompatTextView)) {
            removeView(this.c);
            this.E.remove(this.c);
        }
        AppCompatTextView appCompatTextView3 = this.c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.y = charSequence;
    }

    public final void w(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        AppCompatTextView appCompatTextView = this.b;
        if (!zIsEmpty) {
            if (appCompatTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.l;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.z;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!n(this.b)) {
                b(this.b, true);
            }
        } else if (appCompatTextView != null && n(appCompatTextView)) {
            removeView(this.b);
            this.E.remove(this.b);
        }
        AppCompatTextView appCompatTextView3 = this.b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.x = charSequence;
    }

    public final boolean x(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }
}
