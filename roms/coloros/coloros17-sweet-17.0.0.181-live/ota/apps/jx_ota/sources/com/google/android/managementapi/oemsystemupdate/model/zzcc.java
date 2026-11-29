package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzcc extends ReportSystemUpdateDownloadingRequest {
    private final String zza;

    public /* synthetic */ zzcc(String str, zzcb zzcbVar) {
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateDownloadingRequest) {
            return this.zza.equals(((ReportSystemUpdateDownloadingRequest) obj).getName());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest
    public final ReportSystemUpdateDownloadingRequest.Builder toBuilder() {
        return new zzca(this);
    }

    public final String toString() {
        return e.p(new StringBuilder("ReportSystemUpdateDownloadingRequest{name="), this.zza, "}");
    }
}
