package com.platform.usercenter.sdk.verifysystembasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.e;
import com.accountservice.g;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.common.constants.AcConstants;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class AcResultData implements Parcelable {
    public static final Parcelable.Creator<AcResultData> CREATOR = new a();
    private String businessId;
    private String code;
    private String msg;
    private String originalCode;
    private String requestCode;
    private String ticket;

    public static final class a implements Parcelable.Creator<AcResultData> {
        @Override // android.os.Parcelable.Creator
        public AcResultData createFromParcel(Parcel parcel) {
            j.g(parcel, "parcel");
            return new AcResultData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public AcResultData[] newArray(int i9) {
            return new AcResultData[i9];
        }
    }

    public AcResultData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ AcResultData copy$default(AcResultData acResultData, String str, String str2, String str3, String str4, String str5, String str6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acResultData.code;
        }
        if ((i9 & 2) != 0) {
            str2 = acResultData.originalCode;
        }
        String str7 = str2;
        if ((i9 & 4) != 0) {
            str3 = acResultData.msg;
        }
        String str8 = str3;
        if ((i9 & 8) != 0) {
            str4 = acResultData.ticket;
        }
        String str9 = str4;
        if ((i9 & 16) != 0) {
            str5 = acResultData.businessId;
        }
        String str10 = str5;
        if ((i9 & 32) != 0) {
            str6 = acResultData.requestCode;
        }
        return acResultData.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.originalCode;
    }

    public final String component3() {
        return this.msg;
    }

    public final String component4() {
        return this.ticket;
    }

    public final String component5() {
        return this.businessId;
    }

    public final String component6() {
        return this.requestCode;
    }

    public final AcResultData copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new AcResultData(str, str2, str3, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcResultData)) {
            return false;
        }
        AcResultData acResultData = (AcResultData) obj;
        return j.b(this.code, acResultData.code) && j.b(this.originalCode, acResultData.originalCode) && j.b(this.msg, acResultData.msg) && j.b(this.ticket, acResultData.ticket) && j.b(this.businessId, acResultData.businessId) && j.b(this.requestCode, acResultData.requestCode);
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getOriginalCode() {
        return this.originalCode;
    }

    public final String getRequestCode() {
        return this.requestCode;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.originalCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.msg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticket;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.businessId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.requestCode;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setOriginalCode(String str) {
        this.originalCode = str;
    }

    public final void setRequestCode(String str) {
        this.requestCode = str;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public String toString() {
        StringBuilder sbA = g.a("VerifyResultData(code=");
        sbA.append(this.code);
        sbA.append(", originalCode=");
        sbA.append(this.originalCode);
        sbA.append(", msg=");
        sbA.append(this.msg);
        sbA.append(", ticket=");
        sbA.append(this.ticket);
        sbA.append(", businessId=");
        sbA.append(this.businessId);
        sbA.append(", requestCode=");
        return e.o(sbA, this.requestCode, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i9) {
        j.g(out, "out");
        out.writeString(this.code);
        out.writeString(this.originalCode);
        out.writeString(this.msg);
        out.writeString(this.ticket);
        out.writeString(this.businessId);
        out.writeString(this.requestCode);
    }

    public AcResultData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.code = str;
        this.originalCode = str2;
        this.msg = str3;
        this.ticket = str4;
        this.businessId = str5;
        this.requestCode = str6;
    }

    public /* synthetic */ AcResultData(String str, String str2, String str3, String str4, String str5, String str6, int i9, f fVar) {
        this((i9 & 1) != 0 ? AcConstants.VERIFY_RESULT_CODE_FAILED : str, (i9 & 2) != 0 ? AcConstants.VERIFY_RESULT_CODE_FAILED : str2, (i9 & 4) != 0 ? "" : str3, (i9 & 8) != 0 ? null : str4, (i9 & 16) != 0 ? null : str5, (i9 & 32) != 0 ? null : str6);
    }
}
