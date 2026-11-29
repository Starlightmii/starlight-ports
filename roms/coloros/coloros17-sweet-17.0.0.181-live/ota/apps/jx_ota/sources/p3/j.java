package p3;

import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;

/* JADX INFO: loaded from: classes.dex */
public final class j extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientInfo$ClientType f12541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f12542b;

    public j(ClientInfo$ClientType clientInfo$ClientType, h hVar) {
        this.f12541a = clientInfo$ClientType;
        this.f12542b = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        ClientInfo$ClientType clientInfo$ClientType = this.f12541a;
        if (clientInfo$ClientType != null ? clientInfo$ClientType.equals(((j) qVar).f12541a) : ((j) qVar).f12541a == null) {
            if (this.f12542b.equals(((j) qVar).f12542b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ClientInfo$ClientType clientInfo$ClientType = this.f12541a;
        return this.f12542b.hashCode() ^ (((clientInfo$ClientType == null ? 0 : clientInfo$ClientType.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f12541a + ", androidClientInfo=" + this.f12542b + "}";
    }
}
