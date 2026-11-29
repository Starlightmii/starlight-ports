package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.n3;
import androidx.core.view.e0;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f5635f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NavigationBarMenuView f5637b;
    public final f c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.i f5638e;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f5639a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5639a = parcel.readBundle(classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeBundle(this.f5639a);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        f fVar = new f();
        fVar.f5659b = false;
        this.c = fVar;
        Context context2 = getContext();
        int[] iArr = R$styleable.NavigationBarView;
        int i11 = R$styleable.NavigationBarView_itemTextAppearanceInactive;
        int i12 = R$styleable.NavigationBarView_itemTextAppearanceActive;
        n3 n3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, iArr, i9, i10, i11, i12);
        d dVar = new d(context2, getClass(), getMaxItemCount());
        this.f5636a = dVar;
        NavigationBarMenuView navigationBarMenuViewA = a(context2);
        this.f5637b = navigationBarMenuViewA;
        fVar.f5658a = navigationBarMenuViewA;
        fVar.c = 1;
        navigationBarMenuViewA.setPresenter(fVar);
        dVar.addMenuPresenter(fVar);
        getContext();
        fVar.f5658a.H = dVar;
        int i13 = R$styleable.NavigationBarView_itemIconTint;
        if (n3VarObtainTintedStyledAttributes.f820b.hasValue(i13)) {
            navigationBarMenuViewA.setIconTintList(n3VarObtainTintedStyledAttributes.a(i13));
        } else {
            navigationBarMenuViewA.setIconTintList(navigationBarMenuViewA.b());
        }
        int i14 = R$styleable.NavigationBarView_itemIconSize;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_bar_item_default_icon_size);
        TypedArray typedArray = n3VarObtainTintedStyledAttributes.f820b;
        setItemIconSize(typedArray.getDimensionPixelSize(i14, dimensionPixelSize));
        if (typedArray.hasValue(i11)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(i11, 0));
        }
        if (typedArray.hasValue(i12)) {
            setItemTextAppearanceActive(typedArray.getResourceId(i12, 0));
        }
        int i15 = R$styleable.NavigationBarView_itemTextColor;
        if (typedArray.hasValue(i15)) {
            setItemTextColor(n3VarObtainTintedStyledAttributes.a(i15));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            i6.h hVar = new i6.h();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                hVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.j(context2);
            WeakHashMap weakHashMap = t0.f1408a;
            e0.q(this, hVar);
        }
        int i16 = R$styleable.NavigationBarView_itemPaddingTop;
        if (typedArray.hasValue(i16)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(i16, 0));
        }
        int i17 = R$styleable.NavigationBarView_itemPaddingBottom;
        if (typedArray.hasValue(i17)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(i17, 0));
        }
        int i18 = R$styleable.NavigationBarView_elevation;
        if (typedArray.hasValue(i18)) {
            setElevation(typedArray.getDimensionPixelSize(i18, 0));
        }
        v.b.h(getBackground().mutate(), hg.c.q(context2, n3VarObtainTintedStyledAttributes, R$styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(typedArray.getInteger(R$styleable.NavigationBarView_labelVisibilityMode, -1));
        int resourceId = typedArray.getResourceId(R$styleable.NavigationBarView_itemBackground, 0);
        if (resourceId != 0) {
            navigationBarMenuViewA.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(hg.c.q(context2, n3VarObtainTintedStyledAttributes, R$styleable.NavigationBarView_itemRippleColor));
        }
        int resourceId2 = typedArray.getResourceId(R$styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, R$styleable.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(i6.m.a(context2, typedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0, new i6.a(0)).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        int i19 = R$styleable.NavigationBarView_menu;
        if (typedArray.hasValue(i19)) {
            int resourceId3 = typedArray.getResourceId(i19, 0);
            fVar.f5659b = true;
            getMenuInflater().inflate(resourceId3, dVar);
            fVar.f5659b = false;
            fVar.updateMenuView(true);
        }
        n3VarObtainTintedStyledAttributes.g();
        addView(navigationBarMenuViewA);
        dVar.setCallback(new g(this));
    }

    private MenuInflater getMenuInflater() {
        if (this.f5638e == null) {
            this.f5638e = new g.i(getContext());
        }
        return this.f5638e;
    }

    public abstract NavigationBarMenuView a(Context context);

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f5637b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f5637b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f5637b.getItemActiveIndicatorMarginHorizontal();
    }

    public i6.m getItemActiveIndicatorShapeAppearance() {
        return this.f5637b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f5637b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f5637b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f5637b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f5637b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f5637b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f5637b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f5637b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.d;
    }

    public int getItemTextAppearanceActive() {
        return this.f5637b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f5637b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f5637b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f5637b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f5636a;
    }

    public MenuView getMenuView() {
        return this.f5637b;
    }

    public f getPresenter() {
        return this.c;
    }

    public int getSelectedItemId() {
        return this.f5637b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.O(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5636a.restorePresenterStates(savedState.f5639a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f5639a = bundle;
        this.f5636a.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        a.a.M(this, f3);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f5637b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f5637b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i9) {
        this.f5637b.setItemActiveIndicatorHeight(i9);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i9) {
        this.f5637b.setItemActiveIndicatorMarginHorizontal(i9);
    }

    public void setItemActiveIndicatorShapeAppearance(i6.m mVar) {
        this.f5637b.setItemActiveIndicatorShapeAppearance(mVar);
    }

    public void setItemActiveIndicatorWidth(int i9) {
        this.f5637b.setItemActiveIndicatorWidth(i9);
    }

    public void setItemBackground(Drawable drawable) {
        this.f5637b.setItemBackground(drawable);
        this.d = null;
    }

    public void setItemBackgroundResource(int i9) {
        this.f5637b.setItemBackgroundRes(i9);
        this.d = null;
    }

    public void setItemIconSize(int i9) {
        this.f5637b.setItemIconSize(i9);
    }

    public void setItemIconSizeRes(int i9) {
        setItemIconSize(getResources().getDimensionPixelSize(i9));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f5637b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i9) {
        this.f5637b.setItemPaddingBottom(i9);
    }

    public void setItemPaddingTop(int i9) {
        this.f5637b.setItemPaddingTop(i9);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2 = this.d;
        NavigationBarMenuView navigationBarMenuView = this.f5637b;
        if (colorStateList2 == colorStateList) {
            if (colorStateList != null || navigationBarMenuView.getItemBackground() == null) {
                return;
            }
            navigationBarMenuView.setItemBackground(null);
            return;
        }
        this.d = colorStateList;
        if (colorStateList == null) {
            navigationBarMenuView.setItemBackground(null);
        } else {
            navigationBarMenuView.setItemBackground(new RippleDrawable(g6.a.a(colorStateList), null, null));
        }
    }

    public void setItemTextAppearanceActive(int i9) {
        this.f5637b.setItemTextAppearanceActive(i9);
    }

    public void setItemTextAppearanceInactive(int i9) {
        this.f5637b.setItemTextAppearanceInactive(i9);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f5637b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i9) {
        NavigationBarMenuView navigationBarMenuView = this.f5637b;
        if (navigationBarMenuView.getLabelVisibilityMode() != i9) {
            navigationBarMenuView.setLabelVisibilityMode(i9);
            this.c.updateMenuView(false);
        }
    }

    public void setOnItemReselectedListener(h hVar) {
    }

    public void setOnItemSelectedListener(i iVar) {
    }

    public void setSelectedItemId(int i9) {
        d dVar = this.f5636a;
        MenuItem menuItemFindItem = dVar.findItem(i9);
        if (menuItemFindItem == null || dVar.performItemAction(menuItemFindItem, this.c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
