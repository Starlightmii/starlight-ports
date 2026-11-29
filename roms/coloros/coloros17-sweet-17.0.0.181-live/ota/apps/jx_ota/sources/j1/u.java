package j1;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import androidx.recyclerview.widget.e0;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f10347g = Log.isLoggable("OlivelinkDefaultParam", 3);
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k1.a f10348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k1.e f10349f;

    public u(Context mContext) {
        kotlin.jvm.internal.j.g(mContext, "mContext");
        this.c = COUITouchMotionAnimator$DeformAnchor.CENTER;
        this.d = mContext;
    }

    public final void f(c2.e eVar, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        k1.a aVar = k1.b.f10599a;
        k1.c cVar = k1.d.f10615a;
        if (eVar != null) {
            float f3 = aVar.f10590a;
            DragDirection iolDragDirection = aVar.f10591b;
            float f10 = aVar.c;
            float f11 = aVar.d;
            float f12 = aVar.f10592e;
            int i14 = aVar.f10593f;
            int i15 = aVar.f10594g;
            float f13 = aVar.f10595h;
            float f14 = aVar.f10596i;
            float f15 = aVar.f10597j;
            float f16 = aVar.f10598k;
            kotlin.jvm.internal.j.g(iolDragDirection, "iolDragDirection");
            this.f10348e = new k1.a(f3, iolDragDirection, f10, f11, f12, i14, i15, f13, f14, f15, f16);
            k1.e eVar2 = k1.f.f10626a;
            this.f10349f = new k1.e(eVar2.f10616a, eVar2.f10617b, eVar2.c, eVar2.d, eVar2.f10618e, eVar2.f10619f, eVar2.f10620g, eVar2.f10621h, eVar2.f10622i, eVar2.f10623j, eVar2.f10624k, eVar2.f10625l);
        } else {
            this.f10348e = null;
            this.f10349f = null;
        }
        Context ctx = this.d;
        kotlin.jvm.internal.j.g(ctx, "ctx");
        if (eVar != null) {
            k1.e eVarH = h();
            k1.a aVarG = g();
            int i16 = eVar.f2714b;
            if ((i16 & 1) != 0) {
                aVarG.f10590a = 0.0f;
            } else {
                if ((i16 & 2) != 0) {
                    aVarG.f10590a = 0.0f;
                }
                if ((i16 & 4) != 0) {
                    aVarG.f10590a = 0.0f;
                }
            }
            if ((i16 & 8) != 0) {
                aVarG.c = 0.0f;
            }
            if ((i16 & 16) != 0) {
                aVarG.d = 0.0f;
            }
            if ((65536 & i16) != 0) {
                COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = (COUITouchMotionAnimator$DeformAnchor) eVar.c;
                if (cOUITouchMotionAnimator$DeformAnchor == null) {
                    cOUITouchMotionAnimator$DeformAnchor = COUITouchMotionAnimator$DeformAnchor.CENTER;
                }
                this.c = cOUITouchMotionAnimator$DeformAnchor;
                this.f2078a = true;
            }
            if ((i16 & 32) != 0) {
                kotlin.jvm.internal.j.f(null, "getDragDirection(...)");
                aVarG.getClass();
                kotlin.jvm.internal.j.g(null, "value");
                aVarG.f10591b = null;
            }
            int i17 = eVar.f2714b;
            if ((i17 & 16384) != 0 || (i12 = i17 & 4096) != 0 || (i13 = i17 & 128) != 0 || i12 != 0 || i13 != 0 || i13 != 0 || i12 != 0) {
                eVarH.c = t.d(ctx);
            }
            int i18 = eVar.f2714b;
            int i19 = i18 & 2048;
            if (i19 != 0 || (i11 = i18 & 512) != 0 || i11 != 0 || i19 != 0) {
                eVarH.f10616a = t.d(ctx);
            }
            int i20 = eVar.f2714b;
            if ((i20 & Segment.SIZE) != 0) {
                eVarH.f10617b = 0.0f;
            }
            if ((32768 & i20) != 0) {
                eVarH.d = 0.0f;
            }
            if ((i20 & Segment.SHARE_MINIMUM) != 0) {
                Rect rect = new Rect((Rect) eVar.d);
                this.f2079b = rect.isEmpty() ? null : rect;
            }
        }
        if (f10347g) {
            Log.d("OlivelinkDefaultParam", "configureParams tier = " + h().getClass().getSimpleName() + " w = " + i9 + " h = " + i10 + ", mCommonOverride = " + this.f10348e + ", mTierOverride = " + this.f10349f);
        }
    }

    public final k1.a g() {
        k1.a aVar = this.f10348e;
        return aVar != null ? aVar : k1.b.f10599a;
    }

    public final k1.e h() {
        k1.e eVar = this.f10349f;
        return eVar != null ? eVar : k1.f.f10626a;
    }
}
