package g3;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements z2.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5997b;

    public /* synthetic */ a0(int i7, Object obj) {
        this.f5996a = i7;
        this.f5997b = obj;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void e() {
    }

    @Override // z2.z
    public final Class c() {
        switch (this.f5996a) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            case 2:
                return Drawable.class;
            default:
                return ((File) this.f5997b).getClass();
        }
    }

    @Override // z2.z
    public final void d() {
        switch (this.f5996a) {
            case 2:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.f5997b;
                animatedImageDrawable.stop();
                animatedImageDrawable.clearAnimationCallbacks();
                break;
        }
    }

    @Override // z2.z
    public final Object get() {
        switch (this.f5996a) {
            case 0:
                return (Bitmap) this.f5997b;
            case 1:
                return (byte[]) this.f5997b;
            case 2:
                return (AnimatedImageDrawable) this.f5997b;
            default:
                return (File) this.f5997b;
        }
    }

    @Override // z2.z
    public final int getSize() {
        switch (this.f5996a) {
            case 0:
                return s3.o.c((Bitmap) this.f5997b);
            case 1:
                return ((byte[]) this.f5997b).length;
            case 2:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.f5997b;
                return s3.o.d(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
            default:
                return 1;
        }
    }

    public a0(byte[] bArr) {
        this.f5996a = 1;
        s3.g.c(bArr, "Argument must not be null");
        this.f5997b = bArr;
    }

    public a0(File file) {
        this.f5996a = 3;
        s3.g.c(file, "Argument must not be null");
        this.f5997b = file;
    }
}
