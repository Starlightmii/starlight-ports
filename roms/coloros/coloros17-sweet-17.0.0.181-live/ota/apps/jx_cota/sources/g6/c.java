package g6;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.card.MaterialCardView;
import i0.o0;
import java.util.WeakHashMap;
import pa.e;
import w6.d;
import w6.h;
import w6.k;
import w6.l;
import w6.m;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final double f6056t = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f6057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f6058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f6059c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f6064i;
    public Drawable j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f6065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f6066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f6067m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f6068n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f6069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f6070p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f6071q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6072r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6073s;

    public c(MaterialCardView materialCardView, AttributeSet attributeSet, int i7) {
        int i10 = MaterialCardView.f4353o;
        this.f6058b = new Rect();
        this.f6072r = false;
        this.f6057a = materialCardView;
        h hVar = new h(materialCardView.getContext(), attributeSet, i7, i10);
        this.f6059c = hVar;
        hVar.j(materialCardView.getContext());
        hVar.o();
        l lVarF = hVar.f10065a.f10048a.f();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i7, R$style.CardView);
        int i11 = R$styleable.CardView_cardCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            lVarF.c(typedArrayObtainStyledAttributes.getDimension(i11, 0.0f));
        }
        this.d = new h();
        g(lVarF.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(e eVar, float f2) {
        if (eVar instanceof k) {
            return (float) ((1.0d - f6056t) * ((double) f2));
        }
        if (eVar instanceof d) {
            return f2 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        e eVar = this.f6067m.f10099a;
        h hVar = this.f6059c;
        return Math.max(Math.max(b(eVar, hVar.h()), b(this.f6067m.f10100b, hVar.f10065a.f10048a.f10103f.a(hVar.f()))), Math.max(b(this.f6067m.f10101c, hVar.f10065a.f10048a.f10104g.a(hVar.f())), b(this.f6067m.d, hVar.f10065a.f10048a.f10105h.a(hVar.f()))));
    }

    public final LayerDrawable c() {
        if (this.f6069o == null) {
            this.f6071q = new h(this.f6067m);
            this.f6069o = new RippleDrawable(this.f6065k, null, this.f6071q);
        }
        if (this.f6070p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f6069o, this.d, this.j});
            this.f6070p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f6070p;
    }

    public final b d(Drawable drawable) {
        int iCeil;
        int i7;
        MaterialCardView materialCardView = this.f6057a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f));
            i7 = iCeil2;
        } else {
            iCeil = 0;
            i7 = 0;
        }
        return new b(drawable, iCeil, i7, iCeil, i7);
    }

    public final void e(int i7, int i10) {
        int iCeil;
        int iCeil2;
        int i11;
        int i12;
        if (this.f6070p != null) {
            MaterialCardView materialCardView = this.f6057a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i13 = this.f6062g;
            int i14 = (i13 & 8388613) == 8388613 ? ((i7 - this.f6060e) - this.f6061f) - iCeil2 : this.f6060e;
            int i15 = (i13 & 80) == 80 ? this.f6060e : ((i10 - this.f6060e) - this.f6061f) - iCeil;
            int i16 = (i13 & 8388613) == 8388613 ? this.f6060e : ((i7 - this.f6060e) - this.f6061f) - iCeil2;
            int i17 = (i13 & 80) == 80 ? ((i10 - this.f6060e) - this.f6061f) - iCeil : this.f6060e;
            WeakHashMap weakHashMap = o0.f6329a;
            if (materialCardView.getLayoutDirection() == 1) {
                i12 = i16;
                i11 = i14;
            } else {
                i11 = i16;
                i12 = i14;
            }
            this.f6070p.setLayerInset(2, i12, i17, i11, i15);
        }
    }

    public final void f(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.j = drawableMutate;
            b0.a.h(drawableMutate, this.f6066l);
            boolean z10 = this.f6057a.j;
            Drawable drawable2 = this.j;
            if (drawable2 != null) {
                drawable2.setAlpha(z10 ? 255 : 0);
            }
        } else {
            this.j = null;
        }
        LayerDrawable layerDrawable = this.f6070p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.j);
        }
    }

    public final void g(m mVar) {
        this.f6067m = mVar;
        h hVar = this.f6059c;
        hVar.setShapeAppearanceModel(mVar);
        hVar.f10085w = !hVar.f10065a.f10048a.e(hVar.f());
        h hVar2 = this.d;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(mVar);
        }
        h hVar3 = this.f6071q;
        if (hVar3 != null) {
            hVar3.setShapeAppearanceModel(mVar);
        }
    }

    public final boolean h() {
        MaterialCardView materialCardView = this.f6057a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        h hVar = this.f6059c;
        return hVar.f10065a.f10048a.e(hVar.f()) && materialCardView.getUseCompatPadding();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final void i() {
        boolean z10;
        MaterialCardView materialCardView = this.f6057a;
        if (materialCardView.getPreventCornerOverlap()) {
            h hVar = this.f6059c;
            if (hVar.f10065a.f10048a.e(hVar.f())) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        float cardViewRadius = 0.0f;
        float fA = (z10 || h()) ? a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f6056t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i7 = (int) (fA - cardViewRadius);
        Rect rect = this.f6058b;
        materialCardView.f907c.set(rect.left + i7, rect.top + i7, rect.right + i7, rect.bottom + i7);
        i iVar = materialCardView.f908e;
        if (!((CardView) iVar.f10277c).getUseCompatPadding()) {
            iVar.l(0, 0, 0, 0);
            return;
        }
        k.a aVar = (k.a) ((Drawable) iVar.f10276b);
        float f2 = aVar.f6470e;
        float f10 = aVar.f6467a;
        CardView cardView = (CardView) iVar.f10277c;
        int iCeil = (int) Math.ceil(k.b.a(f2, f10, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(k.b.b(f2, f10, cardView.getPreventCornerOverlap()));
        iVar.l(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void j() {
        boolean z10 = this.f6072r;
        MaterialCardView materialCardView = this.f6057a;
        if (!z10) {
            materialCardView.setBackgroundInternal(d(this.f6059c));
        }
        materialCardView.setForeground(d(this.f6064i));
    }
}
