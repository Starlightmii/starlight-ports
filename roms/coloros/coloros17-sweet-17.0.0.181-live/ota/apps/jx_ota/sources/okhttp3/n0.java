package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f12237b;
    public final InetSocketAddress c;

    public n0(a aVar, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.j.g(socketAddress, "socketAddress");
        this.f12236a = aVar;
        this.f12237b = proxy;
        this.c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (kotlin.jvm.internal.j.b(n0Var.f12236a, this.f12236a) && kotlin.jvm.internal.j.b(n0Var.f12237b, this.f12237b) && kotlin.jvm.internal.j.b(n0Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f12237b.hashCode() + ((this.f12236a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
