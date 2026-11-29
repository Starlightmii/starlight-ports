package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class o5 extends vb {
    private long count;

    public o5(InputStream inputStream) {
        super(inputStream);
    }

    @Override // defpackage.vb
    public synchronized void afterRead(int i) {
        if (i != -1) {
            this.count += (long) i;
        }
    }

    public synchronized long getByteCount() {
        return this.count;
    }

    public int getCount() {
        long byteCount = getByteCount();
        if (byteCount <= 2147483647L) {
            return (int) byteCount;
        }
        k3.f(byteCount);
        return 0;
    }

    public synchronized long resetByteCount() {
        long j;
        j = this.count;
        this.count = 0L;
        return j;
    }

    public int resetCount() {
        long jResetByteCount = resetByteCount();
        if (jResetByteCount <= 2147483647L) {
            return (int) jResetByteCount;
        }
        k3.f(jResetByteCount);
        return 0;
    }

    @Override // defpackage.vb, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        long jSkip;
        jSkip = super.skip(j);
        this.count += jSkip;
        return jSkip;
    }
}
