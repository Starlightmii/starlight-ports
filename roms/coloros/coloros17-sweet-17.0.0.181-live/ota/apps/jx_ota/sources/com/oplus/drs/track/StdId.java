package com.oplus.drs.track;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/drs/track/StdId;", "", "duid", "", Fields.OUID_FIELD, "(Ljava/lang/String;Ljava/lang/String;)V", "getDuid", "()Ljava/lang/String;", "getOuid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StdId {
    private final String duid;
    private final String ouid;

    public StdId(String str, String str2) {
        this.duid = str;
        this.ouid = str2;
    }

    public static /* synthetic */ StdId copy$default(StdId stdId, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = stdId.duid;
        }
        if ((i9 & 2) != 0) {
            str2 = stdId.ouid;
        }
        return stdId.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDuid() {
        return this.duid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOuid() {
        return this.ouid;
    }

    public final StdId copy(String duid, String ouid) {
        return new StdId(duid, ouid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StdId)) {
            return false;
        }
        StdId stdId = (StdId) other;
        return j.b(this.duid, stdId.duid) && j.b(this.ouid, stdId.ouid);
    }

    public final String getDuid() {
        return this.duid;
    }

    public final String getOuid() {
        return this.ouid;
    }

    public int hashCode() {
        String str = this.duid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ouid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StdId(duid=");
        sb2.append(this.duid);
        sb2.append(", ouid=");
        return e.o(sb2, this.ouid, ')');
    }
}
