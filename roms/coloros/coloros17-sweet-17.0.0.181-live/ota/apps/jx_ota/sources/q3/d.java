package q3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n3.a f12634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f12635b;

    public d(n3.a aVar, byte[] bArr) {
        if (aVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f12634a = aVar;
        this.f12635b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f12634a.equals(dVar.f12634a)) {
            return Arrays.equals(this.f12635b, dVar.f12635b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12635b) ^ ((this.f12634a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f12634a + ", bytes=[...]}";
    }
}
