package com.google.android.material.floatingactionbutton;

import a2.y;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.g3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.f0;
import androidx.core.view.h;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import i6.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p.a;
import p.b;
import z5.d;
import z5.e;
import z5.f;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements a {
    public static final int M = R$style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
    public static final g3 N = new g3(Float.class, Fields.WIDTH_FIELD, 13);
    public static final g3 O = new g3(Float.class, Fields.HEIGHT_FIELD, 14);
    public static final g3 P = new g3(Float.class, "paddingStart", 15);
    public static final g3 Q = new g3(Float.class, "paddingEnd", 16);
    public final d A;
    public final d B;
    public final f C;
    public final e D;
    public final int E;
    public int F;
    public int G;
    public final ExtendedFloatingActionButtonBehavior H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ColorStateList L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5564z;

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c A[LOOP:0: B:20:0x0046->B:22:0x004c, LOOP_END] */
    public static void f(ExtendedFloatingActionButton extendedFloatingActionButton, z5.a aVar) {
        AnimatorSet animatorSetA;
        Iterator it;
        extendedFloatingActionButton.getClass();
        if (aVar.h()) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        if (h0.c(extendedFloatingActionButton)) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new y(aVar, 10));
                it = aVar.c.iterator();
                while (it.hasNext()) {
                    animatorSetA.addListener((Animator.AnimatorListener) it.next());
                }
                animatorSetA.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.K) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetA = aVar.a();
                    animatorSetA.addListener(new y(aVar, 10));
                    it = aVar.c.iterator();
                    while (it.hasNext()) {
                        animatorSetA.addListener((Animator.AnimatorListener) it.next());
                    }
                    animatorSetA.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.K) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new y(aVar, 10));
                it = aVar.c.iterator();
                while (it.hasNext()) {
                    animatorSetA.addListener((Animator.AnimatorListener) it.next());
                }
                animatorSetA.start();
                return;
            }
        }
        aVar.g();
    }

    public final void g(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // p.a
    public b getBehavior() {
        return this.H;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i9 = this.E;
        if (i9 >= 0) {
            return i9;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        return (Math.min(f0.f(this), f0.e(this)) * 2) + getIconSize();
    }

    public n5.e getExtendMotionSpec() {
        return this.B.f13720f;
    }

    public n5.e getHideMotionSpec() {
        return this.D.f13720f;
    }

    public n5.e getShowMotionSpec() {
        return this.C.f13720f;
    }

    public n5.e getShrinkMotionSpec() {
        return this.A.f13720f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.I && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.I = false;
            this.A.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.K = z10;
    }

    public void setExtendMotionSpec(n5.e eVar) {
        this.B.f13720f = eVar;
    }

    public void setExtendMotionSpecResource(int i9) {
        setExtendMotionSpec(n5.e.b(i9, getContext()));
    }

    public void setExtended(boolean z10) {
        if (this.I == z10) {
            return;
        }
        d dVar = z10 ? this.B : this.A;
        if (dVar.h()) {
            return;
        }
        dVar.g();
    }

    public void setHideMotionSpec(n5.e eVar) {
        this.D.f13720f = eVar;
    }

    public void setHideMotionSpecResource(int i9) {
        setHideMotionSpec(n5.e.b(i9, getContext()));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        super.setPadding(i9, i10, i11, i12);
        if (!this.I || this.J) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        this.F = f0.f(this);
        this.G = f0.e(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
        super.setPaddingRelative(i9, i10, i11, i12);
        if (!this.I || this.J) {
            return;
        }
        this.F = i9;
        this.G = i11;
    }

    public void setShowMotionSpec(n5.e eVar) {
        this.C.f13720f = eVar;
    }

    public void setShowMotionSpecResource(int i9) {
        setShowMotionSpec(n5.e.b(i9, getContext()));
    }

    public void setShrinkMotionSpec(n5.e eVar) {
        this.A.f13720f = eVar;
    }

    public void setShrinkMotionSpecResource(int i9) {
        setShrinkMotionSpec(n5.e.b(i9, getContext()));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i9) {
        super.setTextColor(i9);
        this.L = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.extendedFloatingActionButtonStyle);
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f5565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5566b;
        public final boolean c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f5566b = false;
            this.c = true;
        }

        public final boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            p.e eVar = (p.e) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f5566b && !this.c) || eVar.f12477f != appBarLayout.getId()) {
                return false;
            }
            if (this.f5565a == null) {
                this.f5565a = new Rect();
            }
            Rect rect = this.f5565a;
            DescendantOffsetUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.c ? extendedFloatingActionButton.A : extendedFloatingActionButton.D);
                return true;
            }
            ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.c ? extendedFloatingActionButton.B : extendedFloatingActionButton.C);
            return true;
        }

        public final boolean b(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            p.e eVar = (p.e) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f5566b && !this.c) || eVar.f12477f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((p.e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.c ? extendedFloatingActionButton.A : extendedFloatingActionButton.D);
                return true;
            }
            ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.c ? extendedFloatingActionButton.B : extendedFloatingActionButton.C);
            return true;
        }

        @Override // p.b
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, (ExtendedFloatingActionButton) view, rect);
        }

        @Override // p.b
        public final void onAttachedToLayoutParams(p.e eVar) {
            if (eVar.f12479h == 0) {
                eVar.f12479h = 80;
            }
        }

        @Override // p.b
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                a(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof p.e ? ((p.e) layoutParams).f12474a instanceof BottomSheetBehavior : false) {
                    b(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // p.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(extendedFloatingActionButton);
            int size = arrayListO.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view2 = (View) arrayListO.get(i10);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof p.e ? ((p.e) layoutParams).f12474a instanceof BottomSheetBehavior : false) && b(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (a(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.w(extendedFloatingActionButton, i9);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.f5566b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i9) {
        int i10 = M;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5564z = 0;
        h hVar = new h();
        f fVar = new f(this, hVar);
        this.C = fVar;
        e eVar = new e(this, hVar);
        this.D = eVar;
        this.I = true;
        this.J = false;
        this.K = false;
        Context context2 = getContext();
        this.H = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.ExtendedFloatingActionButton, i9, i10, new int[0]);
        n5.e eVarA = n5.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_showMotionSpec);
        n5.e eVarA2 = n5.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_hideMotionSpec);
        n5.e eVarA3 = n5.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_extendMotionSpec);
        n5.e eVarA4 = n5.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ExtendedFloatingActionButton_collapsedSize, -1);
        WeakHashMap weakHashMap = t0.f1408a;
        this.F = f0.f(this);
        this.G = f0.e(this);
        h hVar2 = new h();
        d dVar = new d(this, hVar2, new w9.a(this), true);
        this.B = dVar;
        d dVar2 = new d(this, hVar2, new a0.d(this), false);
        this.A = dVar2;
        fVar.f13720f = eVarA;
        eVar.f13720f = eVarA2;
        dVar.f13720f = eVarA3;
        dVar2.f13720f = eVarA4;
        typedArrayObtainStyledAttributes.recycle();
        setShapeAppearanceModel(m.c(context2, attributeSet, i9, i10, m.f9838m).a());
        this.L = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.L = getTextColors();
    }
}
