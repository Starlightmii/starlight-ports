package g3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements z2.z, z2.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6005a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6007c;

    public d(a3.b bVar, Bitmap bitmap) {
        s3.g.c(bitmap, "Bitmap must not be null");
        this.f6006b = bitmap;
        s3.g.c(bVar, "BitmapPool must not be null");
        this.f6007c = bVar;
    }

    public static d b(a3.b bVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new d(bVar, bitmap);
    }

    @Override // z2.w
    public final void a() {
        switch (this.f6005a) {
            case 0:
                ((Bitmap) this.f6006b).prepareToDraw();
                break;
            default:
                z2.z zVar = (z2.z) this.f6007c;
                if (zVar instanceof z2.w) {
                    ((z2.w) zVar).a();
                }
                break;
        }
    }

    @Override // z2.z
    public final Class c() {
        switch (this.f6005a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // z2.z
    public final void d() {
        switch (this.f6005a) {
            case 0:
                ((a3.b) this.f6007c).i((Bitmap) this.f6006b);
                break;
            default:
                ((z2.z) this.f6007c).d();
                break;
        }
    }

    @Override // z2.z
    public final Object get() {
        switch (this.f6005a) {
            case 0:
                return (Bitmap) this.f6006b;
            default:
                return new BitmapDrawable((Resources) this.f6006b, (Bitmap) ((z2.z) this.f6007c).get());
        }
    }

    @Override // z2.z
    public final int getSize() {
        switch (this.f6005a) {
            case 0:
                return s3.o.c((Bitmap) this.f6006b);
            default:
                return ((z2.z) this.f6007c).getSize();
        }
    }

    public d(Resources resources, z2.z zVar) {
        s3.g.c(resources, "Argument must not be null");
        this.f6006b = resources;
        s3.g.c(zVar, "Argument must not be null");
        this.f6007c = zVar;
    }
}
