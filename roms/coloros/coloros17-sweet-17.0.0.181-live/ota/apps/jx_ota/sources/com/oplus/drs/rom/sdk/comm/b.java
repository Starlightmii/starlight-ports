package com.oplus.drs.rom.sdk.comm;

import com.oplus.drs.core.model.TrackType;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7687b;
    public final boolean c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f7696m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TrackType f7697n;

    public b(a aVar) {
        this.f7686a = aVar.f7675b;
        this.f7687b = aVar.c;
        this.c = aVar.d;
        this.d = aVar.f7676e;
        this.f7688e = aVar.f7677f;
        this.f7689f = aVar.f7678g;
        this.f7690g = aVar.f7679h;
        this.f7691h = aVar.f7680i;
        this.f7692i = aVar.f7681j;
        this.f7693j = aVar.f7682k;
        this.f7694k = aVar.f7683l;
        this.f7695l = aVar.f7684m;
        this.f7696m = aVar.f7685n;
        this.f7697n = aVar.f7674a;
    }

    public final String toString() {
        return "ClientAppConfig{region='" + this.f7686a + "', feedbackRegion='" + this.f7687b + "', enableLog=" + this.c + ", enableTrackSdkCrash=" + this.d + ", defaultToDeviceProtectedStorage=" + this.f7688e + ", enableTrackInCurrentProcess=" + this.f7689f + ", enableCacheStdId=" + this.f7690g + ", ipcIdleUnbindMinutes=" + this.f7691h + ", enableNetRequest=" + this.f7692i + ", storageFilePrefix='" + this.f7693j + "', legacyDrainProcess='" + this.f7694k + "', enableLegacyDataMigration=" + this.f7695l + ", forceJsonSerialization=" + this.f7696m + '}';
    }
}
