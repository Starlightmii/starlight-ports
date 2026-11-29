package o5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import f6.e;
import i6.h;
import i6.l;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable implements TextDrawableHelper.TextDrawableDelegate {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f11995t = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f11996u = R$attr.badgeStyle;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f11997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11998b;
    public final TextDrawableHelper c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f11999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12004j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f12005p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public WeakReference f12006r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WeakReference f12007s;

    public a(Context context, int i9, int i10, BadgeState$State badgeState$State) {
        e eVar;
        Context context2;
        WeakReference weakReference = new WeakReference(context);
        this.f11997a = weakReference;
        ThemeEnforcement.checkMaterialTheme(context);
        this.d = new Rect();
        h hVar = new h();
        this.f11998b = hVar;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.c = textDrawableHelper;
        textDrawableHelper.getTextPaint().setTextAlign(Paint.Align.CENTER);
        int i11 = R$style.TextAppearance_MaterialComponents_Badge;
        Context context3 = (Context) weakReference.get();
        if (context3 != null && textDrawableHelper.getTextAppearance() != (eVar = new e(context3, i11)) && (context2 = (Context) weakReference.get()) != null) {
            textDrawableHelper.setTextAppearance(eVar, context2);
            f();
        }
        b bVar = new b(context, i9, i10, badgeState$State);
        this.f11999e = bVar;
        BadgeState$State badgeState$State2 = bVar.f12009b;
        this.f12002h = ((int) Math.pow(10.0d, ((double) badgeState$State2.f5299f) - 1.0d)) - 1;
        textDrawableHelper.setTextWidthDirty(true);
        f();
        invalidateSelf();
        textDrawableHelper.setTextWidthDirty(true);
        f();
        invalidateSelf();
        textDrawableHelper.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(badgeState$State2.f5297b.intValue());
        if (hVar.f9808a.c != colorStateListValueOf) {
            hVar.m(colorStateListValueOf);
            invalidateSelf();
        }
        textDrawableHelper.getTextPaint().setColor(badgeState$State2.c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f12006r;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f12006r.get();
            WeakReference weakReference3 = this.f12007s;
            e(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        f();
        setVisible(badgeState$State2.f5305r.booleanValue(), false);
    }

    public final String a() {
        int iC = c();
        int i9 = this.f12002h;
        b bVar = this.f11999e;
        if (iC <= i9) {
            return NumberFormat.getInstance(bVar.f12009b.f5300g).format(c());
        }
        Context context = (Context) this.f11997a.get();
        return context == null ? "" : String.format(bVar.f12009b.f5300g, context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f12002h), "+");
    }

    public final CharSequence b() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        boolean zD = d();
        b bVar = this.f11999e;
        if (!zD) {
            return bVar.f12009b.f5301h;
        }
        if (bVar.f12009b.f5302i == 0 || (context = (Context) this.f11997a.get()) == null) {
            return null;
        }
        int iC = c();
        int i9 = this.f12002h;
        BadgeState$State badgeState$State = bVar.f12009b;
        return iC <= i9 ? context.getResources().getQuantityString(badgeState$State.f5302i, c(), Integer.valueOf(c())) : context.getString(badgeState$State.f5303j, Integer.valueOf(i9));
    }

    public final int c() {
        if (d()) {
            return this.f11999e.f12009b.f5298e;
        }
        return 0;
    }

    public final boolean d() {
        return this.f11999e.f12009b.f5298e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f11998b.draw(canvas);
        if (d()) {
            Rect rect = new Rect();
            String strA = a();
            TextDrawableHelper textDrawableHelper = this.c;
            textDrawableHelper.getTextPaint().getTextBounds(strA, 0, strA.length(), rect);
            canvas.drawText(strA, this.f12000f, this.f12001g + (rect.height() / 2), textDrawableHelper.getTextPaint());
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.f12006r = new WeakReference(view);
        this.f12007s = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        Context context = (Context) this.f11997a.get();
        WeakReference weakReference = this.f12006r;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.f12007s;
        FrameLayout frameLayout = weakReference2 != null ? (FrameLayout) weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zD = d();
        b bVar = this.f11999e;
        int iIntValue = bVar.f12009b.x.intValue() + (zD ? bVar.f12009b.f5309v.intValue() : bVar.f12009b.f5307t.intValue());
        BadgeState$State badgeState$State = bVar.f12009b;
        int iIntValue2 = badgeState$State.f5304p.intValue();
        if (iIntValue2 == 8388691 || iIntValue2 == 8388693) {
            this.f12001g = rect3.bottom - iIntValue;
        } else {
            this.f12001g = rect3.top + iIntValue;
        }
        int iC = c();
        float f3 = bVar.d;
        if (iC <= 9) {
            if (!d()) {
                f3 = bVar.c;
            }
            this.f12003i = f3;
            this.f12005p = f3;
            this.f12004j = f3;
        } else {
            this.f12003i = f3;
            this.f12005p = f3;
            this.f12004j = (this.c.getTextWidth(a()) / 2.0f) + bVar.f12010e;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(d() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int iIntValue3 = badgeState$State.f5310w.intValue() + (d() ? badgeState$State.f5308u.intValue() : badgeState$State.f5306s.intValue());
        int iIntValue4 = badgeState$State.f5304p.intValue();
        if (iIntValue4 == 8388659 || iIntValue4 == 8388691) {
            WeakHashMap weakHashMap = t0.f1408a;
            this.f12000f = f0.d(view) == 0 ? (rect3.left - this.f12004j) + dimensionPixelSize + iIntValue3 : ((rect3.right + this.f12004j) - dimensionPixelSize) - iIntValue3;
        } else {
            WeakHashMap weakHashMap2 = t0.f1408a;
            this.f12000f = f0.d(view) == 0 ? ((rect3.right + this.f12004j) - dimensionPixelSize) - iIntValue3 : (rect3.left - this.f12004j) + dimensionPixelSize + iIntValue3;
        }
        float f10 = this.f12000f;
        float f11 = this.f12001g;
        float f12 = this.f12004j;
        float f13 = this.f12005p;
        rect2.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
        float f14 = this.f12003i;
        h hVar = this.f11998b;
        l lVarF = hVar.f9808a.f9792a.f();
        lVarF.c(f14);
        hVar.setShapeAppearanceModel(lVarF.a());
        if (rect.equals(rect2)) {
            return;
        }
        hVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11999e.f12009b.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final void onTextSizeChange() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        b bVar = this.f11999e;
        bVar.f12008a.d = i9;
        bVar.f12009b.d = i9;
        this.c.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
