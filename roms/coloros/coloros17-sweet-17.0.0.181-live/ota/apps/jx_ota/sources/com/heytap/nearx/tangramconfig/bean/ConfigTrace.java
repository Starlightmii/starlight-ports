package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.observable.OnErrorSubscriber;
import com.heytap.nearx.tangramconfig.stat.Const;
import dc.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010!\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u0010\u0017J\u0010\u00101\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b1\u0010\u0017J\u0010\u00102\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b2\u0010.J\u0010\u00103\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b3\u0010.J\u0010\u00104\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b4\u0010,J\u0010\u00105\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b5\u00106Jt\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b9\u0010,J\u0010\u0010:\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b:\u0010.J\u001a\u0010<\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bC\u0010,R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010.\"\u0004\bF\u0010\u0015R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010D\u001a\u0004\bG\u0010.\"\u0004\bH\u0010\u0015R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010I\u001a\u0004\b\n\u0010\u0017\"\u0004\bJ\u0010KR\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010I\u001a\u0004\b\u000b\u0010\u0017\"\u0004\bL\u0010KR\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010D\u001a\u0004\bM\u0010.\"\u0004\bN\u0010\u0015R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\bO\u0010.\"\u0004\bP\u0010\u0015R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010B\u001a\u0004\bQ\u0010,\"\u0004\bR\u0010SR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u00106\"\u0004\bV\u0010WR\u001a\u0010X\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\bX\u0010T\u001a\u0004\bY\u00106R\u001a\u0010Z\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010.R&\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001e0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010D¨\u0006`"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "", "configId", "", "configType", "configVersion", "", "isHardcode", "isPreload", "state", "currStep", "configPath", "", "underwork", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Ljava/lang/String;IIZZIILjava/lang/String;J)V", "Lkotlin/n;", "changeState", "(I)V", "needPreload", "()Z", "step", "", "e", "onError$com_heytap_nearx_tangramconfig", "(ILjava/lang/Throwable;)V", "onError", "Lkotlin/Function1;", "action", "registerObserver", "(Lsf/b;)V", "unregisterObserver", "(Lsf/b;)Z", "isFailed", "errorInfo", "(Z)Ljava/lang/String;", "isException", "(I)Z", "component1", "()Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()J", "copy", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Ljava/lang/String;IIZZIILjava/lang/String;J)Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "callStateChanged", "()V", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "getDirConfig", "Ljava/lang/String;", "getConfigId", "I", "getConfigType", "setConfigType", "getConfigVersion", "setConfigVersion", "Z", "setHardcode", "(Z)V", "setPreload", "getState", "setState", "getCurrStep", "setCurrStep", "getConfigPath", "setConfigPath", "(Ljava/lang/String;)V", "J", "getUnderwork", "setUnderwork", "(J)V", "CHECKING_CONFIG_ID_TIMEOUT", "getCHECKING_CONFIG_ID_TIMEOUT", "UPDATE_CONFIG_ID_TIMES", "getUPDATE_CONFIG_ID_TIMES", "", "listeners", "Ljava/util/List;", "updateTimeLimits", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConfigTrace {
    private final long CHECKING_CONFIG_ID_TIMEOUT;
    private final int UPDATE_CONFIG_ID_TIMES;
    private final String configId;
    private String configPath;
    private int configType;
    private int configVersion;
    private int currStep;
    private final DirConfig dirConfig;
    private boolean isHardcode;
    private boolean isPreload;
    private final List<b> listeners;
    private int state;
    private long underwork;
    private int updateTimeLimits;

    public ConfigTrace(DirConfig dirConfig, String configId, int i9, int i10, boolean z10, boolean z11, int i11, int i12, String configPath, long j2) {
        j.g(dirConfig, "dirConfig");
        j.g(configId, "configId");
        j.g(configPath, "configPath");
        this.dirConfig = dirConfig;
        this.configId = configId;
        this.configType = i9;
        this.configVersion = i10;
        this.isHardcode = z10;
        this.isPreload = z11;
        this.state = i11;
        this.currStep = i12;
        this.configPath = configPath;
        this.underwork = j2;
        this.CHECKING_CONFIG_ID_TIMEOUT = 20000L;
        this.UPDATE_CONFIG_ID_TIMES = 3;
        this.listeners = new CopyOnWriteArrayList();
    }

    private final void callStateChanged() {
        synchronized (this.listeners) {
            Iterator it = n.K0(this.listeners).iterator();
            while (it.hasNext()) {
                ((b) it.next()).invoke(Integer.valueOf(this.state));
            }
        }
    }

    public static /* synthetic */ String errorInfo$default(ConfigTrace configTrace, boolean z10, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z10 = false;
        }
        return configTrace.errorInfo(z10);
    }

    public final void changeState(int state) {
        if (state != -8 && state != 1) {
            if (state == 10 || state == 40) {
                this.state = (this.state % state) + state;
                this.underwork = System.currentTimeMillis();
                return;
            } else if (state != 101) {
                if (state != 200) {
                    this.state += state;
                    return;
                } else {
                    this.state += state;
                    callStateChanged();
                    return;
                }
            }
        }
        this.state = state;
        callStateChanged();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DirConfig getDirConfig() {
        return this.dirConfig;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getUnderwork() {
        return this.underwork;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConfigType() {
        return this.configType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getConfigVersion() {
        return this.configVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsHardcode() {
        return this.isHardcode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsPreload() {
        return this.isPreload;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCurrStep() {
        return this.currStep;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConfigPath() {
        return this.configPath;
    }

    public final ConfigTrace copy(DirConfig dirConfig, String configId, int configType, int configVersion, boolean isHardcode, boolean isPreload, int state, int currStep, String configPath, long underwork) {
        j.g(dirConfig, "dirConfig");
        j.g(configId, "configId");
        j.g(configPath, "configPath");
        return new ConfigTrace(dirConfig, configId, configType, configVersion, isHardcode, isPreload, state, currStep, configPath, underwork);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigTrace)) {
            return false;
        }
        ConfigTrace configTrace = (ConfigTrace) other;
        return j.b(this.dirConfig, configTrace.dirConfig) && j.b(this.configId, configTrace.configId) && this.configType == configTrace.configType && this.configVersion == configTrace.configVersion && this.isHardcode == configTrace.isHardcode && this.isPreload == configTrace.isPreload && this.state == configTrace.state && this.currStep == configTrace.currStep && j.b(this.configPath, configTrace.configPath) && this.underwork == configTrace.underwork;
    }

    public final String errorInfo(boolean isFailed) {
        if (!isFailed && ConfigTraceKt.isSuccess(this.state)) {
            return "配置加载成功，开始数据查询";
        }
        int i9 = this.currStep;
        if (i9 == -101) {
            return "配置项检查更新失败";
        }
        if (i9 == 0) {
            return ConfigTraceKt.isFailed(this.state) ? "配置项文件下载出错" : String.valueOf(this.currStep);
        }
        if (i9 == 1) {
            return ConfigTraceKt.isFailed(this.state) ? "配置项文件校验异常" : String.valueOf(this.currStep);
        }
        if (i9 == 2) {
            return ConfigTraceKt.isFailed(this.state) ? "配置项解压错误" : String.valueOf(this.currStep);
        }
        if (i9 == 3) {
            return ConfigTraceKt.isFailed(this.state) ? "配置项数据预读取错误" : String.valueOf(this.currStep);
        }
        if (i9 == 4) {
            return ConfigTraceKt.isFailed(this.state) ? "未匹配到正确的配置项" : String.valueOf(this.currStep);
        }
        switch (i9) {
            case Const.STEP_CONFIG_DELETE_EMERGENCE /* -8 */:
                return "配置项被删除停用";
            case Const.STEP_ZIP_DECOMPRESS_FAILED /* -7 */:
                return "插件Zip文件解压失败";
            case Const.STEP_MD5_VERIFY_FAILED /* -6 */:
                return "插件文件MD5校验失败";
            case Const.STEP_CONFIG_ALREADY_EXIST /* -5 */:
                return "最新配置项已存在";
            case Const.STEP_CONFIG_NO_NETWORK /* -4 */:
                return "网络不可用或者检查太频繁";
            case Const.STEP_CONFIG_EMERGENCE /* -3 */:
                return "配置项紧急停用";
            case -2:
                return "错误的配置项code或者产品id";
            default:
                return "发生未知错误";
        }
    }

    public final long getCHECKING_CONFIG_ID_TIMEOUT() {
        return this.CHECKING_CONFIG_ID_TIMEOUT;
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final String getConfigPath() {
        return this.configPath;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public final int getCurrStep() {
        return this.currStep;
    }

    public final DirConfig getDirConfig() {
        return this.dirConfig;
    }

    public final int getState() {
        return this.state;
    }

    public final int getUPDATE_CONFIG_ID_TIMES() {
        return this.UPDATE_CONFIG_ID_TIMES;
    }

    public final long getUnderwork() {
        return this.underwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iA = a.a(this.configVersion, a.a(this.configType, a.b(this.dirConfig.hashCode() * 31, 31, this.configId), 31), 31);
        boolean z10 = this.isHardcode;
        ?? r6 = z10;
        if (z10) {
            r6 = 1;
        }
        int i9 = (iA + r6) * 31;
        boolean z11 = this.isPreload;
        return Long.hashCode(this.underwork) + a.b(a.a(this.currStep, a.a(this.state, (i9 + (z11 ? 1 : z11)) * 31, 31), 31), 31, this.configPath);
    }

    public final boolean isException(int state) {
        int i9;
        return state >= 200 && ((i9 = this.currStep) == -8 || i9 == -3 || i9 == -1 || i9 == -11 || i9 == -12);
    }

    public final boolean isHardcode() {
        return this.isHardcode;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final boolean needPreload() {
        if ((!ConfigTraceKt.isExist(this.state) && this.state < 10) || (!ConfigTraceKt.isExist(this.state) && this.state > 200)) {
            return true;
        }
        if (ConfigTraceKt.isExist(this.state) || !ConfigTraceKt.isLoading(this.state) || this.underwork + this.CHECKING_CONFIG_ID_TIMEOUT >= System.currentTimeMillis()) {
            return false;
        }
        int i9 = this.updateTimeLimits + 1;
        this.updateTimeLimits = i9;
        return i9 < this.UPDATE_CONFIG_ID_TIMES;
    }

    public final void onError$com_heytap_nearx_tangramconfig(int step, Throwable e3) {
        Throwable illegalStateException;
        for (b bVar : n.K0(this.listeners)) {
            if (bVar instanceof OnErrorSubscriber) {
                OnErrorSubscriber onErrorSubscriber = (OnErrorSubscriber) bVar;
                if (e3 == null) {
                    StringBuilder sbR = e.r(step, "config load Error: ", " -> ");
                    sbR.append(errorInfo(true));
                    illegalStateException = new IllegalStateException(sbR.toString());
                } else {
                    illegalStateException = e3;
                }
                onErrorSubscriber.onError(illegalStateException);
            }
        }
    }

    public final void registerObserver(b action) {
        j.g(action, "action");
        synchronized (this.listeners) {
            if (!this.listeners.contains(action)) {
                this.listeners.add(action);
            }
        }
    }

    public final void setConfigPath(String str) {
        j.g(str, "<set-?>");
        this.configPath = str;
    }

    public final void setConfigType(int i9) {
        this.configType = i9;
    }

    public final void setConfigVersion(int i9) {
        this.configVersion = i9;
    }

    public final void setCurrStep(int i9) {
        this.currStep = i9;
    }

    public final void setHardcode(boolean z10) {
        this.isHardcode = z10;
    }

    public final void setPreload(boolean z10) {
        this.isPreload = z10;
    }

    public final void setState(int i9) {
        this.state = i9;
    }

    public final void setUnderwork(long j2) {
        this.underwork = j2;
    }

    public String toString() {
        return "ConfigTrace(dirConfig=" + this.dirConfig + ", configId=" + this.configId + ", configType=" + this.configType + ", configVersion=" + this.configVersion + ", isHardcode=" + this.isHardcode + ", isPreload=" + this.isPreload + ", state=" + this.state + ", currStep=" + this.currStep + ", configPath=" + this.configPath + ", underwork=" + this.underwork + ')';
    }

    public final boolean unregisterObserver(b action) {
        boolean zRemove;
        j.g(action, "action");
        synchronized (this.listeners) {
            zRemove = this.listeners.remove(action);
        }
        return zRemove;
    }

    public /* synthetic */ ConfigTrace(DirConfig dirConfig, String str, int i9, int i10, boolean z10, boolean z11, int i11, int i12, String str2, long j2, int i13, f fVar) {
        this(dirConfig, str, (i13 & 4) != 0 ? 0 : i9, (i13 & 8) != 0 ? 0 : i10, (i13 & 16) != 0 ? false : z10, (i13 & 32) != 0 ? false : z11, (i13 & 64) != 0 ? 0 : i11, (i13 & 128) != 0 ? 0 : i12, (i13 & 256) != 0 ? "" : str2, (i13 & 512) != 0 ? System.currentTimeMillis() : j2);
    }
}
