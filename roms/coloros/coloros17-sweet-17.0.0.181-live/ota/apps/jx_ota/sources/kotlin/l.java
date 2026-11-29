package kotlin;

import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f10925a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.j.i(this.f10925a & HandshakePattern.NULL, ((l) obj).f10925a & HandshakePattern.NULL);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f10925a == ((l) obj).f10925a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f10925a);
    }

    public final String toString() {
        return String.valueOf(this.f10925a & HandshakePattern.NULL);
    }
}
