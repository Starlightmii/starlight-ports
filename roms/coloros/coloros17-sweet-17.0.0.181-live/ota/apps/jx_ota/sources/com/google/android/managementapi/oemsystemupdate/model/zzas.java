package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzas extends ReportSystemUpdateAppliedRequest {
    private final String zza;

    public /* synthetic */ zzas(String str, zzar zzarVar) {
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateAppliedRequest) {
            return this.zza.equals(((ReportSystemUpdateAppliedRequest) obj).getName());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest
    public final ReportSystemUpdateAppliedRequest.Builder toBuilder() {
        return new zzaq(this);
    }

    public final String toString() {
        return e.p(new StringBuilder("ReportSystemUpdateAppliedRequest{name="), this.zza, "}");
    }
}
