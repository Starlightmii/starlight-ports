package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.x3;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$string;
import com.google.android.material.R$styleable;
import i0.h0;
import i0.o0;
import i0.w;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.ItemView {
    public static final int[] C = {R.attr.state_checked};
    public static final b D = new b();
    public static final c E = new c();
    public int A;
    public d6.a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4565c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f4570i;
    public final View j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f4571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewGroup f4572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f4573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f4574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItemImpl f4576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f4577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f4578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f4579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f4580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f4581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4582v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4583w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4584x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4585y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4586z;

    public NavigationBarItemView(Context context) {
        super(context);
        this.f4563a = false;
        this.f4575o = -1;
        this.f4581u = D;
        this.f4582v = 0.0f;
        this.f4583w = false;
        this.f4584x = 0;
        this.f4585y = 0;
        this.f4586z = false;
        this.A = 0;
        int i7 = 1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f4570i = (FrameLayout) findViewById(R$id.navigation_bar_item_icon_container);
        this.j = findViewById(R$id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        this.f4571k = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.navigation_bar_item_labels_group);
        this.f4572l = viewGroup;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.f4573m = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.f4574n = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f4564b = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f4565c = viewGroup.getPaddingBottom();
        WeakHashMap weakHashMap = o0.f6329a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new b7.a(i7, this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public static void c(TextView textView, int i7) {
        int iRound;
        textView.setTextAppearance(i7);
        Context context = textView.getContext();
        if (i7 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.TextAppearance);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(R$styleable.TextAppearance_android_textSize, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void d(View view, float f2, float f10, int i7) {
        view.setScaleX(f2);
        view.setScaleY(f10);
        view.setVisibility(i7);
    }

    public static void e(View view, int i7, int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i7;
        layoutParams.bottomMargin = i7;
        layoutParams.gravity = i10;
        view.setLayoutParams(layoutParams);
    }

    public static void g(View view, int i7) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i7);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f4570i;
        return frameLayout != null ? frameLayout : this.f4571k;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i7 = 0;
        for (int i10 = 0; i10 < iIndexOfChild; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i7++;
            }
        }
        return i7;
    }

    private int getSuggestedIconHeight() {
        d6.a aVar = this.B;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        return this.f4571k.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        d6.a aVar = this.B;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.B.f5494e.f5503b.f4223m.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f4571k.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public final void a(float f2, float f10) {
        this.d = f2 - f10;
        this.f4566e = (f10 * 1.0f) / f2;
        this.f4567f = (f2 * 1.0f) / f10;
    }

    public final void b(float f2, float f10) {
        View view = this.j;
        if (view != null) {
            b bVar = this.f4581u;
            bVar.getClass();
            view.setScaleX(c6.a.a(0.4f, 1.0f, f2));
            view.setScaleY(bVar.a(f2, f10));
            view.setAlpha(c6.a.b(0.0f, 1.0f, f10 == 0.0f ? 0.8f : 0.0f, f10 == 0.0f ? 1.0f : 0.2f, f2));
        }
        this.f4582v = f2;
    }

    public final void f(int i7) {
        View view = this.j;
        if (view == null) {
            return;
        }
        int iMin = Math.min(this.f4584x, i7 - (this.A * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f4586z && this.f4568g == 2) ? iMin : this.f4585y;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.j;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public d6.a getBadge() {
        return this.B;
    }

    public int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f4576p;
    }

    public int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f4575o;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f4572l;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f4572l;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void initialize(MenuItemImpl menuItemImpl, int i7) {
        this.f4576p = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        x3.a(this, !TextUtils.isEmpty(menuItemImpl.getTooltipText()) ? menuItemImpl.getTooltipText() : menuItemImpl.getTitle());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        this.f4563a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        MenuItemImpl menuItemImpl = this.f4576p;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f4576p.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        d6.a aVar = this.B;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.f4576p.getTitle();
            if (!TextUtils.isEmpty(this.f4576p.getContentDescription())) {
                title = this.f4576p.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.B.b()));
        }
        accessibilityNodeInfo.setCollectionItemInfo(j0.f.a(0, 1, getItemVisiblePosition(), 1, isSelected()).f6406a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j0.b.f6395g.f6403a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R$string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        post(new a8.c(i7, 5, this));
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean prefersCondensedTitle() {
        return false;
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.j;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f4583w = z10;
        View view = this.j;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i7) {
        this.f4585y = i7;
        f(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i7) {
        this.A = i7;
        f(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f4586z = z10;
    }

    public void setActiveIndicatorWidth(int i7) {
        this.f4584x = i7;
        f(getWidth());
    }

    public void setBadge(d6.a aVar) {
        d6.a aVar2 = this.B;
        if (aVar2 == aVar) {
            return;
        }
        boolean z10 = aVar2 != null;
        ImageView imageView = this.f4571k;
        if (z10 && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.B != null) {
                setClipChildren(true);
                setClipToPadding(true);
                d6.a aVar3 = this.B;
                if (aVar3 != null) {
                    WeakReference weakReference = aVar3.f5501m;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar3.f5501m;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.B = null;
            }
        }
        this.B = aVar;
        if (imageView == null || aVar == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        d6.a aVar4 = this.B;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.e(imageView, null);
        WeakReference weakReference3 = aVar4.f5501m;
        if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) == null) {
            imageView.getOverlay().add(aVar4);
        } else {
            WeakReference weakReference4 = aVar4.f5501m;
            (weakReference4 != null ? (FrameLayout) weakReference4.get() : null).setForeground(aVar4);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z10) {
        TextView textView = this.f4574n;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f4573m;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f2 = z10 ? 1.0f : 0.0f;
        if (this.f4583w && this.f4563a) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.f4580t;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f4580t = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f4582v, f2);
                this.f4580t = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new a(this, f2));
                this.f4580t.setInterpolator(com.bumptech.glide.d.s(getContext(), R$attr.motionEasingStandard, c6.a.f2693b));
                ValueAnimator valueAnimator2 = this.f4580t;
                Context context = getContext();
                int i7 = R$attr.motionDurationLong1;
                int integer = getResources().getInteger(R$integer.material_motion_duration_long_1);
                TypedValue typedValueZ = b0.z(context, i7);
                if (typedValueZ != null && typedValueZ.type == 16) {
                    integer = typedValueZ.data;
                }
                valueAnimator2.setDuration(integer);
                this.f4580t.start();
            } else {
                b(f2, f2);
            }
        } else {
            b(f2, f2);
        }
        int i10 = this.f4568g;
        ViewGroup viewGroup = this.f4572l;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    e(getIconOrContainer(), this.f4564b, 49);
                    g(viewGroup, this.f4565c);
                    textView.setVisibility(0);
                } else {
                    e(getIconOrContainer(), this.f4564b, 17);
                    g(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i10 == 1) {
                g(viewGroup, this.f4565c);
                if (z10) {
                    e(getIconOrContainer(), (int) (this.f4564b + this.d), 49);
                    d(textView, 1.0f, 1.0f, 0);
                    float f10 = this.f4566e;
                    d(textView2, f10, f10, 4);
                } else {
                    e(getIconOrContainer(), this.f4564b, 49);
                    float f11 = this.f4567f;
                    d(textView, f11, f11, 4);
                    d(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                e(getIconOrContainer(), this.f4564b, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f4569h) {
            if (z10) {
                e(getIconOrContainer(), this.f4564b, 49);
                g(viewGroup, this.f4565c);
                textView.setVisibility(0);
            } else {
                e(getIconOrContainer(), this.f4564b, 17);
                g(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            g(viewGroup, this.f4565c);
            if (z10) {
                e(getIconOrContainer(), (int) (this.f4564b + this.d), 49);
                d(textView, 1.0f, 1.0f, 0);
                float f12 = this.f4566e;
                d(textView2, f12, f12, 4);
            } else {
                e(getIconOrContainer(), this.f4564b, 49);
                float f13 = this.f4567f;
                d(textView, f13, f13, 4);
                d(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.ItemView
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f4573m.setEnabled(z10);
        this.f4574n.setEnabled(z10);
        this.f4571k.setEnabled(z10);
        if (!z10) {
            WeakHashMap weakHashMap = o0.f6329a;
            h0.d(this, null);
        } else {
            PointerIcon pointerIconB = w.b(getContext(), 1002);
            WeakHashMap weakHashMap2 = o0.f6329a;
            h0.d(this, pointerIconB);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        if (drawable == this.f4578r) {
            return;
        }
        this.f4578r = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f4579s = drawable;
            ColorStateList colorStateList = this.f4577q;
            if (colorStateList != null) {
                b0.a.h(drawable, colorStateList);
            }
        }
        this.f4571k.setImageDrawable(drawable);
    }

    public void setIconSize(int i7) {
        ImageView imageView = this.f4571k;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i7;
        layoutParams.height = i7;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f4577q = colorStateList;
        if (this.f4576p == null || (drawable = this.f4579s) == null) {
            return;
        }
        b0.a.h(drawable, colorStateList);
        this.f4579s.invalidateSelf();
    }

    public void setItemBackground(int i7) {
        setItemBackground(i7 == 0 ? null : y.a.b(getContext(), i7));
    }

    public void setItemPaddingBottom(int i7) {
        if (this.f4565c != i7) {
            this.f4565c = i7;
            MenuItemImpl menuItemImpl = this.f4576p;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i7) {
        if (this.f4564b != i7) {
            this.f4564b = i7;
            MenuItemImpl menuItemImpl = this.f4576p;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPosition(int i7) {
        this.f4575o = i7;
    }

    public void setLabelVisibilityMode(int i7) {
        if (this.f4568g != i7) {
            this.f4568g = i7;
            if (this.f4586z && i7 == 2) {
                this.f4581u = E;
            } else {
                this.f4581u = D;
            }
            f(getWidth());
            MenuItemImpl menuItemImpl = this.f4576p;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setShifting(boolean z10) {
        if (this.f4569h != z10) {
            this.f4569h = z10;
            MenuItemImpl menuItemImpl = this.f4576p;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void setShortcut(boolean z10, char c5) {
    }

    public void setTextAppearanceActive(int i7) {
        TextView textView = this.f4574n;
        c(textView, i7);
        a(this.f4573m.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i7) {
        TextView textView = this.f4573m;
        c(textView, i7);
        a(textView.getTextSize(), this.f4574n.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f4573m.setTextColor(colorStateList);
            this.f4574n.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        this.f4573m.setText(charSequence);
        this.f4574n.setText(charSequence);
        MenuItemImpl menuItemImpl = this.f4576p;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.f4576p;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.f4576p.getTooltipText();
        }
        x3.a(this, charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean showsIcon() {
        return true;
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap weakHashMap = o0.f6329a;
        setBackground(drawable);
    }
}
