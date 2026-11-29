package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class m4 extends i {
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        synchronized (this) {
            B(bArr, i, i2);
        }
    }

    @Override // defpackage.i
    public final synchronized byte[] y() {
        return z();
    }

    @Override // defpackage.i, java.io.OutputStream
    public final synchronized void write(int i) {
        A(i);
    }
}
