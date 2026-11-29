package s5;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.card.MaterialCardView;
import i6.d;
import i6.h;
import i6.k;
import i6.l;
import i6.m;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final double f12976t = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f12977a;
    public final h c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f12983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f12984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f12985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f12986l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f12987m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f12988n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f12989o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f12990p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f12991q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12993s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f12978b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12992r = false;

    public c(MaterialCardView materialCardView, AttributeSet attributeSet, int i9, int i10) {
        this.f12977a = materialCardView;
        h hVar = new h(materialCardView.getContext(), attributeSet, i9, i10);
        this.c = hVar;
        hVar.j(materialCardView.getContext());
        hVar.p();
        l lVarF = hVar.f9808a.f9792a.f();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i9, R$style.CardView);
        int i11 = R$styleable.CardView_cardCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            lVarF.c(typedArrayObtainStyledAttributes.getDimension(i11, 0.0f));
        }
        this.d = new h();
        g(lVarF.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(v6.a aVar, float f3) {
        if (aVar instanceof k) {
            return (float) ((1.0d - f12976t) * ((double) f3));
        }
        if (aVar instanceof d) {
            return f3 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        v6.a aVar = this.f12987m.f9839a;
        h hVar = this.c;
        return Math.max(Math.max(b(aVar, hVar.h()), b(this.f12987m.f9840b, hVar.f9808a.f9792a.f9842f.a(hVar.f()))), Math.max(b(this.f12987m.c, hVar.f9808a.f9792a.f9843g.a(hVar.f())), b(this.f12987m.d, hVar.f9808a.f9792a.f9844h.a(hVar.f()))));
    }

    public final LayerDrawable c() {
        if (this.f12989o == null) {
            this.f12991q = new h(this.f12987m);
            this.f12989o = new RippleDrawable(this.f12985k, null, this.f12991q);
        }
        if (this.f12990p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f12989o, this.d, this.f12984j});
            this.f12990p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f12990p;
    }

    public final b d(Drawable drawable) {
        int iCeil;
        int i9;
        MaterialCardView materialCardView = this.f12977a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f));
            i9 = iCeil2;
        } else {
            iCeil = 0;
            i9 = 0;
        }
        return new b(drawable, iCeil, i9, iCeil, i9);
    }

    public final void e(int i9, int i10) {
        int iCeil;
        int iCeil2;
        int i11;
        int i12;
        if (this.f12990p != null) {
            MaterialCardView materialCardView = this.f12977a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i13 = this.f12981g;
            int i14 = (i13 & 8388613) == 8388613 ? ((i9 - this.f12979e) - this.f12980f) - iCeil2 : this.f12979e;
            int i15 = (i13 & 80) == 80 ? this.f12979e : ((i10 - this.f12979e) - this.f12980f) - iCeil;
            int i16 = (i13 & 8388613) == 8388613 ? this.f12979e : ((i9 - this.f12979e) - this.f12980f) - iCeil2;
            int i17 = (i13 & 80) == 80 ? ((i10 - this.f12979e) - this.f12980f) - iCeil : this.f12979e;
            WeakHashMap weakHashMap = t0.f1408a;
            if (f0.d(materialCardView) == 1) {
                i12 = i16;
                i11 = i14;
            } else {
                i11 = i16;
                i12 = i14;
            }
            this.f12990p.setLayerInset(2, i12, i17, i11, i15);
        }
    }

    public final void f(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f12984j = drawableMutate;
            v.b.h(drawableMutate, this.f12986l);
            boolean z10 = this.f12977a.f5437j;
            Drawable drawable2 = this.f12984j;
            if (drawable2 != null) {
                drawable2.setAlpha(z10 ? 255 : 0);
            }
        } else {
            this.f12984j = null;
        }
        LayerDrawable layerDrawable = this.f12990p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.f12984j);
        }
    }

    public final void g(m mVar) {
        this.f12987m = mVar;
        h hVar = this.c;
        hVar.setShapeAppearanceModel(mVar);
        hVar.C = !hVar.k();
        h hVar2 = this.d;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(mVar);
        }
        h hVar3 = this.f12991q;
        if (hVar3 != null) {
            hVar3.setShapeAppearanceModel(mVar);
        }
    }

    public final boolean h() {
        MaterialCardView materialCardView = this.f12977a;
        return materialCardView.getPreventCornerOverlap() && this.c.k() && materialCardView.getUseCompatPadding();
    }

    public final void i() {
        MaterialCardView materialCardView = this.f12977a;
        float cardViewRadius = 0.0f;
        float fA = ((materialCardView.getPreventCornerOverlap() && !this.c.k()) || h()) ? a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f12976t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i9 = (int) (fA - cardViewRadius);
        Rect rect = this.f12978b;
        materialCardView.c.set(rect.left + i9, rect.top + i9, rect.right + i9, rect.bottom + i9);
        a8.d dVar = materialCardView.f919e;
        if (!((CardView) dVar.c).getUseCompatPadding()) {
            dVar.B(0, 0, 0, 0);
            return;
        }
        j.a aVar = (j.a) ((Drawable) dVar.f167b);
        float f3 = aVar.f10251e;
        float f10 = aVar.f10249a;
        CardView cardView = (CardView) dVar.c;
        int iCeil = (int) Math.ceil(j.b.a(f3, f10, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(j.b.b(f3, f10, cardView.getPreventCornerOverlap()));
        dVar.B(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void j() {
        boolean z10 = this.f12992r;
        MaterialCardView materialCardView = this.f12977a;
        if (!z10) {
            materialCardView.setBackgroundInternal(d(this.c));
        }
        materialCardView.setForeground(d(this.f12983i));
    }
}
