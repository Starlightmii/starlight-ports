package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.plugins.r8.AbstractC0109d0;
import com.oplus.systemui.plugins.r8.AbstractC0239hj;
import com.oplus.systemui.plugins.r8.C0081c0;
import com.oplus.systemui.plugins.r8.C0180fg;
import com.oplus.systemui.plugins.r8.InterfaceC0041ag;
import com.oplus.systemui.plugins.r8.InterfaceC0303k0;
import com.oplus.systemui.plugins.r8.InterfaceC0626vg;
import com.oplus.systemui.plugins.r8.MenuC0069bg;
import com.oplus.systemui.plugins.r8.Tn;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC0626vg, View.OnClickListener, InterfaceC0303k0 {
    public C0180fg h;
    public CharSequence i;
    public Drawable j;
    public InterfaceC0041ag k;
    public C0081c0 l;
    public AbstractC0109d0 m;
    public boolean n;
    public boolean o;
    public final int p;
    public int q;
    public final int r;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.n = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0239hj.c, 0, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.q = -1;
        setSaveEnabled(false);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0626vg
    public final void a(C0180fg c0180fg) {
        this.h = c0180fg;
        setIcon(c0180fg.getIcon());
        setTitle(c0180fg.getTitleCondensed());
        setId(c0180fg.a);
        setVisibility(c0180fg.isVisible() ? 0 : 8);
        setEnabled(c0180fg.isEnabled());
        if (c0180fg.hasSubMenu() && this.l == null) {
            this.l = new C0081c0(this);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0303k0
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0303k0
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.h.getIcon() == null;
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0626vg
    public C0180fg getItemData() {
        return this.h;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.i);
        if (this.j != null && ((this.h.y & 4) != 4 || (!this.n && !this.o))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.i : null);
        CharSequence charSequence = this.h.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.h.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.h.r;
        if (TextUtils.isEmpty(charSequence2)) {
            Tn.a(this, z3 ? null : this.h.e);
        } else {
            Tn.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0041ag interfaceC0041ag = this.k;
        if (interfaceC0041ag != null) {
            interfaceC0041ag.b(this.h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.n = g();
        h();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.q) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.p;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0081c0 c0081c0;
        if (this.h.hasSubMenu() && (c0081c0 = this.l) != null && c0081c0.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.o != z) {
            this.o = z;
            C0180fg c0180fg = this.h;
            if (c0180fg != null) {
                MenuC0069bg menuC0069bg = c0180fg.n;
                menuC0069bg.k = true;
                menuC0069bg.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.r;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(InterfaceC0041ag interfaceC0041ag) {
        this.k = interfaceC0041ag;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.q = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0109d0 abstractC0109d0) {
        this.m = abstractC0109d0;
    }

    public void setTitle(CharSequence charSequence) {
        this.i = charSequence;
        h();
    }
}
