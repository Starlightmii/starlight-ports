package com.coui.appcompat.toolbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.z3;
import com.support.toolbar.R$dimen;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class COUIActionMenuItemView extends ActionMenuItemView {
    private static final String TAG = "COUIActionMenuItem";
    private ToolbarMaterialEffectDelegate mEffectDelegate;
    private int mIconMenuMinHeight;
    private int mIconMenuMinWidth;
    private boolean mIsText;
    private boolean mItemIsDrawableMaterialEffect;
    private int mItemNonBlurFallbackColor;
    private View.OnTouchListener mItemOnTouchListener;
    private int mItemUseMaterialEffectAttr;
    private int mMarginEnd;
    private s2.b mMaskRippleDrawable;
    private boolean mMaterialEffectEnabled;
    private boolean mMaterialEffectOsSupported;
    private int mMaterialType;
    private int mPaddingHorizontal;
    private int mPaddingVertical;
    private int mTextMenuItemMaxWidth;
    private int mTextMenuItemMinWidth;
    private int mTextPaddingHorizontal;
    private int mTextPaddingVertical;

    public COUIActionMenuItemView(Context context) {
        this(context, null);
    }

    private void configMenuIconBackground() {
        s2.b bVar = new s2.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.j(s2.b.i(0, getContext()));
        setBackground(this.mMaskRippleDrawable);
        setForceDarkAllowed(false);
    }

    private void ensureEffectDelegate() {
        if (this.mEffectDelegate == null && hasVisualContent(getItemData())) {
            this.mEffectDelegate = ToolbarMaterialEffectDelegate.forMenuItem(this);
            if (this.mItemUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                this.mEffectDelegate.setUseMaterialEffectAttr(this.mItemUseMaterialEffectAttr);
            }
            if (this.mItemIsDrawableMaterialEffect) {
                this.mEffectDelegate.setIsDrawableMaterialEffect(true);
            }
            int i9 = this.mItemNonBlurFallbackColor;
            if (i9 != 0) {
                this.mEffectDelegate.setCustomNonBlurFallbackColor(i9);
            }
            this.mEffectDelegate.setMaterialEffectType(this.mMaterialType);
            View.OnTouchListener onTouchListener = this.mItemOnTouchListener;
            if (onTouchListener != null) {
                this.mEffectDelegate.setItemOnTouchListener(onTouchListener);
            }
        }
    }

    private boolean hasVisualContent(MenuItemImpl menuItemImpl) {
        return (menuItemImpl != null && menuItemImpl.getIcon() != null) || (TextUtils.getTrimmedLength(getText()) > 0 || (menuItemImpl != null && !TextUtils.isEmpty(menuItemImpl.getTitle())));
    }

    private void setReflectField(Class cls, Object obj, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e3) {
            Log.e(TAG, "setReflectField error: " + e3.getMessage());
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.drawSpotLight(canvas);
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.Button";
    }

    public ToolbarMaterialEffectDelegate getEffectDelegate() {
        return this.mEffectDelegate;
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i9) {
        setReflectField(ActionMenuItemView.class, this, "mMaxIconSize", Integer.valueOf(this.mIconMenuMinWidth));
        super.initialize(menuItemImpl, i9);
        boolean z10 = menuItemImpl.getIcon() == null;
        this.mIsText = z10;
        if (z10) {
            setMaxWidth(this.mTextMenuItemMaxWidth);
            if (this.mMaterialEffectOsSupported) {
                setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mTextMenuItemMinWidth));
                int i10 = this.mTextPaddingHorizontal;
                setPadding(i10, 0, i10, 0);
            } else {
                re.c.h0(this);
            }
        } else {
            setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mIconMenuMinWidth));
            int i11 = this.mPaddingHorizontal;
            int i12 = this.mPaddingVertical;
            setPadding(i11, i12, i11, i12);
            if (!this.mMaterialEffectOsSupported) {
                configMenuIconBackground();
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.mMaterialEffectOsSupported) {
            setGravity(17);
            ensureEffectDelegate();
        } else {
            layoutParams.height = this.mIsText ? -2 : -1;
        }
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        setLayoutParams(layoutParams);
    }

    public boolean isTextMenuItem() {
        return this.mIsText;
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MenuItemImpl itemData = getItemData();
        if (itemData == null || itemData.getIcon() == null) {
            return;
        }
        this.mMarginEnd = getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_view_margin_end);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        z3.a(this, null);
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.mMaterialEffectOsSupported) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            int measuredHeight = getMeasuredHeight();
            int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.mIconMenuMinHeight) : this.mIconMenuMinHeight;
            if (mode == 1073741824 || this.mIconMenuMinHeight <= 0 || measuredHeight >= iMin) {
                return;
            }
            setMeasuredDimension(getMeasuredWidth(), iMin);
        }
    }

    public void refresh() {
        s2.b bVar = this.mMaskRippleDrawable;
        if (bVar != null) {
            bVar.a(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        super.setIcon(drawable);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        z3.a(this, null);
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z10) {
        setItemIsDrawableMaterialEffect(true);
        setItemUseMaterialEffectAttr(z10 ? COUIToolbar.MaterialEffectState.FORCE_ENABLE.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
    }

    public void setItemBlurParams(com.coui.appcompat.a aVar) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomBlurParams(aVar);
        }
    }

    public void setItemIsDrawableMaterialEffect(boolean z10) {
        this.mItemIsDrawableMaterialEffect = z10;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z10);
        }
    }

    public void setItemMaterialEffectType(int i9) {
        if (this.mMaterialType == i9) {
            return;
        }
        this.mMaterialType = i9;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i9);
        }
    }

    public void setItemNonBlurFallbackColor(int i9) {
        if (this.mItemNonBlurFallbackColor == i9) {
            return;
        }
        this.mItemNonBlurFallbackColor = i9;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i9);
        }
    }

    public void setItemOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mItemOnTouchListener = onTouchListener;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setItemOnTouchListener(onTouchListener);
        }
    }

    public void setItemUseMaterialEffectAttr(int i9) {
        if (this.mItemUseMaterialEffectAttr == i9) {
            return;
        }
        this.mItemUseMaterialEffectAttr = i9;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(i9);
        }
    }

    public void setItemWithGap(boolean z10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            if (z10) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(0);
            }
        }
        setLayoutParams(layoutParams);
    }

    public void setMaterialEffectsEnabled(boolean z10) {
        if (this.mMaterialEffectEnabled != z10) {
            this.mMaterialEffectEnabled = z10;
            ensureEffectDelegate();
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setBlurOn(z10);
                this.mEffectDelegate.setStrokeOn(z10);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        z3.a(this, null);
    }

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mMaterialEffectEnabled = true;
        this.mItemIsDrawableMaterialEffect = false;
        this.mItemUseMaterialEffectAttr = COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mItemNonBlurFallbackColor = 0;
        this.mMaterialType = 0;
        this.mMaterialEffectOsSupported = false;
        this.mPaddingHorizontal = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_bg_padding_horizontal);
        this.mPaddingVertical = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_bg_padding_vertical);
        this.mTextPaddingHorizontal = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_text_menu_bg_padding_horizontal);
        this.mTextPaddingVertical = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_text_menu_bg_padding_vertical);
        this.mMarginEnd = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_view_margin_end);
        this.mIconMenuMinWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_min_width);
        this.mIconMenuMinHeight = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_min_height);
        this.mTextMenuItemMinWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_text_menu_item_min_width);
        this.mTextMenuItemMaxWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_bar_text_menu_item_max_width);
        this.mMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
    }
}
