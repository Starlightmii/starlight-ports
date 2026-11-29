package com.heytap.nearx.tangramconfig.device;

import android.os.Build;
import androidx.view.e;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B%\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bB/\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bBE\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0002\u0010\u000eBM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JQ\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0004R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006,"}, d2 = {"Lcom/heytap/nearx/tangramconfig/device/ApkBuildInfo;", "", "channelId", "", "(Ljava/lang/String;)V", "buildNo", "(Ljava/lang/String;Ljava/lang/String;)V", "region", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", Fields.ADG_FIELD, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "customParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", RequestData.TYPE_BRAND, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;Ljava/lang/String;)V", "getAdg", "()I", "getBrand", "()Ljava/lang/String;", "getBuildNo", "getChannelId", "getCustomParams", "()Ljava/util/Map;", Fields.PRODUCT_ID, "getProductId$com_heytap_nearx_tangramconfig", "setProductId$com_heytap_nearx_tangramconfig", "getRegion", "buildKey", "Lcom/heytap/nearx/tangramconfig/device/BuildKey;", "buildKey$com_heytap_nearx_tangramconfig", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ApkBuildInfo {
    private final int adg;
    private final String brand;
    private final String buildNo;
    private final String channelId;
    private final Map<String, String> customParams;
    private String productId;
    private final String region;

    public ApkBuildInfo() {
        this(null, null, null, 0, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApkBuildInfo copy$default(ApkBuildInfo apkBuildInfo, String str, String str2, String str3, int i9, Map map, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = apkBuildInfo.channelId;
        }
        if ((i10 & 2) != 0) {
            str2 = apkBuildInfo.buildNo;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = apkBuildInfo.region;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            i9 = apkBuildInfo.adg;
        }
        int i11 = i9;
        if ((i10 & 16) != 0) {
            map = apkBuildInfo.customParams;
        }
        Map map2 = map;
        if ((i10 & 32) != 0) {
            str4 = apkBuildInfo.brand;
        }
        return apkBuildInfo.copy(str, str5, str6, i11, map2, str4);
    }

    public final BuildKey buildKey$com_heytap_nearx_tangramconfig(String productId) {
        j.g(productId, "productId");
        return new BuildKey(productId, this.channelId, this.buildNo, this.region, String.valueOf(this.adg), this.customParams);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildNo() {
        return this.buildNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAdg() {
        return this.adg;
    }

    public final Map<String, String> component5() {
        return this.customParams;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    public final ApkBuildInfo copy(String channelId, String buildNo, String region, int adg, Map<String, String> customParams, String brand) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        j.g(customParams, "customParams");
        j.g(brand, "brand");
        return new ApkBuildInfo(channelId, buildNo, region, adg, customParams, brand);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApkBuildInfo)) {
            return false;
        }
        ApkBuildInfo apkBuildInfo = (ApkBuildInfo) other;
        return j.b(this.channelId, apkBuildInfo.channelId) && j.b(this.buildNo, apkBuildInfo.buildNo) && j.b(this.region, apkBuildInfo.region) && this.adg == apkBuildInfo.adg && j.b(this.customParams, apkBuildInfo.customParams) && j.b(this.brand, apkBuildInfo.brand);
    }

    public final int getAdg() {
        return this.adg;
    }

    public final String getBrand() {
        return this.brand;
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

    /* JADX INFO: renamed from: getProductId$com_heytap_nearx_tangramconfig, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return this.brand.hashCode() + ((this.customParams.hashCode() + a.a(this.adg, a.b(a.b(this.channelId.hashCode() * 31, 31, this.buildNo), 31, this.region), 31)) * 31);
    }

    public final void setProductId$com_heytap_nearx_tangramconfig(String str) {
        j.g(str, "<set-?>");
        this.productId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ApkBuildInfo(channelId=");
        sb2.append(this.channelId);
        sb2.append(", buildNo=");
        sb2.append(this.buildNo);
        sb2.append(", region=");
        sb2.append(this.region);
        sb2.append(", adg=");
        sb2.append(this.adg);
        sb2.append(", customParams=");
        sb2.append(this.customParams);
        sb2.append(", brand=");
        return e.o(sb2, this.brand, ')');
    }

    public ApkBuildInfo(String channelId, String buildNo, String region, int i9, Map<String, String> customParams, String brand) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        j.g(customParams, "customParams");
        j.g(brand, "brand");
        this.channelId = channelId;
        this.buildNo = buildNo;
        this.region = region;
        this.adg = i9;
        this.customParams = customParams;
        this.brand = brand;
        this.productId = "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i9, Map map, String BRAND, int i10, f fVar) {
        str = (i10 & 1) != 0 ? "0" : str;
        str2 = (i10 & 2) != 0 ? "0" : str2;
        str3 = (i10 & 4) != 0 ? "CN" : str3;
        i9 = (i10 & 8) != 0 ? 0 : i9;
        map = (i10 & 16) != 0 ? new ConcurrentHashMap() : map;
        if ((i10 & 32) != 0) {
            BRAND = Build.BRAND;
            j.f(BRAND, "BRAND");
        }
        this(str, str2, str3, i9, (Map<String, String>) map, BRAND);
    }

    public /* synthetic */ ApkBuildInfo(String str, int i9, f fVar) {
        this((i9 & 1) != 0 ? "0" : str);
    }

    public ApkBuildInfo(String channelId) {
        j.g(channelId, "channelId");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String BRAND = Build.BRAND;
        j.f(BRAND, "BRAND");
        this(channelId, "0", "CN", 0, concurrentHashMap, BRAND);
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, int i9, f fVar) {
        this((i9 & 1) != 0 ? "0" : str, (i9 & 2) != 0 ? "0" : str2);
    }

    public ApkBuildInfo(String channelId, String buildNo) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String BRAND = Build.BRAND;
        j.f(BRAND, "BRAND");
        this(channelId, buildNo, "CN", 0, concurrentHashMap, BRAND);
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i9, f fVar) {
        this((i9 & 1) != 0 ? "0" : str, (i9 & 2) != 0 ? "0" : str2, (i9 & 4) != 0 ? "CN" : str3);
    }

    public ApkBuildInfo(String channelId, String buildNo, String region) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String BRAND = Build.BRAND;
        j.f(BRAND, "BRAND");
        this(channelId, buildNo, region, 0, concurrentHashMap, BRAND);
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i9, int i10, f fVar) {
        this((i10 & 1) != 0 ? "0" : str, (i10 & 2) != 0 ? "0" : str2, (i10 & 4) != 0 ? "CN" : str3, (i10 & 8) != 0 ? 0 : i9);
    }

    public ApkBuildInfo(String channelId, String buildNo, String region, int i9) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String BRAND = Build.BRAND;
        j.f(BRAND, "BRAND");
        this(channelId, buildNo, region, i9, concurrentHashMap, BRAND);
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i9, Map map, int i10, f fVar) {
        this((i10 & 1) != 0 ? "0" : str, (i10 & 2) != 0 ? "0" : str2, (i10 & 4) != 0 ? "CN" : str3, (i10 & 8) != 0 ? 0 : i9, (Map<String, String>) ((i10 & 16) != 0 ? new ConcurrentHashMap() : map));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApkBuildInfo(String channelId, String buildNo, String region, int i9, Map<String, String> customParams) {
        j.g(channelId, "channelId");
        j.g(buildNo, "buildNo");
        j.g(region, "region");
        j.g(customParams, "customParams");
        String BRAND = Build.BRAND;
        j.f(BRAND, "BRAND");
        this(channelId, buildNo, region, i9, customParams, BRAND);
    }
}
