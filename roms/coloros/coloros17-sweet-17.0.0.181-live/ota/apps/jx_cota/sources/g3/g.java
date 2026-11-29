package g3;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g implements x2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f6016b;

    public g(int i7) {
        this.f6015a = i7;
        switch (i7) {
            case 1:
                this.f6016b = new c();
                break;
            default:
                this.f6016b = new c();
                break;
        }
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f6015a) {
            case 0:
                return this.f6016b.c(ImageDecoder.createSource((ByteBuffer) obj), i7, i10, iVar);
            default:
                return this.f6016b.c(ImageDecoder.createSource(s3.b.b((InputStream) obj)), i7, i10, iVar);
        }
    }

    @Override // x2.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, x2.i iVar) {
        switch (this.f6015a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}
