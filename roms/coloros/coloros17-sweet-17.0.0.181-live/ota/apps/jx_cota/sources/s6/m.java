package s6;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f9021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l.k f9022m;

    public m(Context context, d dVar, l lVar, l.k kVar) {
        super(context, dVar);
        this.f9021l = lVar;
        lVar.f9020b = this;
        this.f9022m = kVar;
        kVar.f6864a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        l lVar = this.f9021l;
        float fB = b();
        lVar.f9019a.a();
        lVar.a(canvas, fB);
        l lVar2 = this.f9021l;
        Paint paint = this.f9018i;
        lVar2.c(canvas, paint);
        int i7 = 0;
        while (true) {
            l.k kVar = this.f9022m;
            int[] iArr = (int[]) kVar.f6866c;
            if (i7 >= iArr.length) {
                canvas.restore();
                return;
            }
            l lVar3 = this.f9021l;
            float[] fArr = (float[]) kVar.f6865b;
            int i10 = i7 * 2;
            lVar3.b(canvas, paint, fArr[i10], fArr[i10 + 1], iArr[i7]);
            i7++;
        }
    }

    @Override // s6.k
    public final boolean f(boolean z10, boolean z11, boolean z12) {
        boolean zF = super.f(z10, z11, z12);
        if (!isRunning()) {
            this.f9022m.a();
        }
        a aVar = this.f9013c;
        ContentResolver contentResolver = this.f9011a.getContentResolver();
        aVar.getClass();
        Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z10 && z12) {
            this.f9022m.p();
        }
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f9021l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f9021l.e();
    }
}
