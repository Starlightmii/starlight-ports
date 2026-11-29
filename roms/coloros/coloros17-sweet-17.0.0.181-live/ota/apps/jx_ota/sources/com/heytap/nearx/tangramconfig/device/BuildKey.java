package com.heytap.nearx.tangramconfig.device;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/heytap/nearx/tangramconfig/device/BuildKey;", "", Fields.PRODUCT_ID, "", "channelId", "buildNo", "region", Fields.ADG_FIELD, "customParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAdg", "()Ljava/lang/String;", "getBuildNo", "getChannelId", "getCustomParams", "()Ljava/util/Map;", "getProductId", "getRegion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BuildKey {
    private final String adg;
    private final String buildNo;
    private final String channelId;
    private final Map<String, String> customParams;
    private final String productId;
    private final String region;

    public BuildKey(String productId, String channelId, String buildNo, String region, String adg, Map<String, String> customParams) {
        j.g(productId, "productId");
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        j.g(adg, "adg");
        j.g(customParams, "customParams");
        this.productId = productId;
        this.channelId = channelId;
        this.buildNo = buildNo;
        this.region = region;
        this.adg = adg;
        this.customParams = customParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BuildKey copy$default(BuildKey buildKey, String str, String str2, String str3, String str4, String str5, Map map, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = buildKey.productId;
        }
        if ((i9 & 2) != 0) {
            str2 = buildKey.channelId;
        }
        String str6 = str2;
        if ((i9 & 4) != 0) {
            str3 = buildKey.buildNo;
        }
        String str7 = str3;
        if ((i9 & 8) != 0) {
            str4 = buildKey.region;
        }
        String str8 = str4;
        if ((i9 & 16) != 0) {
            str5 = buildKey.adg;
        }
        String str9 = str5;
        if ((i9 & 32) != 0) {
            map = buildKey.customParams;
        }
        return buildKey.copy(str, str6, str7, str8, str9, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildNo() {
        return this.buildNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdg() {
        return this.adg;
    }

    public final Map<String, String> component6() {
        return this.customParams;
    }

    public final BuildKey copy(String productId, String channelId, String buildNo, String region, String adg, Map<String, String> customParams) {
        j.g(productId, "productId");
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        j.g(adg, "adg");
        j.g(customParams, "customParams");
        return new BuildKey(productId, channelId, buildNo, region, adg, customParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildKey)) {
            return false;
        }
        BuildKey buildKey = (BuildKey) other;
        return j.b(this.productId, buildKey.productId) && j.b(this.channelId, buildKey.channelId) && j.b(this.buildNo, buildKey.buildNo) && j.b(this.region, buildKey.region) && j.b(this.adg, buildKey.adg) && j.b(this.customParams, buildKey.customParams);
    }

    public final String getAdg() {
        return this.adg;
    }

    public final String getBuildNo() {
        return this.buildNo;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Map<String, String> getCustomParams() {
        return this.customParams;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return this.customParams.hashCode() + a.b(a.b(a.b(a.b(this.productId.hashCode() * 31, 31, this.channelId), 31, this.buildNo), 31, this.region), 31, this.adg);
    }

    public String toString() {
        return "BuildKey(productId=" + this.productId + ", channelId=" + this.channelId + ", buildNo=" + this.buildNo + ", region=" + this.region + ", adg=" + this.adg + ", customParams=" + this.customParams + ')';
    }

    public /* synthetic */ BuildKey(String str, String str2, String str3, String str4, String str5, Map map, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? "0" : str2, (i9 & 4) != 0 ? "0" : str3, (i9 & 8) != 0 ? "CN" : str4, (i9 & 16) == 0 ? str5 : "0", (i9 & 32) != 0 ? new ConcurrentHashMap() : map);
    }
}
