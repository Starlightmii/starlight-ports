package androidx.appcompat.widget;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f807a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f808b;
    public Object c;
    public Serializable d;

    public okhttp3.k a() {
        return new okhttp3.k(this.f807a, this.f808b, (String[]) this.c, (String[]) this.d);
    }

    public void b(String... cipherSuites) {
        kotlin.jvm.internal.j.g(cipherSuites, "cipherSuites");
        if (!this.f807a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (cipherSuites.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.c = (String[]) cipherSuites.clone();
    }

    public void c(okhttp3.i... cipherSuites) {
        kotlin.jvm.internal.j.g(cipherSuites, "cipherSuites");
        if (!this.f807a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(cipherSuites.length);
        for (okhttp3.i iVar : cipherSuites) {
            arrayList.add(iVar.f12129a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        b((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, java.lang.String[]] */
    public void d(String... tlsVersions) {
        kotlin.jvm.internal.j.g(tlsVersions, "tlsVersions");
        if (!this.f807a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (tlsVersions.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.d = (String[]) tlsVersions.clone();
    }

    public void e(TlsVersion... tlsVersionArr) {
        if (!this.f807a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(tlsVersionArr.length);
        for (TlsVersion tlsVersion : tlsVersionArr) {
            arrayList.add(tlsVersion.javaName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        d((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
