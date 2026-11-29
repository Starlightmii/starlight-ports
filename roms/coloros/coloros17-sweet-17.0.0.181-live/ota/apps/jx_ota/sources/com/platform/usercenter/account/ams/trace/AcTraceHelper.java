package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.ITraceUploader;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.oauth.beans.AcOAuthResult;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcDateUtils;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006Jg\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0007¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010#2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0007¢\u0006\u0004\b$\u0010%JM\u0010&\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\u0006\u0010+\u001a\u00020*2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010-J3\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b1\u00102J3\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010.\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b3\u00104J;\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b5\u00106J1\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\b\u0010\u001f\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\b\u0010\u001f\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040#2\b\u0010\u001f\u001a\u0004\u0018\u00010?¢\u0006\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010CR\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010CR\u0014\u0010F\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010CR\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010CR\u0014\u0010H\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010CR\u0014\u0010I\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010C¨\u0006J"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/AcTraceHelper;", "", "<init>", "()V", "", "createTraceId", "()Ljava/lang/String;", "bizAppId", "bizAppKey", "methodId", "params", "host", "pkgName", "pkgVersion", "", "timeStamp", "", CommandMessage.CODE, Message.MESSAGE, "traceId", "Lkotlin/n;", "networkErrorTrace", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "", "mapOfNetResponse", "(Ljava/lang/String;ILjava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "context", "mapOfOAuthRequest", "(Landroid/content/Context;)Ljava/util/Map;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", DrsTrackProvider.BUNDLE_KEY_RESPONSE, "mapOfOAuthResponse", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;)Ljava/util/Map;", "Lcom/platform/usercenter/account/oauth/beans/AcOAuthResult;", "", "mapOfOAuthResult", "(Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;)Ljava/util/Map;", "binderDepthTrace", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "mapOfBizRequest", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "", "isSuccess", "mapOfRequireBinder", "(ZLjava/lang/String;)Ljava/util/Map;", "requestType", "basicInfo", "paramsJson", "mapOfIpcRequest", "(ILjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "mapOfIpcResponse", "(IILjava/lang/String;)Ljava/util/Map;", "mapOfBizResponse", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/util/Map;", "mapOfNetRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "mapOfAuthResponse", "(Lcom/platform/usercenter/account/ams/ipc/AuthResponse;)Ljava/util/Map;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "mapOfAccountToken", "(Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;)Ljava/util/Map;", "Lcom/platform/usercenter/account/ams/apis/beans/AcRefreshTokenResponse;", "mapOfRefreshResponse", "(Lcom/platform/usercenter/account/ams/apis/beans/AcRefreshTokenResponse;)Ljava/util/Map;", "TAG", "Ljava/lang/String;", "TRACE_SYSTEM_ID", "TRACE_SYSTEM_KEY", "TRACE_SYSTEM_SECRET", "TECH_LOG_TAG", "AUTH_LOG_TAG", "AUTH_EVENT_ID", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcTraceHelper {
    private static final String AUTH_EVENT_ID = "100000";
    private static final String AUTH_LOG_TAG = "100";
    public static final AcTraceHelper INSTANCE = new AcTraceHelper();
    private static final String TAG = "TraceHelper";
    private static final String TECH_LOG_TAG = "106";
    public static final String TRACE_SYSTEM_ID = "3012";
    public static final String TRACE_SYSTEM_KEY = "2130";
    public static final String TRACE_SYSTEM_SECRET = "bA4TOkY627fBCfrmlPpDqeynToZdEo4B";

    private AcTraceHelper() {
    }

    public static final String createTraceId() {
        String uuid = AcAppHelper.getUuid();
        j.f(uuid, "getUuid()");
        return uuid;
    }

    public static final Map<String, Object> mapOfNetResponse(String host, int code, String message) {
        j.g(host, "host");
        LinkedHashMap linkedHashMapR0 = x.r0(new Pair("host", host), new Pair(CommandMessage.CODE, String.valueOf(code)));
        if (message != null) {
            linkedHashMapR0.put(Message.MESSAGE, message);
        }
        return linkedHashMapR0;
    }

    public static final Map<String, Object> mapOfOAuthRequest(Context context) {
        j.g(context, "context");
        return x.r0(new Pair("threadId", Long.valueOf(Thread.currentThread().getId())), new Pair("pkgName", AcEnvUtil.getPkgName(context)), new Pair(DcsCompatEventConverter.KEY_APP_VERSION, AcEnvUtil.getPkgVersion(context)), new Pair("sdkVersion", AcAppHelper.getSdkVersionName()));
    }

    public static final Map<String, Object> mapOfOAuthResponse(Context context, String bizAppId, String bizAppKey, AcApiResponse<?> response) {
        j.g(context, "context");
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(response, "response");
        Pair pair = new Pair("bizAppId", bizAppId);
        Pair pair2 = new Pair("bizAppKey", bizAppKey);
        Pair pair3 = new Pair("threadId", Long.valueOf(Thread.currentThread().getId()));
        Pair pair4 = new Pair("pkgName", AcEnvUtil.getPkgName(context));
        Pair pair5 = new Pair(CommandMessage.CODE, Integer.valueOf(response.getCode()));
        String msg = response.getMsg();
        if (msg == null) {
            msg = "";
        }
        return x.r0(pair, pair2, pair3, pair4, pair5, new Pair("msg", msg));
    }

    public static final Map<String, Object> mapOfOAuthResult(AcApiResponse<AcOAuthResult> response) {
        j.g(response, "response");
        return response.getData() != null ? x.p0(new Pair("ac", response.getData().getAuthCode())) : x.n0();
    }

    public static final void networkErrorTrace(String bizAppId, String bizAppKey, String methodId, String params, String host, String pkgName, String pkgVersion, long timeStamp, int code, String message, String traceId) {
        String str;
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(methodId, "methodId");
        j.g(params, "params");
        j.g(host, "host");
        j.g(pkgName, "pkgName");
        j.g(pkgVersion, "pkgVersion");
        j.g(message, "message");
        j.g(traceId, "traceId");
        try {
            ITraceUploader traceUploader = AcAccountManager.getTraceUploader();
            if (traceUploader == null) {
                AcLogUtil.e(TAG, "networkErrorTrace fail! uploader is null, code: " + code + ", message: " + message + ", traceId: " + traceId);
                return;
            }
            try {
                traceUploader.upload("3012", "106", "AccountSdk_network", x.r0(new Pair("bizAppId", bizAppId), new Pair("bizAppKey", bizAppKey), new Pair("method_id", methodId), new Pair("params", params), new Pair("host", host), new Pair("pkgName", pkgName), new Pair("pkgVersion", pkgVersion), new Pair("sdkVersion", AcAppHelper.getSdkVersionName()), new Pair("timeStamp", AcDateUtils.INSTANCE.toDateString(timeStamp)), new Pair(CommandMessage.CODE, String.valueOf(code)), new Pair(Message.MESSAGE, message), new Pair(ITraceUploader.SDK_TRACE_ID, traceId)));
                String str2 = "networkErrorTrace upload, code: " + code + ", message: " + message + ", traceId: " + traceId;
                str = TAG;
                try {
                    AcLogUtil.i(str, str2);
                } catch (Exception unused) {
                    AcLogUtil.e(str, "networkErrorTrace upload failed, traceId: ".concat(traceId));
                }
            } catch (Exception unused2) {
                str = TAG;
            }
        } catch (Exception unused3) {
            str = TAG;
        }
    }

    public final void binderDepthTrace(String bizAppId, String bizAppKey, String pkgName, String pkgVersion, long timeStamp, int code, String message, String traceId) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(pkgName, "pkgName");
        j.g(pkgVersion, "pkgVersion");
        j.g(message, "message");
        j.g(traceId, "traceId");
        ITraceUploader traceUploader = AcAccountManager.getTraceUploader();
        if (traceUploader == null) {
            AcLogUtil.e(TAG, "binderDepthTrace fail! uploader is null, code: " + code + ", message: " + message + ", traceId: " + traceId);
            return;
        }
        traceUploader.upload("3012", AUTH_LOG_TAG, AUTH_EVENT_ID, x.r0(new Pair("bizAppId", bizAppId), new Pair("bizAppKey", bizAppKey), new Pair("method_id", "binder_depth"), new Pair("pkgName", pkgName), new Pair("pkgVersion", pkgVersion), new Pair("sdkVersion", AcAppHelper.getSdkVersionName()), new Pair("timeStamp", AcDateUtils.INSTANCE.toDateString(timeStamp)), new Pair(CommandMessage.CODE, String.valueOf(code)), new Pair(Message.MESSAGE, message), new Pair(ITraceUploader.SDK_TRACE_ID, traceId)));
        AcLogUtil.i(TAG, "binderDepthTrace upload, code: " + code + ", message: " + message + ", traceId: " + traceId);
    }

    public final Map<String, String> mapOfAccountToken(AcAccountToken response) {
        return response != null ? x.r0(new Pair("at", response.getAccessToken()), new Pair("dd", response.getDeviceId())) : x.n0();
    }

    public final Map<String, String> mapOfAuthResponse(AuthResponse response) {
        return response != null ? x.r0(new Pair("it", response.getIdToken()), new Pair("at", response.getAccessToken()), new Pair("rt", response.getRefreshToken()), new Pair("ps", response.getPkgSign()), new Pair("dd", response.getDeviceId()), new Pair("ht", response.getHost()), new Pair("rfe", String.valueOf(response.getRefreshTokenExp())), new Pair("rfad", String.valueOf(response.getRefreshTokenRfAdv())), new Pair("ace", String.valueOf(response.getAccessTokenExp())), new Pair("acad", String.valueOf(response.getAccessTokenRfAdv()))) : x.n0();
    }

    public final Map<String, Object> mapOfBizRequest(String bizAppId, String bizAppKey) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        return x.r0(new Pair("bizAppId", bizAppId), new Pair("bizAppKey", bizAppKey), new Pair("threadId", Long.valueOf(Thread.currentThread().getId())));
    }

    public final Map<String, Object> mapOfBizResponse(String bizAppId, String bizAppKey, int code, String message) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        LinkedHashMap linkedHashMapR0 = x.r0(new Pair("bizAppId", bizAppId), new Pair("bizAppKey", bizAppKey), new Pair("threadId", Long.valueOf(Thread.currentThread().getId())), new Pair(CommandMessage.CODE, Integer.valueOf(code)));
        if (message != null) {
            linkedHashMapR0.put(Message.MESSAGE, message);
        }
        return linkedHashMapR0;
    }

    public final Map<String, String> mapOfIpcRequest(int requestType, String basicInfo, String paramsJson) {
        j.g(basicInfo, "basicInfo");
        return x.r0(new Pair("requestType", String.valueOf(requestType)), new Pair("basicInfo", basicInfo), new Pair("paramsJson", paramsJson == null ? "empty" : "not empty"));
    }

    public final Map<String, Object> mapOfIpcResponse(int requestType, int code, String message) {
        LinkedHashMap linkedHashMapR0 = x.r0(new Pair("requestType", String.valueOf(requestType)), new Pair(CommandMessage.CODE, String.valueOf(code)));
        if (message != null) {
            linkedHashMapR0.put(Message.MESSAGE, message);
        }
        return linkedHashMapR0;
    }

    public final Map<String, Object> mapOfNetRequest(String bizAppId, String bizAppKey, String host) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(host, "host");
        return x.r0(new Pair("bizAppId", bizAppId), new Pair("bizAppKey", bizAppKey), new Pair("host", host));
    }

    public final Map<String, String> mapOfRefreshResponse(AcRefreshTokenResponse response) {
        if (response == null) {
            return x.n0();
        }
        if (response.getV3TokenResp() == null) {
            return x.r0(new Pair("token", "empty"));
        }
        String idToken = response.getV3TokenResp().getIdToken();
        if (idToken == null) {
            idToken = "";
        }
        return x.r0(new Pair("it", idToken), new Pair("at", response.getV3TokenResp().getAccessToken()), new Pair("rt", response.getV3TokenResp().getRefreshToken()));
    }

    public final Map<String, String> mapOfRequireBinder(boolean isSuccess, String message) {
        Pair pair = new Pair("isSuccess", String.valueOf(isSuccess));
        if (message == null) {
            message = "";
        }
        return x.r0(pair, new Pair(Message.MESSAGE, message));
    }
}
