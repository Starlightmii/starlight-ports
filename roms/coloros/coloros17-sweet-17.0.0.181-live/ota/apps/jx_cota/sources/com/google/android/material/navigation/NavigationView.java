package com.google.android.material.navigation;

import a8.t;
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
import androidx.appcompat.widget.l3;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import i0.i1;
import i0.o0;
import java.util.WeakHashMap;
import w6.n;
import w6.o;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f4619m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f4620n = {-16842910};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f4621o = R$style.Widget_Design_NavigationView;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NavigationMenu f4622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NavigationMenuPresenter f4623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4624c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.i f4625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f4626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4629i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f4630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f4631l;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f4632a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4632a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeBundle(this.f4632a);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f4625e == null) {
            this.f4625e = new g.i(getContext());
        }
        return this.f4625e;
    }

    public final ColorStateList a(int i7) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i7, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListQ = x1.d.q(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateListQ.getDefaultColor();
        int[] iArr = f4620n;
        return new ColorStateList(new int[][]{iArr, f4619m, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListQ.getColorForState(iArr, defaultColor), i10, defaultColor});
    }

    public final InsetDrawable b(l3 l3Var, ColorStateList colorStateList) {
        int i7 = R$styleable.NavigationView_itemShapeAppearance;
        TypedArray typedArray = l3Var.f796b;
        w6.h hVar = new w6.h(w6.m.a(getContext(), typedArray.getResourceId(i7, 0), typedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0), new w6.a(0)).a());
        hVar.l(colorStateList);
        return new InsetDrawable((Drawable) hVar, typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetStart, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetTop, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetEnd, 0), typedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f4630k == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f4630k);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public MenuItem getCheckedItem() {
        return this.f4623b.getCheckedItem();
    }

    public int getDividerInsetEnd() {
        return this.f4623b.getDividerInsetEnd();
    }

    public int getDividerInsetStart() {
        return this.f4623b.getDividerInsetStart();
    }

    public int getHeaderCount() {
        return this.f4623b.getHeaderCount();
    }

    public Drawable getItemBackground() {
        return this.f4623b.getItemBackground();
    }

    public int getItemHorizontalPadding() {
        return this.f4623b.getItemHorizontalPadding();
    }

    public int getItemIconPadding() {
        return this.f4623b.getItemIconPadding();
    }

    public ColorStateList getItemIconTintList() {
        return this.f4623b.getItemTintList();
    }

    public int getItemMaxLines() {
        return this.f4623b.getItemMaxLines();
    }

    public ColorStateList getItemTextColor() {
        return this.f4623b.getItemTextColor();
    }

    public int getItemVerticalPadding() {
        return this.f4623b.getItemVerticalPadding();
    }

    public Menu getMenu() {
        return this.f4622a;
    }

    public int getSubheaderInsetEnd() {
        return this.f4623b.getSubheaderInsetEnd();
    }

    public int getSubheaderInsetStart() {
        return this.f4623b.getSubheaderInsetStart();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.v(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f4626f);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public final void onInsetsChanged(i1 i1Var) {
        this.f4623b.dispatchApplyWindowInsets(i1Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int mode = View.MeasureSpec.getMode(i7);
        int i11 = this.f4624c;
        if (mode == Integer.MIN_VALUE) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), i11), 1073741824);
        } else if (mode == 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        super.onMeasure(i7, i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4622a.restorePresenterStates(savedState.f4632a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f4632a = bundle;
        this.f4622a.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        int i13;
        super.onSizeChanged(i7, i10, i11, i12);
        boolean z10 = getParent() instanceof DrawerLayout;
        RectF rectF = this.f4631l;
        if (!z10 || (i13 = this.j) <= 0 || !(getBackground() instanceof w6.h)) {
            this.f4630k = null;
            rectF.setEmpty();
            return;
        }
        w6.h hVar = (w6.h) getBackground();
        w6.l lVarF = hVar.f10065a.f10048a.f();
        WeakHashMap weakHashMap = o0.f6329a;
        if (Gravity.getAbsoluteGravity(this.f4629i, getLayoutDirection()) == 3) {
            float f2 = i13;
            lVarF.f10092f = new w6.a(f2);
            lVarF.f10093g = new w6.a(f2);
        } else {
            float f10 = i13;
            lVarF.f10091e = new w6.a(f10);
            lVarF.f10094h = new w6.a(f10);
        }
        hVar.setShapeAppearanceModel(lVarF.a());
        if (this.f4630k == null) {
            this.f4630k = new Path();
        }
        this.f4630k.reset();
        rectF.set(0.0f, 0.0f, i7, i10);
        o oVar = n.f10109a;
        w6.g gVar = hVar.f10065a;
        oVar.a(gVar.f10048a, gVar.f10055i, rectF, null, this.f4630k);
        invalidate();
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f4628h = z10;
    }

    public void setCheckedItem(int i7) {
        MenuItem menuItemFindItem = this.f4622a.findItem(i7);
        if (menuItemFindItem != null) {
            this.f4623b.setCheckedItem((MenuItemImpl) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i7) {
        this.f4623b.setDividerInsetEnd(i7);
    }

    public void setDividerInsetStart(int i7) {
        this.f4623b.setDividerInsetStart(i7);
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        t2.d.s(this, f2);
    }

    public void setItemBackground(Drawable drawable) {
        this.f4623b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i7) {
        setItemBackground(y.a.b(getContext(), i7));
    }

    public void setItemHorizontalPadding(int i7) {
        this.f4623b.setItemHorizontalPadding(i7);
    }

    public void setItemHorizontalPaddingResource(int i7) {
        this.f4623b.setItemHorizontalPadding(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconPadding(int i7) {
        this.f4623b.setItemIconPadding(i7);
    }

    public void setItemIconPaddingResource(int i7) {
        this.f4623b.setItemIconPadding(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconSize(int i7) {
        this.f4623b.setItemIconSize(i7);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f4623b.setItemIconTintList(colorStateList);
    }

    public void setItemMaxLines(int i7) {
        this.f4623b.setItemMaxLines(i7);
    }

    public void setItemTextAppearance(int i7) {
        this.f4623b.setItemTextAppearance(i7);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4623b.setItemTextColor(colorStateList);
    }

    public void setItemVerticalPadding(int i7) {
        this.f4623b.setItemVerticalPadding(i7);
    }

    public void setItemVerticalPaddingResource(int i7) {
        this.f4623b.setItemVerticalPadding(getResources().getDimensionPixelSize(i7));
    }

    public void setNavigationItemSelectedListener(l lVar) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i7) {
        super.setOverScrollMode(i7);
        NavigationMenuPresenter navigationMenuPresenter = this.f4623b;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.setOverScrollMode(i7);
        }
    }

    public void setSubheaderInsetEnd(int i7) {
        this.f4623b.setSubheaderInsetStart(i7);
    }

    public void setSubheaderInsetStart(int i7) {
        this.f4623b.setSubheaderInsetStart(i7);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f4627g = z10;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R$attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListA;
        int i10;
        int i11 = f4621o;
        super(a7.a.a(context, attributeSet, i7, i11), attributeSet, i7);
        NavigationMenuPresenter navigationMenuPresenter = new NavigationMenuPresenter();
        this.f4623b = navigationMenuPresenter;
        this.d = new int[2];
        this.f4627g = true;
        this.f4628h = true;
        this.f4629i = 0;
        this.j = 0;
        this.f4631l = new RectF();
        Context context2 = getContext();
        NavigationMenu navigationMenu = new NavigationMenu(context2);
        this.f4622a = navigationMenu;
        l3 l3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R$styleable.NavigationView, i7, i11, new int[0]);
        int i12 = R$styleable.NavigationView_android_background;
        if (l3VarObtainTintedStyledAttributes.f796b.hasValue(i12)) {
            Drawable drawableB = l3VarObtainTintedStyledAttributes.b(i12);
            WeakHashMap weakHashMap = o0.f6329a;
            setBackground(drawableB);
        }
        int i13 = R$styleable.NavigationView_drawerLayoutCornerSize;
        TypedArray typedArray = l3VarObtainTintedStyledAttributes.f796b;
        this.j = typedArray.getDimensionPixelSize(i13, 0);
        this.f4629i = typedArray.getInt(R$styleable.NavigationView_android_layout_gravity, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            w6.m mVarA = w6.m.b(context2, attributeSet, i7, i11).a();
            Drawable background = getBackground();
            w6.h hVar = new w6.h(mVarA);
            if (background instanceof ColorDrawable) {
                hVar.l(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.j(context2);
            WeakHashMap weakHashMap2 = o0.f6329a;
            setBackground(hVar);
        }
        int i14 = R$styleable.NavigationView_elevation;
        if (typedArray.hasValue(i14)) {
            setElevation(typedArray.getDimensionPixelSize(i14, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(R$styleable.NavigationView_android_fitsSystemWindows, false));
        this.f4624c = typedArray.getDimensionPixelSize(R$styleable.NavigationView_android_maxWidth, 0);
        int i15 = R$styleable.NavigationView_subheaderColor;
        ColorStateList colorStateListA2 = typedArray.hasValue(i15) ? l3VarObtainTintedStyledAttributes.a(i15) : null;
        int i16 = R$styleable.NavigationView_subheaderTextAppearance;
        int resourceId = typedArray.hasValue(i16) ? typedArray.getResourceId(i16, 0) : 0;
        if (resourceId == 0 && colorStateListA2 == null) {
            colorStateListA2 = a(R.attr.textColorSecondary);
        }
        int i17 = R$styleable.NavigationView_itemIconTint;
        if (typedArray.hasValue(i17)) {
            colorStateListA = l3VarObtainTintedStyledAttributes.a(i17);
        } else {
            colorStateListA = a(R.attr.textColorSecondary);
        }
        int i18 = R$styleable.NavigationView_itemTextAppearance;
        int resourceId2 = typedArray.hasValue(i18) ? typedArray.getResourceId(i18, 0) : 0;
        int i19 = R$styleable.NavigationView_itemIconSize;
        if (typedArray.hasValue(i19)) {
            setItemIconSize(typedArray.getDimensionPixelSize(i19, 0));
        }
        int i20 = R$styleable.NavigationView_itemTextColor;
        ColorStateList colorStateListA3 = typedArray.hasValue(i20) ? l3VarObtainTintedStyledAttributes.a(i20) : null;
        if (resourceId2 == 0 && colorStateListA3 == null) {
            colorStateListA3 = a(R.attr.textColorPrimary);
        }
        Drawable drawableB2 = l3VarObtainTintedStyledAttributes.b(R$styleable.NavigationView_itemBackground);
        if (drawableB2 == null && (typedArray.hasValue(R$styleable.NavigationView_itemShapeAppearance) || typedArray.hasValue(R$styleable.NavigationView_itemShapeAppearanceOverlay))) {
            drawableB2 = b(l3VarObtainTintedStyledAttributes, z7.d.f(getContext(), l3VarObtainTintedStyledAttributes, R$styleable.NavigationView_itemShapeFillColor));
            ColorStateList colorStateListF = z7.d.f(context2, l3VarObtainTintedStyledAttributes, R$styleable.NavigationView_itemRippleColor);
            if (colorStateListF != null) {
                navigationMenuPresenter.setItemForeground(new RippleDrawable(colorStateListF, null, b(l3VarObtainTintedStyledAttributes, null)));
            }
        }
        int i21 = R$styleable.NavigationView_itemHorizontalPadding;
        if (typedArray.hasValue(i21)) {
            i10 = 0;
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(i21, 0));
        } else {
            i10 = 0;
        }
        int i22 = R$styleable.NavigationView_itemVerticalPadding;
        if (typedArray.hasValue(i22)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(i22, i10));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetStart, i10));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetEnd, i10));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetStart, i10));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetEnd, i10));
        setTopInsetScrimEnabled(typedArray.getBoolean(R$styleable.NavigationView_topInsetScrimEnabled, this.f4627g));
        setBottomInsetScrimEnabled(typedArray.getBoolean(R$styleable.NavigationView_bottomInsetScrimEnabled, this.f4628h));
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
        int i23 = R$styleable.NavigationView_menu;
        if (typedArray.hasValue(i23)) {
            int resourceId3 = typedArray.getResourceId(i23, 0);
            navigationMenuPresenter.setUpdateSuspended(true);
            getMenuInflater().inflate(resourceId3, navigationMenu);
            navigationMenuPresenter.setUpdateSuspended(false);
            navigationMenuPresenter.updateMenuView(false);
        }
        int i24 = R$styleable.NavigationView_headerLayout;
        if (typedArray.hasValue(i24)) {
            navigationMenuPresenter.inflateHeaderView(typedArray.getResourceId(i24, 0));
        }
        l3VarObtainTintedStyledAttributes.g();
        this.f4626f = new t(1, this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f4626f);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f4622a.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f4623b.setCheckedItem((MenuItemImpl) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
