package com.google.android.material.navigation;

import a2.a0;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.internal.TextScale;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {
    public static final int[] I = {R.attr.state_checked};
    public static final int[] J = {-16842910};
    public int A;
    public int B;
    public int C;
    public i6.m D;
    public boolean E;
    public ColorStateList F;
    public f G;
    public MenuBuilder H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.transition.a f5616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f5617b;
    public final androidx.core.util.f c;
    public final SparseArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public NavigationBarItemView[] f5619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f5622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5623j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f5624p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ColorStateList f5625r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5626s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5627t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f5628u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5629v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SparseArray f5630w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5631y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5632z;

    public NavigationBarMenuView(Context context) {
        super(context);
        this.c = new androidx.core.util.f(5);
        this.d = new SparseArray(5);
        this.f5620g = 0;
        this.f5621h = 0;
        this.f5630w = new SparseArray(5);
        this.x = -1;
        this.f5631y = -1;
        this.E = false;
        this.f5625r = b();
        if (isInEditMode()) {
            this.f5616a = null;
        } else {
            androidx.transition.a aVar = new androidx.transition.a();
            this.f5616a = aVar;
            aVar.i(0);
            Context context2 = getContext();
            int i9 = R$attr.motionDurationLong1;
            int integer = getResources().getInteger(R$integer.material_motion_duration_long_1);
            TypedValue typedValueU = e9.a.U(i9, context2);
            if (typedValueU != null && typedValueU.type == 16) {
                integer = typedValueU.data;
            }
            aVar.g(integer);
            aVar.setInterpolator(u4.d.a0(getContext(), R$attr.motionEasingStandard, n5.a.f11831b));
            aVar.f(new TextScale());
        }
        this.f5617b = new a0(this, 6);
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(this, 1);
    }

    public static boolean e(int i9, int i10) {
        if (i9 == -1) {
            if (i10 <= 3) {
                return false;
            }
        } else if (i9 != 0) {
            return false;
        }
        return true;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.c.b();
        return navigationBarItemView == null ? d(getContext()) : navigationBarItemView;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        o5.a aVar;
        int id2 = navigationBarItemView.getId();
        if (id2 == -1 || (aVar = (o5.a) this.f5630w.get(id2)) == null) {
            return;
        }
        navigationBarItemView.setBadge(aVar);
    }

    public final void a() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.c.a(navigationBarItemView);
                    if (navigationBarItemView.H != null) {
                        ImageView imageView = navigationBarItemView.f5607p;
                        if (imageView != null) {
                            navigationBarItemView.setClipChildren(true);
                            navigationBarItemView.setClipToPadding(true);
                            o5.a aVar = navigationBarItemView.H;
                            if (aVar != null) {
                                WeakReference weakReference = aVar.f12007s;
                                if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                                    WeakReference weakReference2 = aVar.f12007s;
                                    (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        navigationBarItemView.H = null;
                    }
                    navigationBarItemView.f5612v = null;
                    navigationBarItemView.B = 0.0f;
                    navigationBarItemView.f5599a = false;
                }
            }
        }
        if (this.H.size() == 0) {
            this.f5620g = 0;
            this.f5621h = 0;
            this.f5619f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i9 = 0; i9 < this.H.size(); i9++) {
            hashSet.add(Integer.valueOf(this.H.getItem(i9).getItemId()));
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f5630w;
            if (i10 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i10);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i10++;
        }
        this.f5619f = new NavigationBarItemView[this.H.size()];
        boolean zE = e(this.f5618e, this.H.getVisibleItems().size());
        for (int i11 = 0; i11 < this.H.size(); i11++) {
            this.G.f5659b = true;
            this.H.getItem(i11).setCheckable(true);
            this.G.f5659b = false;
            NavigationBarItemView newItem = getNewItem();
            this.f5619f[i11] = newItem;
            newItem.setIconTintList(this.f5622i);
            newItem.setIconSize(this.f5623j);
            newItem.setTextColor(this.f5625r);
            newItem.setTextAppearanceInactive(this.f5626s);
            newItem.setTextAppearanceActive(this.f5627t);
            newItem.setTextColor(this.f5624p);
            int i12 = this.x;
            if (i12 != -1) {
                newItem.setItemPaddingTop(i12);
            }
            int i13 = this.f5631y;
            if (i13 != -1) {
                newItem.setItemPaddingBottom(i13);
            }
            newItem.setActiveIndicatorWidth(this.A);
            newItem.setActiveIndicatorHeight(this.B);
            newItem.setActiveIndicatorMarginHorizontal(this.C);
            newItem.setActiveIndicatorDrawable(c());
            newItem.setActiveIndicatorResizeable(this.E);
            newItem.setActiveIndicatorEnabled(this.f5632z);
            Drawable drawable = this.f5628u;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f5629v);
            }
            newItem.setShifting(zE);
            newItem.setLabelVisibilityMode(this.f5618e);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.H.getItem(i11);
            newItem.initialize(menuItemImpl, 0);
            newItem.setItemPosition(i11);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.d.get(itemId));
            newItem.setOnClickListener(this.f5617b);
            int i14 = this.f5620g;
            if (i14 != 0 && itemId == i14) {
                this.f5621h = i11;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.H.size() - 1, this.f5621h);
        this.f5621h = iMin;
        this.H.getItem(iMin).setChecked(true);
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListC = r.g.c(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i9 = typedValue.data;
        int defaultColor = colorStateListC.getDefaultColor();
        int[] iArr = J;
        return new ColorStateList(new int[][]{iArr, I, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListC.getColorForState(iArr, defaultColor), i9, defaultColor});
    }

    public final i6.h c() {
        if (this.D == null || this.F == null) {
            return null;
        }
        i6.h hVar = new i6.h(this.D);
        hVar.m(this.F);
        return hVar;
    }

    public abstract NavigationBarItemView d(Context context);

    public SparseArray<o5.a> getBadgeDrawables() {
        return this.f5630w;
    }

    public ColorStateList getIconTintList() {
        return this.f5622i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.F;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f5632z;
    }

    public int getItemActiveIndicatorHeight() {
        return this.B;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.C;
    }

    public i6.m getItemActiveIndicatorShapeAppearance() {
        return this.D;
    }

    public int getItemActiveIndicatorWidth() {
        return this.A;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f5628u : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f5629v;
    }

    public int getItemIconSize() {
        return this.f5623j;
    }

    public int getItemPaddingBottom() {
        return this.f5631y;
    }

    public int getItemPaddingTop() {
        return this.x;
    }

    public int getItemTextAppearanceActive() {
        return this.f5627t;
    }

    public int getItemTextAppearanceInactive() {
        return this.f5626s;
    }

    public ColorStateList getItemTextColor() {
        return this.f5624p;
    }

    public int getLabelVisibilityMode() {
        return this.f5618e;
    }

    public MenuBuilder getMenu() {
        return this.H;
    }

    public int getSelectedItemId() {
        return this.f5620g;
    }

    public int getSelectedItemPosition() {
        return this.f5621h;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void initialize(MenuBuilder menuBuilder) {
        this.H = menuBuilder;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(1, this.H.getVisibleItems().size(), 1).f31a);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f5622i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f5632z = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i9) {
        this.B = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i9);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i9) {
        this.C = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i9);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.E = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(i6.m mVar) {
        this.D = mVar;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i9) {
        this.A = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i9);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f5628u = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i9) {
        this.f5629v = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i9);
            }
        }
    }

    public void setItemIconSize(int i9) {
        this.f5623j = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i9);
            }
        }
    }

    public void setItemPaddingBottom(int i9) {
        this.f5631y = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i9);
            }
        }
    }

    public void setItemPaddingTop(int i9) {
        this.x = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i9);
            }
        }
    }

    public void setItemTextAppearanceActive(int i9) {
        this.f5627t = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i9);
                ColorStateList colorStateList = this.f5624p;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i9) {
        this.f5626s = i9;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i9);
                ColorStateList colorStateList = this.f5624p;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f5624p = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f5619f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i9) {
        this.f5618e = i9;
    }

    public void setPresenter(f fVar) {
        this.G = fVar;
    }
}
