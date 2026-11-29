package g3;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b implements x2.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x2.h f5998b = x2.h.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x2.h f5999c = new x2.h("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, x2.h.f10409e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a3.g f6000a;

    public b(a3.g gVar) {
        this.f6000a = gVar;
    }

    @Override // x2.b
    public final boolean a(Object obj, File file, x2.i iVar) throws Throwable {
        boolean z10;
        Bitmap bitmap = (Bitmap) ((z2.z) obj).get();
        x2.h hVar = f5999c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.c(hVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i7 = s3.i.f8868b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) iVar.c(f5998b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    a3.g gVar = this.f6000a;
                    if (gVar != null) {
                        try {
                            cVar = new com.bumptech.glide.load.data.c(fileOutputStream, gVar);
                        } catch (IOException e10) {
                            e = e10;
                            cVar = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (cVar != null) {
                                try {
                                    cVar.close();
                                } catch (IOException unused) {
                                }
                            }
                            z10 = false;
                        } catch (Throwable th) {
                            th = th;
                            cVar = fileOutputStream;
                            if (cVar != null) {
                                try {
                                    cVar.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        cVar = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, cVar);
                    cVar.close();
                    try {
                        cVar.close();
                    } catch (IOException unused3) {
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + s3.o.c(bitmap) + " in " + s3.i.a(jElapsedRealtimeNanos) + ", options format: " + iVar.c(hVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z10;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // x2.l
    public final int i(x2.i iVar) {
        return 2;
    }
}
