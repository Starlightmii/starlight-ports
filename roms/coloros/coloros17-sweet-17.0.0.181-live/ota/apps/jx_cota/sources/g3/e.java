package g3;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements x2.m {
    @Override // x2.m
    public final z2.z a(Context context, z2.z zVar, int i7, int i10) {
        if (!s3.o.i(i7, i10)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i7 + " or height: " + i10 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        a3.b bVar = com.bumptech.glide.b.a(context).f2896a;
        Bitmap bitmap = (Bitmap) zVar.get();
        if (i7 == Integer.MIN_VALUE) {
            i7 = bitmap.getWidth();
        }
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(bVar, bitmap, i7, i10);
        return bitmap.equals(bitmapC) ? zVar : d.b(bVar, bitmapC);
    }

    public abstract Bitmap c(a3.b bVar, Bitmap bitmap, int i7, int i10);
}
