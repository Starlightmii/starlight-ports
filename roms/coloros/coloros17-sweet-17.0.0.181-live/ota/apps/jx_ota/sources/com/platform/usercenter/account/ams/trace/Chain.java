package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import androidx.annotation.Keep;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007Jk\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R?\u0010!\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001f0\u001ej\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001f` 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010\u001aR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001a\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/Chain;", "", "", "traceId", "businessId", "logParentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "", "map", "", "startMillis", "endMillis", "methodId", DcsCompatEventConverter.EVT_EVENT_ID, "requestBody", "responseBody", "", "result", "Lkotlin/n;", "add", "(Landroid/content/Context;Ljava/util/Map;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getTraceId", "getBusinessId", "getLogParentId", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "list", "Ljava/util/ArrayList;", "getList", "()Ljava/util/ArrayList;", "timestamp", "J", "getTimestamp", "()J", "terminal", "", "curLogId", "I", "getCurLogId", "()I", "setCurLogId", "(I)V", "curLogSpanId", "getCurLogSpanId", "setCurLogSpanId", "(Ljava/lang/String;)V", "Companion", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Chain {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String RESULT_FAIL = "FAIL";

    @Deprecated
    private static final String RESULT_SUCCESS = "SUCCESS";

    @Deprecated
    private static final String TERMINAL_SDK = "ACCOUNT_SDK";
    private final String businessId;
    private transient int curLogId;
    private transient String curLogSpanId;
    private final ArrayList<Map<String, Object>> list;
    private final transient String logParentId;
    private final String terminal;
    private final long timestamp;
    private final String traceId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/Chain$Companion;", "", "()V", "RESULT_FAIL", "", "RESULT_SUCCESS", "TERMINAL_SDK", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public Chain(String traceId, String businessId, String logParentId) {
        j.g(traceId, "traceId");
        j.g(businessId, "businessId");
        j.g(logParentId, "logParentId");
        this.traceId = traceId;
        this.businessId = businessId;
        this.logParentId = logParentId;
        this.list = new ArrayList<>();
        this.timestamp = System.currentTimeMillis();
        this.terminal = TERMINAL_SDK;
        this.curLogSpanId = "";
    }

    public final void add(Context context, Map<String, Object> map, long startMillis, long endMillis, String methodId, String eventId, String requestBody, String responseBody, Boolean result) {
        String strValueOf;
        j.g(context, "context");
        j.g(map, "map");
        j.g(methodId, "methodId");
        this.curLogId++;
        if (j.b(this.logParentId, "0")) {
            strValueOf = String.valueOf(this.curLogId);
        } else {
            strValueOf = this.logParentId + '.' + this.curLogId;
        }
        this.curLogSpanId = strValueOf;
        map.put("logSpanId", strValueOf);
        map.put("logParentId", this.logParentId);
        map.put("startMillis", String.valueOf(startMillis));
        map.put("endMillis", String.valueOf(endMillis));
        map.put("methodId", methodId);
        if (eventId != null) {
            map.put(DcsCompatEventConverter.EVT_EVENT_ID, eventId);
        }
        if (requestBody != null) {
            map.put("requestBody", requestBody);
        }
        if (responseBody != null) {
            map.put("responseBody", responseBody);
        }
        map.put(DcsCompatEventConverter.KEY_APP_VERSION, AcEnvUtil.getPkgVersion(context));
        Object sdkVersionName = AcAppHelper.getSdkVersionName();
        j.f(sdkVersionName, "getSdkVersionName()");
        map.put("sdkVersion", sdkVersionName);
        if (result != null) {
            map.put("_result", result.booleanValue() ? "SUCCESS" : RESULT_FAIL);
        }
        this.list.add(map);
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final int getCurLogId() {
        return this.curLogId;
    }

    public final String getCurLogSpanId() {
        return this.curLogSpanId;
    }

    public final ArrayList<Map<String, Object>> getList() {
        return this.list;
    }

    public final String getLogParentId() {
        return this.logParentId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final void setCurLogId(int i9) {
        this.curLogId = i9;
    }

    public final void setCurLogSpanId(String str) {
        j.g(str, "<set-?>");
        this.curLogSpanId = str;
    }

    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    public /* synthetic */ Chain(String str, String str2, String str3, int i9, f fVar) {
        this(str, str2, (i9 & 4) != 0 ? "0" : str3);
    }
}
