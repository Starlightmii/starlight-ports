package t0;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9323b;

    public a(f fVar) {
        this.f9323b = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i7, int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j3 = this.f9322a;
            f fVar = this.f9323b;
            if (j3 != j) {
                if (j3 >= 0 && j >= j3 + ((long) fVar.f9326a.available())) {
                    return -1;
                }
                fVar.seek(j);
                this.f9322a = j;
            }
            if (i10 > fVar.f9326a.available()) {
                i10 = fVar.f9326a.available();
            }
            int i11 = fVar.read(bArr, i7, i10);
            if (i11 >= 0) {
                this.f9322a += (long) i11;
                return i11;
            }
        } catch (IOException unused) {
        }
        this.f9322a = -1L;
        return -1;
    }
}
