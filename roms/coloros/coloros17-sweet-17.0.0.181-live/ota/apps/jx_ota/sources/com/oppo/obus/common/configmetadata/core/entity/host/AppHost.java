package com.oppo.obus.common.configmetadata.core.entity.host;

import io.protostuff.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class AppHost implements Serializable {
    private static final long serialVersionUID = 3155231219215579302L;

    @t(1)
    private String appId;

    @t(2)
    private String bizHost;

    @t(3)
    private String techHost;

    public AppHost() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AppHost;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AppHost)) {
            return false;
        }
        AppHost appHost = (AppHost) obj;
        if (!appHost.canEqual(this)) {
            return false;
        }
        String appId = getAppId();
        String appId2 = appHost.getAppId();
        if (appId != null ? !appId.equals(appId2) : appId2 != null) {
            return false;
        }
        String bizHost = getBizHost();
        String bizHost2 = appHost.getBizHost();
        if (bizHost != null ? !bizHost.equals(bizHost2) : bizHost2 != null) {
            return false;
        }
        String techHost = getTechHost();
        String techHost2 = appHost.getTechHost();
        return techHost != null ? techHost.equals(techHost2) : techHost2 == null;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getBizHost() {
        return this.bizHost;
    }

    public String getTechHost() {
        return this.techHost;
    }

    public int hashCode() {
        String appId = getAppId();
        int iHashCode = appId == null ? 43 : appId.hashCode();
        String bizHost = getBizHost();
        int i9 = (iHashCode + 59) * 59;
        int iHashCode2 = bizHost == null ? 43 : bizHost.hashCode();
        String techHost = getTechHost();
        return ((i9 + iHashCode2) * 59) + (techHost != null ? techHost.hashCode() : 43);
    }

    public AppHost setAppId(String str) {
        this.appId = str;
        return this;
    }

    public AppHost setBizHost(String str) {
        this.bizHost = str;
        return this;
    }

    public AppHost setTechHost(String str) {
        this.techHost = str;
        return this;
    }

    public String toString() {
        return "AppHost(appId=" + getAppId() + ", bizHost=" + getBizHost() + ", techHost=" + getTechHost() + ")";
    }

    public AppHost(String str, String str2, String str3) {
        this.appId = str;
        this.bizHost = str2;
        this.techHost = str3;
    }
}
