package com.oppo.obus.common.configmetadata.core.entity.event;

import io.protostuff.t;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MinAppEventConfig implements Serializable {
    private static final long serialVersionUID = -942906039671257136L;

    @t(1)
    private String appId;

    @t(4)
    private List<EventInfo> events;

    @t(3)
    private List<String> packages;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @t(2)
    private Integer f8402v;

    public MinAppEventConfig() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof MinAppEventConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MinAppEventConfig)) {
            return false;
        }
        MinAppEventConfig minAppEventConfig = (MinAppEventConfig) obj;
        if (!minAppEventConfig.canEqual(this)) {
            return false;
        }
        Integer v5 = getV();
        Integer v7 = minAppEventConfig.getV();
        if (v5 != null ? !v5.equals(v7) : v7 != null) {
            return false;
        }
        String appId = getAppId();
        String appId2 = minAppEventConfig.getAppId();
        if (appId != null ? !appId.equals(appId2) : appId2 != null) {
            return false;
        }
        List<String> packages = getPackages();
        List<String> packages2 = minAppEventConfig.getPackages();
        if (packages != null ? !packages.equals(packages2) : packages2 != null) {
            return false;
        }
        List<EventInfo> events = getEvents();
        List<EventInfo> events2 = minAppEventConfig.getEvents();
        return events != null ? events.equals(events2) : events2 == null;
    }

    public String getAppId() {
        return this.appId;
    }

    public List<EventInfo> getEvents() {
        return this.events;
    }

    public List<String> getPackages() {
        return this.packages;
    }

    public Integer getV() {
        return this.f8402v;
    }

    public int hashCode() {
        Integer v5 = getV();
        int iHashCode = v5 == null ? 43 : v5.hashCode();
        String appId = getAppId();
        int iHashCode2 = ((iHashCode + 59) * 59) + (appId == null ? 43 : appId.hashCode());
        List<String> packages = getPackages();
        int i9 = iHashCode2 * 59;
        int iHashCode3 = packages == null ? 43 : packages.hashCode();
        List<EventInfo> events = getEvents();
        return ((i9 + iHashCode3) * 59) + (events != null ? events.hashCode() : 43);
    }

    public MinAppEventConfig setAppId(String str) {
        this.appId = str;
        return this;
    }

    public MinAppEventConfig setEvents(List<EventInfo> list) {
        this.events = list;
        return this;
    }

    public MinAppEventConfig setPackages(List<String> list) {
        this.packages = list;
        return this;
    }

    public MinAppEventConfig setV(Integer num) {
        this.f8402v = num;
        return this;
    }

    public String toString() {
        return "MinAppEventConfig(appId=" + getAppId() + ", v=" + getV() + ", packages=" + getPackages() + ", events=" + getEvents() + ")";
    }

    public MinAppEventConfig(String str, Integer num, List<String> list, List<EventInfo> list2) {
        this.appId = str;
        this.f8402v = num;
        this.packages = list;
        this.events = list2;
    }
}
