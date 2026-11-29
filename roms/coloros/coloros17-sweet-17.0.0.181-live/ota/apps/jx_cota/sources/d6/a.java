package d6;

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
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import i0.o0;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import t6.e;
import w6.h;
import w6.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable implements TextDrawableHelper.TextDrawableDelegate {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5489n = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f5490o = R$attr.badgeStyle;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f5491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f5492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextDrawableHelper f5493c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f5494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5498i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f5500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f5501m;

    public a(Context context, BadgeState$State badgeState$State) {
        e eVar;
        Context context2;
        WeakReference weakReference = new WeakReference(context);
        this.f5491a = weakReference;
        ThemeEnforcement.checkMaterialTheme(context);
        this.d = new Rect();
        h hVar = new h();
        this.f5492b = hVar;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f5493c = textDrawableHelper;
        textDrawableHelper.getTextPaint().setTextAlign(Paint.Align.CENTER);
        int i7 = R$style.TextAppearance_MaterialComponents_Badge;
        Context context3 = (Context) weakReference.get();
        if (context3 != null && textDrawableHelper.getTextAppearance() != (eVar = new e(context3, i7)) && (context2 = (Context) weakReference.get()) != null) {
            textDrawableHelper.setTextAppearance(eVar, context2);
            f();
        }
        b bVar = new b(context, badgeState$State);
        this.f5494e = bVar;
        BadgeState$State badgeState$State2 = bVar.f5503b;
        this.f5497h = ((int) Math.pow(10.0d, ((double) badgeState$State2.f4217f) - 1.0d)) - 1;
        textDrawableHelper.setTextWidthDirty(true);
        f();
        invalidateSelf();
        textDrawableHelper.setTextWidthDirty(true);
        f();
        invalidateSelf();
        textDrawableHelper.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(badgeState$State2.f4214b.intValue());
        if (hVar.f10065a.f10050c != colorStateListValueOf) {
            hVar.l(colorStateListValueOf);
            invalidateSelf();
        }
        textDrawableHelper.getTextPaint().setColor(badgeState$State2.f4215c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f5500l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f5500l.get();
            WeakReference weakReference3 = this.f5501m;
            e(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        f();
        setVisible(badgeState$State2.f4222l.booleanValue(), false);
    }

    public final String a() {
        int iC = c();
        int i7 = this.f5497h;
        b bVar = this.f5494e;
        if (iC <= i7) {
            return NumberFormat.getInstance(bVar.f5503b.f4218g).format(c());
        }
        Context context = (Context) this.f5491a.get();
        return context == null ? "" : String.format(bVar.f5503b.f4218g, context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f5497h), "+");
    }

    public final CharSequence b() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        boolean zD = d();
        b bVar = this.f5494e;
        if (!zD) {
            return bVar.f5503b.f4219h;
        }
        if (bVar.f5503b.f4220i == 0 || (context = (Context) this.f5491a.get()) == null) {
            return null;
        }
        int iC = c();
        int i7 = this.f5497h;
        BadgeState$State badgeState$State = bVar.f5503b;
        return iC <= i7 ? context.getResources().getQuantityString(badgeState$State.f4220i, c(), Integer.valueOf(c())) : context.getString(badgeState$State.j, Integer.valueOf(i7));
    }

    public final int c() {
        if (d()) {
            return this.f5494e.f5503b.f4216e;
        }
        return 0;
    }

    public final boolean d() {
        return this.f5494e.f5503b.f4216e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f5492b.draw(canvas);
        if (d()) {
            Rect rect = new Rect();
            String strA = a();
            TextDrawableHelper textDrawableHelper = this.f5493c;
            textDrawableHelper.getTextPaint().getTextBounds(strA, 0, strA.length(), rect);
            canvas.drawText(strA, this.f5495f, this.f5496g + (rect.height() / 2), textDrawableHelper.getTextPaint());
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.f5500l = new WeakReference(view);
        this.f5501m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        Context context = (Context) this.f5491a.get();
        WeakReference weakReference = this.f5500l;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.f5501m;
        FrameLayout frameLayout = weakReference2 != null ? (FrameLayout) weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zD = d();
        b bVar = this.f5494e;
        int iIntValue = bVar.f5503b.f4228r.intValue() + (zD ? bVar.f5503b.f4226p.intValue() : bVar.f5503b.f4224n.intValue());
        BadgeState$State badgeState$State = bVar.f5503b;
        int iIntValue2 = badgeState$State.f4221k.intValue();
        if (iIntValue2 == 8388691 || iIntValue2 == 8388693) {
            this.f5496g = rect3.bottom - iIntValue;
        } else {
            this.f5496g = rect3.top + iIntValue;
        }
        int iC = c();
        float f2 = bVar.d;
        if (iC <= 9) {
            if (!d()) {
                f2 = bVar.f5504c;
            }
            this.f5498i = f2;
            this.f5499k = f2;
            this.j = f2;
        } else {
            this.f5498i = f2;
            this.f5499k = f2;
            this.j = (this.f5493c.getTextWidth(a()) / 2.0f) + bVar.f5505e;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(d() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int iIntValue3 = badgeState$State.f4227q.intValue() + (d() ? badgeState$State.f4225o.intValue() : badgeState$State.f4223m.intValue());
        int iIntValue4 = badgeState$State.f4221k.intValue();
        if (iIntValue4 == 8388659 || iIntValue4 == 8388691) {
            WeakHashMap weakHashMap = o0.f6329a;
            this.f5495f = view.getLayoutDirection() == 0 ? (rect3.left - this.j) + dimensionPixelSize + iIntValue3 : ((rect3.right + this.j) - dimensionPixelSize) - iIntValue3;
        } else {
            WeakHashMap weakHashMap2 = o0.f6329a;
            this.f5495f = view.getLayoutDirection() == 0 ? ((rect3.right + this.j) - dimensionPixelSize) - iIntValue3 : (rect3.left - this.j) + dimensionPixelSize + iIntValue3;
        }
        float f10 = this.f5495f;
        float f11 = this.f5496g;
        float f12 = this.j;
        float f13 = this.f5499k;
        rect2.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
        float f14 = this.f5498i;
        h hVar = this.f5492b;
        l lVarF = hVar.f10065a.f10048a.f();
        lVarF.c(f14);
        hVar.setShapeAppearanceModel(lVarF.a());
        if (rect.equals(rect2)) {
            return;
        }
        hVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f5494e.f5503b.d;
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
    public final void setAlpha(int i7) {
        b bVar = this.f5494e;
        bVar.f5502a.d = i7;
        bVar.f5503b.d = i7;
        this.f5493c.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
