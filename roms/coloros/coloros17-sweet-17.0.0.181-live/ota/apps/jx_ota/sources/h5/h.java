package h5;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f9380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9381b;

    public h(ImmutableList immutableList, b bVar) {
        this.f9380a = immutableList;
        this.f9381b = bVar;
    }

    public static com.oplus.drs.core.rt.c a() {
        com.oplus.drs.core.rt.c cVar = new com.oplus.drs.core.rt.c(9, false);
        ImmutableList immutableListOf = ImmutableList.of();
        if (immutableListOf == null) {
            throw new NullPointerException("Null networkParams");
        }
        cVar.f7520b = immutableListOf;
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f9380a.equals(hVar.f9380a)) {
                b bVar = hVar.f9381b;
                b bVar2 = this.f9381b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9380a.hashCode() ^ 1000003;
        b bVar = this.f9381b;
        return (bVar == null ? 0 : bVar.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        return androidx.view.e.m("NetworkInfo{networkParams=", this.f9380a.toString(), ", internalNetworkParamsMetadata=", String.valueOf(this.f9381b), "}");
    }
}
