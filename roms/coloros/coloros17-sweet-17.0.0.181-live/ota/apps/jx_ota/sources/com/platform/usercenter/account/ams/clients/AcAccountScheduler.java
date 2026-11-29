package com.platform.usercenter.account.ams.clients;

import androidx.emoji2.text.k;
import androidx.view.e;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import dc.a;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JS\u0010\u001c\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u000f2\u0018\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\u000b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJS\u0010\u001e\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u000f2\u0018\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\u000b0\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010+\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\"0)j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\"`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,RP\u00100\u001a>\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/0)j\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R<\u00101\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f0)j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,¨\u00062"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "", "", "tag", "baseAppId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "methodId", "", "isExecuting", "(Ljava/lang/String;)Z", "Lkotlin/n;", "onAsyncTimeout", "(Ljava/lang/String;)V", "traceId", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "callback", "addCallback", "(Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/account/ams/apis/AcCallback;)V", DrsTrackProvider.BUNDLE_KEY_RESPONSE, "requestFinish", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "requestFinishImpl", "(Ljava/lang/String;Ljava/lang/Object;)V", "T", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lkotlin/Function1;", "run", "executeAsync", "(Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/account/ams/apis/AcCallback;Lsf/b;)V", "executeAsyncImpl", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "", "timeout", "J", "getTimeout", "()J", "setTimeout", "(J)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "executeTime", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lcom/platform/usercenter/account/ams/apis/AcInnerCallbackWrapper;", "Lkotlin/collections/ArrayList;", "callbackMap", "innerCallbackMap", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcAccountScheduler {
    private final String baseAppId;
    private final HashMap<String, ArrayList<AcInnerCallbackWrapper>> callbackMap;
    private final HashMap<String, Long> executeTime;
    private final HashMap<String, AcCallback<Object>> innerCallbackMap;
    private final String tag;
    private long timeout;

    public AcAccountScheduler(String tag, String baseAppId) {
        j.g(tag, "tag");
        j.g(baseAppId, "baseAppId");
        this.tag = tag;
        this.baseAppId = baseAppId;
        this.timeout = AcAccountConfig.DEFAULT_REQ_TIMEOUT;
        this.executeTime = new HashMap<>();
        this.callbackMap = new HashMap<>();
        this.innerCallbackMap = new HashMap<>();
    }

    private final void addCallback(String methodId, String traceId, AcCallback<Object> callback) {
        AcInnerCallbackWrapper acInnerCallbackWrapper = new AcInnerCallbackWrapper(traceId, callback);
        ArrayList<AcInnerCallbackWrapper> arrayList = this.callbackMap.get(methodId);
        if (arrayList != null) {
            arrayList.add(acInnerCallbackWrapper);
            return;
        }
        ArrayList<AcInnerCallbackWrapper> arrayList2 = new ArrayList<>();
        this.callbackMap.put(methodId, arrayList2);
        arrayList2.add(acInnerCallbackWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAsync$lambda$0(AcAccountScheduler this$0, String methodId, String traceId, AcCallback callback, b run) {
        j.g(this$0, "this$0");
        j.g(methodId, "$methodId");
        j.g(traceId, "$traceId");
        j.g(callback, "$callback");
        j.g(run, "$run");
        this$0.executeAsyncImpl(methodId, traceId, callback, run);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAsyncImpl$lambda$1(AcAccountScheduler this$0, String methodId, b run, AcAccountScheduler$executeAsyncImpl$innerCallback$1 innerCallback) {
        j.g(this$0, "this$0");
        j.g(methodId, "$methodId");
        j.g(run, "$run");
        j.g(innerCallback, "$innerCallback");
        String str = this$0.tag;
        StringBuilder sbV = e.v("executeAsyncImpl ", methodId, " on ");
        sbV.append(Thread.currentThread().getId());
        sbV.append(", appId: ");
        sbV.append(this$0.baseAppId);
        AcLogUtil.i(str, sbV.toString());
        run.invoke(innerCallback);
    }

    private final boolean isExecuting(String methodId) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.executeTime.get(methodId) == null) {
            this.executeTime.put(methodId, Long.valueOf(jCurrentTimeMillis));
            jLongValue = 0;
        } else {
            Long l4 = this.executeTime.get(methodId);
            if (l4 == null) {
                l4 = 0L;
            }
            jLongValue = l4.longValue();
        }
        String str = this.tag;
        StringBuilder sbK = a.k("isExecuting pre = ", jLongValue, ", current = ");
        sbK.append(jCurrentTimeMillis);
        sbK.append(" , timeout = ");
        sbK.append(this.timeout);
        AcLogUtil.i(str, sbK.toString());
        if (jLongValue > 0 && (jCurrentTimeMillis - jLongValue > this.timeout || jLongValue > jCurrentTimeMillis)) {
            onAsyncTimeout(methodId);
            this.executeTime.put(methodId, Long.valueOf(jCurrentTimeMillis));
        } else if (jLongValue > 0) {
            return true;
        }
        return false;
    }

    private final void onAsyncTimeout(String methodId) {
        String str = this.tag;
        StringBuilder sbV = e.v("onAsyncTimeout, methodId: ", methodId, ", appId: ");
        sbV.append(this.baseAppId);
        AcLogUtil.e(str, sbV.toString());
        this.innerCallbackMap.remove(methodId);
        ResponseEnum responseEnum = ResponseEnum.ERROR_REQUEST_TIMEOUT;
        requestFinishImpl(methodId, new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestFinish(String traceId, String methodId, Object response) {
        AcLogUtil.i(this.tag, "requestFinish response traceId:" + traceId + ' ' + methodId + " on " + Thread.currentThread().getId() + ",appId: " + this.baseAppId + '}');
        AcThreadPoolUtils.INSTANCE.runOnSchedulerThread(new k(this, 11, methodId, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFinish$lambda$3(AcAccountScheduler this$0, String methodId, Object response) {
        j.g(this$0, "this$0");
        j.g(methodId, "$methodId");
        j.g(response, "$response");
        this$0.requestFinishImpl(methodId, response);
    }

    private final void requestFinishImpl(String methodId, Object response) {
        j.e(response, "null cannot be cast to non-null type com.platform.usercenter.account.ams.apis.beans.AcApiResponse<kotlin.Any>");
        String str = this.tag;
        StringBuilder sbV = e.v("requestFinishImpl response ", methodId, " on ");
        sbV.append(Thread.currentThread().getId());
        sbV.append(", code: ");
        sbV.append(((AcApiResponse) response).getCode());
        sbV.append(", appId: ");
        sbV.append(this.baseAppId);
        sbV.append(", size: ");
        ArrayList<AcInnerCallbackWrapper> arrayList = this.callbackMap.get(methodId);
        sbV.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        AcLogUtil.i(str, sbV.toString());
        ArrayList<AcInnerCallbackWrapper> arrayListRemove = this.callbackMap.remove(methodId);
        if (arrayListRemove != null) {
            for (AcInnerCallbackWrapper acInnerCallbackWrapper : arrayListRemove) {
                String str2 = this.tag;
                StringBuilder sb2 = new StringBuilder("requestFinishImpl callback traceId: ");
                sb2.append(acInnerCallbackWrapper != null ? acInnerCallbackWrapper.getTraceId() : null);
                AcLogUtil.i(str2, sb2.toString());
                AcThreadPoolUtils.INSTANCE.runOnSchedulerCallBackThread(new k(this, 10, acInnerCallbackWrapper, response));
            }
        }
        this.innerCallbackMap.remove(methodId);
        this.executeTime.remove(methodId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFinishImpl$lambda$5$lambda$4(AcAccountScheduler this$0, AcInnerCallbackWrapper it, Object response) {
        j.g(this$0, "this$0");
        j.g(it, "$it");
        j.g(response, "$response");
        AcLogUtil.i(this$0.tag, "runOnSchedulerCallBackThread callback call traceId: " + it.getTraceId());
        it.getCallback().call(response);
        AcLogUtil.i(this$0.tag, "runOnSchedulerCallBackThread callback finish traceId: " + it.getTraceId());
    }

    public <T> void executeAsync(String methodId, String traceId, AcCallback<AcApiResponse<T>> callback, b run) {
        j.g(methodId, "methodId");
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        j.g(run, "run");
        String str = this.tag;
        StringBuilder sbV = e.v("executeAsync ", methodId, " , appId: ");
        sbV.append(this.baseAppId);
        sbV.append(", traceId: ");
        sbV.append(traceId);
        AcLogUtil.i(str, sbV.toString());
        AcThreadPoolUtils.INSTANCE.runOnSchedulerThread(new af.b(this, methodId, traceId, callback, run));
    }

    public <T> void executeAsyncImpl(final String methodId, final String traceId, AcCallback<AcApiResponse<T>> callback, b run) {
        j.g(methodId, "methodId");
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        j.g(run, "run");
        boolean zIsExecuting = isExecuting(methodId);
        AcLogUtil.i(this.tag, "executeAsyncImpl " + methodId + " , isExecuting: " + zIsExecuting + ", appId: " + this.baseAppId + ", traceId: " + traceId);
        addCallback(methodId, traceId, callback);
        if (zIsExecuting) {
            return;
        }
        AcCallback<Object> acCallback = new AcCallback<Object>() { // from class: com.platform.usercenter.account.ams.clients.AcAccountScheduler$executeAsyncImpl$innerCallback$1
            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public void call(Object response) {
                j.g(response, "response");
                this.this$0.requestFinish(traceId, methodId, response);
            }
        };
        this.innerCallbackMap.put(methodId, acCallback);
        AcThreadPoolUtils.INSTANCE.runOnWorkerThread(new bf.b(this, methodId, run, acCallback, 7));
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final void setTimeout(long j2) {
        this.timeout = j2;
    }
}
