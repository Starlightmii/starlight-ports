package u3;

import android.content.Context;
import com.oplus.view.material.OplusMaterialEdgeParams;
import com.oplus.view.material.OplusMaterialShadowParams;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OplusMaterialEdgeParams f9610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OplusMaterialShadowParams f9611b;

    public h(Context context, g gVar) {
        this.f9610a = i.b(context, gVar);
        this.f9611b = i.c(gVar);
    }

    public final void a(int i7, float f2, float f10, float f11, float f12, float f13, float f14) {
        this.f9610a.setType(i7);
        this.f9610a.setLineAlpha(f2);
        this.f9610a.setLineWidth(f10);
        this.f9610a.setLineAngle(f11);
        this.f9611b.setType(i7);
        this.f9611b.setFadeInAlpha(f12);
        this.f9611b.setFadeOutAlpha(f13);
        this.f9611b.setFadeWidthScale(f14);
    }
}
