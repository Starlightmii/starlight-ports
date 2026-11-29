package g3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements x2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6001a;

    public /* synthetic */ b0(int i7) {
        this.f6001a = i7;
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f6001a) {
            case 0:
                return new a0(0, (Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new i3.b(drawable, 0);
                }
                return null;
            default:
                return new a0((File) obj);
        }
    }

    @Override // x2.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, x2.i iVar) {
        switch (this.f6001a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
