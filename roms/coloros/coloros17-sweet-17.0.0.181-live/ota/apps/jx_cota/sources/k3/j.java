package k3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import x1.b0;
import x2.k;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a3.g f6533c;

    public j(ArrayList arrayList, a aVar, a3.g gVar) {
        this.f6531a = arrayList;
        this.f6532b = aVar;
        this.f6533c = gVar;
    }

    @Override // x2.k
    public final z a(Object obj, int i7, int i10, x2.i iVar) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f6532b.a(ByteBuffer.wrap(byteArray), i7, i10, iVar);
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) {
        return !((Boolean) iVar.c(i.f6530b)).booleanValue() && b0.t(this.f6531a, (InputStream) obj, this.f6533c) == ImageHeaderParser$ImageType.GIF;
    }
}
