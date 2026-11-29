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
import androidx.appcompat.widget.l3;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f4613f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NavigationBarMenuView f4615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4616c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.i f4617e;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f4618a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4618a = parcel.readBundle(classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeBundle(this.f4618a);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        f fVar = new f();
        fVar.f4638b = false;
        this.f4616c = fVar;
        Context context2 = getContext();
        int[] iArr = R$styleable.NavigationBarView;
        int i11 = R$styleable.NavigationBarView_itemTextAppearanceInactive;
        int i12 = R$styleable.NavigationBarView_itemTextAppearanceActive;
        l3 l3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, iArr, i7, i10, i11, i12);
        d dVar = new d(context2, getClass(), getMaxItemCount());
        this.f4614a = dVar;
        NavigationBarMenuView navigationBarMenuViewA = a(context2);
        this.f4615b = navigationBarMenuViewA;
        fVar.f4637a = navigationBarMenuViewA;
        fVar.f4639c = 1;
        navigationBarMenuViewA.setPresenter(fVar);
        dVar.addMenuPresenter(fVar);
        getContext();
        fVar.f4637a.B = dVar;
        int i13 = R$styleable.NavigationBarView_itemIconTint;
        if (l3VarObtainTintedStyledAttributes.f796b.hasValue(i13)) {
            navigationBarMenuViewA.setIconTintList(l3VarObtainTintedStyledAttributes.a(i13));
        } else {
            navigationBarMenuViewA.setIconTintList(navigationBarMenuViewA.b());
        }
        int i14 = R$styleable.NavigationBarView_itemIconSize;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_bar_item_default_icon_size);
        TypedArray typedArray = l3VarObtainTintedStyledAttributes.f796b;
        setItemIconSize(typedArray.getDimensionPixelSize(i14, dimensionPixelSize));
        if (typedArray.hasValue(i11)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(i11, 0));
        }
        if (typedArray.hasValue(i12)) {
            setItemTextAppearanceActive(typedArray.getResourceId(i12, 0));
        }
        int i15 = R$styleable.NavigationBarView_itemTextColor;
        if (typedArray.hasValue(i15)) {
            setItemTextColor(l3VarObtainTintedStyledAttributes.a(i15));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            w6.h hVar = new w6.h();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                hVar.l(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.j(context2);
            WeakHashMap weakHashMap = o0.f6329a;
            setBackground(hVar);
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
        b0.a.h(getBackground().mutate(), z7.d.f(context2, l3VarObtainTintedStyledAttributes, R$styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(typedArray.getInteger(R$styleable.NavigationBarView_labelVisibilityMode, -1));
        int resourceId = typedArray.getResourceId(R$styleable.NavigationBarView_itemBackground, 0);
        if (resourceId != 0) {
            navigationBarMenuViewA.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(z7.d.f(context2, l3VarObtainTintedStyledAttributes, R$styleable.NavigationBarView_itemRippleColor));
        }
        int resourceId2 = typedArray.getResourceId(R$styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, R$styleable.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(w6.m.a(context2, typedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0, new w6.a(0)).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        int i19 = R$styleable.NavigationBarView_menu;
        if (typedArray.hasValue(i19)) {
            int resourceId3 = typedArray.getResourceId(i19, 0);
            fVar.f4638b = true;
            getMenuInflater().inflate(resourceId3, dVar);
            fVar.f4638b = false;
            fVar.updateMenuView(true);
        }
        l3VarObtainTintedStyledAttributes.g();
        addView(navigationBarMenuViewA);
        dVar.setCallback(new g(this));
    }

    private MenuInflater getMenuInflater() {
        if (this.f4617e == null) {
            this.f4617e = new g.i(getContext());
        }
        return this.f4617e;
    }

    public abstract NavigationBarMenuView a(Context context);

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f4615b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f4615b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f4615b.getItemActiveIndicatorMarginHorizontal();
    }

    public w6.m getItemActiveIndicatorShapeAppearance() {
        return this.f4615b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f4615b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f4615b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f4615b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f4615b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f4615b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f4615b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f4615b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.d;
    }

    public int getItemTextAppearanceActive() {
        return this.f4615b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f4615b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f4615b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f4615b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f4614a;
    }

    public MenuView getMenuView() {
        return this.f4615b;
    }

    public f getPresenter() {
        return this.f4616c;
    }

    public int getSelectedItemId() {
        return this.f4615b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.v(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4614a.restorePresenterStates(savedState.f4618a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f4618a = bundle;
        this.f4614a.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        t2.d.s(this, f2);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f4615b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f4615b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i7) {
        this.f4615b.setItemActiveIndicatorHeight(i7);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i7) {
        this.f4615b.setItemActiveIndicatorMarginHorizontal(i7);
    }

    public void setItemActiveIndicatorShapeAppearance(w6.m mVar) {
        this.f4615b.setItemActiveIndicatorShapeAppearance(mVar);
    }

    public void setItemActiveIndicatorWidth(int i7) {
        this.f4615b.setItemActiveIndicatorWidth(i7);
    }

    public void setItemBackground(Drawable drawable) {
        this.f4615b.setItemBackground(drawable);
        this.d = null;
    }

    public void setItemBackgroundResource(int i7) {
        this.f4615b.setItemBackgroundRes(i7);
        this.d = null;
    }

    public void setItemIconSize(int i7) {
        this.f4615b.setItemIconSize(i7);
    }

    public void setItemIconSizeRes(int i7) {
        setItemIconSize(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f4615b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i7) {
        this.f4615b.setItemPaddingBottom(i7);
    }

    public void setItemPaddingTop(int i7) {
        this.f4615b.setItemPaddingTop(i7);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2 = this.d;
        NavigationBarMenuView navigationBarMenuView = this.f4615b;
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
            navigationBarMenuView.setItemBackground(new RippleDrawable(u6.a.a(colorStateList), null, null));
        }
    }

    public void setItemTextAppearanceActive(int i7) {
        this.f4615b.setItemTextAppearanceActive(i7);
    }

    public void setItemTextAppearanceInactive(int i7) {
        this.f4615b.setItemTextAppearanceInactive(i7);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4615b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i7) {
        NavigationBarMenuView navigationBarMenuView = this.f4615b;
        if (navigationBarMenuView.getLabelVisibilityMode() != i7) {
            navigationBarMenuView.setLabelVisibilityMode(i7);
            this.f4616c.updateMenuView(false);
        }
    }

    public void setOnItemReselectedListener(h hVar) {
    }

    public void setOnItemSelectedListener(i iVar) {
    }

    public void setSelectedItemId(int i7) {
        d dVar = this.f4614a;
        MenuItem menuItemFindItem = dVar.findItem(i7);
        if (menuItemFindItem == null || dVar.performItemAction(menuItemFindItem, this.f4616c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
