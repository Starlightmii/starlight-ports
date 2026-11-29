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
import androidx.appcompat.widget.z3;
import androidx.core.view.e0;
import androidx.core.view.h0;
import androidx.core.view.m0;
import androidx.core.view.t0;
import androidx.core.view.y;
import com.coui.appcompat.progressbar.o;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$string;
import com.google.android.material.R$styleable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.ItemView {
    public static final int[] I = {R.attr.state_checked};
    public static final b J = new b();
    public static final c K = new c();
    public b A;
    public float B;
    public boolean C;
    public int D;
    public int E;
    public boolean F;
    public int G;
    public o5.a H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5600b;
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f5605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f5606j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ImageView f5607p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ViewGroup f5608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f5609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f5610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5611u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public MenuItemImpl f5612v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f5613w;
    public Drawable x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f5614y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ValueAnimator f5615z;

    public NavigationBarItemView(Context context) {
        super(context);
        this.f5599a = false;
        this.f5611u = -1;
        this.A = J;
        this.B = 0.0f;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.F = false;
        this.G = 0;
        int i9 = 1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f5605i = (FrameLayout) findViewById(R$id.navigation_bar_item_icon_container);
        this.f5606j = findViewById(R$id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        this.f5607p = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.navigation_bar_item_labels_group);
        this.f5608r = viewGroup;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.f5609s = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.f5610t = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f5600b = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.c = viewGroup.getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(textView, 2);
        e0.s(textView2, 2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new com.coui.appcompat.poplist.h(this, i9));
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public static void c(TextView textView, int i9) {
        int iRound;
        textView.setTextAppearance(i9);
        Context context = textView.getContext();
        if (i9 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, R$styleable.TextAppearance);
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

    public static void d(View view, float f3, float f10, int i9) {
        view.setScaleX(f3);
        view.setScaleY(f10);
        view.setVisibility(i9);
    }

    public static void e(View view, int i9, int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i9;
        layoutParams.bottomMargin = i9;
        layoutParams.gravity = i10;
        view.setLayoutParams(layoutParams);
    }

    public static void g(View view, int i9) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i9);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f5605i;
        return frameLayout != null ? frameLayout : this.f5607p;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i9 = 0;
        for (int i10 = 0; i10 < iIndexOfChild; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i9++;
            }
        }
        return i9;
    }

    private int getSuggestedIconHeight() {
        o5.a aVar = this.H;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        return this.f5607p.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        o5.a aVar = this.H;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.H.f11999e.f12009b.f5306s.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f5607p.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public final void a(float f3, float f10) {
        this.d = f3 - f10;
        this.f5601e = (f10 * 1.0f) / f3;
        this.f5602f = (f3 * 1.0f) / f10;
    }

    public final void b(float f3, float f10) {
        View view = this.f5606j;
        if (view != null) {
            b bVar = this.A;
            bVar.getClass();
            view.setScaleX(n5.a.a(0.4f, 1.0f, f3));
            view.setScaleY(bVar.a(f3, f10));
            view.setAlpha(n5.a.b(0.0f, 1.0f, f10 == 0.0f ? 0.8f : 0.0f, f10 == 0.0f ? 1.0f : 0.2f, f3));
        }
        this.B = f3;
    }

    public final void f(int i9) {
        View view = this.f5606j;
        if (view == null) {
            return;
        }
        int iMin = Math.min(this.D, i9 - (this.G * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.F && this.f5603g == 2) ? iMin : this.E;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f5606j;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public o5.a getBadge() {
        return this.H;
    }

    public int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f5612v;
    }

    public int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f5611u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f5608r;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f5608r;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void initialize(MenuItemImpl menuItemImpl, int i9) {
        this.f5612v = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        z3.a(this, !TextUtils.isEmpty(menuItemImpl.getTooltipText()) ? menuItemImpl.getTooltipText() : menuItemImpl.getTitle());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        this.f5599a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        MenuItemImpl menuItemImpl = this.f5612v;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f5612v.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, I);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        o5.a aVar = this.H;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.f5612v.getTitle();
            if (!TextUtils.isEmpty(this.f5612v.getContentDescription())) {
                title = this.f5612v.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.H.b()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) o.g(0, 1, getItemVisiblePosition(), 1, isSelected()).f4501b);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) a0.c.f20g.f29a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R$string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        post(new androidx.emoji2.text.h(this, i9, 4));
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean prefersCondensedTitle() {
        return false;
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f5606j;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.C = z10;
        View view = this.f5606j;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i9) {
        this.E = i9;
        f(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i9) {
        this.G = i9;
        f(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.F = z10;
    }

    public void setActiveIndicatorWidth(int i9) {
        this.D = i9;
        f(getWidth());
    }

    public void setBadge(o5.a aVar) {
        o5.a aVar2 = this.H;
        if (aVar2 == aVar) {
            return;
        }
        boolean z10 = aVar2 != null;
        ImageView imageView = this.f5607p;
        if (z10 && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.H != null) {
                setClipChildren(true);
                setClipToPadding(true);
                o5.a aVar3 = this.H;
                if (aVar3 != null) {
                    WeakReference weakReference = aVar3.f12007s;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar3.f12007s;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.H = null;
            }
        }
        this.H = aVar;
        if (imageView == null || aVar == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        o5.a aVar4 = this.H;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.e(imageView, null);
        WeakReference weakReference3 = aVar4.f12007s;
        if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) == null) {
            imageView.getOverlay().add(aVar4);
        } else {
            WeakReference weakReference4 = aVar4.f12007s;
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
        TextView textView = this.f5610t;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f5609s;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f3 = z10 ? 1.0f : 0.0f;
        if (this.C && this.f5599a) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.b(this)) {
                ValueAnimator valueAnimator = this.f5615z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f5615z = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.B, f3);
                this.f5615z = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new a(this, f3));
                this.f5615z.setInterpolator(u4.d.a0(getContext(), R$attr.motionEasingStandard, n5.a.f11831b));
                ValueAnimator valueAnimator2 = this.f5615z;
                Context context = getContext();
                int i9 = R$attr.motionDurationLong1;
                int integer = getResources().getInteger(R$integer.material_motion_duration_long_1);
                TypedValue typedValueU = e9.a.U(i9, context);
                if (typedValueU != null && typedValueU.type == 16) {
                    integer = typedValueU.data;
                }
                valueAnimator2.setDuration(integer);
                this.f5615z.start();
            } else {
                b(f3, f3);
            }
        } else {
            b(f3, f3);
        }
        int i10 = this.f5603g;
        ViewGroup viewGroup = this.f5608r;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    e(getIconOrContainer(), this.f5600b, 49);
                    g(viewGroup, this.c);
                    textView.setVisibility(0);
                } else {
                    e(getIconOrContainer(), this.f5600b, 17);
                    g(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i10 == 1) {
                g(viewGroup, this.c);
                if (z10) {
                    e(getIconOrContainer(), (int) (this.f5600b + this.d), 49);
                    d(textView, 1.0f, 1.0f, 0);
                    float f10 = this.f5601e;
                    d(textView2, f10, f10, 4);
                } else {
                    e(getIconOrContainer(), this.f5600b, 49);
                    float f11 = this.f5602f;
                    d(textView, f11, f11, 4);
                    d(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                e(getIconOrContainer(), this.f5600b, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f5604h) {
            if (z10) {
                e(getIconOrContainer(), this.f5600b, 49);
                g(viewGroup, this.c);
                textView.setVisibility(0);
            } else {
                e(getIconOrContainer(), this.f5600b, 17);
                g(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            g(viewGroup, this.c);
            if (z10) {
                e(getIconOrContainer(), (int) (this.f5600b + this.d), 49);
                d(textView, 1.0f, 1.0f, 0);
                float f12 = this.f5601e;
                d(textView2, f12, f12, 4);
            } else {
                e(getIconOrContainer(), this.f5600b, 49);
                float f13 = this.f5602f;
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
        this.f5609s.setEnabled(z10);
        this.f5610t.setEnabled(z10);
        this.f5607p.setEnabled(z10);
        if (!z10) {
            WeakHashMap weakHashMap = t0.f1408a;
            m0.d(this, null);
        } else {
            PointerIcon pointerIconB = y.b(getContext(), 1002);
            WeakHashMap weakHashMap2 = t0.f1408a;
            m0.d(this, pointerIconB);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        if (drawable == this.x) {
            return;
        }
        this.x = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f5614y = drawable;
            ColorStateList colorStateList = this.f5613w;
            if (colorStateList != null) {
                v.b.h(drawable, colorStateList);
            }
        }
        this.f5607p.setImageDrawable(drawable);
    }

    public void setIconSize(int i9) {
        ImageView imageView = this.f5607p;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i9;
        layoutParams.height = i9;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f5613w = colorStateList;
        if (this.f5612v == null || (drawable = this.f5614y) == null) {
            return;
        }
        v.b.h(drawable, colorStateList);
        this.f5614y.invalidateSelf();
    }

    public void setItemBackground(int i9) {
        setItemBackground(i9 == 0 ? null : r.c.b(getContext(), i9));
    }

    public void setItemPaddingBottom(int i9) {
        if (this.c != i9) {
            this.c = i9;
            MenuItemImpl menuItemImpl = this.f5612v;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i9) {
        if (this.f5600b != i9) {
            this.f5600b = i9;
            MenuItemImpl menuItemImpl = this.f5612v;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPosition(int i9) {
        this.f5611u = i9;
    }

    public void setLabelVisibilityMode(int i9) {
        if (this.f5603g != i9) {
            this.f5603g = i9;
            if (this.F && i9 == 2) {
                this.A = K;
            } else {
                this.A = J;
            }
            f(getWidth());
            MenuItemImpl menuItemImpl = this.f5612v;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setShifting(boolean z10) {
        if (this.f5604h != z10) {
            this.f5604h = z10;
            MenuItemImpl menuItemImpl = this.f5612v;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void setShortcut(boolean z10, char c) {
    }

    public void setTextAppearanceActive(int i9) {
        TextView textView = this.f5610t;
        c(textView, i9);
        a(this.f5609s.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i9) {
        TextView textView = this.f5609s;
        c(textView, i9);
        a(textView.getTextSize(), this.f5610t.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f5609s.setTextColor(colorStateList);
            this.f5610t.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        this.f5609s.setText(charSequence);
        this.f5610t.setText(charSequence);
        MenuItemImpl menuItemImpl = this.f5612v;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.f5612v;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.f5612v.getTooltipText();
        }
        z3.a(this, charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean showsIcon() {
        return true;
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap weakHashMap = t0.f1408a;
        e0.q(this, drawable);
    }
}
