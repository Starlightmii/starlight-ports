package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzo extends GetUpdateControlStateRequest {
    private zzo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof GetUpdateControlStateRequest);
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest
    public final GetUpdateControlStateRequest.Builder toBuilder() {
        return new zzm();
    }

    public final String toString() {
        return "GetUpdateControlStateRequest{}";
    }

    public /* synthetic */ zzo(zzn zznVar) {
    }
}
