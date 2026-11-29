package com.platform.usercenter.account.ams.apis;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcInnerCallbackWrapper;", "", "traceId", "", "callback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "(Ljava/lang/String;Lcom/platform/usercenter/account/ams/apis/AcCallback;)V", "getCallback", "()Lcom/platform/usercenter/account/ams/apis/AcCallback;", "getTraceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcInnerCallbackWrapper {
    private final AcCallback<Object> callback;
    private final String traceId;

    public AcInnerCallbackWrapper(String traceId, AcCallback<Object> callback) {
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        this.traceId = traceId;
        this.callback = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcInnerCallbackWrapper copy$default(AcInnerCallbackWrapper acInnerCallbackWrapper, String str, AcCallback acCallback, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acInnerCallbackWrapper.traceId;
        }
        if ((i9 & 2) != 0) {
            acCallback = acInnerCallbackWrapper.callback;
        }
        return acInnerCallbackWrapper.copy(str, acCallback);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public final AcCallback<Object> component2() {
        return this.callback;
    }

    public final AcInnerCallbackWrapper copy(String traceId, AcCallback<Object> callback) {
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        return new AcInnerCallbackWrapper(traceId, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcInnerCallbackWrapper)) {
            return false;
        }
        AcInnerCallbackWrapper acInnerCallbackWrapper = (AcInnerCallbackWrapper) other;
        return j.b(this.traceId, acInnerCallbackWrapper.traceId) && j.b(this.callback, acInnerCallbackWrapper.callback);
    }

    public final AcCallback<Object> getCallback() {
        return this.callback;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        return this.callback.hashCode() + (this.traceId.hashCode() * 31);
    }

    public String toString() {
        return "AcInnerCallbackWrapper(traceId=" + this.traceId + ", callback=" + this.callback + ')';
    }
}
