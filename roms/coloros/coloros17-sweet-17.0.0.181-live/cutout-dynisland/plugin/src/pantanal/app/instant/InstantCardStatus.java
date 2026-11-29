package pantanal.app.instant;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class InstantCardStatus {
    private final int status;
    private final String uri;

    public InstantCardStatus(String uri, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.status = i;
    }

    public static /* synthetic */ InstantCardStatus copy$default(InstantCardStatus instantCardStatus, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instantCardStatus.uri;
        }
        if ((i2 & 2) != 0) {
            i = instantCardStatus.status;
        }
        return instantCardStatus.copy(str, i);
    }

    public final String component1() {
        return this.uri;
    }

    public final int component2() {
        return this.status;
    }

    public final InstantCardStatus copy(String uri, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new InstantCardStatus(uri, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantCardStatus)) {
            return false;
        }
        InstantCardStatus instantCardStatus = (InstantCardStatus) obj;
        return Intrinsics.areEqual(this.uri, instantCardStatus.uri) && this.status == instantCardStatus.status;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + (this.uri.hashCode() * 31);
    }

    public String toString() {
        return "InstantCardStatus(uri=" + this.uri + ", status=" + this.status + ")";
    }
}
