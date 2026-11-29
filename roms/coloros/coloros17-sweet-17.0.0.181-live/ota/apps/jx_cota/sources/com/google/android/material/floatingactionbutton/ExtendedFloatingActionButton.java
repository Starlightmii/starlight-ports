package com.google.android.material.floatingactionbutton;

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
import androidx.appcompat.widget.f3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.progressbar.q;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n6.c;
import n6.d;
import n6.e;
import r8.n0;
import v.a;
import v.b;
import w6.m;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements a {
    public static final int G = R$style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
    public static final f3 H = new f3(Float.class, "width", 8);
    public static final f3 I = new f3(Float.class, "height", 9);
    public static final f3 J = new f3(Float.class, "paddingStart", 10);
    public static final f3 K = new f3(Float.class, "paddingEnd", 11);
    public int A;
    public final ExtendedFloatingActionButtonBehavior B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ColorStateList F;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4520t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f4521u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f4522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e f4523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f4524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4526z;

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[LOOP:0: B:20:0x0046->B:21:0x0048, LOOP_END] */
    public static void e(ExtendedFloatingActionButton extendedFloatingActionButton, n6.a aVar) {
        int i7;
        AnimatorSet animatorSetA;
        ArrayList arrayList;
        int size;
        extendedFloatingActionButton.getClass();
        if (aVar.h()) {
            return;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        if (extendedFloatingActionButton.isLaidOut()) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                i7 = 0;
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new androidx.appcompat.widget.d(10, aVar));
                arrayList = aVar.f7243c;
                size = arrayList.size();
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    animatorSetA.addListener((Animator.AnimatorListener) obj);
                }
                animatorSetA.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.E) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    i7 = 0;
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetA = aVar.a();
                    animatorSetA.addListener(new androidx.appcompat.widget.d(10, aVar));
                    arrayList = aVar.f7243c;
                    size = arrayList.size();
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        animatorSetA.addListener((Animator.AnimatorListener) obj2);
                    }
                    animatorSetA.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.E) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                i7 = 0;
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new androidx.appcompat.widget.d(10, aVar));
                arrayList = aVar.f7243c;
                size = arrayList.size();
                while (i7 < size) {
                    Object obj3 = arrayList.get(i7);
                    i7++;
                    animatorSetA.addListener((Animator.AnimatorListener) obj3);
                }
                animatorSetA.start();
                return;
            }
        }
        aVar.g();
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // v.a
    public b getBehavior() {
        return this.B;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i7 = this.f4525y;
        if (i7 >= 0) {
            return i7;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public c6.e getExtendMotionSpec() {
        return this.f4522v.f7245f;
    }

    public c6.e getHideMotionSpec() {
        return this.f4524x.f7245f;
    }

    public c6.e getShowMotionSpec() {
        return this.f4523w.f7245f;
    }

    public c6.e getShrinkMotionSpec() {
        return this.f4521u.f7245f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.C = false;
            this.f4521u.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.E = z10;
    }

    public void setExtendMotionSpec(c6.e eVar) {
        this.f4522v.f7245f = eVar;
    }

    public void setExtendMotionSpecResource(int i7) {
        setExtendMotionSpec(c6.e.b(getContext(), i7));
    }

    public void setExtended(boolean z10) {
        if (this.C == z10) {
            return;
        }
        c cVar = z10 ? this.f4522v : this.f4521u;
        if (cVar.h()) {
            return;
        }
        cVar.g();
    }

    public void setHideMotionSpec(c6.e eVar) {
        this.f4524x.f7245f = eVar;
    }

    public void setHideMotionSpecResource(int i7) {
        setHideMotionSpec(c6.e.b(getContext(), i7));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i7, int i10, int i11, int i12) {
        super.setPadding(i7, i10, i11, i12);
        if (!this.C || this.D) {
            return;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        this.f4526z = getPaddingStart();
        this.A = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i7, int i10, int i11, int i12) {
        super.setPaddingRelative(i7, i10, i11, i12);
        if (!this.C || this.D) {
            return;
        }
        this.f4526z = i7;
        this.A = i11;
    }

    public void setShowMotionSpec(c6.e eVar) {
        this.f4523w.f7245f = eVar;
    }

    public void setShowMotionSpecResource(int i7) {
        setShowMotionSpec(c6.e.b(getContext(), i7));
    }

    public void setShrinkMotionSpec(c6.e eVar) {
        this.f4521u.f7245f = eVar;
    }

    public void setShrinkMotionSpecResource(int i7) {
        setShrinkMotionSpec(c6.e.b(getContext(), i7));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i7) {
        super.setTextColor(i7);
        this.F = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.extendedFloatingActionButtonStyle);
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f4527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4529c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f4528b = false;
            this.f4529c = true;
        }

        public final boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            v.e eVar = (v.e) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f4528b && !this.f4529c) || eVar.f9694f != appBarLayout.getId()) {
                return false;
            }
            if (this.f4527a == null) {
                this.f4527a = new Rect();
            }
            Rect rect = this.f4527a;
            DescendantOffsetUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f4529c ? extendedFloatingActionButton.f4521u : extendedFloatingActionButton.f4524x);
                return true;
            }
            ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f4529c ? extendedFloatingActionButton.f4522v : extendedFloatingActionButton.f4523w);
            return true;
        }

        public final boolean b(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            v.e eVar = (v.e) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f4528b && !this.f4529c) || eVar.f9694f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((v.e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f4529c ? extendedFloatingActionButton.f4521u : extendedFloatingActionButton.f4524x);
                return true;
            }
            ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f4529c ? extendedFloatingActionButton.f4522v : extendedFloatingActionButton.f4523w);
            return true;
        }

        @Override // v.b
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, (ExtendedFloatingActionButton) view, rect);
        }

        @Override // v.b
        public final void onAttachedToLayoutParams(v.e eVar) {
            if (eVar.f9696h == 0) {
                eVar.f9696h = 80;
            }
        }

        @Override // v.b
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                a(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof v.e ? ((v.e) layoutParams).f9690a instanceof BottomSheetBehavior : false) {
                    b(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // v.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(extendedFloatingActionButton);
            int size = arrayListO.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view2 = (View) arrayListO.get(i10);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof v.e ? ((v.e) layoutParams).f9690a instanceof BottomSheetBehavior : false) && b(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (a(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.w(extendedFloatingActionButton, i7);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.f4528b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f4529c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i7) {
        int i10 = G;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4520t = 0;
        n0 n0Var = new n0();
        e eVar = new e(this, n0Var);
        this.f4523w = eVar;
        d dVar = new d(this, n0Var);
        this.f4524x = dVar;
        this.C = true;
        this.D = false;
        this.E = false;
        Context context2 = getContext();
        this.B = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.ExtendedFloatingActionButton, i7, i10, new int[0]);
        c6.e eVarA = c6.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_showMotionSpec);
        c6.e eVarA2 = c6.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_hideMotionSpec);
        c6.e eVarA3 = c6.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_extendMotionSpec);
        c6.e eVarA4 = c6.e.a(context2, typedArrayObtainStyledAttributes, R$styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.f4525y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ExtendedFloatingActionButton_collapsedSize, -1);
        WeakHashMap weakHashMap = o0.f6329a;
        this.f4526z = getPaddingStart();
        this.A = getPaddingEnd();
        n0 n0Var2 = new n0();
        c cVar = new c(this, n0Var2, new y8.c(12, this), true);
        this.f4522v = cVar;
        c cVar2 = new c(this, n0Var2, new q(13, this), false);
        this.f4521u = cVar2;
        eVar.f7245f = eVarA;
        dVar.f7245f = eVarA2;
        cVar.f7245f = eVarA3;
        cVar2.f7245f = eVarA4;
        typedArrayObtainStyledAttributes.recycle();
        setShapeAppearanceModel(m.c(context2, attributeSet, i7, i10, m.f10098m).a());
        this.F = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.F = getTextColors();
    }
}
