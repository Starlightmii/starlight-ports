package d3;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements t, x2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f5359b = new b0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5360a;

    public /* synthetic */ b0(int i7) {
        this.f5360a = i7;
    }

    public static ByteArrayInputStream b(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    @Override // x2.b
    public boolean a(Object obj, File file, x2.i iVar) throws Throwable {
        try {
            s3.b.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e10);
            return false;
        }
    }

    public Class c() {
        switch (this.f5360a) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        switch (this.f5360a) {
            case 0:
                return c0.f5363b;
            case 2:
                return new c(0, new b0(1));
            case 4:
                return new c(0, new b0(3));
            case 6:
                return new c0(1);
            case 11:
                return new a0(yVar.a(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new a0(yVar.a(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new a0(yVar.a(Uri.class, InputStream.class), 0);
            default:
                return new f0(yVar.a(i.class, InputStream.class));
        }
    }
}
