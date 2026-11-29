package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcJsonUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ6\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\u0006\u0010\u0019\u001a\u00020\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "T", "", CommandMessage.CODE, "", "msg", "", ClientDataEntity.COL_DATA, "(ILjava/lang/String;Ljava/lang/Object;)V", "getCode", "()I", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMsg", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "equals", "", "other", "hashCode", "isSuccess", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcApiResponse<T> {
    private final int code;
    private final T data;
    private final String msg;

    public AcApiResponse(int i9, String str, T t4) {
        this.code = i9;
        this.msg = str;
        this.data = t4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcApiResponse copy$default(AcApiResponse acApiResponse, int i9, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            i9 = acApiResponse.code;
        }
        if ((i10 & 2) != 0) {
            str = acApiResponse.msg;
        }
        if ((i10 & 4) != 0) {
            obj = acApiResponse.data;
        }
        return acApiResponse.copy(i9, str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    public final T component3() {
        return this.data;
    }

    public final AcApiResponse<T> copy(int code, String msg, T data) {
        return new AcApiResponse<>(code, msg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcApiResponse)) {
            return false;
        }
        AcApiResponse acApiResponse = (AcApiResponse) other;
        return this.code == acApiResponse.code && j.b(this.msg, acApiResponse.msg) && j.b(this.data, acApiResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t4 = this.data;
        return iHashCode2 + (t4 != null ? t4.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.code == ResponseEnum.SUCCESS.getCode();
    }

    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    public /* synthetic */ AcApiResponse(int i9, String str, Object obj, int i10, f fVar) {
        this(i9, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : obj);
    }
}
