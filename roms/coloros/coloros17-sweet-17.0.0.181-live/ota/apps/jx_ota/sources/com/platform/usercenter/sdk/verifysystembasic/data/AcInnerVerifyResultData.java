package com.platform.usercenter.sdk.verifysystembasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.accountservice.g;
import com.platform.usercenter.basic.annotation.Keep;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class AcInnerVerifyResultData implements Parcelable {
    public static final Parcelable.Creator<AcInnerVerifyResultData> CREATOR = new a();
    private String code;
    private Data data;
    private String msg;

    @Keep
    public static final class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new a();
        private boolean cancel;
        private String ticket;

        public static final class a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            public Data createFromParcel(Parcel parcel) {
                j.g(parcel, "parcel");
                return new Data(parcel.readString(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public Data[] newArray(int i9) {
                return new Data[i9];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Data() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final boolean getCancel() {
            return this.cancel;
        }

        public final String getTicket() {
            return this.ticket;
        }

        public final void setCancel(boolean z10) {
            this.cancel = z10;
        }

        public final void setTicket(String str) {
            this.ticket = str;
        }

        public String toString() {
            StringBuilder sbA = g.a("Data(ticket=");
            sbA.append(this.ticket);
            sbA.append(", cancel=");
            sbA.append(this.cancel);
            sbA.append(')');
            return sbA.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i9) {
            j.g(out, "out");
            out.writeString(this.ticket);
            out.writeInt(this.cancel ? 1 : 0);
        }

        public Data(String str, boolean z10) {
            this.ticket = str;
            this.cancel = z10;
        }

        public /* synthetic */ Data(String str, boolean z10, int i9, f fVar) {
            this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? false : z10);
        }
    }

    public static final class a implements Parcelable.Creator<AcInnerVerifyResultData> {
        @Override // android.os.Parcelable.Creator
        public AcInnerVerifyResultData createFromParcel(Parcel parcel) {
            j.g(parcel, "parcel");
            return new AcInnerVerifyResultData(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Data.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public AcInnerVerifyResultData[] newArray(int i9) {
            return new AcInnerVerifyResultData[i9];
        }
    }

    public AcInnerVerifyResultData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AcInnerVerifyResultData copy$default(AcInnerVerifyResultData acInnerVerifyResultData, String str, String str2, Data data, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acInnerVerifyResultData.code;
        }
        if ((i9 & 2) != 0) {
            str2 = acInnerVerifyResultData.msg;
        }
        if ((i9 & 4) != 0) {
            data = acInnerVerifyResultData.data;
        }
        return acInnerVerifyResultData.copy(str, str2, data);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final Data component3() {
        return this.data;
    }

    public final AcInnerVerifyResultData copy(String str, String str2, Data data) {
        return new AcInnerVerifyResultData(str, str2, data);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcInnerVerifyResultData)) {
            return false;
        }
        AcInnerVerifyResultData acInnerVerifyResultData = (AcInnerVerifyResultData) obj;
        return j.b(this.code, acInnerVerifyResultData.code) && j.b(this.msg, acInnerVerifyResultData.msg) && j.b(this.data, acInnerVerifyResultData.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Data data = this.data;
        return iHashCode2 + (data != null ? data.hashCode() : 0);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public String toString() {
        StringBuilder sbA = g.a("InnerVerifyResultData(code=");
        sbA.append(this.code);
        sbA.append(", msg=");
        sbA.append(this.msg);
        sbA.append(", data=");
        sbA.append(this.data);
        sbA.append(')');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i9) {
        j.g(out, "out");
        out.writeString(this.code);
        out.writeString(this.msg);
        Data data = this.data;
        if (data == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            data.writeToParcel(out, i9);
        }
    }

    public AcInnerVerifyResultData(String str, String str2, Data data) {
        this.code = str;
        this.msg = str2;
        this.data = data;
    }

    public /* synthetic */ AcInnerVerifyResultData(String str, String str2, Data data, int i9, f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : str2, (i9 & 4) != 0 ? null : data);
    }
}
