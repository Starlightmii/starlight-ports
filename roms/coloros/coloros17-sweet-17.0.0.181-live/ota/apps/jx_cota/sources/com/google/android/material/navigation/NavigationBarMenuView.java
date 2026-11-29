package com.google.android.material.navigation;

import a8.b0;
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
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.internal.TextScale;
import i0.o0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {
    public static final int[] C = {R.attr.state_checked};
    public static final int[] D = {-16842910};
    public f A;
    public MenuBuilder B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.transition.a f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f4588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0.d f4589c;
    public final SparseArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public NavigationBarItemView[] f4591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f4594i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ColorStateList f4596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f4599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SparseArray f4601q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4602r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4604t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4605u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4606v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4607w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public w6.m f4608x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4609y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f4610z;

    public NavigationBarMenuView(Context context) {
        super(context);
        this.f4589c = new h0.d(5);
        this.d = new SparseArray(5);
        this.f4592g = 0;
        this.f4593h = 0;
        this.f4601q = new SparseArray(5);
        this.f4602r = -1;
        this.f4603s = -1;
        this.f4609y = false;
        this.f4596l = b();
        if (isInEditMode()) {
            this.f4587a = null;
        } else {
            androidx.transition.a aVar = new androidx.transition.a();
            this.f4587a = aVar;
            aVar.h(0);
            Context context2 = getContext();
            int i7 = R$attr.motionDurationLong1;
            int integer = getResources().getInteger(R$integer.material_motion_duration_long_1);
            TypedValue typedValueZ = x1.b0.z(context2, i7);
            if (typedValueZ != null && typedValueZ.type == 16) {
                integer = typedValueZ.data;
            }
            aVar.f(integer);
            aVar.setInterpolator(com.bumptech.glide.d.s(getContext(), R$attr.motionEasingStandard, c6.a.f2693b));
            aVar.e(new TextScale());
        }
        this.f4588b = new b0(4, this);
        WeakHashMap weakHashMap = o0.f6329a;
        setImportantForAccessibility(1);
    }

    public static boolean e(int i7, int i10) {
        if (i7 == -1) {
            return i10 > 3;
        }
        return i7 == 0;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f4589c.a();
        return navigationBarItemView == null ? d(getContext()) : navigationBarItemView;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        d6.a aVar;
        int id = navigationBarItemView.getId();
        if (id == -1 || (aVar = (d6.a) this.f4601q.get(id)) == null) {
            return;
        }
        navigationBarItemView.setBadge(aVar);
    }

    public final void a() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f4589c.c(navigationBarItemView);
                    if (navigationBarItemView.B != null) {
                        ImageView imageView = navigationBarItemView.f4571k;
                        if (imageView != null) {
                            navigationBarItemView.setClipChildren(true);
                            navigationBarItemView.setClipToPadding(true);
                            d6.a aVar = navigationBarItemView.B;
                            if (aVar != null) {
                                WeakReference weakReference = aVar.f5501m;
                                if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                                    WeakReference weakReference2 = aVar.f5501m;
                                    (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        navigationBarItemView.B = null;
                    }
                    navigationBarItemView.f4576p = null;
                    navigationBarItemView.f4582v = 0.0f;
                    navigationBarItemView.f4563a = false;
                }
            }
        }
        if (this.B.size() == 0) {
            this.f4592g = 0;
            this.f4593h = 0;
            this.f4591f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            hashSet.add(Integer.valueOf(this.B.getItem(i7).getItemId()));
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f4601q;
            if (i10 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i10);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i10++;
        }
        this.f4591f = new NavigationBarItemView[this.B.size()];
        boolean zE = e(this.f4590e, this.B.getVisibleItems().size());
        for (int i11 = 0; i11 < this.B.size(); i11++) {
            this.A.f4638b = true;
            this.B.getItem(i11).setCheckable(true);
            this.A.f4638b = false;
            NavigationBarItemView newItem = getNewItem();
            this.f4591f[i11] = newItem;
            newItem.setIconTintList(this.f4594i);
            newItem.setIconSize(this.j);
            newItem.setTextColor(this.f4596l);
            newItem.setTextAppearanceInactive(this.f4597m);
            newItem.setTextAppearanceActive(this.f4598n);
            newItem.setTextColor(this.f4595k);
            int i12 = this.f4602r;
            if (i12 != -1) {
                newItem.setItemPaddingTop(i12);
            }
            int i13 = this.f4603s;
            if (i13 != -1) {
                newItem.setItemPaddingBottom(i13);
            }
            newItem.setActiveIndicatorWidth(this.f4605u);
            newItem.setActiveIndicatorHeight(this.f4606v);
            newItem.setActiveIndicatorMarginHorizontal(this.f4607w);
            newItem.setActiveIndicatorDrawable(c());
            newItem.setActiveIndicatorResizeable(this.f4609y);
            newItem.setActiveIndicatorEnabled(this.f4604t);
            Drawable drawable = this.f4599o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f4600p);
            }
            newItem.setShifting(zE);
            newItem.setLabelVisibilityMode(this.f4590e);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.B.getItem(i11);
            newItem.initialize(menuItemImpl, 0);
            newItem.setItemPosition(i11);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.d.get(itemId));
            newItem.setOnClickListener(this.f4588b);
            int i14 = this.f4592g;
            if (i14 != 0 && itemId == i14) {
                this.f4593h = i11;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.B.size() - 1, this.f4593h);
        this.f4593h = iMin;
        this.B.getItem(iMin).setChecked(true);
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListQ = x1.d.q(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i7 = typedValue.data;
        int defaultColor = colorStateListQ.getDefaultColor();
        int[] iArr = D;
        return new ColorStateList(new int[][]{iArr, C, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListQ.getColorForState(iArr, defaultColor), i7, defaultColor});
    }

    public final w6.h c() {
        if (this.f4608x == null || this.f4610z == null) {
            return null;
        }
        w6.h hVar = new w6.h(this.f4608x);
        hVar.l(this.f4610z);
        return hVar;
    }

    public abstract NavigationBarItemView d(Context context);

    public SparseArray<d6.a> getBadgeDrawables() {
        return this.f4601q;
    }

    public ColorStateList getIconTintList() {
        return this.f4594i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f4610z;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f4604t;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f4606v;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f4607w;
    }

    public w6.m getItemActiveIndicatorShapeAppearance() {
        return this.f4608x;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f4605u;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f4599o : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f4600p;
    }

    public int getItemIconSize() {
        return this.j;
    }

    public int getItemPaddingBottom() {
        return this.f4603s;
    }

    public int getItemPaddingTop() {
        return this.f4602r;
    }

    public int getItemTextAppearanceActive() {
        return this.f4598n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f4597m;
    }

    public ColorStateList getItemTextColor() {
        return this.f4595k;
    }

    public int getLabelVisibilityMode() {
        return this.f4590e;
    }

    public MenuBuilder getMenu() {
        return this.B;
    }

    public int getSelectedItemId() {
        return this.f4592g;
    }

    public int getSelectedItemPosition() {
        return this.f4593h;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void initialize(MenuBuilder menuBuilder) {
        this.B = menuBuilder;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(1, this.B.getVisibleItems().size(), 1).f8511a);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f4594i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f4610z = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f4604t = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i7) {
        this.f4606v = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i7);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i7) {
        this.f4607w = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i7);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f4609y = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(w6.m mVar) {
        this.f4608x = mVar;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(c());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i7) {
        this.f4605u = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i7);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f4599o = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i7) {
        this.f4600p = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i7);
            }
        }
    }

    public void setItemIconSize(int i7) {
        this.j = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i7);
            }
        }
    }

    public void setItemPaddingBottom(int i7) {
        this.f4603s = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i7);
            }
        }
    }

    public void setItemPaddingTop(int i7) {
        this.f4602r = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i7);
            }
        }
    }

    public void setItemTextAppearanceActive(int i7) {
        this.f4598n = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i7);
                ColorStateList colorStateList = this.f4595k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i7) {
        this.f4597m = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i7);
                ColorStateList colorStateList = this.f4595k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4595k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f4591f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i7) {
        this.f4590e = i7;
    }

    public void setPresenter(f fVar) {
        this.A = fVar;
    }
}
