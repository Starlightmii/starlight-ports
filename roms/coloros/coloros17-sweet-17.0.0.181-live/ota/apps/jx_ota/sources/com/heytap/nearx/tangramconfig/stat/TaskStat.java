package com.heytap.nearx.tangramconfig.stat;

import android.content.Context;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.ExceptionHandler;
import com.heytap.nearx.tangramconfig.api.IConfigStateListener;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sf.a;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\bA\b\u0086\b\u0018\u0000 c2\u00020\u0001:\u0001cB©\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010-J\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010-J\u0010\u00100\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b2\u00101J\u0010\u00103\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b3\u0010-J\u0010\u00104\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b6\u0010-J\u0010\u00107\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b7\u00101J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010HÆ\u0003¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b>\u0010?J\u001e\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b@\u0010AJÆ\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bD\u0010-J\u0010\u0010E\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bE\u00101J\u001a\u0010G\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bG\u0010HR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010K\u001a\u0004\bL\u0010-R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bM\u0010-R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bN\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010O\u001a\u0004\bP\u00101R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010O\u001a\u0004\bQ\u00101R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010K\u001a\u0004\bR\u0010-R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010S\u001a\u0004\bT\u00105R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\bU\u0010-R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010O\u001a\u0004\bV\u00101\"\u0004\bW\u0010XR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\bZ\u00109R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010[\u001a\u0004\b\\\u0010;R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\b^\u0010=R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010_\u001a\u0004\b`\u0010?R%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010a\u001a\u0004\bb\u0010A¨\u0006d"}, d2 = {"Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "", "", "report", "", Fields.PRODUCT_ID, "packageName", "configId", "", "configType", BRPluginConfig.VERSION, "netType", "", "timeStamp", "clientVersion", "taskStep", "", "condition", "Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "exceptionHandler", "", "errorMessage", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "stateListener", "Lkotlin/Function1;", "Lkotlin/n;", "logAction", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;JLjava/lang/String;ILjava/util/Map;Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;Ljava/util/List;Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;Lsf/b;)V", "Landroid/content/Context;", "context", "toMap", "(Landroid/content/Context;)Ljava/util/Map;", "isSuccess", "()Z", "", "e", "onException", "(Ljava/lang/Throwable;)V", "step", "obj", "setStep", "(ILjava/lang/Object;)V", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()I", "component6", "component7", "component8", "()J", "component9", "component10", "component11", "()Ljava/util/Map;", "component12", "()Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "component13", "()Ljava/util/List;", "component14", "()Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "component15", "()Lsf/b;", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;JLjava/lang/String;ILjava/util/Map;Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;Ljava/util/List;Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;Lsf/b;)Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getReport", "Ljava/lang/String;", "getProductId", "getPackageName", "getConfigId", "I", "getConfigType", "getVersion", "getNetType", "J", "getTimeStamp", "getClientVersion", "getTaskStep", "setTaskStep", "(I)V", "Ljava/util/Map;", "getCondition", "Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "getExceptionHandler", "Ljava/util/List;", "getErrorMessage", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "getStateListener", "Lsf/b;", "getLogAction", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TaskStat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<SecureRandom> sampleRandom$delegate = LazyKt.lazy(new a() { // from class: com.heytap.nearx.tangramconfig.stat.TaskStat$Companion$sampleRandom$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final SecureRandom mo43invoke() {
            return new SecureRandom();
        }
    });
    private final String clientVersion;
    private final Map<String, String> condition;
    private final String configId;
    private final int configType;
    private final List<String> errorMessage;
    private final ExceptionHandler exceptionHandler;
    private final b logAction;
    private final String netType;
    private final String packageName;
    private final String productId;
    private final boolean report;
    private final IConfigStateListener stateListener;
    private int taskStep;
    private final long timeStamp;
    private final int version;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/stat/TaskStat$Companion;", "", "<init>", "()V", "", "sampleRatio", "", Fields.PRODUCT_ID, "configId", "configType", BRPluginConfig.VERSION, "packageName", "", "condition", "Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "exceptionHandler", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "stateListener", "Lkotlin/Function1;", "Lkotlin/n;", "logAction", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "newStat", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/util/Map;Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;Lsf/b;)Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Ljava/security/SecureRandom;", "sampleRandom$delegate", "Lkotlin/Lazy;", "getSampleRandom", "()Ljava/security/SecureRandom;", "sampleRandom", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final SecureRandom getSampleRandom() {
            return (SecureRandom) TaskStat.sampleRandom$delegate.getValue();
        }

        public final TaskStat newStat(int sampleRatio, String productId, String configId, int configType, int version, String packageName, Map<String, String> condition, ExceptionHandler exceptionHandler, IConfigStateListener stateListener, b logAction) {
            j.g(productId, "productId");
            j.g(configId, "configId");
            j.g(packageName, "packageName");
            j.g(condition, "condition");
            j.g(exceptionHandler, "exceptionHandler");
            j.g(stateListener, "stateListener");
            return new TaskStat(getSampleRandom().nextInt(100) + 1 <= sampleRatio, productId, packageName, configId, configType, version, "", System.currentTimeMillis(), "unspecified", 0, condition, exceptionHandler, new CopyOnWriteArrayList(), stateListener, logAction);
        }

        private Companion() {
        }
    }

    public TaskStat(boolean z10, String productId, String packageName, String configId, int i9, int i10, String netType, long j2, String clientVersion, int i11, Map<String, String> condition, ExceptionHandler exceptionHandler, List<String> errorMessage, IConfigStateListener stateListener, b bVar) {
        j.g(productId, "productId");
        j.g(packageName, "packageName");
        j.g(configId, "configId");
        j.g(netType, "netType");
        j.g(clientVersion, "clientVersion");
        j.g(condition, "condition");
        j.g(exceptionHandler, "exceptionHandler");
        j.g(errorMessage, "errorMessage");
        j.g(stateListener, "stateListener");
        this.report = z10;
        this.productId = productId;
        this.packageName = packageName;
        this.configId = configId;
        this.configType = i9;
        this.version = i10;
        this.netType = netType;
        this.timeStamp = j2;
        this.clientVersion = clientVersion;
        this.taskStep = i11;
        this.condition = condition;
        this.exceptionHandler = exceptionHandler;
        this.errorMessage = errorMessage;
        this.stateListener = stateListener;
        this.logAction = bVar;
    }

    public static /* synthetic */ void setStep$default(TaskStat taskStat, int i9, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        taskStat.setStep(i9, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getTaskStep() {
        return this.taskStep;
    }

    public final Map<String, String> component11() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ExceptionHandler getExceptionHandler() {
        return this.exceptionHandler;
    }

    public final List<String> component13() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final IConfigStateListener getStateListener() {
        return this.stateListener;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final b getLogAction() {
        return this.logAction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getConfigType() {
        return this.configType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNetType() {
        return this.netType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final TaskStat copy(boolean report, String productId, String packageName, String configId, int configType, int version, String netType, long timeStamp, String clientVersion, int taskStep, Map<String, String> condition, ExceptionHandler exceptionHandler, List<String> errorMessage, IConfigStateListener stateListener, b logAction) {
        j.g(productId, "productId");
        j.g(packageName, "packageName");
        j.g(configId, "configId");
        j.g(netType, "netType");
        j.g(clientVersion, "clientVersion");
        j.g(condition, "condition");
        j.g(exceptionHandler, "exceptionHandler");
        j.g(errorMessage, "errorMessage");
        j.g(stateListener, "stateListener");
        return new TaskStat(report, productId, packageName, configId, configType, version, netType, timeStamp, clientVersion, taskStep, condition, exceptionHandler, errorMessage, stateListener, logAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskStat)) {
            return false;
        }
        TaskStat taskStat = (TaskStat) other;
        return this.report == taskStat.report && j.b(this.productId, taskStat.productId) && j.b(this.packageName, taskStat.packageName) && j.b(this.configId, taskStat.configId) && this.configType == taskStat.configType && this.version == taskStat.version && j.b(this.netType, taskStat.netType) && this.timeStamp == taskStat.timeStamp && j.b(this.clientVersion, taskStat.clientVersion) && this.taskStep == taskStat.taskStep && j.b(this.condition, taskStat.condition) && j.b(this.exceptionHandler, taskStat.exceptionHandler) && j.b(this.errorMessage, taskStat.errorMessage) && j.b(this.stateListener, taskStat.stateListener) && j.b(this.logAction, taskStat.logAction);
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final Map<String, String> getCondition() {
        return this.condition;
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final List<String> getErrorMessage() {
        return this.errorMessage;
    }

    public final ExceptionHandler getExceptionHandler() {
        return this.exceptionHandler;
    }

    public final b getLogAction() {
        return this.logAction;
    }

    public final String getNetType() {
        return this.netType;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final boolean getReport() {
        return this.report;
    }

    public final IConfigStateListener getStateListener() {
        return this.stateListener;
    }

    public final int getTaskStep() {
        return this.taskStep;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getVersion() {
        return this.version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    public int hashCode() {
        boolean z10 = this.report;
        ?? r0 = z10;
        if (z10) {
            r0 = 1;
        }
        int iHashCode = (this.stateListener.hashCode() + ((this.errorMessage.hashCode() + ((this.exceptionHandler.hashCode() + ((this.condition.hashCode() + dc.a.a(this.taskStep, dc.a.b((Long.hashCode(this.timeStamp) + dc.a.b(dc.a.a(this.version, dc.a.a(this.configType, dc.a.b(dc.a.b(dc.a.b(r0 * 31, 31, this.productId), 31, this.packageName), 31, this.configId), 31), 31), 31, this.netType)) * 31, 31, this.clientVersion), 31)) * 31)) * 31)) * 31)) * 31;
        b bVar = this.logAction;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public final boolean isSuccess() {
        return this.taskStep >= 4;
    }

    public final void onException(Throwable e3) {
        j.g(e3, "e");
        String message = e3.getMessage();
        if (message == null) {
            message = e3.toString();
        }
        this.errorMessage.add(message);
        b bVar = this.logAction;
        if (bVar != null) {
            bVar.invoke(String.valueOf(e3));
        }
    }

    public final void setStep(int step, Object obj) {
        String string;
        this.taskStep = step;
        if (step < 4) {
            this.stateListener.onConfigLoading(this.configType, this.configId, step);
            return;
        }
        IConfigStateListener iConfigStateListener = this.stateListener;
        int i9 = this.configType;
        String str = this.configId;
        int i10 = this.version;
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        iConfigStateListener.onConfigUpdated(i9, str, i10, string);
    }

    public final void setTaskStep(int i9) {
        this.taskStep = i9;
    }

    public final Map<String, String> toMap(Context context) {
        j.g(context, "context");
        if (!this.report) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("package_name", this.packageName);
        concurrentHashMap.put(Fields.PRODUCT_ID, this.productId);
        concurrentHashMap.put("configId", this.configId);
        concurrentHashMap.put("configType", String.valueOf(this.configType));
        concurrentHashMap.put("configVersion", String.valueOf(this.version));
        concurrentHashMap.put("net_type", this.taskStep <= 0 ? DeviceInfo.INSTANCE.getNetworkType(context) : this.netType);
        concurrentHashMap.put("time_stamp", String.valueOf(this.timeStamp));
        concurrentHashMap.put("client_version", this.clientVersion);
        concurrentHashMap.put("cost_time", String.valueOf(System.currentTimeMillis() - this.timeStamp));
        concurrentHashMap.put("step", String.valueOf(this.taskStep));
        concurrentHashMap.put("is_success", String.valueOf(this.taskStep >= 4));
        concurrentHashMap.put(ProgressHelper.ERROR_MESSAGE, n.D0(this.errorMessage, Constants.DataMigration.SPLIT_TAG, null, null, null, 62));
        concurrentHashMap.putAll(this.condition);
        return concurrentHashMap;
    }

    public String toString() {
        return "TaskStat(report=" + this.report + ", productId=" + this.productId + ", packageName=" + this.packageName + ", configId=" + this.configId + ", configType=" + this.configType + ", version=" + this.version + ", netType=" + this.netType + ", timeStamp=" + this.timeStamp + ", clientVersion=" + this.clientVersion + ", taskStep=" + this.taskStep + ", condition=" + this.condition + ", exceptionHandler=" + this.exceptionHandler + ", errorMessage=" + this.errorMessage + ", stateListener=" + this.stateListener + ", logAction=" + this.logAction + ')';
    }

    public /* synthetic */ TaskStat(boolean z10, String str, String str2, String str3, int i9, int i10, String str4, long j2, String str5, int i11, Map map, ExceptionHandler exceptionHandler, List list, IConfigStateListener iConfigStateListener, b bVar, int i12, f fVar) {
        this((i12 & 1) != 0 ? false : z10, str, str2, str3, (i12 & 16) != 0 ? 1 : i9, (i12 & 32) != 0 ? 0 : i10, (i12 & 64) != 0 ? "" : str4, j2, str5, i11, map, exceptionHandler, list, iConfigStateListener, (i12 & 16384) != 0 ? null : bVar);
    }
}
