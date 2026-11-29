package com.platform.account.net.netrequest.bean;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class DynamicHostResponse {
    private String countryDomainMapping;
    private long refreshInterval;

    public String getCountryDomainMapping() {
        return this.countryDomainMapping;
    }

    public long getRefreshInterval() {
        return this.refreshInterval;
    }

    public void setCountryDomainMapping(String str) {
        this.countryDomainMapping = str;
    }

    public void setRefreshInterval(long j2) {
        this.refreshInterval = j2;
    }

    public String toString() {
        return "DynamicHostResponse{countryDomainMapping='" + this.countryDomainMapping + "', refreshInterval=" + this.refreshInterval + '}';
    }
}
