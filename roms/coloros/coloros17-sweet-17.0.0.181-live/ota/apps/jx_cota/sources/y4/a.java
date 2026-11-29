package y4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.f;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.support.appcompat.R$dimen;
import r7.c;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x3.b f10791h = new x3.b(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f10792i = new f(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10795c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f10797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f10798g = b.f10799a;

    public a(View view) {
        this.f10793a = 0.0f;
        this.f10794b = 0.0f;
        this.d = view;
        Context context = view.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_min_end_value_size);
        this.f10793a = dimensionPixelOffset * dimensionPixelOffset;
        this.f10794b = context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_height) * context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_width);
    }

    public final void a(boolean z10) {
        if (this.f10797f == null) {
            i iVar = new i();
            iVar.a(0.0f);
            iVar.b(0.3f);
            h hVar = new h(this, f10792i);
            this.f10797f = hVar;
            hVar.f10778y = iVar;
            hVar.b(new com.coui.appcompat.panel.a(5, this));
        }
        b bVar = this.f10798g;
        if (z10) {
            i iVar2 = this.f10797f.f10778y;
            bVar.getClass();
            iVar2.b(0.15f);
            i iVar3 = this.f10797f.f10778y;
            bVar.getClass();
            iVar3.a(0.0f);
        } else {
            i iVar4 = this.f10797f.f10778y;
            bVar.getClass();
            iVar4.b(0.4f);
            i iVar5 = this.f10797f.f10778y;
            bVar.getClass();
            iVar5.a(0.5f);
        }
        h hVar2 = this.f10797f;
        bVar.getClass();
        hVar2.h(0.001f);
        this.f10797f.k(z10 ? 10000.0f : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public final void b(float f2) {
        float interpolation;
        int width;
        int height;
        float f10;
        View view;
        c cVar;
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout;
        ImageView imageView;
        View view2 = this.d;
        if (view2 == null && this.f10796e == null) {
            w4.a.e("COUIPressFeedbackHelper", "press effect target is null!");
            return;
        }
        float f11 = this.f10795c / 10000.0f;
        if (view2 == null) {
            if (this.f10796e != null) {
                width = 0;
                height = 0;
            } else {
                interpolation = 1.0f;
            }
            f10 = 1.0f - ((1.0f - interpolation) * f11);
            this.f10795c = f2;
            view = this.d;
            if (view != null) {
                view.setPivotX(view.getWidth() / 2.0f);
                View view3 = this.d;
                view3.setPivotY(view3.getHeight() / 2.0f);
                this.d.setScaleX(f10);
                this.d.setScaleY(f10);
                return;
            }
            cVar = this.f10796e;
            if (cVar != null) {
                cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) cVar.f8511a;
                if (cOUILockScreenPwdInputLayout.f3349i == 1 && cOUILockScreenPwdInputLayout.f3347g.getVisibility() == 0 && v5.f.c(v5.a.MID_END) && (imageView = cOUILockScreenPwdInputLayout.f3347g) != null) {
                    imageView.setOutlineProvider(new u4.a(cOUILockScreenPwdInputLayout));
                    cOUILockScreenPwdInputLayout.f3347g.setClipToOutline(true);
                }
                cOUILockScreenPwdInputLayout.invalidate();
            }
        }
        width = view2.getWidth();
        height = this.d.getHeight();
        float f12 = width * height;
        float f13 = this.f10793a;
        interpolation = 0.8f;
        if (f12 > f13) {
            float f14 = this.f10794b;
            interpolation = f12 >= f14 ? 0.94f : 0.8f + (f10791h.getInterpolation((f12 - f13) / (f14 - f13)) * 0.13999999f);
        }
        f10 = 1.0f - ((1.0f - interpolation) * f11);
        this.f10795c = f2;
        view = this.d;
        if (view != null) {
            view.setPivotX(view.getWidth() / 2.0f);
            View view4 = this.d;
            view4.setPivotY(view4.getHeight() / 2.0f);
            this.d.setScaleX(f10);
            this.d.setScaleY(f10);
            return;
        }
        cVar = this.f10796e;
        if (cVar != null) {
            cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) cVar.f8511a;
            if (cOUILockScreenPwdInputLayout.f3349i == 1) {
                imageView.setOutlineProvider(new u4.a(cOUILockScreenPwdInputLayout));
                cOUILockScreenPwdInputLayout.f3347g.setClipToOutline(true);
            }
            cOUILockScreenPwdInputLayout.invalidate();
        }
    }
}
