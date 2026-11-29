package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzj extends GetSystemUpdateRequest.Builder {
    private String zza;
    private SystemUpdateView zzb;

    public zzj() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest.Builder
    public final GetSystemUpdateRequest build() {
        SystemUpdateView systemUpdateView;
        String str = this.zza;
        if (str != null && (systemUpdateView = this.zzb) != null) {
            return new zzl(str, systemUpdateView, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" name");
        }
        if (this.zzb == null) {
            sb2.append(" view");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest.Builder
    public final GetSystemUpdateRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest.Builder
    public final GetSystemUpdateRequest.Builder setView(SystemUpdateView systemUpdateView) {
        if (systemUpdateView == null) {
            throw new NullPointerException("Null view");
        }
        this.zzb = systemUpdateView;
        return this;
    }

    public zzj(GetSystemUpdateRequest getSystemUpdateRequest) {
        this.zza = getSystemUpdateRequest.getName();
        this.zzb = getSystemUpdateRequest.getView();
    }
}
