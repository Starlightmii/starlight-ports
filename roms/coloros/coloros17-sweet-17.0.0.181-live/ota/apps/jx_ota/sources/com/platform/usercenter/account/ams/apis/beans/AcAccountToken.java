package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import androidx.view.e;
import com.customer.feedback.sdk.model.RequestData;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "", "accessToken", "", "deviceId", "ssoid", RequestData.TYPE_BRAND, "country", "idc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getBrand", "getCountry", "getDeviceId", "getIdc", "getSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcAccountToken {
    private final String accessToken;
    private final String brand;
    private final String country;
    private final String deviceId;
    private final String idc;
    private final String ssoid;

    public AcAccountToken(String accessToken, String deviceId, String ssoid, String str, String str2, String str3) {
        j.g(accessToken, "accessToken");
        j.g(deviceId, "deviceId");
        j.g(ssoid, "ssoid");
        this.accessToken = accessToken;
        this.deviceId = deviceId;
        this.ssoid = ssoid;
        this.brand = str;
        this.country = str2;
        this.idc = str3;
    }

    public static /* synthetic */ AcAccountToken copy$default(AcAccountToken acAccountToken, String str, String str2, String str3, String str4, String str5, String str6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acAccountToken.accessToken;
        }
        if ((i9 & 2) != 0) {
            str2 = acAccountToken.deviceId;
        }
        String str7 = str2;
        if ((i9 & 4) != 0) {
            str3 = acAccountToken.ssoid;
        }
        String str8 = str3;
        if ((i9 & 8) != 0) {
            str4 = acAccountToken.brand;
        }
        String str9 = str4;
        if ((i9 & 16) != 0) {
            str5 = acAccountToken.country;
        }
        String str10 = str5;
        if ((i9 & 32) != 0) {
            str6 = acAccountToken.idc;
        }
        return acAccountToken.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSsoid() {
        return this.ssoid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdc() {
        return this.idc;
    }

    public final AcAccountToken copy(String accessToken, String deviceId, String ssoid, String brand, String country, String idc) {
        j.g(accessToken, "accessToken");
        j.g(deviceId, "deviceId");
        j.g(ssoid, "ssoid");
        return new AcAccountToken(accessToken, deviceId, ssoid, brand, country, idc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcAccountToken)) {
            return false;
        }
        AcAccountToken acAccountToken = (AcAccountToken) other;
        return j.b(this.accessToken, acAccountToken.accessToken) && j.b(this.deviceId, acAccountToken.deviceId) && j.b(this.ssoid, acAccountToken.ssoid) && j.b(this.brand, acAccountToken.brand) && j.b(this.country, acAccountToken.country) && j.b(this.idc, acAccountToken.idc);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getIdc() {
        return this.idc;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        int iB = a.b(a.b(this.accessToken.hashCode() * 31, 31, this.deviceId), 31, this.ssoid);
        String str = this.brand;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.country;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.idc;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AcAccountToken(accessToken=");
        sb2.append(this.accessToken);
        sb2.append(", deviceId=");
        sb2.append(this.deviceId);
        sb2.append(", ssoid=");
        sb2.append(this.ssoid);
        sb2.append(", brand=");
        sb2.append(this.brand);
        sb2.append(", country=");
        sb2.append(this.country);
        sb2.append(", idc=");
        return e.o(sb2, this.idc, ')');
    }
}
