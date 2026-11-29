package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "", "configId", "", "configType", "", "configVersion", Fields.CONFIG_MAX_VERSION, "content", "(Ljava/lang/String;IIILjava/lang/String;)V", "getConfigId", "()Ljava/lang/String;", "getConfigMaxVersion", "()I", "setConfigMaxVersion", "(I)V", "getConfigType", "getConfigVersion", "setConfigVersion", "getContent", "setContent", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConfigData {
    private final String configId;
    private int configMaxVersion;
    private final int configType;
    private int configVersion;
    private String content;

    public ConfigData(String configId, int i9, int i10, int i11, String str) {
        j.g(configId, "configId");
        this.configId = configId;
        this.configType = i9;
        this.configVersion = i10;
        this.configMaxVersion = i11;
        this.content = str;
    }

    public static /* synthetic */ ConfigData copy$default(ConfigData configData, String str, int i9, int i10, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = configData.configId;
        }
        if ((i12 & 2) != 0) {
            i9 = configData.configType;
        }
        int i13 = i9;
        if ((i12 & 4) != 0) {
            i10 = configData.configVersion;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            i11 = configData.configMaxVersion;
        }
        int i15 = i11;
        if ((i12 & 16) != 0) {
            str2 = configData.content;
        }
        return configData.copy(str, i13, i14, i15, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getConfigType() {
        return this.configType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConfigVersion() {
        return this.configVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getConfigMaxVersion() {
        return this.configMaxVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final ConfigData copy(String configId, int configType, int configVersion, int configMaxVersion, String content) {
        j.g(configId, "configId");
        return new ConfigData(configId, configType, configVersion, configMaxVersion, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) other;
        return j.b(this.configId, configData.configId) && this.configType == configData.configType && this.configVersion == configData.configVersion && this.configMaxVersion == configData.configMaxVersion && j.b(this.content, configData.content);
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getConfigMaxVersion() {
        return this.configMaxVersion;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public final String getContent() {
        return this.content;
    }

    public int hashCode() {
        int iA = a.a(this.configMaxVersion, a.a(this.configVersion, a.a(this.configType, this.configId.hashCode() * 31, 31), 31), 31);
        String str = this.content;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final void setConfigMaxVersion(int i9) {
        this.configMaxVersion = i9;
    }

    public final void setConfigVersion(int i9) {
        this.configVersion = i9;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConfigData(configId=");
        sb2.append(this.configId);
        sb2.append(", configType=");
        sb2.append(this.configType);
        sb2.append(", configVersion=");
        sb2.append(this.configVersion);
        sb2.append(", configMaxVersion=");
        sb2.append(this.configMaxVersion);
        sb2.append(", content=");
        return e.o(sb2, this.content, ')');
    }

    public /* synthetic */ ConfigData(String str, int i9, int i10, int i11, String str2, int i12, f fVar) {
        this(str, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11, str2);
    }
}
