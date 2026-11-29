package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.n3;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.coui.appcompat.poplist.u;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import i6.n;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f5640s = {R.attr.state_checked};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f5641t = {-16842910};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f5642u = R$style.Widget_Design_NavigationView;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NavigationMenu f5643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NavigationMenuPresenter f5644b;
    public final int c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.i f5645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f5646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5650j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Path f5651p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f5652r;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f5653a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5653a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeBundle(this.f5653a);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f5645e == null) {
            this.f5645e = new g.i(getContext());
        }
        return this.f5645e;
    }

    public final ColorStateList a(int i9) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i9, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListC = r.g.c(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateListC.getDefaultColor();
        int[] iArr = f5641t;
        return new ColorStateList(new int[][]{iArr, f5640s, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListC.getColorForState(iArr, defaultColor), i10, defaultColor});
    }

    public final InsetDrawable b(n3 n3Var, ColorStateList colorStateList) {
        int i9 = R$styleable.NavigationView_itemShapeAppearance;
        TypedArray typedArray = n3Var.f820b;
        i6.h hVar = new i6.h(i6.m.a(getContext(), typedArray.getResourceId(i9, 0), typedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0), new i6.a(0)).a());
        hVar.m(colorStateList);
        return new InsetDrawable((Drawable) hVar, typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetStart, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetTop, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetEnd, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f5651p == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f5651p);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public MenuItem getCheckedItem() {
        return this.f5644b.getCheckedItem();
    }

    public int getDividerInsetEnd() {
        return this.f5644b.getDividerInsetEnd();
    }

    public int getDividerInsetStart() {
        return this.f5644b.getDividerInsetStart();
    }

    public int getHeaderCount() {
        return this.f5644b.getHeaderCount();
    }

    public Drawable getItemBackground() {
        return this.f5644b.getItemBackground();
    }

    public int getItemHorizontalPadding() {
        return this.f5644b.getItemHorizontalPadding();
    }

    public int getItemIconPadding() {
        return this.f5644b.getItemIconPadding();
    }

    public ColorStateList getItemIconTintList() {
        return this.f5644b.getItemTintList();
    }

    public int getItemMaxLines() {
        return this.f5644b.getItemMaxLines();
    }

    public ColorStateList getItemTextColor() {
        return this.f5644b.getItemTextColor();
    }

    public int getItemVerticalPadding() {
        return this.f5644b.getItemVerticalPadding();
    }

    public Menu getMenu() {
        return this.f5643a;
    }

    public int getSubheaderInsetEnd() {
        return this.f5644b.getSubheaderInsetEnd();
    }

    public int getSubheaderInsetStart() {
        return this.f5644b.getSubheaderInsetStart();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.O(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f5646f);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public final void onInsetsChanged(n1 n1Var) {
        this.f5644b.dispatchApplyWindowInsets(n1Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int i11 = this.c;
        if (mode == Integer.MIN_VALUE) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i9), i11), 1073741824);
        } else if (mode == 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        super.onMeasure(i9, i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5643a.restorePresenterStates(savedState.f5653a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f5653a = bundle;
        this.f5643a.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        int i13;
        super.onSizeChanged(i9, i10, i11, i12);
        boolean z10 = getParent() instanceof DrawerLayout;
        RectF rectF = this.f5652r;
        if (!z10 || (i13 = this.f5650j) <= 0 || !(getBackground() instanceof i6.h)) {
            this.f5651p = null;
            rectF.setEmpty();
            return;
        }
        i6.h hVar = (i6.h) getBackground();
        i6.l lVarF = hVar.f9808a.f9792a.f();
        WeakHashMap weakHashMap = t0.f1408a;
        if (Gravity.getAbsoluteGravity(this.f5649i, f0.d(this)) == 3) {
            float f3 = i13;
            lVarF.f9831f = new i6.a(f3);
            lVarF.f9832g = new i6.a(f3);
        } else {
            float f10 = i13;
            lVarF.f9830e = new i6.a(f10);
            lVarF.f9833h = new i6.a(f10);
        }
        hVar.setShapeAppearanceModel(lVarF.a());
        if (this.f5651p == null) {
            this.f5651p = new Path();
        }
        this.f5651p.reset();
        rectF.set(0.0f, 0.0f, i9, i10);
        qd.f fVar = n.f9849a;
        i6.g gVar = hVar.f9808a;
        fVar.a(gVar.f9792a, gVar.f9798i, rectF, null, this.f5651p);
        invalidate();
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f5648h = z10;
    }

    public void setCheckedItem(int i9) {
        MenuItem menuItemFindItem = this.f5643a.findItem(i9);
        if (menuItemFindItem != null) {
            this.f5644b.setCheckedItem((MenuItemImpl) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i9) {
        this.f5644b.setDividerInsetEnd(i9);
    }

    public void setDividerInsetStart(int i9) {
        this.f5644b.setDividerInsetStart(i9);
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        a.a.M(this, f3);
    }

    public void setItemBackground(Drawable drawable) {
        this.f5644b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i9) {
        setItemBackground(r.c.b(getContext(), i9));
    }

    public void setItemHorizontalPadding(int i9) {
        this.f5644b.setItemHorizontalPadding(i9);
    }

    public void setItemHorizontalPaddingResource(int i9) {
        this.f5644b.setItemHorizontalPadding(getResources().getDimensionPixelSize(i9));
    }

    public void setItemIconPadding(int i9) {
        this.f5644b.setItemIconPadding(i9);
    }

    public void setItemIconPaddingResource(int i9) {
        this.f5644b.setItemIconPadding(getResources().getDimensionPixelSize(i9));
    }

    public void setItemIconSize(int i9) {
        this.f5644b.setItemIconSize(i9);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f5644b.setItemIconTintList(colorStateList);
    }

    public void setItemMaxLines(int i9) {
        this.f5644b.setItemMaxLines(i9);
    }

    public void setItemTextAppearance(int i9) {
        this.f5644b.setItemTextAppearance(i9);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f5644b.setItemTextColor(colorStateList);
    }

    public void setItemVerticalPadding(int i9) {
        this.f5644b.setItemVerticalPadding(i9);
    }

    public void setItemVerticalPaddingResource(int i9) {
        this.f5644b.setItemVerticalPadding(getResources().getDimensionPixelSize(i9));
    }

    public void setNavigationItemSelectedListener(l lVar) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i9) {
        super.setOverScrollMode(i9);
        NavigationMenuPresenter navigationMenuPresenter = this.f5644b;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.setOverScrollMode(i9);
        }
    }

    public void setSubheaderInsetEnd(int i9) {
        this.f5644b.setSubheaderInsetStart(i9);
    }

    public void setSubheaderInsetStart(int i9) {
        this.f5644b.setSubheaderInsetStart(i9);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f5647g = z10;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R$attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i9) {
        ColorStateList colorStateListA;
        int i10;
        int i11;
        int i12 = f5642u;
        super(m6.a.a(context, attributeSet, i9, i12), attributeSet, i9);
        NavigationMenuPresenter navigationMenuPresenter = new NavigationMenuPresenter();
        this.f5644b = navigationMenuPresenter;
        this.d = new int[2];
        this.f5647g = true;
        this.f5648h = true;
        this.f5649i = 0;
        this.f5650j = 0;
        this.f5652r = new RectF();
        Context context2 = getContext();
        NavigationMenu navigationMenu = new NavigationMenu(context2);
        this.f5643a = navigationMenu;
        n3 n3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R$styleable.NavigationView, i9, i12, new int[0]);
        int i13 = R$styleable.NavigationView_android_background;
        if (n3VarObtainTintedStyledAttributes.f820b.hasValue(i13)) {
            Drawable drawableB = n3VarObtainTintedStyledAttributes.b(i13);
            WeakHashMap weakHashMap = t0.f1408a;
            e0.q(this, drawableB);
        }
        int i14 = R$styleable.NavigationView_drawerLayoutCornerSize;
        TypedArray typedArray = n3VarObtainTintedStyledAttributes.f820b;
        this.f5650j = typedArray.getDimensionPixelSize(i14, 0);
        this.f5649i = typedArray.getInt(R$styleable.NavigationView_android_layout_gravity, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            i6.m mVarA = i6.m.b(context2, attributeSet, i9, i12).a();
            Drawable background = getBackground();
            i6.h hVar = new i6.h(mVarA);
            if (background instanceof ColorDrawable) {
                hVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.j(context2);
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.q(this, hVar);
        }
        int i15 = R$styleable.NavigationView_elevation;
        if (typedArray.hasValue(i15)) {
            setElevation(typedArray.getDimensionPixelSize(i15, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(R$styleable.NavigationView_android_fitsSystemWindows, false));
        this.c = typedArray.getDimensionPixelSize(R$styleable.NavigationView_android_maxWidth, 0);
        int i16 = R$styleable.NavigationView_subheaderColor;
        ColorStateList colorStateListA2 = typedArray.hasValue(i16) ? n3VarObtainTintedStyledAttributes.a(i16) : null;
        int i17 = R$styleable.NavigationView_subheaderTextAppearance;
        int resourceId = typedArray.hasValue(i17) ? typedArray.getResourceId(i17, 0) : 0;
        if (resourceId == 0 && colorStateListA2 == null) {
            colorStateListA2 = a(R.attr.textColorSecondary);
        }
        int i18 = R$styleable.NavigationView_itemIconTint;
        if (typedArray.hasValue(i18)) {
            colorStateListA = n3VarObtainTintedStyledAttributes.a(i18);
        } else {
            colorStateListA = a(R.attr.textColorSecondary);
        }
        int i19 = R$styleable.NavigationView_itemTextAppearance;
        int resourceId2 = typedArray.hasValue(i19) ? typedArray.getResourceId(i19, 0) : 0;
        int i20 = R$styleable.NavigationView_itemIconSize;
        if (typedArray.hasValue(i20)) {
            setItemIconSize(typedArray.getDimensionPixelSize(i20, 0));
        }
        int i21 = R$styleable.NavigationView_itemTextColor;
        ColorStateList colorStateListA3 = typedArray.hasValue(i21) ? n3VarObtainTintedStyledAttributes.a(i21) : null;
        if (resourceId2 == 0 && colorStateListA3 == null) {
            colorStateListA3 = a(R.attr.textColorPrimary);
        }
        Drawable drawableB2 = n3VarObtainTintedStyledAttributes.b(R$styleable.NavigationView_itemBackground);
        if (drawableB2 == null && (typedArray.hasValue(R$styleable.NavigationView_itemShapeAppearance) || typedArray.hasValue(R$styleable.NavigationView_itemShapeAppearanceOverlay))) {
            drawableB2 = b(n3VarObtainTintedStyledAttributes, hg.c.q(getContext(), n3VarObtainTintedStyledAttributes, R$styleable.NavigationView_itemShapeFillColor));
            ColorStateList colorStateListQ = hg.c.q(context2, n3VarObtainTintedStyledAttributes, R$styleable.NavigationView_itemRippleColor);
            if (colorStateListQ != null) {
                navigationMenuPresenter.setItemForeground(new RippleDrawable(colorStateListQ, null, b(n3VarObtainTintedStyledAttributes, null)));
            }
        }
        int i22 = R$styleable.NavigationView_itemHorizontalPadding;
        if (typedArray.hasValue(i22)) {
            i10 = 0;
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(i22, 0));
        } else {
            i10 = 0;
        }
        int i23 = R$styleable.NavigationView_itemVerticalPadding;
        if (typedArray.hasValue(i23)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(i23, i10));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetStart, i10));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetEnd, i10));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetStart, i10));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetEnd, i10));
        setTopInsetScrimEnabled(typedArray.getBoolean(R$styleable.NavigationView_topInsetScrimEnabled, this.f5647g));
        setBottomInsetScrimEnabled(typedArray.getBoolean(R$styleable.NavigationView_bottomInsetScrimEnabled, this.f5648h));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemIconPadding, 0);
        setItemMaxLines(typedArray.getInt(R$styleable.NavigationView_itemMaxLines, 1));
        navigationMenu.setCallback(new k(this));
        navigationMenuPresenter.setId(1);
        navigationMenuPresenter.initForMenu(context2, navigationMenu);
        if (resourceId != 0) {
            navigationMenuPresenter.setSubheaderTextAppearance(resourceId);
        }
        navigationMenuPresenter.setSubheaderColor(colorStateListA2);
        navigationMenuPresenter.setItemIconTintList(colorStateListA);
        navigationMenuPresenter.setOverScrollMode(getOverScrollMode());
        if (resourceId2 != 0) {
            navigationMenuPresenter.setItemTextAppearance(resourceId2);
        }
        navigationMenuPresenter.setItemTextColor(colorStateListA3);
        navigationMenuPresenter.setItemBackground(drawableB2);
        navigationMenuPresenter.setItemIconPadding(dimensionPixelSize);
        navigationMenu.addMenuPresenter(navigationMenuPresenter);
        addView((View) navigationMenuPresenter.getMenuView(this));
        int i24 = R$styleable.NavigationView_menu;
        if (typedArray.hasValue(i24)) {
            i11 = 0;
            int resourceId3 = typedArray.getResourceId(i24, 0);
            navigationMenuPresenter.setUpdateSuspended(true);
            getMenuInflater().inflate(resourceId3, navigationMenu);
            navigationMenuPresenter.setUpdateSuspended(false);
            navigationMenuPresenter.updateMenuView(false);
        } else {
            i11 = 0;
        }
        int i25 = R$styleable.NavigationView_headerLayout;
        if (typedArray.hasValue(i25)) {
            navigationMenuPresenter.inflateHeaderView(typedArray.getResourceId(i25, i11));
        }
        n3VarObtainTintedStyledAttributes.g();
        this.f5646f = new u(this, 1);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f5646f);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f5643a.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f5644b.setCheckedItem((MenuItemImpl) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
