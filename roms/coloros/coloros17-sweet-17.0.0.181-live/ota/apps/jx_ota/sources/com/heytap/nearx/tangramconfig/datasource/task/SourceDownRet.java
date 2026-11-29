package com.heytap.nearx.tangramconfig.datasource.task;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "", "isDataValid", "", "tempConfigFile", "", "updateConfig", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "(ZLjava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/ConfigData;)V", "()Z", "getTempConfigFile", "()Ljava/lang/String;", "setTempConfigFile", "(Ljava/lang/String;)V", "getUpdateConfig", "()Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SourceDownRet {
    private final boolean isDataValid;
    private String tempConfigFile;
    private final ConfigData updateConfig;

    public SourceDownRet() {
        this(false, null, null, 7, null);
    }

    public static /* synthetic */ SourceDownRet copy$default(SourceDownRet sourceDownRet, boolean z10, String str, ConfigData configData, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z10 = sourceDownRet.isDataValid;
        }
        if ((i9 & 2) != 0) {
            str = sourceDownRet.tempConfigFile;
        }
        if ((i9 & 4) != 0) {
            configData = sourceDownRet.updateConfig;
        }
        return sourceDownRet.copy(z10, str, configData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTempConfigFile() {
        return this.tempConfigFile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConfigData getUpdateConfig() {
        return this.updateConfig;
    }

    public final SourceDownRet copy(boolean isDataValid, String tempConfigFile, ConfigData updateConfig) {
        return new SourceDownRet(isDataValid, tempConfigFile, updateConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceDownRet)) {
            return false;
        }
        SourceDownRet sourceDownRet = (SourceDownRet) other;
        return this.isDataValid == sourceDownRet.isDataValid && j.b(this.tempConfigFile, sourceDownRet.tempConfigFile) && j.b(this.updateConfig, sourceDownRet.updateConfig);
    }

    public final String getTempConfigFile() {
        return this.tempConfigFile;
    }

    public final ConfigData getUpdateConfig() {
        return this.updateConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z10 = this.isDataValid;
        ?? r0 = z10;
        if (z10) {
            r0 = 1;
        }
        int i9 = r0 * 31;
        String str = this.tempConfigFile;
        int iHashCode = (i9 + (str == null ? 0 : str.hashCode())) * 31;
        ConfigData configData = this.updateConfig;
        return iHashCode + (configData != null ? configData.hashCode() : 0);
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }

    public final void setTempConfigFile(String str) {
        this.tempConfigFile = str;
    }

    public String toString() {
        return "SourceDownRet(isDataValid=" + this.isDataValid + ", tempConfigFile=" + this.tempConfigFile + ", updateConfig=" + this.updateConfig + ')';
    }

    public SourceDownRet(boolean z10, String str, ConfigData configData) {
        this.isDataValid = z10;
        this.tempConfigFile = str;
        this.updateConfig = configData;
    }

    public /* synthetic */ SourceDownRet(boolean z10, String str, ConfigData configData, int i9, f fVar) {
        this((i9 & 1) != 0 ? false : z10, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? null : configData);
    }
}
