package g3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements x2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3.b f6003b;

    public c() {
        this.f6002a = 0;
        this.f6003b = new w6.e(1);
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f6002a) {
            case 0:
                return c((ImageDecoder.Source) obj, i7, i10, iVar);
            default:
                return d.b(this.f6003b, ((w2.d) obj).b());
        }
    }

    @Override // x2.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, x2.i iVar) {
        switch (this.f6002a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    public d c(ImageDecoder.Source source, int i7, int i10, x2.i iVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new f3.b(i7, i10, iVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i7 + "x" + i10 + "]");
        }
        return new d((w6.e) this.f6003b, bitmapDecodeBitmap);
    }

    public c(a3.b bVar) {
        this.f6002a = 1;
        this.f6003b = bVar;
    }
}
