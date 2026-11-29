package e6;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f8680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c7.h f8681s;

    public m(Context context, d dVar, l lVar, c7.h hVar) {
        super(context, dVar);
        this.f8680r = lVar;
        lVar.f8679b = this;
        this.f8681s = hVar;
        hVar.f2750a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        l lVar = this.f8680r;
        float fB = b();
        lVar.f8678a.a();
        lVar.a(canvas, fB);
        l lVar2 = this.f8680r;
        Paint paint = this.f8676i;
        lVar2.c(canvas, paint);
        int i9 = 0;
        while (true) {
            c7.h hVar = this.f8681s;
            int[] iArr = (int[]) hVar.c;
            if (i9 >= iArr.length) {
                canvas.restore();
                return;
            }
            l lVar3 = this.f8680r;
            float[] fArr = (float[]) hVar.f2751b;
            int i10 = i9 * 2;
            lVar3.b(canvas, paint, fArr[i10], fArr[i10 + 1], iArr[i9]);
            i9++;
        }
    }

    @Override // e6.k
    public final boolean f(boolean z10, boolean z11, boolean z12) {
        boolean zF = super.f(z10, z11, z12);
        if (!isRunning()) {
            this.f8681s.a();
        }
        a aVar = this.c;
        ContentResolver contentResolver = this.f8670a.getContentResolver();
        aVar.getClass();
        Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z10 && z12) {
            this.f8681s.t();
        }
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8680r.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8680r.e();
    }
}
