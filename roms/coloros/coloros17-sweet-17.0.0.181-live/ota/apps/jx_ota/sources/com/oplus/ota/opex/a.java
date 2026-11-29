package com.oplus.ota.opex;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8036b;
    public int c;
    public String[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f8038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f8040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String[] f8042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String[] f8044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f8045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String[] f8046n;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OpexCfg{businessCode='");
        sb2.append(this.f8035a);
        sb2.append("', versionCode=");
        sb2.append(this.f8036b);
        sb2.append(", versionType=");
        sb2.append(this.c);
        sb2.append(", productLimits=");
        sb2.append(Arrays.toString(this.d));
        sb2.append(", productLimitsDirection=");
        sb2.append(this.f8037e);
        sb2.append(", nvNumLimits=");
        sb2.append(Arrays.toString(this.f8038f));
        sb2.append(", nvNumLimitsDirection=");
        sb2.append(this.f8039g);
        sb2.append(", otaPrefixLimits=");
        sb2.append(Arrays.toString(this.f8040h));
        sb2.append(", otaPrefixLimitsDirection=");
        sb2.append(this.f8041i);
        sb2.append(", otaVersionLimits=");
        sb2.append(Arrays.toString(this.f8042j));
        sb2.append(", otaVersionLimitsDirection=");
        sb2.append(this.f8043k);
        sb2.append(", brandLimits=");
        sb2.append(Arrays.toString(this.f8044l));
        sb2.append(", androidVersionLimits=");
        sb2.append(Arrays.toString(this.f8045m));
        sb2.append(", osVersionLimits=");
        return androidx.view.e.o(sb2, Arrays.toString(this.f8046n), '}');
    }
}
