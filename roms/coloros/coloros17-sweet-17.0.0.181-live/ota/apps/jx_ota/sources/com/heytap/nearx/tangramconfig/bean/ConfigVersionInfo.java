package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tBA\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bB\u001b\b\u0016\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eB\u001b\b\u0016\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011B\u001b\b\u0016\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u00061"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;", "", "configId", "", "configType", "", BRPluginConfig.VERSION, "configVersion", "productVersion", "(Ljava/lang/String;IIII)V", "err", "(Ljava/lang/String;IIIILjava/lang/String;)V", "mode", Fields.PRODUCT_ID, "(ILjava/lang/String;)V", "need", "", "(ZLjava/lang/String;)V", "httpcode", "(Ljava/lang/String;I)V", "(Ljava/lang/String;IIIIILjava/lang/String;IZLjava/lang/String;)V", "getConfigId", "()Ljava/lang/String;", "getConfigType", "()I", "getConfigVersion", "getErr", "getHttpcode", "getMode", "getNeed", "()Z", "getProductId", "getProductVersion", "getVersion", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConfigVersionInfo {
    private final String configId;
    private final int configType;
    private final int configVersion;
    private final String err;
    private final int httpcode;
    private final int mode;
    private final boolean need;
    private final String productId;
    private final int productVersion;
    private final int version;

    public ConfigVersionInfo(String configId, int i9, int i10, int i11, int i12, int i13, String productId, int i14, boolean z10, String err) {
        j.g(configId, "configId");
        j.g(productId, "productId");
        j.g(err, "err");
        this.configId = configId;
        this.configType = i9;
        this.version = i10;
        this.configVersion = i11;
        this.productVersion = i12;
        this.mode = i13;
        this.productId = productId;
        this.httpcode = i14;
        this.need = z10;
        this.err = err;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErr() {
        return this.err;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getConfigType() {
        return this.configType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getConfigVersion() {
        return this.configVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getProductVersion() {
        return this.productVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getHttpcode() {
        return this.httpcode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getNeed() {
        return this.need;
    }

    public final ConfigVersionInfo copy(String configId, int configType, int version, int configVersion, int productVersion, int mode, String productId, int httpcode, boolean need, String err) {
        j.g(configId, "configId");
        j.g(productId, "productId");
        j.g(err, "err");
        return new ConfigVersionInfo(configId, configType, version, configVersion, productVersion, mode, productId, httpcode, need, err);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigVersionInfo)) {
            return false;
        }
        ConfigVersionInfo configVersionInfo = (ConfigVersionInfo) other;
        return j.b(this.configId, configVersionInfo.configId) && this.configType == configVersionInfo.configType && this.version == configVersionInfo.version && this.configVersion == configVersionInfo.configVersion && this.productVersion == configVersionInfo.productVersion && this.mode == configVersionInfo.mode && j.b(this.productId, configVersionInfo.productId) && this.httpcode == configVersionInfo.httpcode && this.need == configVersionInfo.need && j.b(this.err, configVersionInfo.err);
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public final String getErr() {
        return this.err;
    }

    public final int getHttpcode() {
        return this.httpcode;
    }

    public final int getMode() {
        return this.mode;
    }

    public final boolean getNeed() {
        return this.need;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductVersion() {
        return this.productVersion;
    }

    public final int getVersion() {
        return this.version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        int iA = a.a(this.httpcode, a.b(a.a(this.mode, a.a(this.productVersion, a.a(this.configVersion, a.a(this.version, a.a(this.configType, this.configId.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.productId), 31);
        boolean z10 = this.need;
        ?? r6 = z10;
        if (z10) {
            r6 = 1;
        }
        return this.err.hashCode() + ((iA + r6) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConfigVersionInfo(configId=");
        sb2.append(this.configId);
        sb2.append(", configType=");
        sb2.append(this.configType);
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append(", configVersion=");
        sb2.append(this.configVersion);
        sb2.append(", productVersion=");
        sb2.append(this.productVersion);
        sb2.append(", mode=");
        sb2.append(this.mode);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", httpcode=");
        sb2.append(this.httpcode);
        sb2.append(", need=");
        sb2.append(this.need);
        sb2.append(", err=");
        return e.o(sb2, this.err, ')');
    }

    public /* synthetic */ ConfigVersionInfo(String str, int i9, int i10, int i11, int i12, int i13, String str2, int i14, boolean z10, String str3, int i15, f fVar) {
        this(str, (i15 & 2) != 0 ? 0 : i9, (i15 & 4) != 0 ? 0 : i10, (i15 & 8) != 0 ? 0 : i11, (i15 & 16) != 0 ? 0 : i12, (i15 & 32) != 0 ? 0 : i13, (i15 & 64) != 0 ? "" : str2, (i15 & 128) != 0 ? 0 : i14, (i15 & 256) == 0 ? z10 : false, (i15 & 512) == 0 ? str3 : "");
    }

    public /* synthetic */ ConfigVersionInfo(String str, int i9, int i10, int i11, int i12, int i13, f fVar) {
        this(str, (i13 & 2) != 0 ? 0 : i9, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigVersionInfo(String configId, int i9, int i10, int i11, int i12) {
        this(configId, i9, i10, i11, i12, 0, "", 0, false, "");
        j.g(configId, "configId");
    }

    public /* synthetic */ ConfigVersionInfo(String str, int i9, int i10, int i11, int i12, String str2, int i13, f fVar) {
        this(str, (i13 & 2) != 0 ? 0 : i9, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) == 0 ? i12 : 0, (i13 & 32) != 0 ? "" : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigVersionInfo(String configId, int i9, int i10, int i11, int i12, String err) {
        this(configId, i9, i10, i11, i12, 0, "", 0, false, err);
        j.g(configId, "configId");
        j.g(err, "err");
    }

    public /* synthetic */ ConfigVersionInfo(int i9, String str, int i10, f fVar) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigVersionInfo(int i9, String productId) {
        this("", 0, 0, 0, 0, i9, productId, 0, false, "");
        j.g(productId, "productId");
    }

    public /* synthetic */ ConfigVersionInfo(boolean z10, String str, int i9, f fVar) {
        this((i9 & 1) != 0 ? false : z10, (i9 & 2) != 0 ? "" : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigVersionInfo(boolean z10, String productId) {
        this("", 0, 0, 0, 0, 0, productId, 0, z10, "");
        j.g(productId, "productId");
    }

    public /* synthetic */ ConfigVersionInfo(String str, int i9, int i10, f fVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigVersionInfo(String productId, int i9) {
        this("", 0, 0, 0, 0, 0, productId, i9, false, "");
        j.g(productId, "productId");
    }
}
