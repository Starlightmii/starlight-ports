package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzbq extends ReportSystemUpdateDownloadedRequest {
    private final String zza;

    public /* synthetic */ zzbq(String str, zzbp zzbpVar) {
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateDownloadedRequest) {
            return this.zza.equals(((ReportSystemUpdateDownloadedRequest) obj).getName());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest
    public final ReportSystemUpdateDownloadedRequest.Builder toBuilder() {
        return new zzbo(this);
    }

    public final String toString() {
        return e.p(new StringBuilder("ReportSystemUpdateDownloadedRequest{name="), this.zza, "}");
    }
}
