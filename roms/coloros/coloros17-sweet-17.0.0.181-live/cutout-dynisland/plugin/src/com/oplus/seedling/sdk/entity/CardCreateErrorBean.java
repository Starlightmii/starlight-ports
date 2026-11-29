package com.oplus.seedling.sdk.entity;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CardCreateErrorBean {
    private final int errorCode;
    private final String errorMsg;
    private final ArrayMap<String, Object> extras;
    private final Long instanceId;
    private final String packageName;
    private final String serviceId;

    public CardCreateErrorBean(String packageName, Long l, String serviceId, int i, String errorMsg, ArrayMap<String, Object> arrayMap) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.packageName = packageName;
        this.instanceId = l;
        this.serviceId = serviceId;
        this.errorCode = i;
        this.errorMsg = errorMsg;
        this.extras = arrayMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardCreateErrorBean copy$default(CardCreateErrorBean cardCreateErrorBean, String str, Long l, String str2, int i, String str3, ArrayMap arrayMap, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardCreateErrorBean.packageName;
        }
        if ((i2 & 2) != 0) {
            l = cardCreateErrorBean.instanceId;
        }
        if ((i2 & 4) != 0) {
            str2 = cardCreateErrorBean.serviceId;
        }
        if ((i2 & 8) != 0) {
            i = cardCreateErrorBean.errorCode;
        }
        if ((i2 & 16) != 0) {
            str3 = cardCreateErrorBean.errorMsg;
        }
        if ((i2 & 32) != 0) {
            arrayMap = cardCreateErrorBean.extras;
        }
        String str4 = str3;
        ArrayMap arrayMap2 = arrayMap;
        return cardCreateErrorBean.copy(str, l, str2, i, str4, arrayMap2);
    }

    public final String component1() {
        return this.packageName;
    }

    public final Long component2() {
        return this.instanceId;
    }

    public final String component3() {
        return this.serviceId;
    }

    public final int component4() {
        return this.errorCode;
    }

    public final String component5() {
        return this.errorMsg;
    }

    public final ArrayMap<String, Object> component6() {
        return this.extras;
    }

    public final CardCreateErrorBean copy(String packageName, Long l, String serviceId, int i, String errorMsg, ArrayMap<String, Object> arrayMap) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new CardCreateErrorBean(packageName, l, serviceId, i, errorMsg, arrayMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardCreateErrorBean)) {
            return false;
        }
        CardCreateErrorBean cardCreateErrorBean = (CardCreateErrorBean) obj;
        return Intrinsics.areEqual(this.packageName, cardCreateErrorBean.packageName) && Intrinsics.areEqual(this.instanceId, cardCreateErrorBean.instanceId) && Intrinsics.areEqual(this.serviceId, cardCreateErrorBean.serviceId) && this.errorCode == cardCreateErrorBean.errorCode && Intrinsics.areEqual(this.errorMsg, cardCreateErrorBean.errorMsg) && Intrinsics.areEqual(this.extras, cardCreateErrorBean.extras);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final Long getInstanceId() {
        return this.instanceId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        Long l = this.instanceId;
        int iB = AbstractC0517rj.b(a.c(this.errorCode, AbstractC0517rj.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.serviceId), 31), 31, this.errorMsg);
        ArrayMap<String, Object> arrayMap = this.extras;
        return iB + (arrayMap != null ? arrayMap.hashCode() : 0);
    }

    public String toString() {
        String str = this.packageName;
        Long l = this.instanceId;
        String str2 = this.serviceId;
        int i = this.errorCode;
        String str3 = this.errorMsg;
        ArrayMap<String, Object> arrayMap = this.extras;
        StringBuilder sb = new StringBuilder("CardCreateErrorBean(packageName=");
        sb.append(str);
        sb.append(", instanceId=");
        sb.append(l);
        sb.append(", serviceId=");
        a.y(sb, str2, ", errorCode=", i, ", errorMsg=");
        sb.append(str3);
        sb.append(", extras=");
        sb.append(arrayMap);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ CardCreateErrorBean(String str, Long l, String str2, int i, String str3, ArrayMap arrayMap, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : l, str2, i, str3, (i2 & 32) != 0 ? null : arrayMap);
    }
}
