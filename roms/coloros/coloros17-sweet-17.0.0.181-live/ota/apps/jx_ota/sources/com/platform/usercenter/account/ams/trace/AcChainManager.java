package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import androidx.appcompat.app.l0;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.LogUploadApi;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.interfaces.IAcTraceStorage;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcDeviceUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcMD5Util;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.random.XorWowRandom;
import retrofit2.c;
import retrofit2.n0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJw\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0014H\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010\u0003J\u001f\u0010+\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,J-\u0010/\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002098\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010=\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u0002098\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010;R\u0014\u0010@\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00108R\u0014\u0010A\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u00108R\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u00108R!\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR'\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010>R\u0016\u0010N\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010>R\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010>R\u0018\u0010P\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006R"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/AcChainManager;", "", "<init>", "()V", "", "traceId", "Lcom/platform/usercenter/account/ams/trace/Chain;", "getChain", "(Ljava/lang/String;)Lcom/platform/usercenter/account/ams/trace/Chain;", "Landroid/content/Context;", "context", "", "map", "", "startMillis", "endMillis", "methodId", DcsCompatEventConverter.EVT_EVENT_ID, "requestBody", "responseBody", "", "result", "Lkotlin/n;", "addChainNode", "(Ljava/lang/String;Landroid/content/Context;Ljava/util/Map;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "businessId", "logParentId", "createChain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/platform/usercenter/account/ams/trace/Chain;", "Lcom/platform/usercenter/common/net/AcNetworkBase;", "networkManager", "forceUpload", "closeChain", "(Landroid/content/Context;Lcom/platform/usercenter/common/net/AcNetworkBase;Ljava/lang/String;Z)V", "removeChain", "(Ljava/lang/String;)V", "checkUpload", "(Landroid/content/Context;Lcom/platform/usercenter/common/net/AcNetworkBase;)V", AttestationProperties.SIGNING_CERT_CHAIN, "addChainStr", "(Landroid/content/Context;Lcom/platform/usercenter/common/net/AcNetworkBase;Lcom/platform/usercenter/account/ams/trace/Chain;Z)V", "trimSize", "initChainStrList", "checkCondition", "(Landroid/content/Context;Z)Z", "Lkotlin/Function0;", "onFail", "uploadChains", "(Lcom/platform/usercenter/common/net/AcNetworkBase;Landroid/content/Context;Lsf/a;)V", "checkSwitchOn", "()Z", "Lcom/platform/usercenter/account/ams/interfaces/IAcTraceStorage;", "traceStorage", "setTraceStorage", "(Lcom/platform/usercenter/account/ams/interfaces/IAcTraceStorage;)V", "TAG", "Ljava/lang/String;", "", "UPLOAD_SIZE", "I", "MAX_SIZE", "REQUEST_INTERVAL", "J", "MAX_FAIL_COUNT_ONE_DAY", AcChainManager.SP_KEY_UPLOAD_TIME, AcChainManager.SP_KEY_UPLOAD_FAIL_TIME, AcChainManager.SP_KEY_UPLOAD_FAIL_COUNT, "", "chainList$delegate", "Lkotlin/Lazy;", "getChainList", "()Ljava/util/List;", "chainList", "currentChainMap$delegate", "getCurrentChainMap", "()Ljava/util/Map;", "currentChainMap", "preUploadTime", "preFailTime", "curFailCount", "mTraceStorage", "Lcom/platform/usercenter/account/ams/interfaces/IAcTraceStorage;", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcChainManager {
    private static final int MAX_FAIL_COUNT_ONE_DAY = 5;
    private static final int MAX_SIZE = 30;
    private static final long REQUEST_INTERVAL = 43200000;
    private static final String SP_KEY_UPLOAD_FAIL_COUNT = "SP_KEY_UPLOAD_FAIL_COUNT";
    private static final String SP_KEY_UPLOAD_FAIL_TIME = "SP_KEY_UPLOAD_FAIL_TIME";
    private static final String SP_KEY_UPLOAD_TIME = "SP_KEY_UPLOAD_TIME";
    private static final String TAG = "AcChainManager";
    private static final int UPLOAD_SIZE = 10;
    private static long curFailCount;
    private static IAcTraceStorage mTraceStorage;
    public static final AcChainManager INSTANCE = new AcChainManager();

    /* JADX INFO: renamed from: chainList$delegate, reason: from kotlin metadata */
    private static final Lazy chainList = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$chainList$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ArrayList<Chain> mo43invoke() {
            return new ArrayList<>();
        }
    });

    /* JADX INFO: renamed from: currentChainMap$delegate, reason: from kotlin metadata */
    private static final Lazy currentChainMap = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$currentChainMap$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final HashMap<String, Chain> mo43invoke() {
            return new HashMap<>();
        }
    });
    private static long preUploadTime = -1;
    private static long preFailTime = -1;

    private AcChainManager() {
    }

    public static final void addChainNode(String traceId, Context context, Map<String, Object> map, long startMillis, long endMillis, String methodId, String eventId, String requestBody, String responseBody, Boolean result) {
        j.g(context, "context");
        j.g(map, "map");
        j.g(methodId, "methodId");
        Chain chain = getChain(traceId);
        if (chain != null) {
            chain.add(context, map, startMillis, endMillis, methodId, eventId, requestBody, responseBody, result);
        }
    }

    private final void addChainStr(final Context context, final AcNetworkBase networkManager, final Chain chain, final boolean forceUpload) {
        if (checkSwitchOn()) {
            AcThreadPoolUtils.INSTANCE.runOnIoThread(new Runnable() { // from class: com.platform.usercenter.account.ams.trace.a
                @Override // java.lang.Runnable
                public final void run() {
                    AcChainManager.addChainStr$lambda$3(chain, forceUpload, context, networkManager);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addChainStr$lambda$3(final Chain chain, boolean z10, Context context, AcNetworkBase networkManager) {
        j.g(chain, "$chain");
        j.g(context, "$context");
        j.g(networkManager, "$networkManager");
        AcChainManager acChainManager = INSTANCE;
        acChainManager.initChainStrList();
        AcLogUtil.s(TAG, "add chain " + chain);
        acChainManager.getChainList().add(chain);
        acChainManager.trimSize();
        AcLogUtil.i(TAG, "add chain, size: " + acChainManager.getChainList().size() + ", forceUpload: " + z10);
        if (acChainManager.checkCondition(context, z10)) {
            acChainManager.uploadChains(networkManager, context, new sf.a() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$addChainStr$1$1
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Object mo43invoke() {
                    invoke();
                    return n.f10928a;
                }

                public final void invoke() {
                    IAcTraceStorage iAcTraceStorage = AcChainManager.mTraceStorage;
                    if (iAcTraceStorage != null) {
                        iAcTraceStorage.saveTraceChain(chain);
                    }
                }
            });
            return;
        }
        IAcTraceStorage iAcTraceStorage = mTraceStorage;
        if (iAcTraceStorage != null) {
            iAcTraceStorage.saveTraceChain(chain);
        }
    }

    private final boolean checkCondition(Context context, boolean forceUpload) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (preFailTime == -1) {
            IAcTraceStorage iAcTraceStorage = mTraceStorage;
            if (iAcTraceStorage != null) {
                preFailTime = iAcTraceStorage.getTraceConfig(SP_KEY_UPLOAD_FAIL_TIME, -1L);
            }
            IAcTraceStorage iAcTraceStorage2 = mTraceStorage;
            if (iAcTraceStorage2 != null) {
                curFailCount = iAcTraceStorage2.getTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT, 0L);
            }
        }
        long j2 = preFailTime;
        if (j2 > 0 && jCurrentTimeMillis - j2 >= 86400000) {
            IAcTraceStorage iAcTraceStorage3 = mTraceStorage;
            if (iAcTraceStorage3 != null) {
                iAcTraceStorage3.removeTraceConfig(SP_KEY_UPLOAD_FAIL_TIME);
            }
            IAcTraceStorage iAcTraceStorage4 = mTraceStorage;
            if (iAcTraceStorage4 != null) {
                iAcTraceStorage4.removeTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT);
            }
            preFailTime = -1L;
            curFailCount = 0L;
        }
        if (curFailCount > 5) {
            AcLogUtil.e(TAG, "failed counts bigger than MAX_FAIL_COUNT_ONE_DAY");
            return false;
        }
        if (!forceUpload && getChainList().size() <= 10) {
            if (preUploadTime == -1) {
                IAcTraceStorage iAcTraceStorage5 = mTraceStorage;
                if (iAcTraceStorage5 != null) {
                    preUploadTime = iAcTraceStorage5.getTraceConfig(SP_KEY_UPLOAD_TIME, -1L);
                }
                if (preUploadTime == -1) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    preUploadTime = jCurrentTimeMillis2;
                    IAcTraceStorage iAcTraceStorage6 = mTraceStorage;
                    if (iAcTraceStorage6 != null) {
                        iAcTraceStorage6.saveTraceConfig(SP_KEY_UPLOAD_TIME, jCurrentTimeMillis2);
                    }
                }
            }
            if (jCurrentTimeMillis - preUploadTime <= REQUEST_INTERVAL) {
                return false;
            }
        }
        return true;
    }

    private final boolean checkSwitchOn() {
        return "CN".equals(AcDeviceUtil.getRegionMark());
    }

    public static final void checkUpload(Context context, AcNetworkBase networkManager) {
        j.g(context, "context");
        j.g(networkManager, "networkManager");
        if (INSTANCE.checkSwitchOn()) {
            AcThreadPoolUtils.INSTANCE.runOnIoThread(new l0(23, context, networkManager));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkUpload$lambda$2(Context context, AcNetworkBase networkManager) {
        j.g(context, "$context");
        j.g(networkManager, "$networkManager");
        AcChainManager acChainManager = INSTANCE;
        acChainManager.initChainStrList();
        if (acChainManager.checkCondition(context, false)) {
            AcLogUtil.i(TAG, "checkUpload -> upload");
            acChainManager.uploadChains(networkManager, context, new sf.a() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$checkUpload$1$1
                public final void invoke() {
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Object mo43invoke() {
                    invoke();
                    return n.f10928a;
                }
            });
        }
    }

    public static final void closeChain(Context context, AcNetworkBase networkManager, String traceId, boolean forceUpload) {
        j.g(context, "context");
        j.g(networkManager, "networkManager");
        j.g(traceId, "traceId");
        AcChainManager acChainManager = INSTANCE;
        Chain chainRemove = acChainManager.getCurrentChainMap().remove(traceId);
        if (chainRemove != null) {
            acChainManager.addChainStr(context, networkManager, chainRemove, forceUpload);
        }
    }

    public static final Chain createChain(String traceId, String businessId, String logParentId) {
        j.g(traceId, "traceId");
        j.g(businessId, "businessId");
        j.g(logParentId, "logParentId");
        AcChainManager acChainManager = INSTANCE;
        Chain chain = acChainManager.getCurrentChainMap().get(traceId);
        if (chain != null) {
            return chain;
        }
        Chain chain2 = new Chain(traceId, businessId, logParentId);
        acChainManager.getCurrentChainMap().put(traceId, chain2);
        return chain2;
    }

    public static /* synthetic */ Chain createChain$default(String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            str3 = "0";
        }
        return createChain(str, str2, str3);
    }

    public static final Chain getChain(String traceId) {
        if (traceId != null) {
            return INSTANCE.getCurrentChainMap().get(traceId);
        }
        return null;
    }

    private final List<Chain> getChainList() {
        return (List) chainList.getValue();
    }

    private final Map<String, Chain> getCurrentChainMap() {
        return (Map) currentChainMap.getValue();
    }

    private final void initChainStrList() {
        if (getChainList().isEmpty()) {
            IAcTraceStorage iAcTraceStorage = mTraceStorage;
            List<Chain> traceChainAll = iAcTraceStorage != null ? iAcTraceStorage.getTraceChainAll() : null;
            if (traceChainAll == null) {
                return;
            }
            if (traceChainAll.size() > 1) {
                Comparator comparator = new Comparator() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$initChainStrList$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t4, T t6) {
                        return v6.a.m(Long.valueOf(((Chain) t4).getTimestamp()), Long.valueOf(((Chain) t6).getTimestamp()));
                    }
                };
                if (traceChainAll.size() > 1) {
                    Collections.sort(traceChainAll, comparator);
                }
            }
            getChainList().addAll(traceChainAll);
            AcLogUtil.i(TAG, "read all cache in sp, size " + getChainList().size());
        }
    }

    public static final void removeChain(String traceId) {
        j.g(traceId, "traceId");
        INSTANCE.getCurrentChainMap().remove(traceId);
    }

    private final void trimSize() {
        if (getChainList().size() <= 30) {
            return;
        }
        AcLogUtil.i(TAG, "trimSize from " + getChainList().size() + " to 30");
        int size = getChainList().size() - 30;
        int i9 = 1;
        if (1 > size) {
            return;
        }
        while (true) {
            Chain chainRemove = getChainList().remove(0);
            IAcTraceStorage iAcTraceStorage = mTraceStorage;
            if (iAcTraceStorage != null) {
                iAcTraceStorage.removeTraceChain(chainRemove.getTraceId());
            }
            if (i9 == size) {
                return;
            } else {
                i9++;
            }
        }
    }

    private final void uploadChains(AcNetworkBase networkManager, Context context, sf.a onFail) {
        c<CoreResponse<Object>> cVarUploadByNoDynamicHost;
        if (getChainList().isEmpty()) {
            AcLogUtil.e(TAG, "uploadChains failed, chainStrList is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new XorWowRandom((int) jCurrentTimeMillis, (int) (jCurrentTimeMillis >> 32)).nextInt();
        String pkg = context.getPackageName();
        String sign = AcMD5Util.md5Hex("v1.0," + pkg + ',' + jCurrentTimeMillis);
        try {
            n0 retrofit = networkManager.getRetrofit(null);
            if (retrofit == null) {
                return;
            }
            Object objB = retrofit.b(LogUploadApi.class);
            j.f(objB, "retrofit.create(LogUploadApi::class.java)");
            LogUploadApi logUploadApi = (LogUploadApi) objB;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = getChainList().iterator();
            while (it.hasNext()) {
                arrayList.add(((Chain) it.next()).toString());
            }
            if (networkManager.isOpen()) {
                j.f(pkg, "pkg");
                j.f(sign, "sign");
                cVarUploadByNoDynamicHost = logUploadApi.uploadByDynamicHost(jCurrentTimeMillis, iNextInt, pkg, sign, arrayList);
            } else {
                j.f(pkg, "pkg");
                j.f(sign, "sign");
                cVarUploadByNoDynamicHost = logUploadApi.uploadByNoDynamicHost(jCurrentTimeMillis, iNextInt, pkg, sign, arrayList);
            }
            AcLogUtil.i(TAG, "uploadChains at " + jCurrentTimeMillis);
            AcApiResponse acApiResponseRetrofitCallSync = networkManager.retrofitCallSync(cVarUploadByNoDynamicHost, null);
            if (acApiResponseRetrofitCallSync.isSuccess()) {
                AcLogUtil.i(TAG, "uploadChains success");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                preUploadTime = jCurrentTimeMillis2;
                IAcTraceStorage iAcTraceStorage = mTraceStorage;
                if (iAcTraceStorage != null) {
                    iAcTraceStorage.saveTraceConfig(SP_KEY_UPLOAD_TIME, jCurrentTimeMillis2);
                }
                getChainList().clear();
                IAcTraceStorage iAcTraceStorage2 = mTraceStorage;
                if (iAcTraceStorage2 != null) {
                    iAcTraceStorage2.clearTraceChain();
                    return;
                }
                return;
            }
            long j2 = curFailCount + 1;
            curFailCount = j2;
            IAcTraceStorage iAcTraceStorage3 = mTraceStorage;
            if (iAcTraceStorage3 != null) {
                iAcTraceStorage3.saveTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT, j2);
            }
            if (preFailTime == -1) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                preFailTime = jCurrentTimeMillis3;
                IAcTraceStorage iAcTraceStorage4 = mTraceStorage;
                if (iAcTraceStorage4 != null) {
                    iAcTraceStorage4.saveTraceConfig(SP_KEY_UPLOAD_FAIL_TIME, jCurrentTimeMillis3);
                }
            }
            AcLogUtil.e(TAG, "uploadChains error, code " + acApiResponseRetrofitCallSync.getCode() + ", msg " + acApiResponseRetrofitCallSync.getMsg() + " , curFailCount " + curFailCount + ", preFailTime " + preFailTime);
            onFail.mo43invoke();
        } catch (Exception unused) {
            AcLogUtil.i(TAG, "create logUpLoadApi error");
        }
    }

    public final void setTraceStorage(IAcTraceStorage traceStorage) {
        j.g(traceStorage, "traceStorage");
        mTraceStorage = traceStorage;
    }
}
