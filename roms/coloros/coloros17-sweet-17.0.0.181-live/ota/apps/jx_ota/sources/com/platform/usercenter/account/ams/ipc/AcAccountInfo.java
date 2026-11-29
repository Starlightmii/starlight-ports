package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import androidx.view.e;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J1\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00100\u001a\u000201H\u0016J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000eR\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\t¨\u00063"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "", "avatarUrl", "", "userName", "accountName", "ssoid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountName", "()Ljava/lang/String;", "getAvatarUrl", "classifyByAge", "getClassifyByAge", "setClassifyByAge", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "maskedEmail", "getMaskedEmail", "setMaskedEmail", "maskedMobile", "getMaskedMobile", "setMaskedMobile", "nameHasModified", "", "getNameHasModified", "()Z", "setNameHasModified", "(Z)V", "registerTime", "getRegisterTime", "setRegisterTime", "sex", "getSex", "setSex", "getSsoid", ClientDataEntity.COL_STATUS, "getStatus", "setStatus", "getUserName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcAccountInfo {
    private final String accountName;
    private final String avatarUrl;
    private String classifyByAge;
    private String country;
    private String maskedEmail;
    private String maskedMobile;
    private boolean nameHasModified;
    private String registerTime;
    private String sex;
    private final String ssoid;
    private String status;
    private final String userName;

    public AcAccountInfo(String avatarUrl, String userName, String accountName, String ssoid) {
        j.g(avatarUrl, "avatarUrl");
        j.g(userName, "userName");
        j.g(accountName, "accountName");
        j.g(ssoid, "ssoid");
        this.avatarUrl = avatarUrl;
        this.userName = userName;
        this.accountName = accountName;
        this.ssoid = ssoid;
    }

    public static /* synthetic */ AcAccountInfo copy$default(AcAccountInfo acAccountInfo, String str, String str2, String str3, String str4, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acAccountInfo.avatarUrl;
        }
        if ((i9 & 2) != 0) {
            str2 = acAccountInfo.userName;
        }
        if ((i9 & 4) != 0) {
            str3 = acAccountInfo.accountName;
        }
        if ((i9 & 8) != 0) {
            str4 = acAccountInfo.ssoid;
        }
        return acAccountInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSsoid() {
        return this.ssoid;
    }

    public final AcAccountInfo copy(String avatarUrl, String userName, String accountName, String ssoid) {
        j.g(avatarUrl, "avatarUrl");
        j.g(userName, "userName");
        j.g(accountName, "accountName");
        j.g(ssoid, "ssoid");
        return new AcAccountInfo(avatarUrl, userName, accountName, ssoid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AcAccountInfo.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        j.e(other, "null cannot be cast to non-null type com.platform.usercenter.account.ams.ipc.AcAccountInfo");
        AcAccountInfo acAccountInfo = (AcAccountInfo) other;
        return j.b(this.avatarUrl, acAccountInfo.avatarUrl) && j.b(this.userName, acAccountInfo.userName) && j.b(this.accountName, acAccountInfo.accountName) && j.b(this.ssoid, acAccountInfo.ssoid) && j.b(this.sex, acAccountInfo.sex) && j.b(this.classifyByAge, acAccountInfo.classifyByAge) && j.b(this.status, acAccountInfo.status) && j.b(this.maskedMobile, acAccountInfo.maskedMobile) && j.b(this.maskedEmail, acAccountInfo.maskedEmail) && j.b(this.country, acAccountInfo.country) && this.nameHasModified == acAccountInfo.nameHasModified && j.b(this.registerTime, acAccountInfo.registerTime);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getClassifyByAge() {
        return this.classifyByAge;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getMaskedEmail() {
        return this.maskedEmail;
    }

    public final String getMaskedMobile() {
        return this.maskedMobile;
    }

    public final boolean getNameHasModified() {
        return this.nameHasModified;
    }

    public final String getRegisterTime() {
        return this.registerTime;
    }

    public final String getSex() {
        return this.sex;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int iB = a.b(a.b(a.b(this.avatarUrl.hashCode() * 31, 31, this.userName), 31, this.accountName), 31, this.ssoid);
        String str = this.sex;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.classifyByAge;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.maskedMobile;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.maskedEmail;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.country;
        int iHashCode6 = (Boolean.hashCode(this.nameHasModified) + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31)) * 31;
        String str7 = this.registerTime;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setClassifyByAge(String str) {
        this.classifyByAge = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setMaskedEmail(String str) {
        this.maskedEmail = str;
    }

    public final void setMaskedMobile(String str) {
        this.maskedMobile = str;
    }

    public final void setNameHasModified(boolean z10) {
        this.nameHasModified = z10;
    }

    public final void setRegisterTime(String str) {
        this.registerTime = str;
    }

    public final void setSex(String str) {
        this.sex = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AcAccountInfo(avatarUrl=");
        sb2.append(this.avatarUrl);
        sb2.append(", userName=");
        sb2.append(this.userName);
        sb2.append(", accountName=");
        sb2.append(this.accountName);
        sb2.append(", ssoid=");
        return e.o(sb2, this.ssoid, ')');
    }
}
