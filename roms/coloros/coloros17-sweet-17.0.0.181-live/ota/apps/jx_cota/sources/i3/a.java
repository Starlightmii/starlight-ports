package i3;

import a3.g;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import x1.b0;
import x1.i;
import x2.k;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f6362b;

    public /* synthetic */ a(i iVar, int i7) {
        this.f6361a = i7;
        this.f6362b = iVar;
    }

    @Override // x2.k
    public final z a(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f6361a) {
            case 0:
                return i.e(ImageDecoder.createSource((ByteBuffer) obj), i7, i10, iVar);
            default:
                return i.e(ImageDecoder.createSource(s3.b.b((InputStream) obj)), i7, i10, iVar);
        }
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) throws IOException {
        switch (this.f6361a) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeU = b0.u((ArrayList) this.f6362b.f10276b, (ByteBuffer) obj);
                return imageHeaderParser$ImageTypeU == ImageHeaderParser$ImageType.ANIMATED_WEBP || imageHeaderParser$ImageTypeU == ImageHeaderParser$ImageType.ANIMATED_AVIF;
            default:
                i iVar2 = this.f6362b;
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeT = b0.t((ArrayList) iVar2.f10276b, (InputStream) obj, (g) iVar2.f10277c);
                return imageHeaderParser$ImageTypeT == ImageHeaderParser$ImageType.ANIMATED_WEBP || imageHeaderParser$ImageTypeT == ImageHeaderParser$ImageType.ANIMATED_AVIF;
        }
    }
}
