package com.heytap.nearx.tangramconfig.datasource;

import android.text.TextUtils;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.util.SPUtils;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.j;
import kotlin.random.Random$Default;
import kotlin.text.v;
import vf.e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010\u001dJ/\u0010&\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0015\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0014\u00100\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/DiscreteTimeManager;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "", "lastCheckUpdateTime", "Lkotlin/n;", "updateLastCheckUpdateTime", "(J)V", "", "timeParams", "updateIntervalTimeParams", "(Ljava/lang/String;)V", "", "analyzeParams", "(Ljava/lang/String;)Ljava/util/List;", "lastCheckUpdateTimeKey", "updateLastCheckUpdateTimeWithSP", "(Ljava/lang/String;J)V", "intervalParamsKey", "partingProductMinutes", "updateIntervalTimeParamsWithSP", "(Ljava/lang/String;Ljava/lang/String;)V", "", "verifyParamsFormat", "(Ljava/lang/String;)Z", "enableRandomTimeRequest", "()Z", "isAllowRequestWithLimit", "getDiscreteTime", "()J", "updateDiscreteTimes", "()V", "clearDiscreteTimes", "weatherAtDiscreteTime", "defaultIntervalParams", "initProductTimeParams", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/datasource/IntervalTimeParams;", "intervalTimeParams", "Lcom/heytap/nearx/tangramconfig/datasource/IntervalTimeParams;", "J", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", "Ljava/lang/String;", "cloudcltrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DiscreteTimeManager {
    private static final String BLANK_INTERVAL_PARAMETER = "0,0,0,0,0,0";
    private static final String DEFAULT_INTERVAL_PARAMETER = "1,1440,2880,10080,3,10";
    private static final String TAG_DELAY = "Delay";
    private static final int discreteTimeParamsSize = 6;
    private final TangramConfigCtrl cloudcltrl;
    private String intervalParamsKey;
    private IntervalTimeParams intervalTimeParams;
    private long lastCheckUpdateTime;
    private final Logger logger;
    private static final List<Long> BLANK_INTERVAL_PARAMETER_LIST = o.s0(0L, 0L, 0L, 0L, 0L, 0L);

    public DiscreteTimeManager(TangramConfigCtrl cloudConfigCtrl) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        this.intervalTimeParams = new IntervalTimeParams(0L, 0L, 0L, 0L, 0L, 31, null);
        this.logger = cloudConfigCtrl.getLogger();
        this.intervalParamsKey = "";
        this.cloudcltrl = cloudConfigCtrl;
    }

    private final List<Long> analyzeParams(String timeParams) {
        try {
            List listR0 = kotlin.text.o.r0(timeParams, new String[]{","});
            if (!verifyParamsFormat(timeParams)) {
                String spString$default = SPUtils.getSpString$default(SPUtils.INSTANCE, this.intervalParamsKey, null, 2, null);
                if (TextUtils.isEmpty(spString$default) || spString$default == null || !verifyParamsFormat(spString$default)) {
                    return BLANK_INTERVAL_PARAMETER_LIST;
                }
                listR0 = kotlin.text.o.r0(spString$default, new String[]{","});
            }
            Long lValueOf = Long.valueOf(Long.parseLong((String) listR0.get(0)));
            long j2 = 60;
            long j3 = 1000;
            e eVar = new e(Long.parseLong((String) listR0.get(1)) * j2 * j3, Long.parseLong((String) listR0.get(2)) * j2 * j3);
            Random$Default random = kotlin.random.c.Default;
            j.g(random, "random");
            try {
                return o.s0(lValueOf, Long.valueOf(a8.e.J(random, eVar)), Long.valueOf(Long.parseLong((String) listR0.get(3)) * j2 * j3), Long.valueOf(Long.parseLong((String) listR0.get(4)) * j2 * j3), Long.valueOf(Long.parseLong((String) listR0.get(5)) * j2 * j3));
            } catch (IllegalArgumentException e3) {
                throw new NoSuchElementException(e3.getMessage());
            }
        } catch (Exception e10) {
            Logger.d$default(this.logger, TAG_DELAY, "analyzeParams 服务端设置未配置离散参数或格式不正确", null, null, 12, null);
            Logger.e$default(this.logger, TAG_DELAY, "analyzeParams " + e10, null, null, 12, null);
            return BLANK_INTERVAL_PARAMETER_LIST;
        }
    }

    public static /* synthetic */ void initProductTimeParams$default(DiscreteTimeManager discreteTimeManager, boolean z10, String str, String str2, String str3, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            str3 = DEFAULT_INTERVAL_PARAMETER;
        }
        discreteTimeManager.initProductTimeParams(z10, str, str2, str3);
    }

    private final void updateIntervalTimeParams(String timeParams) {
        IntervalTimeParams intervalTimeParams = new IntervalTimeParams(0L, 0L, 0L, 0L, 0L, 31, null);
        List<Long> listAnalyzeParams = analyzeParams(timeParams);
        intervalTimeParams.setDecentralizedSwitch(listAnalyzeParams.get(0).longValue());
        intervalTimeParams.setIntervalRandom(listAnalyzeParams.get(1).longValue());
        intervalTimeParams.setMaxInterval(listAnalyzeParams.get(2).longValue());
        intervalTimeParams.setDiscreteTime1(listAnalyzeParams.get(3).longValue());
        intervalTimeParams.setDiscreteTime2(listAnalyzeParams.get(4).longValue());
        this.intervalTimeParams = intervalTimeParams;
    }

    private final void updateLastCheckUpdateTime(long lastCheckUpdateTime) {
        this.lastCheckUpdateTime = lastCheckUpdateTime;
    }

    public final void clearDiscreteTimes() {
        String productId = this.cloudcltrl.getProductId();
        SPUtils.INSTANCE.updateSpLong(productId + "-ABSOLUTETIME", 0L);
    }

    public final boolean enableRandomTimeRequest() {
        return this.intervalTimeParams.getDecentralizedSwitch() == 1;
    }

    public final long getDiscreteTime() {
        long discreteTime2;
        if (weatherAtDiscreteTime()) {
            Logger.d$default(this.logger, TAG_DELAY, "不再请求延迟时间: 1 seconds", null, null, 12, null);
            clearDiscreteTimes();
            return 1L;
        }
        long j2 = this.lastCheckUpdateTime;
        IntervalTimeParams intervalTimeParams = this.intervalTimeParams;
        if (System.currentTimeMillis() - j2 >= intervalTimeParams.getMaxInterval()) {
            Logger.d$default(this.logger, TAG_DELAY, androidx.view.e.n(new StringBuilder("离散时间1: "), intervalTimeParams.getDiscreteTime1() / ((long) 1000), "seconds"), null, null, 12, null);
            discreteTime2 = intervalTimeParams.getDiscreteTime1();
        } else {
            Logger.d$default(this.logger, TAG_DELAY, androidx.view.e.n(new StringBuilder("离散时间2: "), intervalTimeParams.getDiscreteTime2() / ((long) 1000), "seconds"), null, null, 12, null);
            discreteTime2 = intervalTimeParams.getDiscreteTime2();
        }
        e eVar = new e(0L, discreteTime2);
        Random$Default random = kotlin.random.c.Default;
        j.g(random, "random");
        try {
            long J = a8.e.J(random, eVar);
            Logger.d$default(this.logger, TAG_DELAY, androidx.view.e.n(new StringBuilder("请求延迟时间: "), J / ((long) 1000), "seconds"), null, null, 12, null);
            updateDiscreteTimes();
            return J;
        } catch (IllegalArgumentException e3) {
            throw new NoSuchElementException(e3.getMessage());
        }
    }

    public final void initProductTimeParams(boolean enableRandomTimeRequest, String intervalParamsKey, String lastCheckUpdateTimeKey, String defaultIntervalParams) {
        j.g(intervalParamsKey, "intervalParamsKey");
        j.g(lastCheckUpdateTimeKey, "lastCheckUpdateTimeKey");
        j.g(defaultIntervalParams, "defaultIntervalParams");
        SPUtils sPUtils = SPUtils.INSTANCE;
        String spString$default = SPUtils.getSpString$default(sPUtils, intervalParamsKey, null, 2, null);
        long spLong$default = SPUtils.getSpLong$default(sPUtils, lastCheckUpdateTimeKey, 0L, 2, null);
        this.intervalParamsKey = intervalParamsKey;
        updateLastCheckUpdateTime(spLong$default);
        String strS = !TextUtils.isEmpty(defaultIntervalParams) ? v.S(defaultIntervalParams, " ", "") : DEFAULT_INTERVAL_PARAMETER;
        if (TextUtils.isEmpty(spString$default)) {
            if (enableRandomTimeRequest) {
                updateIntervalTimeParams(strS);
            } else {
                updateIntervalTimeParams(BLANK_INTERVAL_PARAMETER);
            }
        } else if (enableRandomTimeRequest) {
            Logger.d$default(this.logger, TAG_DELAY, androidx.view.e.D("intervalParameter is ", spString$default), null, null, 12, null);
            String strS2 = spString$default != null ? v.S(spString$default, " ", "") : null;
            if (strS2 != null) {
                updateIntervalTimeParams(strS2);
            }
        } else {
            updateIntervalTimeParams(BLANK_INTERVAL_PARAMETER);
        }
        Logger.d$default(this.logger, TAG_DELAY, "intervalParameter is " + this.intervalTimeParams, null, null, 12, null);
    }

    public final boolean isAllowRequestWithLimit() {
        long j2 = this.lastCheckUpdateTime;
        long intervalRandom = this.intervalTimeParams.getIntervalRandom();
        if (System.currentTimeMillis() - j2 >= intervalRandom) {
            return true;
        }
        Logger.d$default(this.logger, TAG_DELAY, androidx.view.e.n(new StringBuilder("当前时间不满足请求必须间隔时间:"), (intervalRandom / ((long) 1000)) / ((long) 60), "minutes"), null, null, 12, null);
        return false;
    }

    public final void updateDiscreteTimes() {
        String productId = this.cloudcltrl.getProductId();
        SPUtils sPUtils = SPUtils.INSTANCE;
        sPUtils.updateSpLong(androidx.view.e.l(productId, "-ABSOLUTETIME"), SPUtils.getSpLong$default(sPUtils, androidx.view.e.l(productId, "-ABSOLUTETIME"), 0L, 2, null) + 1);
    }

    public final void updateIntervalTimeParamsWithSP(String intervalParamsKey, String partingProductMinutes) {
        j.g(intervalParamsKey, "intervalParamsKey");
        j.g(partingProductMinutes, "partingProductMinutes");
        if (TextUtils.isEmpty(partingProductMinutes) || !verifyParamsFormat(partingProductMinutes)) {
            return;
        }
        String strS = v.S(partingProductMinutes, " ", "");
        updateIntervalTimeParams(strS);
        SPUtils.INSTANCE.updateSpString(intervalParamsKey, strS);
    }

    public final void updateLastCheckUpdateTimeWithSP(String lastCheckUpdateTimeKey, long lastCheckUpdateTime) {
        j.g(lastCheckUpdateTimeKey, "lastCheckUpdateTimeKey");
        updateLastCheckUpdateTime(lastCheckUpdateTime);
        SPUtils.INSTANCE.updateSpLong(lastCheckUpdateTimeKey, lastCheckUpdateTime);
    }

    public final boolean verifyParamsFormat(String partingProductMinutes) {
        j.g(partingProductMinutes, "partingProductMinutes");
        if (TextUtils.isEmpty(partingProductMinutes)) {
            return false;
        }
        if (kotlin.text.o.r0(partingProductMinutes, new String[]{","}).size() == 6) {
            return true;
        }
        Logger.d$default(this.logger, TAG_DELAY, partingProductMinutes.concat("服务端设置未配置离散参数或格式不正确"), null, null, 12, null);
        return false;
    }

    public final boolean weatherAtDiscreteTime() {
        SPUtils sPUtils = SPUtils.INSTANCE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.cloudcltrl.getProductId());
        sb2.append("-ABSOLUTETIME");
        return SPUtils.getSpLong$default(sPUtils, sb2.toString(), 0L, 2, null) > 2;
    }
}
