package com.oplus.channel.server.statistics;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class RequestActionData {
    private final String action;
    private String clientPuller;
    private final String requestData;
    private int requestState;
    private Runnable runnable;
    private final String widgetCode;

    public RequestActionData(String widgetCode, String action, String requestData, int i, String clientPuller, Runnable runnable) {
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(clientPuller, "clientPuller");
        this.widgetCode = widgetCode;
        this.action = action;
        this.requestData = requestData;
        this.requestState = i;
        this.clientPuller = clientPuller;
        this.runnable = runnable;
    }

    public static /* synthetic */ RequestActionData copy$default(RequestActionData requestActionData, String str, String str2, String str3, int i, String str4, Runnable runnable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = requestActionData.widgetCode;
        }
        if ((i2 & 2) != 0) {
            str2 = requestActionData.action;
        }
        if ((i2 & 4) != 0) {
            str3 = requestActionData.requestData;
        }
        if ((i2 & 8) != 0) {
            i = requestActionData.requestState;
        }
        if ((i2 & 16) != 0) {
            str4 = requestActionData.clientPuller;
        }
        if ((i2 & 32) != 0) {
            runnable = requestActionData.runnable;
        }
        String str5 = str4;
        Runnable runnable2 = runnable;
        return requestActionData.copy(str, str2, str3, i, str5, runnable2);
    }

    public final String component1() {
        return this.widgetCode;
    }

    public final String component2() {
        return this.action;
    }

    public final String component3() {
        return this.requestData;
    }

    public final int component4() {
        return this.requestState;
    }

    public final String component5() {
        return this.clientPuller;
    }

    public final Runnable component6() {
        return this.runnable;
    }

    public final RequestActionData copy(String widgetCode, String action, String requestData, int i, String clientPuller, Runnable runnable) {
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(clientPuller, "clientPuller");
        return new RequestActionData(widgetCode, action, requestData, i, clientPuller, runnable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestActionData)) {
            return false;
        }
        RequestActionData requestActionData = (RequestActionData) obj;
        return Intrinsics.areEqual(this.widgetCode, requestActionData.widgetCode) && Intrinsics.areEqual(this.action, requestActionData.action) && Intrinsics.areEqual(this.requestData, requestActionData.requestData) && this.requestState == requestActionData.requestState && Intrinsics.areEqual(this.clientPuller, requestActionData.clientPuller) && Intrinsics.areEqual(this.runnable, requestActionData.runnable);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getClientPuller() {
        return this.clientPuller;
    }

    public final String getRequestData() {
        return this.requestData;
    }

    public final int getRequestState() {
        return this.requestState;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public int hashCode() {
        int iB = AbstractC0517rj.b(a.c(this.requestState, AbstractC0517rj.b(AbstractC0517rj.b(this.widgetCode.hashCode() * 31, 31, this.action), 31, this.requestData), 31), 31, this.clientPuller);
        Runnable runnable = this.runnable;
        return iB + (runnable == null ? 0 : runnable.hashCode());
    }

    public final void setClientPuller(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientPuller = str;
    }

    public final void setRequestState(int i) {
        this.requestState = i;
    }

    public final void setRunnable(Runnable runnable) {
        this.runnable = runnable;
    }

    public String toString() {
        return "RequestActionData(widgetCode=" + this.widgetCode + ", action=" + this.action + ", requestData=" + this.requestData + ", requestState=" + this.requestState + ", clientPuller=" + this.clientPuller + ", runnable=" + this.runnable + ')';
    }

    public /* synthetic */ RequestActionData(String str, String str2, String str3, int i, String str4, Runnable runnable, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, str3, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : runnable);
    }
}
