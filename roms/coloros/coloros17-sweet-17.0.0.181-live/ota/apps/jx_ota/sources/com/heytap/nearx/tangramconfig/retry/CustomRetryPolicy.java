package com.heytap.nearx.tangramconfig.retry;

import android.content.Context;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import com.heytap.common.Logger;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import com.heytap.nearx.tangramconfig.stat.Const;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u3.h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ3\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00142\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ3\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010;\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u00104R$\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/heytap/nearx/tangramconfig/retry/CustomRetryPolicy;", "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "", "retryNum", "", "retryTime", "<init>", "(IJ)V", "Lkotlin/n;", "retryCheckUpdate", "()V", "Ljava/util/concurrent/ScheduledFuture;", "retry", "()Ljava/util/concurrent/ScheduledFuture;", "cancelFuture", "retryExecute", "state", "", BaseAppError.CODE_SUCCESS_INFO, "errorMessage", "", "statisticsRetryState", "(ILjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "recordCustomEvent", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "Landroid/content/Context;", "context", "map", "attach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Landroid/content/Context;Ljava/util/Map;)V", "onNetChanged", "tag", "onCheckUpdateFailed", "(Ljava/lang/String;)V", "onRetrySuccess", "getRetryTime", "()J", "I", "J", "calculationNum", "Ljava/util/concurrent/ScheduledExecutorService;", "mScheduleService", "Ljava/util/concurrent/ScheduledExecutorService;", "mConfigCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "mScheduledFuture", "Ljava/util/concurrent/ScheduledFuture;", "", "mNetState", "Z", "currTime", "Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/device/DeviceInfo;", "mDeviceInfo", "Lcom/heytap/nearx/tangramconfig/device/DeviceInfo;", "mContext", "Landroid/content/Context;", "netDownStateErrorMsg", "netConnectStateErrorMsg", "", "mStatisticsData", "Ljava/util/Map;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CustomRetryPolicy implements IRetryPolicy {
    private int calculationNum;
    private String currTime;
    private TangramConfigCtrl mConfigCtrl;
    private Context mContext;
    private DeviceInfo mDeviceInfo;
    private boolean mNetState;
    private ScheduledExecutorService mScheduleService;
    private ScheduledFuture<?> mScheduledFuture;
    private Map<String, String> mStatisticsData;
    private final String netConnectStateErrorMsg;
    private final String netDownStateErrorMsg;
    private int retryNum;
    private long retryTime;

    public CustomRetryPolicy() {
        this(0, 0L, 3, null);
    }

    private final void cancelFuture() {
        Logger logger;
        if (this.mScheduledFuture != null) {
            TangramConfigCtrl tangramConfigCtrl = this.mConfigCtrl;
            if (tangramConfigCtrl != null && (logger = tangramConfigCtrl.getLogger()) != null) {
                Logger.d$default(logger, "CustomPolicyTAG", "custom retry policy cancel Task", null, null, 12, null);
            }
            ScheduledFuture<?> scheduledFuture = this.mScheduledFuture;
            Boolean boolValueOf = scheduledFuture != null ? Boolean.valueOf(scheduledFuture.cancel(true)) : null;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                return;
            }
            this.mScheduledFuture = null;
        }
    }

    private final void recordCustomEvent() {
        TangramConfigCtrl tangramConfigCtrl = this.mConfigCtrl;
        if (tangramConfigCtrl != null) {
            Context context = this.mContext;
            j.d(context);
            boolean z10 = this.mNetState;
            tangramConfigCtrl.recordCustomEvent(context, Const.CATEGORY_STAT, Const.EVENT_RETRY_STAT, statisticsRetryState(z10 ? -10 : -9, "false", z10 ? this.netConnectStateErrorMsg : this.netDownStateErrorMsg));
        }
    }

    private final ScheduledFuture<?> retry() {
        ScheduledExecutorService scheduledExecutorService = this.mScheduleService;
        j.d(scheduledExecutorService);
        h hVar = new h(this, 1);
        long j2 = this.retryTime;
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorService.scheduleAtFixedRate(hVar, j2, j2, TimeUnit.SECONDS);
        j.f(scheduledFutureScheduleAtFixedRate, "mScheduleService!!.sched…ryTime, TimeUnit.SECONDS)");
        return scheduledFutureScheduleAtFixedRate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retry$lambda$0(CustomRetryPolicy this$0) {
        Logger logger;
        j.g(this$0, "this$0");
        ScheduledExecutorService scheduledExecutorService = this$0.mScheduleService;
        j.d(scheduledExecutorService);
        if (scheduledExecutorService.isShutdown()) {
            return;
        }
        DeviceInfo deviceInfo = this$0.mDeviceInfo;
        j.d(deviceInfo);
        this$0.mNetState = deviceInfo.isConnectNet();
        if (Thread.currentThread().isInterrupted()) {
            TangramConfigCtrl tangramConfigCtrl = this$0.mConfigCtrl;
            if (tangramConfigCtrl == null || (logger = tangramConfigCtrl.getLogger()) == null) {
                return;
            }
            Logger.d$default(logger, "CustomPolicyTAG", "custom retry policy exception", null, null, 12, null);
            return;
        }
        if (!this$0.mNetState || this$0.calculationNum <= 0) {
            this$0.calculationNum = this$0.retryNum;
        } else {
            this$0.retryExecute();
        }
    }

    private final void retryCheckUpdate() {
        if (this.calculationNum <= 0) {
            this.calculationNum = this.retryNum;
            recordCustomEvent();
        } else {
            if (this.mScheduledFuture != null) {
                cancelFuture();
            }
            this.mScheduledFuture = retry();
        }
    }

    private final void retryExecute() {
        Logger logger;
        TangramConfigCtrl tangramConfigCtrl = this.mConfigCtrl;
        if (tangramConfigCtrl != null && (logger = tangramConfigCtrl.getLogger()) != null) {
            Logger.d$default(logger, "CustomPolicyTAG", "custom retry policy netState:" + this.mNetState + " start", null, null, 12, null);
        }
        this.calculationNum--;
        TangramConfigCtrl tangramConfigCtrl2 = this.mConfigCtrl;
        if (tangramConfigCtrl2 != null) {
            tangramConfigCtrl2.checkUpdate$com_heytap_nearx_tangramconfig(true);
        }
        cancelFuture();
    }

    private final Map<String, String> statisticsRetryState(int state, String success, String errorMessage) {
        Logger logger;
        TangramConfigCtrl tangramConfigCtrl = this.mConfigCtrl;
        if (tangramConfigCtrl != null && (logger = tangramConfigCtrl.getLogger()) != null) {
            Logger.d$default(logger, "CustomPolicyTAG", "statisticsRetryState state: " + state + " success " + success + " errorMessage " + errorMessage, null, null, 12, null);
        }
        Map<String, String> map = this.mStatisticsData;
        j.d(map);
        map.put("time_stamp", String.valueOf(System.currentTimeMillis()));
        Map<String, String> map2 = this.mStatisticsData;
        j.d(map2);
        map2.put("step", String.valueOf(state));
        Map<String, String> map3 = this.mStatisticsData;
        j.d(map3);
        map3.put("is_success", success);
        Map<String, String> map4 = this.mStatisticsData;
        j.d(map4);
        map4.put(ProgressHelper.ERROR_MESSAGE, errorMessage);
        Map<String, String> map5 = this.mStatisticsData;
        j.d(map5);
        return x.u0(map5);
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void attach(TangramConfigCtrl cloudConfigCtrl, Context context, Map<String, String> map) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        j.g(context, "context");
        j.g(map, "map");
        this.mContext = context;
        this.mConfigCtrl = cloudConfigCtrl;
        this.mDeviceInfo = new DeviceInfo(context);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.mStatisticsData = concurrentHashMap;
        concurrentHashMap.put("net_type", DeviceInfo.INSTANCE.getNetworkType(context));
        Map<String, String> map2 = this.mStatisticsData;
        j.d(map2);
        map2.put("client_version", "unspecified");
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public long getRetryTime() {
        return this.retryTime * ((long) 1000);
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onCheckUpdateFailed(String tag) {
        j.g(tag, "tag");
        if (j.b(this.currTime, tag)) {
            return;
        }
        this.currTime = tag;
        retryCheckUpdate();
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onNetChanged() {
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onRetrySuccess() {
        this.calculationNum = this.retryNum;
    }

    public CustomRetryPolicy(int i9, long j2) {
        this.retryNum = i9;
        this.retryTime = j2;
        this.currTime = "";
        this.netDownStateErrorMsg = "网络处于关闭状态....重试失败";
        this.netConnectStateErrorMsg = "网络处于连接状态....重试失败";
        if (i9 <= 0) {
            this.retryNum = 1;
        }
        if (j2 <= 0) {
            this.retryTime = 30L;
        }
        this.calculationNum = this.retryNum;
        this.mScheduleService = Executors.newScheduledThreadPool(1);
    }

    public /* synthetic */ CustomRetryPolicy(int i9, long j2, int i10, f fVar) {
        this((i10 & 1) != 0 ? 1 : i9, (i10 & 2) != 0 ? 30L : j2);
    }
}
