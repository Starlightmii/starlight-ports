package com.oppo.obus.common.configmetadata.core.entity.sample;

import io.protostuff.t;
import java.io.Serializable;
import java.util.Map;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class MinAppSampleConfig implements Serializable {
    private static final long serialVersionUID = 4977155955973213725L;

    @t(1)
    @b(alternate = {"a"}, value = "appId")
    private String appId;

    @t(4)
    @b(alternate = {"e"}, value = "events")
    private Map<Integer, EventSample> events;

    @t(3)
    @b(alternate = {"s"}, value = "sample")
    private Long sample;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @t(2)
    private Integer f8404v;

    public MinAppSampleConfig() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof MinAppSampleConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MinAppSampleConfig)) {
            return false;
        }
        MinAppSampleConfig minAppSampleConfig = (MinAppSampleConfig) obj;
        if (!minAppSampleConfig.canEqual(this)) {
            return false;
        }
        Integer v5 = getV();
        Integer v7 = minAppSampleConfig.getV();
        if (v5 != null ? !v5.equals(v7) : v7 != null) {
            return false;
        }
        Long sample = getSample();
        Long sample2 = minAppSampleConfig.getSample();
        if (sample != null ? !sample.equals(sample2) : sample2 != null) {
            return false;
        }
        String appId = getAppId();
        String appId2 = minAppSampleConfig.getAppId();
        if (appId != null ? !appId.equals(appId2) : appId2 != null) {
            return false;
        }
        Map<Integer, EventSample> events = getEvents();
        Map<Integer, EventSample> events2 = minAppSampleConfig.getEvents();
        return events != null ? events.equals(events2) : events2 == null;
    }

    public String getAppId() {
        return this.appId;
    }

    public Map<Integer, EventSample> getEvents() {
        return this.events;
    }

    public Long getSample() {
        return this.sample;
    }

    public Integer getV() {
        return this.f8404v;
    }

    public int hashCode() {
        Integer v5 = getV();
        int iHashCode = v5 == null ? 43 : v5.hashCode();
        Long sample = getSample();
        int iHashCode2 = ((iHashCode + 59) * 59) + (sample == null ? 43 : sample.hashCode());
        String appId = getAppId();
        int i9 = iHashCode2 * 59;
        int iHashCode3 = appId == null ? 43 : appId.hashCode();
        Map<Integer, EventSample> events = getEvents();
        return ((i9 + iHashCode3) * 59) + (events != null ? events.hashCode() : 43);
    }

    public MinAppSampleConfig setAppId(String str) {
        this.appId = str;
        return this;
    }

    public MinAppSampleConfig setEvents(Map<Integer, EventSample> map) {
        this.events = map;
        return this;
    }

    public MinAppSampleConfig setSample(Long l4) {
        this.sample = l4;
        return this;
    }

    public MinAppSampleConfig setV(Integer num) {
        this.f8404v = num;
        return this;
    }

    public String toString() {
        return "MinAppSampleConfig(appId=" + getAppId() + ", v=" + getV() + ", sample=" + getSample() + ", events=" + getEvents() + ")";
    }

    public MinAppSampleConfig(String str, Integer num, Long l4, Map<Integer, EventSample> map) {
        this.appId = str;
        this.f8404v = num;
        this.sample = l4;
        this.events = map;
    }
}
