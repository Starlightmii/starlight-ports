package com.heytap.nearx.tangramconfig.datasource;

import android.content.Context;
import android.text.TextUtils;
import androidx.view.e;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.baselib.utils.SecurityUtils;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.api.IConfigStateListener;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.BatchCheckUpdateConfigResponse;
import com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.task.ContentHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.NetSourceDownCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.SourceDownRet;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import com.heytap.nearx.tangramconfig.env.InnerEnv;
import com.heytap.nearx.tangramconfig.impl.InnerConfigUpdateListener;
import com.heytap.nearx.tangramconfig.kit.DataCallback;
import com.heytap.nearx.tangramconfig.kit.KitSdk;
import com.heytap.nearx.tangramconfig.kit.bean.ConfigIpcResponse;
import com.heytap.nearx.tangramconfig.net.ICloudHttpClient;
import com.heytap.nearx.tangramconfig.observable.Scheduler;
import com.heytap.nearx.tangramconfig.retry.IRetryPolicy;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.PrintUtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.p;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Okio__JvmOkioKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020$¢\u0006\u0004\b'\u0010(J9\u0010,\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0019¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020!*\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020!*\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010/J!\u00105\u001a\u00020$2\u0006\u00102\u001a\u0002012\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u001d\u00107\u001a\u00020\u001b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0002¢\u0006\u0004\b7\u00108J;\u00109\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u0010\u0018\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001bH\u0002¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0019H\u0002¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\f\u0010>\u001a\b\u0012\u0004\u0012\u00020A0\u0019H\u0002¢\u0006\u0004\bB\u0010@JC\u0010E\u001a\u00020\u001b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ'\u0010H\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010G\u001a\u00020=2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0019H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020$2\u0006\u0010N\u001a\u00020=H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020$2\u0006\u0010N\u001a\u00020=2\u0006\u0010Q\u001a\u00020!H\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010U\u001a\u00020$*\u00020\u00012\b\b\u0002\u0010T\u001a\u00020\u0010H\u0002¢\u0006\u0004\bU\u0010VJ%\u0010X\u001a\u00020\u001b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bX\u0010YJC\u0010[\u001a\u00020\u001b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010>\u001a\b\u0012\u0004\u0012\u00020A0\u00192\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020!H\u0002¢\u0006\u0004\b[\u0010\\J'\u0010]\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010G\u001a\u00020A2\u0006\u0010Z\u001a\u00020!H\u0002¢\u0006\u0004\b]\u0010^J%\u0010b\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010a\u001a\u0004\u0018\u00010`H\u0002¢\u0006\u0004\bb\u0010cJ%\u0010d\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010hR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010iR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010jR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010kR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010lR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010mR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010nR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00100o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00100u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020!0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010qR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0082\u0001"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/ConfigsUpdateLogic;", "", "Lcom/heytap/nearx/tangramconfig/datasource/CheckUpdateRequestV5;", "requestV3", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "stateListener", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "httpClient", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", AreaHostServiceKt.AREA_HOST, "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "iRetryPolicy", "", "signatureKey", "Lcom/heytap/nearx/tangramconfig/datasource/ILogic;", "iLogic", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/CheckUpdateRequestV5;Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;Lcom/heytap/nearx/tangramconfig/api/AreaHost;Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/datasource/ILogic;)V", "Landroid/content/Context;", "context", Fields.PRODUCT_ID, "", "keyOrigList", "", "sync", "syncConfig", "requestUpdateConfigs", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;ZZ)Z", "configId", "", "configType", BRPluginConfig.VERSION, "Lkotlin/n;", "callConfigItemLoaded", "(Ljava/lang/String;II)V", "clear", "()V", "keyList", "Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigItem;", "checkUpdateList", "syncRemoteKitConfigs", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "configVersion", "(Ljava/lang/String;)I", Fields.CONFIG_MAX_VERSION, "Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;", "checkupdateInfo", "Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;", "configVersionInfo", "updateProgress", "(Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "checkConfigList", "(Ljava/util/List;)Z", "doCheckUpdateV3", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "sdkCheckUpdate", "()Z", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "updateList", "cvtItemList2List", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/datasource/RemoteKitItem;", "cvtReItemList2List", "Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigResponse;", "responseV3", "loadAllUpdateSourceV3", "(Ljava/util/List;Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigResponse;)Z", Constants.MessagerConstants.CONFIG_KEY, "downloadConfigV3", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigResponse;)Z", "callOnItemUnavailable", "(Ljava/lang/String;Ljava/lang/Integer;)V", "callOnItemLoadingFailed", "(Ljava/util/List;)V", "updateConfigItem", "callOnItemExistsV3", "(Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;)V", "configCacheVersion", "callOnItemDeleteAndEmergenceV3", "(Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;I)V", "tag", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "willCheckList", "checkResponseConfigCodeV3", "(Ljava/util/List;Lcom/heytap/nearx/tangramconfig/bean/CheckUpdateConfigResponse;)Z", "productVersion", "loadAllKitSource", "(Ljava/util/List;Landroid/content/Context;Ljava/util/List;Ljava/lang/String;I)Z", "loadKitConfig", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/datasource/RemoteKitItem;I)Z", "filePath", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configData", "copyKitToLocal", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/bean/ConfigData;)Ljava/lang/String;", "checkAndCopyFile", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/datasource/CheckUpdateRequestV5;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/datasource/ILogic;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "loadingList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "", "lock", "[B", "Ljava/util/concurrent/CopyOnWriteArraySet;", "isCheckingModuleList", "Ljava/util/concurrent/CopyOnWriteArraySet;", "networkChangeCodes", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", "Lcom/heytap/nearx/tangramconfig/datasource/ConfigKeysList;", "configKeysMgr", "Lcom/heytap/nearx/tangramconfig/datasource/ConfigKeysList;", "", "checkModuleListTimeOut", "J", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConfigsUpdateLogic {
    private final AreaHost areaHost;
    private long checkModuleListTimeOut;
    private final ConfigKeysList configKeysMgr;
    private final TangramConfigCtrl controller;
    private final DirConfig dirConfig;
    private final ICloudHttpClient httpClient;
    private final ILogic iLogic;
    private final IRetryPolicy iRetryPolicy;
    private final CopyOnWriteArraySet<String> isCheckingModuleList;
    private final CopyOnWriteArrayList<String> loadingList;
    private final byte[] lock;
    private final Logger logger;
    private final CopyOnWriteArrayList<Integer> networkChangeCodes;
    private final CheckUpdateRequestV5 requestV3;
    private final String signatureKey;
    private final IConfigStateListener stateListener;

    public ConfigsUpdateLogic(CheckUpdateRequestV5 requestV3, DirConfig dirConfig, TangramConfigCtrl controller, IConfigStateListener stateListener, ICloudHttpClient httpClient, AreaHost areaHost, IRetryPolicy iRetryPolicy, String signatureKey, ILogic iLogic) {
        j.g(requestV3, "requestV3");
        j.g(dirConfig, "dirConfig");
        j.g(controller, "controller");
        j.g(stateListener, "stateListener");
        j.g(httpClient, "httpClient");
        j.g(areaHost, "areaHost");
        j.g(iRetryPolicy, "iRetryPolicy");
        j.g(signatureKey, "signatureKey");
        j.g(iLogic, "iLogic");
        this.requestV3 = requestV3;
        this.dirConfig = dirConfig;
        this.controller = controller;
        this.stateListener = stateListener;
        this.httpClient = httpClient;
        this.areaHost = areaHost;
        this.iRetryPolicy = iRetryPolicy;
        this.signatureKey = signatureKey;
        this.iLogic = iLogic;
        this.loadingList = new CopyOnWriteArrayList<>();
        this.lock = new byte[0];
        this.isCheckingModuleList = new CopyOnWriteArraySet<>();
        this.networkChangeCodes = new CopyOnWriteArrayList<>();
        this.logger = controller.getLogger();
        this.configKeysMgr = new ConfigKeysList(controller);
    }

    private final void callOnItemDeleteAndEmergenceV3(UpdateConfigItem updateConfigItem, int configCacheVersion) {
        String str = "后台已删除停用配置或者下发条件发生变更，配置项code [" + updateConfigItem.config_code + "]，配置项Version [" + configCacheVersion + "]，请检查对应配置项是否正确！！";
        Integer num = updateConfigItem.type;
        if (num == null) {
            IConfigStateListener iConfigStateListener = this.stateListener;
            String str2 = updateConfigItem.config_code;
            j.f(str2, "updateConfigItem.config_code");
            iConfigStateListener.onConfigLoadFailed(0, str2, -8, new IllegalArgumentException(str));
            return;
        }
        IConfigStateListener iConfigStateListener2 = this.stateListener;
        j.f(num, "updateConfigItem.type");
        int iIntValue = num.intValue();
        String str3 = updateConfigItem.config_code;
        j.f(str3, "updateConfigItem.config_code");
        iConfigStateListener2.onConfigLoadFailed(iIntValue, str3, -8, new IllegalArgumentException(str));
    }

    private final void callOnItemExistsV3(UpdateConfigItem updateConfigItem) {
        IConfigStateListener iConfigStateListener = this.stateListener;
        Integer num = updateConfigItem.type;
        j.f(num, "updateConfigItem.type");
        int iIntValue = num.intValue();
        String str = updateConfigItem.config_code;
        j.f(str, "updateConfigItem.config_code");
        iConfigStateListener.onConfigLoadFailed(iIntValue, str, -5, new IllegalArgumentException("配置项已存在。"));
    }

    private final void callOnItemLoadingFailed(List<CheckUpdateConfigItem> checkUpdateList) {
        this.iRetryPolicy.onCheckUpdateFailed(String.valueOf(System.currentTimeMillis()));
        for (CheckUpdateConfigItem checkUpdateConfigItem : checkUpdateList) {
            IConfigStateListener iConfigStateListener = this.stateListener;
            String str = checkUpdateConfigItem.config_code;
            j.d(str);
            iConfigStateListener.onConfigLoadFailed(0, str, Const.STEP_CHECK_UPDATE_FAILED, new IllegalStateException(e.p(new StringBuilder("配置项 ："), checkUpdateConfigItem.config_code, " 请求检查更新出错.....")));
        }
    }

    private final void callOnItemUnavailable(String configId, Integer configType) {
        String strU = dc.a.u("非法的产品id 或 配置项code [", configId, "]，请检查配置后台对应配置项是否正确！！");
        Logger.w$default(this.logger, "DataSource", strU, null, null, 12, null);
        IConfigStateListener iConfigStateListener = this.stateListener;
        int iIntValue = configType != null ? configType.intValue() : 0;
        j.d(configId);
        iConfigStateListener.onConfigLoadFailed(iIntValue, configId, -2, new IllegalArgumentException(strU));
    }

    private final String checkAndCopyFile(String filePath, String configId) {
        if (filePath != null) {
            try {
                BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(new File(filePath)));
                buffer.readShort();
                buffer.readShort();
                int i9 = buffer.readInt();
                short s3 = buffer.readShort();
                buffer.readByteArray(s3);
                int i10 = buffer.readInt();
                buffer.readByte();
                byte[] byteArray = buffer.readByteArray(((i9 - 2) - s3) - 5);
                byte[] byteArray2 = buffer.readByteArray();
                buffer.close();
                if (!SecurityUtils.ECDSA.INSTANCE.verify(byteArray2, byteArray, this.signatureKey)) {
                    return "";
                }
                String strFilePath$default = configId != null ? IFilePath.DefaultImpls.filePath$default(this.dirConfig, configId, i10, 0, "temp_config", 4, null) : null;
                BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(strFilePath$default)));
                buffer2.write(byteArray2);
                buffer2.flush();
                buffer2.close();
                new File(filePath).delete();
                return strFilePath$default;
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    private final boolean checkConfigList(List<String> keyList) {
        for (String str : keyList) {
            if (str != null && str.length() != 0 && DirConfig.configMaxVersion$default(this.dirConfig, str, 0, 2, null) == Integer.MIN_VALUE) {
                print$default(this, e.D("checkConfigList 本地没有的配置configcode : ", str), null, 1, null);
                return false;
            }
        }
        return true;
    }

    private final boolean checkResponseConfigCodeV3(List<CheckUpdateConfigItem> willCheckList, CheckUpdateConfigResponse responseV3) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        List<UpdateConfigItem> list = responseV3.item;
        if (list == null || list.isEmpty()) {
            return true;
        }
        List<UpdateConfigItem> list2 = responseV3.item;
        j.f(list2, "responseV3.item");
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(((UpdateConfigItem) it.next()).config_code);
        }
        for (CheckUpdateConfigItem checkUpdateConfigItem : willCheckList) {
            if (!copyOnWriteArrayList.contains(checkUpdateConfigItem.config_code)) {
                IConfigStateListener iConfigStateListener = this.stateListener;
                String str = checkUpdateConfigItem.config_code;
                j.d(str);
                iConfigStateListener.onConfigLoadFailed(0, str, -11, new IllegalStateException("response config_code:" + copyOnWriteArrayList + " no match request config_code:" + checkUpdateConfigItem.config_code + ", response data:" + responseV3.item));
                return false;
            }
        }
        return true;
    }

    private final int configMaxVersion(String str) {
        return DirConfig.configMaxVersion$default(this.dirConfig, str, 0, 2, null);
    }

    private final int configVersion(String str) {
        return DirConfig.configVersion$default(this.dirConfig, str, 0, 2, null);
    }

    private final String copyKitToLocal(String filePath, ConfigData configData) {
        DirConfig dirConfig = this.dirConfig;
        String configId = configData != null ? configData.getConfigId() : null;
        j.d(configId);
        Integer numValueOf = configData != null ? Integer.valueOf(configData.getConfigVersion()) : null;
        j.d(numValueOf);
        String strFilePath$default = IFilePath.DefaultImpls.filePath$default(dirConfig, configId, numValueOf.intValue(), 0, "temp_file", 4, null);
        print$default(this, e.D("copyKitToLocal ", filePath), null, 1, null);
        File file = new File(strFilePath$default);
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(new File(filePath)));
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(Okio__JvmOkioKt.sink$default(file, false, 1, null));
            try {
                bufferedSinkBuffer.writeAll(bufferedSourceBuffer);
                kotlin.io.b.a(bufferedSinkBuffer, null);
                kotlin.io.b.a(bufferedSourceBuffer, null);
                print$default(this, "copyKitToLocal " + file.getName(), null, 1, null);
                return strFilePath$default;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(bufferedSinkBuffer, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                kotlin.io.b.a(bufferedSourceBuffer, th3);
                throw th4;
            }
        }
    }

    private final List<String> cvtItemList2List(List<UpdateConfigItem> updateList) {
        if (updateList == null || updateList.isEmpty()) {
            return new ArrayList();
        }
        List<UpdateConfigItem> list = updateList;
        ArrayList arrayList = new ArrayList(p.u0(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((UpdateConfigItem) it.next()).config_code);
        }
        return arrayList;
    }

    private final List<String> cvtReItemList2List(List<RemoteKitItem> updateList) {
        String str;
        if (updateList == null || updateList.isEmpty()) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<RemoteKitItem> it = updateList.iterator();
            while (it.hasNext()) {
                UpdateConfigItem updateConfigItem = it.next().getUpdateConfigItem();
                if (updateConfigItem != null && (str = updateConfigItem.config_code) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    private final void doCheckUpdateV3(Context context, List<CheckUpdateConfigItem> checkUpdateList, String productId, List<String> keyList) {
        String singleProductConfigUpdateUrls;
        List<CheckUpdateConfigResponse> list;
        CheckUpdateConfigResponse checkUpdateConfigResponse;
        int iIntValue;
        try {
            print$default(this, "doCheckUpdateV3 will checking " + checkUpdateList, null, 1, null);
            print$default(this, "doCheckUpdateV3 will checking " + keyList, null, 1, null);
            if (this.controller.isNetworkAvailable()) {
                print$default(this, "doCheckUpdateV3 will checking under network is OK !", null, 1, null);
                print("will checking " + this.isCheckingModuleList, "RequestV3");
                synchronized (this.isCheckingModuleList) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : checkUpdateList) {
                            if (!this.isCheckingModuleList.contains(((CheckUpdateConfigItem) obj).config_code)) {
                                arrayList.add(obj);
                            }
                        }
                        boolean z10 = System.currentTimeMillis() - this.checkModuleListTimeOut <= 15000;
                        if (arrayList.isEmpty() && z10) {
                            print$default(this, "doCheckUpdateV3 没有配置需要更新,或者当前配置正在更新", null, 1, null);
                        } else {
                            this.checkModuleListTimeOut = System.currentTimeMillis();
                            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.isCheckingModuleList;
                            ArrayList arrayList2 = new ArrayList(p.u0(arrayList));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String str = ((CheckUpdateConfigItem) it.next()).config_code;
                                this.stateListener.onConfigVersionChecking(str.toString());
                                arrayList2.add(str);
                            }
                            copyOnWriteArraySet.addAll(arrayList2);
                            print("will checking " + arrayList, "RequestV3");
                            String configUpdateUrl = this.areaHost.getConfigUrl();
                            print("will url " + configUpdateUrl, "RequestV3");
                            if (o.a0(configUpdateUrl, "/v5/sdk/%scheckUpdate")) {
                                singleProductConfigUpdateUrls = InnerEnv.getSingleProductConfigUpdateUrls(configUpdateUrl, productId + '/');
                                j.f(singleProductConfigUpdateUrls, "getSingleProductConfigUp…UpdateUrl, \"$productId/\")");
                            } else {
                                String str2 = configUpdateUrl + "/v5/sdk/%scheckUpdate";
                                print("will add url " + str2, "RequestV3");
                                singleProductConfigUpdateUrls = InnerEnv.getSingleProductConfigUpdateUrls(str2, productId + '/');
                                j.f(singleProductConfigUpdateUrls, "getSingleProductConfigUp…UpdateUrl, \"$productId/\")");
                            }
                            print("++ will url : " + singleProductConfigUpdateUrls, "RequestV3");
                            BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponseRequestUpdateConfig = this.requestV3.requestUpdateConfig(context, singleProductConfigUpdateUrls, arrayList, this.dirConfig.dimen$com_heytap_nearx_tangramconfig());
                            synchronized (this.isCheckingModuleList) {
                                try {
                                    CopyOnWriteArraySet<String> copyOnWriteArraySet2 = this.isCheckingModuleList;
                                    ArrayList arrayList3 = new ArrayList(p.u0(arrayList));
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        arrayList3.add(((CheckUpdateConfigItem) it2.next()).config_code);
                                    }
                                    copyOnWriteArraySet2.removeAll(arrayList3);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (batchCheckUpdateConfigResponseRequestUpdateConfig == null) {
                                print("batchResponse is null , update exception : " + arrayList, "Request");
                                this.controller.updateProgress(100);
                            } else {
                                Integer num = batchCheckUpdateConfigResponseRequestUpdateConfig.error_code;
                                if (num != null && num.intValue() == 200 && (list = batchCheckUpdateConfigResponseRequestUpdateConfig.product) != null && list.size() > 0) {
                                    checkUpdateConfigResponse = batchCheckUpdateConfigResponseRequestUpdateConfig.product.get(0);
                                } else {
                                    Integer num2 = batchCheckUpdateConfigResponseRequestUpdateConfig.error_code;
                                    if (num2 != null && num2.intValue() == 200) {
                                        print("batchResponse local configs is newest, nothing configs " + arrayList + " need to update !", "Request");
                                        this.controller.getInnerConfigUpdateListener().onConfigUpdateAfter(new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
                                        updateProgress(new CheckupdateInfo(keyList, 100), new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
                                    } else {
                                        checkUpdateConfigResponse = null;
                                    }
                                }
                                if (checkUpdateConfigResponse == null) {
                                    print("responseV3 is null , can not update configs : " + arrayList, "Request");
                                    callOnItemLoadingFailed(arrayList);
                                    updateProgress(new CheckupdateInfo(keyList, 100), new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
                                } else {
                                    List<UpdateConfigItem> list2 = checkUpdateConfigResponse.item;
                                    if (list2 == null || list2.isEmpty()) {
                                        print("config update list is empty, need not to pull new configs", "Request");
                                        callOnItemLoadingFailed(arrayList);
                                        Integer num3 = checkUpdateConfigResponse.product_version;
                                        if (num3 != null && (iIntValue = num3.intValue()) > 0) {
                                            this.dirConfig.updateProductVersion$com_heytap_nearx_tangramconfig(iIntValue);
                                        }
                                        Integer num4 = checkUpdateConfigResponse.product_version;
                                        j.f(num4, "responseV3.product_version");
                                        int iIntValue2 = num4.intValue();
                                        List<UpdateConfigItem> list3 = checkUpdateConfigResponse.item;
                                        j.f(list3, "responseV3.item");
                                        updateProgress$default(this, new CheckupdateInfo(iIntValue2, productId, keyList, cvtItemList2List(list3), 100), null, 2, null);
                                    } else {
                                        Integer num5 = checkUpdateConfigResponse.product_version;
                                        if (num5 == null || num5.intValue() <= 0) {
                                            print("unavailable checkUpdate Request, maxVersion is 0", "Request");
                                            List<UpdateConfigItem> list4 = checkUpdateConfigResponse.item;
                                            if (list4 != null) {
                                                ArrayList<UpdateConfigItem> arrayList4 = new ArrayList();
                                                for (Object obj2 : list4) {
                                                    Integer num6 = ((UpdateConfigItem) obj2).version;
                                                    j.d(num6);
                                                    if (num6.intValue() <= 0) {
                                                        arrayList4.add(obj2);
                                                    }
                                                }
                                                for (UpdateConfigItem updateConfigItem : arrayList4) {
                                                    String str3 = updateConfigItem.config_code;
                                                    j.f(str3, "it.config_code");
                                                    callOnItemUnavailable(str3, updateConfigItem.type);
                                                }
                                            }
                                        } else {
                                            Integer num7 = checkUpdateConfigResponse.product_version;
                                            j.f(num7, "responseV3.product_version");
                                            int iIntValue3 = num7.intValue();
                                            List<UpdateConfigItem> list5 = checkUpdateConfigResponse.item;
                                            j.f(list5, "responseV3.item");
                                            updateProgress(new CheckupdateInfo(iIntValue3, productId, keyList, cvtItemList2List(list5), 4), new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
                                            List<UpdateConfigItem> list6 = checkUpdateConfigResponse.item;
                                            j.f(list6, "responseV3.item");
                                            if (loadAllUpdateSourceV3(keyList, context, list6, productId, checkUpdateConfigResponse)) {
                                                DirConfig dirConfig = this.dirConfig;
                                                Integer num8 = checkUpdateConfigResponse.product_version;
                                                j.f(num8, "responseV3.product_version");
                                                dirConfig.updateProductVersion$com_heytap_nearx_tangramconfig(num8.intValue());
                                                this.dirConfig.setNetWorkChangeState(-1);
                                                Integer num9 = checkUpdateConfigResponse.product_version;
                                                j.f(num9, "responseV3.product_version");
                                                int iIntValue4 = num9.intValue();
                                                List<UpdateConfigItem> list7 = checkUpdateConfigResponse.item;
                                                j.f(list7, "responseV3.item");
                                                updateProgress(new CheckupdateInfo(iIntValue4, productId, keyList, cvtItemList2List(list7), 100), new ConfigVersionInfo("updatefinish", -1, 0, 0, 0));
                                                this.iRetryPolicy.onRetrySuccess();
                                            } else {
                                                if (this.networkChangeCodes.contains(1)) {
                                                    this.dirConfig.setNetWorkChangeState(1);
                                                } else {
                                                    this.dirConfig.setNetWorkChangeState(0);
                                                }
                                                if (this.dirConfig.getNetworkChangeState() != 1 || !this.dirConfig.getNetworkChangeUpdateSwitch()) {
                                                    this.iRetryPolicy.onCheckUpdateFailed(String.valueOf(System.currentTimeMillis()));
                                                }
                                            }
                                            this.dirConfig.clearOtherConditionsConfig();
                                        }
                                    }
                                }
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            print$default(this, "business forbid network using !", null, 1, null);
            this.controller.updateProgress(100);
            print$default(this, "checkUpdateRequest end !", null, 1, null);
            this.controller.updateProgress(100);
            this.configKeysMgr.clearConfigKey(keyList);
        } catch (Throwable th3) {
            try {
                updateProgress(new CheckupdateInfo(keyList, 100), new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
                print("checkUpdateRequest failed exist exception !", "Request");
                ILogic iLogic = this.iLogic;
                String message = th3.getMessage();
                if (message == null) {
                    message = "";
                }
                iLogic.onUnexpectedException(message, th3);
            } finally {
                print$default(this, "checkUpdateRequest end !", null, 1, null);
                this.controller.updateProgress(100);
                this.configKeysMgr.clearConfigKey(keyList);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:126:0x0541  */
    /* JADX WARN: Code duplicated, block: B:127:0x0544  */
    /* JADX WARN: Code duplicated, block: B:130:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:139:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:141:0x060f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0612  */
    /* JADX WARN: Code duplicated, block: B:145:0x0648  */
    /* JADX WARN: Code duplicated, block: B:146:0x064b  */
    /* JADX WARN: Code duplicated, block: B:150:0x066d  */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigResponse] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r27v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigResponse] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r31v9 */
    /* JADX WARN: Type inference failed for: r40v0 */
    /* JADX WARN: Type inference failed for: r40v1 */
    /* JADX WARN: Type inference failed for: r40v3 */
    /* JADX WARN: Type inference failed for: r54v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r57v0, types: [com.heytap.nearx.tangramconfig.datasource.ConfigsUpdateLogic] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.lang.StringBuilder] */
    private final boolean downloadConfigV3(Context context, UpdateConfigItem config, CheckUpdateConfigResponse responseV3) {
        String str;
        Integer num;
        Object obj;
        ?? r40;
        String str2;
        ?? r13;
        Object obj2;
        ?? r10;
        String str3;
        String str4;
        TaskStat taskStat;
        String str5;
        ?? r6;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        String networkType;
        Integer num9;
        String str6;
        String str7;
        Object obj3;
        ?? r31;
        TaskStat taskStat2;
        ?? r11;
        ?? r32;
        ?? r14;
        DeviceInfo.Companion companion;
        SourceDownRet sourceDownRetExecute;
        Context context2;
        boolean z10;
        Integer num10;
        ?? r12 = responseV3;
        DeviceInfo.Companion companion2 = DeviceInfo.INSTANCE;
        String networkType2 = companion2.getNetworkType(context);
        TaskStat taskStatNewStat = this.iLogic.newStat(config);
        String str8 = ", 错误信息 ：message-> ";
        String str9 = "cloudConfig:[";
        String strO = e.o(new StringBuilder("Down["), config.config_code, ']');
        StringBuilder sb2 = new StringBuilder("检查网络状态: 当前为「");
        Integer num11 = config.download_under_wifi;
        String str10 = Const.EVENT_STAT;
        String str11 = Const.CATEGORY_STAT;
        ?? r15 = 1;
        print(e.o(sb2, (num11 != null && num11.intValue() == 1) ? "仅Wifi下载" : "有网络均可下载", (char) 12301), strO);
        Integer num12 = config.download_under_wifi;
        String str12 = "WIFI";
        String str13 = "的config_max_version:";
        String str14 = "].... 下载成功了, 更新configcode:";
        String str15 = "if (config.version > 0) …rsion else config.version";
        if (num12 == null) {
            str = strO;
        } else {
            str = strO;
            if (num12.intValue() == 1 && ((num = config.download_under_wifi) == null || num.intValue() != 1 || !j.b(networkType2, "WIFI"))) {
                this.networkChangeCodes.add((Integer) r15);
                taskStatNewStat.setTaskStep(-12);
                IConfigStateListener iConfigStateListener = this.stateListener;
                Integer num13 = config.type;
                j.d(num13);
                int iIntValue = num13.intValue();
                String str16 = config.config_code;
                j.d(str16);
                iConfigStateListener.onConfigLoadFailed(iIntValue, str16, taskStatNewStat.getTaskStep(), new IllegalStateException(e.p(e.v("当前设备网络类型 [", networkType2, "] 与下载配置项："), config.config_code, " 设置网络类型 [WIFI] 不匹配 ,请检查当前设置网络...")));
                InnerConfigUpdateListener innerConfigUpdateListener = this.controller.getInnerConfigUpdateListener();
                String str17 = config.config_code;
                j.f(str17, "config.config_code");
                Integer num14 = config.type;
                j.f(num14, "config.type");
                int iIntValue2 = num14.intValue();
                Integer num15 = config.version;
                j.f(num15, "config.version");
                int iIntValue3 = num15.intValue();
                Integer num16 = config.version;
                j.f(num16, "config.version");
                Integer num17 = num16.intValue() > 0 ? config.config_version : config.version;
                j.f(num17, "if (config.version > 0) …rsion else config.version");
                int iIntValue4 = num17.intValue();
                Integer num18 = r12.product_version;
                j.f(num18, "responseV3.product_version");
                innerConfigUpdateListener.onConfigUpdateFailed(new ConfigVersionInfo(str17, iIntValue2, iIntValue3, iIntValue4, num18.intValue(), e.p(e.v("当前设备网络类型 [", networkType2, "] 与下载配置项："), config.config_code, " 设置网络类型 [WIFI] 不匹配 ,请检查当前设置网络...")));
                return false;
            }
        }
        try {
            try {
                if (config.content == null) {
                    try {
                        taskStat2 = taskStatNewStat;
                        try {
                            r31 = r15;
                            obj3 = "WIFI";
                            str12 = "下载失败异常配置项：";
                            companion = companion2;
                            str8 = "responseV3.product_version";
                            str7 = str9;
                            r12 = str;
                            r15 = str8;
                            str6 = "].... 下载失败了,当前网络状态：";
                            str9 = "if (config.version > 0) …rsion else config.version";
                            obj2 = "UNKNOWN";
                            str15 = "config.version";
                            sourceDownRetExecute = new NetSourceDownCloudTask(this.dirConfig, this.httpClient, taskStat2, config, this.signatureKey, (int) this.iRetryPolicy.getRetryTime()).execute();
                            taskStat = taskStat2;
                        } catch (Throwable th) {
                            th = th;
                            str6 = "].... 下载失败了,当前网络状态：";
                            obj3 = "WIFI";
                            r31 = r15;
                            str12 = "下载失败异常配置项：";
                            r15 = str8;
                            str7 = str9;
                            obj2 = "UNKNOWN";
                            r12 = str;
                            str8 = "responseV3.product_version";
                            str9 = "if (config.version > 0) …rsion else config.version";
                            str15 = "config.version";
                            r11 = r12;
                            str4 = str8;
                            str2 = str9;
                            taskStat = taskStat2;
                            r14 = r15;
                            r32 = r31;
                            r40 = r32;
                            obj = obj3;
                            str5 = str7;
                            str3 = str6;
                            r6 = responseV3;
                            r10 = r11;
                            r13 = r14;
                            try {
                                taskStat.onException(th);
                                if (taskStat.isSuccess()) {
                                    ?? r16 = r10;
                                    String str18 = str4;
                                    StringBuilder sb3 = new StringBuilder(str5);
                                    String str19 = config.config_code;
                                    j.d(str19);
                                    sb3.append(str19);
                                    sb3.append(str14);
                                    sb3.append(config.config_code);
                                    sb3.append(str13);
                                    sb3.append(config.version);
                                    print(sb3.toString(), r16);
                                    DirConfig dirConfig = this.dirConfig;
                                    String str20 = config.config_code;
                                    j.f(str20, r2);
                                    num3 = config.version;
                                    j.f(num3, str15);
                                    if (num3.intValue() > 0) {
                                        num4 = config.config_version;
                                    } else {
                                        num4 = config.version;
                                    }
                                    j.f(num4, str2);
                                    dirConfig.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str20, num4.intValue());
                                    InnerConfigUpdateListener innerConfigUpdateListener2 = this.controller.getInnerConfigUpdateListener();
                                    String str21 = config.config_code;
                                    j.f(str21, r2);
                                    Integer num19 = config.type;
                                    j.f(num19, "config.type");
                                    int iIntValue5 = num19.intValue();
                                    Integer num20 = config.version;
                                    j.f(num20, str15);
                                    int iIntValue6 = num20.intValue();
                                    num5 = config.version;
                                    j.f(num5, str15);
                                    if (num5.intValue() > 0) {
                                        num6 = config.config_version;
                                    } else {
                                        num6 = config.version;
                                    }
                                    j.f(num6, str2);
                                    int iIntValue7 = num6.intValue();
                                    Integer num21 = r6.product_version;
                                    j.f(num21, str18);
                                    innerConfigUpdateListener2.onConfigUpdateAfter(new ConfigVersionInfo(str21, iIntValue5, iIntValue6, iIntValue7, num21.intValue()));
                                } else {
                                    IConfigStateListener iConfigStateListener2 = this.stateListener;
                                    ?? r27 = r10;
                                    Integer num22 = config.type;
                                    j.d(num22);
                                    int iIntValue8 = num22.intValue();
                                    String str22 = str3;
                                    String str23 = config.config_code;
                                    j.d(str23);
                                    String str24 = str5;
                                    int taskStep = taskStat.getTaskStep();
                                    String str25 = str4;
                                    ?? sb4 = new StringBuilder(str12);
                                    String str26 = str12;
                                    sb4.append(config.config_code);
                                    sb4.append(r13);
                                    sb4.append(taskStat.getErrorMessage());
                                    iConfigStateListener2.onConfigLoadFailed(iIntValue8, str23, taskStep, new IllegalStateException(sb4.toString()));
                                    InnerConfigUpdateListener innerConfigUpdateListener3 = this.controller.getInnerConfigUpdateListener();
                                    String str27 = config.config_code;
                                    j.f(str27, "config.config_code");
                                    Integer num23 = config.type;
                                    j.f(num23, "config.type");
                                    int iIntValue9 = num23.intValue();
                                    Integer num24 = config.version;
                                    j.f(num24, str15);
                                    int iIntValue10 = num24.intValue();
                                    num7 = config.version;
                                    j.f(num7, str15);
                                    if (num7.intValue() > 0) {
                                        num8 = config.config_version;
                                    } else {
                                        num8 = config.version;
                                    }
                                    j.f(num8, str2);
                                    int iIntValue11 = num8.intValue();
                                    Integer num25 = r6.product_version;
                                    j.f(num25, str25);
                                    innerConfigUpdateListener3.onConfigUpdateFailed(new ConfigVersionInfo(str27, iIntValue9, iIntValue10, iIntValue11, num25.intValue(), str26 + config.config_code + r13 + taskStat.getErrorMessage()));
                                    context = context;
                                    networkType = DeviceInfo.INSTANCE.getNetworkType(context);
                                    StringBuilder sb5 = new StringBuilder(str24);
                                    String str28 = config.config_code;
                                    j.d(str28);
                                    sb5.append(str28);
                                    sb5.append(str22);
                                    sb5.append(networkType);
                                    print(sb5.toString(), r27);
                                    if (j.b(networkType, obj2)) {
                                        this.networkChangeCodes.add(0);
                                    }
                                    if (j.b(networkType, obj) && (num9 = config.download_under_wifi) != null && num9.intValue() == 1) {
                                        this.networkChangeCodes.add((Integer) r40);
                                    }
                                }
                                if (taskStat.toMap(context) != null) {
                                    return false;
                                }
                                ILogic iLogic = this.iLogic;
                                String str29 = str10;
                                String str30 = str11;
                                return false;
                            } finally {
                                Object obj4 = obj2;
                                String str31 = str10;
                                String str32 = str11;
                                String str33 = str13;
                                String str34 = str14;
                                ?? r54 = r40;
                                Object obj5 = obj;
                                String str35 = str12;
                                ?? r17 = r10;
                                String str36 = str4;
                                if (taskStat.isSuccess()) {
                                    StringBuilder sb6 = new StringBuilder(str5);
                                    String str37 = config.config_code;
                                    j.d(str37);
                                    sb6.append(str37);
                                    sb6.append(str34);
                                    sb6.append(config.config_code);
                                    sb6.append(str33);
                                    sb6.append(config.version);
                                    print(sb6.toString(), r17);
                                    DirConfig dirConfig2 = this.dirConfig;
                                    String str38 = config.config_code;
                                    j.f(str38, r2);
                                    Integer num26 = config.version;
                                    j.f(num26, str15);
                                    Integer num27 = num26.intValue() > 0 ? config.config_version : config.version;
                                    j.f(num27, str2);
                                    dirConfig2.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str38, num27.intValue());
                                    InnerConfigUpdateListener innerConfigUpdateListener4 = this.controller.getInnerConfigUpdateListener();
                                    String str39 = config.config_code;
                                    j.f(str39, r2);
                                    Integer num28 = config.type;
                                    j.f(num28, "config.type");
                                    int iIntValue12 = num28.intValue();
                                    Integer num29 = config.version;
                                    j.f(num29, str15);
                                    int iIntValue13 = num29.intValue();
                                    Integer num30 = config.version;
                                    j.f(num30, str15);
                                    Integer num31 = num30.intValue() > 0 ? config.config_version : config.version;
                                    j.f(num31, str2);
                                    int iIntValue14 = num31.intValue();
                                    Integer num32 = r6.product_version;
                                    j.f(num32, str36);
                                    innerConfigUpdateListener4.onConfigUpdateAfter(new ConfigVersionInfo(str39, iIntValue12, iIntValue13, iIntValue14, num32.intValue()));
                                } else {
                                    IConfigStateListener iConfigStateListener3 = this.stateListener;
                                    Integer num33 = config.type;
                                    j.d(num33);
                                    int iIntValue15 = num33.intValue();
                                    String str40 = str3;
                                    String str41 = config.config_code;
                                    j.d(str41);
                                    String str42 = str5;
                                    iConfigStateListener3.onConfigLoadFailed(iIntValue15, str41, taskStat.getTaskStep(), new IllegalStateException(str35 + config.config_code + r13 + taskStat.getErrorMessage()));
                                    InnerConfigUpdateListener innerConfigUpdateListener5 = this.controller.getInnerConfigUpdateListener();
                                    String str43 = config.config_code;
                                    j.f(str43, r2);
                                    Integer num34 = config.type;
                                    j.f(num34, "config.type");
                                    int iIntValue16 = num34.intValue();
                                    Integer num35 = config.version;
                                    j.f(num35, str15);
                                    int iIntValue17 = num35.intValue();
                                    Integer num36 = config.version;
                                    j.f(num36, str15);
                                    Integer num37 = num36.intValue() > 0 ? config.config_version : config.version;
                                    j.f(num37, str2);
                                    int iIntValue18 = num37.intValue();
                                    Integer num38 = r6.product_version;
                                    j.f(num38, str36);
                                    innerConfigUpdateListener5.onConfigUpdateFailed(new ConfigVersionInfo(str43, iIntValue16, iIntValue17, iIntValue18, num38.intValue(), str35 + config.config_code + r13 + taskStat.getErrorMessage()));
                                    context = context;
                                    String networkType3 = DeviceInfo.INSTANCE.getNetworkType(context);
                                    StringBuilder sb7 = new StringBuilder(str42);
                                    String str44 = config.config_code;
                                    j.d(str44);
                                    sb7.append(str44);
                                    sb7.append(str40);
                                    sb7.append(networkType3);
                                    print(sb7.toString(), r17);
                                    if (j.b(networkType3, obj4)) {
                                        this.networkChangeCodes.add(0);
                                    }
                                    if (j.b(networkType3, obj5) && (num2 = config.download_under_wifi) != null && num2.intValue() == 1) {
                                        this.networkChangeCodes.add((Integer) r54);
                                    }
                                }
                                Map<String, String> map = taskStat.toMap(context);
                                if (map != null) {
                                    this.iLogic.recordCustomEvent(context, str32, str31, map);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        taskStat2 = taskStatNewStat;
                    }
                } else {
                    taskStat2 = taskStatNewStat;
                    str6 = "].... 下载失败了,当前网络状态：";
                    obj3 = "WIFI";
                    ?? r33 = r15;
                    str12 = "下载失败异常配置项：";
                    String str45 = str8;
                    str7 = str9;
                    obj2 = "UNKNOWN";
                    String str46 = str;
                    str8 = "responseV3.product_version";
                    str9 = "if (config.version > 0) …rsion else config.version";
                    companion = companion2;
                    str15 = "config.version";
                    taskStat = taskStat2;
                    try {
                        sourceDownRetExecute = new ContentHandleCloudTask(this.dirConfig, taskStat, config, this.signatureKey).execute();
                        r12 = str46;
                        r15 = str45;
                        r31 = r33;
                    } catch (Throwable th3) {
                        th = th3;
                        r11 = str46;
                        str4 = str8;
                        str2 = str9;
                        r14 = str45;
                        r32 = r33;
                        r40 = r32;
                        obj = obj3;
                        str5 = str7;
                        str3 = str6;
                        r6 = responseV3;
                        r10 = r11;
                        r13 = r14;
                        taskStat.onException(th);
                        if (taskStat.isSuccess()) {
                            IConfigStateListener iConfigStateListener4 = this.stateListener;
                            ?? r28 = r10;
                            Integer num210 = config.type;
                            j.d(num210);
                            int iIntValue19 = num210.intValue();
                            String str210 = str3;
                            String str211 = config.config_code;
                            j.d(str211);
                            String str212 = str5;
                            int taskStep2 = taskStat.getTaskStep();
                            String str213 = str4;
                            ?? sb8 = new StringBuilder(str12);
                            String str214 = str12;
                            sb8.append(config.config_code);
                            sb8.append(r13);
                            sb8.append(taskStat.getErrorMessage());
                            iConfigStateListener4.onConfigLoadFailed(iIntValue19, str211, taskStep2, new IllegalStateException(sb8.toString()));
                            InnerConfigUpdateListener innerConfigUpdateListener6 = this.controller.getInnerConfigUpdateListener();
                            String str215 = config.config_code;
                            j.f(str215, "config.config_code");
                            Integer num211 = config.type;
                            j.f(num211, "config.type");
                            int iIntValue20 = num211.intValue();
                            Integer num212 = config.version;
                            j.f(num212, str15);
                            int iIntValue110 = num212.intValue();
                            num7 = config.version;
                            j.f(num7, str15);
                            if (num7.intValue() > 0) {
                                num8 = config.config_version;
                            } else {
                                num8 = config.version;
                            }
                            j.f(num8, str2);
                            int iIntValue111 = num8.intValue();
                            Integer num213 = r6.product_version;
                            j.f(num213, str213);
                            innerConfigUpdateListener6.onConfigUpdateFailed(new ConfigVersionInfo(str215, iIntValue20, iIntValue110, iIntValue111, num213.intValue(), str214 + config.config_code + r13 + taskStat.getErrorMessage()));
                            context = context;
                            networkType = DeviceInfo.INSTANCE.getNetworkType(context);
                            StringBuilder sb9 = new StringBuilder(str212);
                            String str216 = config.config_code;
                            j.d(str216);
                            sb9.append(str216);
                            sb9.append(str210);
                            sb9.append(networkType);
                            print(sb9.toString(), r28);
                            if (j.b(networkType, obj2)) {
                                this.networkChangeCodes.add(0);
                            }
                            if (j.b(networkType, obj)) {
                                this.networkChangeCodes.add((Integer) r40);
                            }
                        } else {
                            ?? r18 = r10;
                            String str110 = str4;
                            StringBuilder sb10 = new StringBuilder(str5);
                            String str111 = config.config_code;
                            j.d(str111);
                            sb10.append(str111);
                            sb10.append(str14);
                            sb10.append(config.config_code);
                            sb10.append(str13);
                            sb10.append(config.version);
                            print(sb10.toString(), r18);
                            DirConfig dirConfig3 = this.dirConfig;
                            String str217 = config.config_code;
                            j.f(str217, r2);
                            num3 = config.version;
                            j.f(num3, str15);
                            if (num3.intValue() > 0) {
                                num4 = config.config_version;
                            } else {
                                num4 = config.version;
                            }
                            j.f(num4, str2);
                            dirConfig3.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str217, num4.intValue());
                            InnerConfigUpdateListener innerConfigUpdateListener7 = this.controller.getInnerConfigUpdateListener();
                            String str218 = config.config_code;
                            j.f(str218, r2);
                            Integer num110 = config.type;
                            j.f(num110, "config.type");
                            int iIntValue21 = num110.intValue();
                            Integer num214 = config.version;
                            j.f(num214, str15);
                            int iIntValue22 = num214.intValue();
                            num5 = config.version;
                            j.f(num5, str15);
                            if (num5.intValue() > 0) {
                                num6 = config.config_version;
                            } else {
                                num6 = config.version;
                            }
                            j.f(num6, str2);
                            int iIntValue23 = num6.intValue();
                            Integer num215 = r6.product_version;
                            j.f(num215, str110);
                            innerConfigUpdateListener7.onConfigUpdateAfter(new ConfigVersionInfo(str218, iIntValue21, iIntValue22, iIntValue23, num215.intValue()));
                        }
                        if (taskStat.toMap(context) != null) {
                            return false;
                        }
                        ILogic iLogic2 = this.iLogic;
                        String str219 = str10;
                        String str310 = str11;
                        return false;
                    }
                }
                if (sourceDownRetExecute.isDataValid()) {
                    StringBuilder sb11 = new StringBuilder("配置项 [");
                    ConfigData updateConfig = sourceDownRetExecute.getUpdateConfig();
                    sb11.append(updateConfig != null ? updateConfig.getConfigId() : null);
                    sb11.append("]下载校验成功，文件目录为: ");
                    sb11.append(sourceDownRetExecute.getTempConfigFile());
                    print(sb11.toString(), r12);
                    Integer num39 = config.type;
                    if (num39 != null && num39.intValue() == 2) {
                        StringBuilder sb12 = new StringBuilder("解压配置项[");
                        ConfigData updateConfig2 = sourceDownRetExecute.getUpdateConfig();
                        sb12.append(updateConfig2 != null ? updateConfig2.getConfigId() : null);
                        sb12.append("] 并存放至文件目录");
                        print(sb12.toString(), r12);
                        new FileHandleCloudTask(this.dirConfig, sourceDownRetExecute, taskStat).execute();
                    } else if (num39 != null && num39.intValue() == 1) {
                        StringBuilder sb13 = new StringBuilder("解压配置项[");
                        ConfigData updateConfig3 = sourceDownRetExecute.getUpdateConfig();
                        sb13.append(updateConfig3 != null ? updateConfig3.getConfigId() : null);
                        sb13.append("] 并存放至 数据库");
                        print(sb13.toString(), r12);
                        new DatabaseHandleCloudTask(this.dirConfig, sourceDownRetExecute, taskStat).execute();
                    } else if (num39 != null && num39.intValue() == 3) {
                        StringBuilder sb14 = new StringBuilder("解压配置项[");
                        ConfigData updateConfig4 = sourceDownRetExecute.getUpdateConfig();
                        sb14.append(updateConfig4 != null ? updateConfig4.getConfigId() : null);
                        sb14.append("] 存放至插件包目录");
                        print(sb14.toString(), r12);
                        new PluginFileHandlerCloudTask(this.dirConfig, sourceDownRetExecute, taskStat).execute();
                    } else {
                        StringBuilder sb15 = new StringBuilder("未知的配置项");
                        ConfigData updateConfig5 = sourceDownRetExecute.getUpdateConfig();
                        sb15.append(updateConfig5 != null ? updateConfig5.getConfigId() : null);
                        sb15.append("]，解压失败");
                        print(sb15.toString(), r12);
                    }
                } else {
                    StringBuilder sb16 = new StringBuilder("配置项 [");
                    ConfigData updateConfig6 = sourceDownRetExecute.getUpdateConfig();
                    sb16.append(updateConfig6 != null ? updateConfig6.getConfigId() : null);
                    sb16.append("] 下载失败...");
                    print(sb16.toString(), r12);
                }
                if (taskStat.isSuccess()) {
                    context2 = context;
                    String str47 = str8;
                    String str48 = str9;
                    StringBuilder sb17 = new StringBuilder(str7);
                    String str49 = config.config_code;
                    j.d(str49);
                    sb17.append(str49);
                    sb17.append(str14);
                    sb17.append(config.config_code);
                    sb17.append(str13);
                    sb17.append(config.version);
                    print(sb17.toString(), r12);
                    DirConfig dirConfig4 = this.dirConfig;
                    String str50 = config.config_code;
                    j.f(str50, "config.config_code");
                    Integer num40 = config.version;
                    j.f(num40, str15);
                    Integer num41 = num40.intValue() > 0 ? config.config_version : config.version;
                    j.f(num41, str48);
                    dirConfig4.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str50, num41.intValue());
                    InnerConfigUpdateListener innerConfigUpdateListener8 = this.controller.getInnerConfigUpdateListener();
                    String str51 = config.config_code;
                    j.f(str51, "config.config_code");
                    Integer num42 = config.type;
                    j.f(num42, "config.type");
                    int iIntValue24 = num42.intValue();
                    Integer num43 = config.version;
                    j.f(num43, str15);
                    int iIntValue25 = num43.intValue();
                    Integer num44 = config.version;
                    j.f(num44, str15);
                    Integer num45 = num44.intValue() > 0 ? config.config_version : config.version;
                    j.f(num45, str48);
                    int iIntValue26 = num45.intValue();
                    Integer num46 = responseV3.product_version;
                    j.f(num46, str47);
                    innerConfigUpdateListener8.onConfigUpdateAfter(new ConfigVersionInfo(str51, iIntValue24, iIntValue25, iIntValue26, num46.intValue()));
                    z10 = true;
                } else {
                    IConfigStateListener iConfigStateListener5 = this.stateListener;
                    Integer num47 = config.type;
                    j.d(num47);
                    int iIntValue27 = num47.intValue();
                    String str52 = config.config_code;
                    j.d(str52);
                    iConfigStateListener5.onConfigLoadFailed(iIntValue27, str52, taskStat.getTaskStep(), new IllegalStateException(str12 + config.config_code + r15 + taskStat.getErrorMessage()));
                    InnerConfigUpdateListener innerConfigUpdateListener9 = this.controller.getInnerConfigUpdateListener();
                    String str53 = config.config_code;
                    j.f(str53, "config.config_code");
                    Integer num48 = config.type;
                    j.f(num48, "config.type");
                    int iIntValue28 = num48.intValue();
                    Integer num49 = config.version;
                    j.f(num49, str15);
                    int iIntValue29 = num49.intValue();
                    Integer num50 = config.version;
                    j.f(num50, str15);
                    Integer num51 = num50.intValue() > 0 ? config.config_version : config.version;
                    j.f(num51, str9);
                    int iIntValue30 = num51.intValue();
                    Integer num52 = responseV3.product_version;
                    j.f(num52, str8);
                    innerConfigUpdateListener9.onConfigUpdateFailed(new ConfigVersionInfo(str53, iIntValue28, iIntValue29, iIntValue30, num52.intValue(), str12 + config.config_code + r15 + taskStat.getErrorMessage()));
                    context2 = context;
                    String networkType4 = companion.getNetworkType(context2);
                    StringBuilder sb18 = new StringBuilder(str7);
                    String str54 = config.config_code;
                    j.d(str54);
                    sb18.append(str54);
                    sb18.append(str6);
                    sb18.append(networkType4);
                    print(sb18.toString(), r12);
                    if (j.b(networkType4, obj2)) {
                        this.networkChangeCodes.add(0);
                    }
                    if (j.b(networkType4, obj3) && (num10 = config.download_under_wifi) != null && num10.intValue() == 1) {
                        this.networkChangeCodes.add((Integer) r31);
                    }
                    z10 = false;
                }
                Map<String, String> map2 = taskStat.toMap(context2);
                if (map2 != null) {
                    this.iLogic.recordCustomEvent(context2, str11, str10, map2);
                }
                return z10;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            context = context;
            obj = "WIFI";
            r40 = r15;
            str2 = "if (config.version > 0) …rsion else config.version";
            str12 = "下载失败异常配置项：";
            r13 = str8;
            str10 = str10;
            str11 = str11;
            str13 = str13;
            str14 = str14;
            obj2 = "UNKNOWN";
            r10 = str;
            str15 = "config.version";
            str3 = "].... 下载失败了,当前网络状态：";
            str4 = "responseV3.product_version";
            taskStat = taskStatNewStat;
            str5 = str9;
            r6 = r12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:168:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x010e  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00cd, please report this as an issue */
    public final boolean loadAllKitSource(List<String> keyList, Context context, List<RemoteKitItem> updateList, String productId, int productVersion) {
        Integer num;
        Integer num2;
        UpdateConfigItem updateConfigItem;
        Integer num3;
        UpdateConfigItem updateConfigItem2;
        String str;
        UpdateConfigItem updateConfigItem3;
        UpdateConfigItem updateConfigItem4;
        Integer num4;
        int size = updateList.size();
        int i9 = 1;
        boolean zLoadKitConfig = true;
        int i10 = 0;
        for (RemoteKitItem remoteKitItem : updateList) {
            UpdateConfigItem updateConfigItem5 = remoteKitItem.getUpdateConfigItem();
            Integer num5 = updateConfigItem5 != null ? updateConfigItem5.version : null;
            int iIntValue = num5 == null ? 0 : num5.intValue();
            UpdateConfigItem updateConfigItem6 = remoteKitItem.getUpdateConfigItem();
            String str2 = updateConfigItem6 != null ? updateConfigItem6.config_code : null;
            j.d(str2);
            int iConfigVersion = configVersion(str2);
            StringBuilder sb2 = new StringBuilder("loadAllKitSource config code : ");
            UpdateConfigItem updateConfigItem7 = remoteKitItem.getUpdateConfigItem();
            sb2.append(updateConfigItem7 != null ? updateConfigItem7.config_code : null);
            print$default(this, sb2.toString(), null, i9, null);
            print$default(this, e.f(iConfigVersion, "loadAllKitSource local configCacheVersion : "), null, i9, null);
            StringBuilder sb3 = new StringBuilder("loadAllKitSource kit : ");
            UpdateConfigItem updateConfigItem8 = remoteKitItem.getUpdateConfigItem();
            sb3.append(updateConfigItem8 != null ? updateConfigItem8.config_version : null);
            print$default(this, sb3.toString(), null, i9, null);
            i10 += i9;
            int iIntValue2 = 3;
            if (iIntValue > 0) {
                if (iConfigVersion == iIntValue) {
                    UpdateConfigItem updateConfigItem9 = remoteKitItem.getUpdateConfigItem();
                    if ((updateConfigItem9 != null ? updateConfigItem9.content : null) == null) {
                        UpdateConfigItem updateConfigItem10 = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem10 != null) {
                            callOnItemExistsV3(updateConfigItem10);
                        }
                    } else if (iConfigVersion > iIntValue) {
                        updateConfigItem3 = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem3 == null) {
                            updateConfigItem4 = remoteKitItem.getUpdateConfigItem();
                            if (updateConfigItem4 != null) {
                                callOnItemExistsV3(updateConfigItem4);
                            }
                        } else {
                            updateConfigItem4 = remoteKitItem.getUpdateConfigItem();
                            if (updateConfigItem4 != null) {
                                callOnItemExistsV3(updateConfigItem4);
                            }
                        }
                    } else {
                        StringBuilder sb4 = new StringBuilder("Down[");
                        UpdateConfigItem updateConfigItem11 = remoteKitItem.getUpdateConfigItem();
                        j.d(updateConfigItem11);
                        print("start download ConfigItem: " + remoteKitItem, e.o(sb4, updateConfigItem11.config_code, ']'));
                        IConfigStateListener iConfigStateListener = this.stateListener;
                        updateConfigItem = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem != null) {
                            num3 = updateConfigItem.type;
                        } else {
                            num3 = null;
                        }
                        j.d(num3);
                        int iIntValue3 = num3.intValue();
                        updateConfigItem2 = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem2 != null) {
                            str = updateConfigItem2.config_code;
                        } else {
                            str = null;
                        }
                        j.d(str);
                        iConfigStateListener.onConfigNewVersion(iIntValue3, str, iIntValue);
                        synchronized (this.lock) {
                            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.loadingList;
                            UpdateConfigItem updateConfigItem12 = remoteKitItem.getUpdateConfigItem();
                            j.d(updateConfigItem12);
                            String str3 = updateConfigItem12.config_code;
                            j.d(str3);
                            copyOnWriteArrayList.add(str3);
                            zLoadKitConfig &= loadKitConfig(context, remoteKitItem, productVersion);
                        }
                    }
                } else if (iConfigVersion > iIntValue) {
                    updateConfigItem3 = remoteKitItem.getUpdateConfigItem();
                    if (updateConfigItem3 == null && (num4 = updateConfigItem3.type) != null && num4.intValue() == 3) {
                        UpdateConfigItem updateConfigItem13 = remoteKitItem.getUpdateConfigItem();
                        j.d(updateConfigItem13);
                        callOnItemDeleteAndEmergenceV3(updateConfigItem13, iConfigVersion);
                    } else {
                        updateConfigItem4 = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem4 != null) {
                            callOnItemExistsV3(updateConfigItem4);
                        }
                    }
                } else {
                    StringBuilder sb5 = new StringBuilder("Down[");
                    UpdateConfigItem updateConfigItem14 = remoteKitItem.getUpdateConfigItem();
                    j.d(updateConfigItem14);
                    print("start download ConfigItem: " + remoteKitItem, e.o(sb5, updateConfigItem14.config_code, ']'));
                    IConfigStateListener iConfigStateListener2 = this.stateListener;
                    updateConfigItem = remoteKitItem.getUpdateConfigItem();
                    if (updateConfigItem != null) {
                        num3 = updateConfigItem.type;
                    } else {
                        num3 = null;
                    }
                    j.d(num3);
                    int iIntValue4 = num3.intValue();
                    updateConfigItem2 = remoteKitItem.getUpdateConfigItem();
                    if (updateConfigItem2 != null) {
                        str = updateConfigItem2.config_code;
                    } else {
                        str = null;
                    }
                    j.d(str);
                    iConfigStateListener2.onConfigNewVersion(iIntValue4, str, iIntValue);
                    synchronized (this.lock) {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.loadingList;
                        UpdateConfigItem updateConfigItem15 = remoteKitItem.getUpdateConfigItem();
                        j.d(updateConfigItem15);
                        String str4 = updateConfigItem15.config_code;
                        j.d(str4);
                        copyOnWriteArrayList2.add(str4);
                    }
                    zLoadKitConfig &= loadKitConfig(context, remoteKitItem, productVersion);
                }
            } else if (iIntValue == -1) {
                UpdateConfigItem updateConfigItem16 = remoteKitItem.getUpdateConfigItem();
                if (updateConfigItem16 == null || (num = updateConfigItem16.type) == null || num.intValue() != 3) {
                    UpdateConfigItem updateConfigItem17 = remoteKitItem.getUpdateConfigItem();
                    String str5 = updateConfigItem17 != null ? updateConfigItem17.config_code : null;
                    j.d(str5);
                    UpdateConfigItem updateConfigItem18 = remoteKitItem.getUpdateConfigItem();
                    if ((updateConfigItem18 != null ? updateConfigItem18.type : null) != null) {
                        UpdateConfigItem updateConfigItem19 = remoteKitItem.getUpdateConfigItem();
                        Integer num6 = updateConfigItem19 != null ? updateConfigItem19.type : null;
                        j.d(num6);
                        iIntValue2 = num6.intValue();
                    } else if (new File(IFilePath.DefaultImpls.filePath$default(this.dirConfig, str5, configVersion(str5), 1, null, 8, null)).exists()) {
                        iIntValue2 = 1;
                    } else if (new File(IFilePath.DefaultImpls.filePath$default(this.dirConfig, str5, configVersion(str5), 2, null, 8, null)).exists()) {
                        iIntValue2 = 2;
                    }
                    File file = new File(IFilePath.DefaultImpls.filePath$default(this.dirConfig, str5, configVersion(str5), iIntValue2, null, 8, null));
                    if (file.exists()) {
                        this.dirConfig.clearConfig$com_heytap_nearx_tangramconfig(str5, iIntValue2, file);
                        print("start delete local ConfigItem: " + file, "Clean");
                        SourceDownRet sourceDownRet = remoteKitItem.getSourceDownRet();
                        j.d(sourceDownRet);
                        ConfigData updateConfig = sourceDownRet.getUpdateConfig();
                        if (updateConfig != null) {
                            IConfigStateListener iConfigStateListener3 = this.stateListener;
                            String path = file.getPath();
                            j.f(path, "path");
                            iConfigStateListener3.onConfigUpdated(updateConfig, path);
                        }
                    } else {
                        print("unavailable module was found ".concat(str5), "Clean");
                        UpdateConfigItem updateConfigItem20 = remoteKitItem.getUpdateConfigItem();
                        if (updateConfigItem20 != null) {
                            callOnItemDeleteAndEmergenceV3(updateConfigItem20, iIntValue);
                        }
                    }
                } else {
                    UpdateConfigItem updateConfigItem21 = remoteKitItem.getUpdateConfigItem();
                    j.d(updateConfigItem21);
                    callOnItemDeleteAndEmergenceV3(updateConfigItem21, iConfigVersion);
                }
            } else if (iIntValue == -2) {
                j.d(remoteKitItem.getUpdateConfigItem());
                UpdateConfigItem updateConfigItem22 = remoteKitItem.getUpdateConfigItem();
                j.d(updateConfigItem22);
                String str6 = updateConfigItem22.config_code;
                j.d(str6);
                callOnItemUnavailable(str6, 0);
            } else if (iIntValue == 0) {
                StringBuilder sb6 = new StringBuilder("后台已停用配置，配置项code [");
                UpdateConfigItem updateConfigItem23 = remoteKitItem.getUpdateConfigItem();
                j.d(updateConfigItem23);
                String str7 = updateConfigItem23.config_code;
                j.d(str7);
                sb6.append(str7);
                sb6.append("]，请检查对应配置项是否正确！！");
                String string = sb6.toString();
                Logger.w$default(this.logger, "DataSource", string, null, null, 12, null);
                j.d(remoteKitItem.getUpdateConfigItem());
                IConfigStateListener iConfigStateListener4 = this.stateListener;
                UpdateConfigItem updateConfigItem24 = remoteKitItem.getUpdateConfigItem();
                String str8 = updateConfigItem24 != null ? updateConfigItem24.config_code : null;
                j.d(str8);
                iConfigStateListener4.onConfigLoadFailed(0, str8, -3, new IllegalArgumentException(string));
            }
            boolean z10 = zLoadKitConfig;
            float f3 = (i10 / size) * 100;
            if (f3 < 5.0f) {
                f3 = 5.0f;
            }
            if (f3 >= 100.0f) {
                f3 = 99.0f;
            }
            try {
                String str9 = "start update progress percent : " + f3;
                StringBuilder sb7 = new StringBuilder();
                sb7.append("Down[");
                UpdateConfigItem updateConfigItem25 = remoteKitItem.getUpdateConfigItem();
                sb7.append(updateConfigItem25 != null ? updateConfigItem25.config_code : null);
                sb7.append(']');
                print(str9, sb7.toString());
                CheckupdateInfo checkupdateInfo = new CheckupdateInfo(productVersion, productId, keyList, cvtReItemList2List(updateList), (int) f3);
                UpdateConfigItem updateConfigItem26 = remoteKitItem.getUpdateConfigItem();
                String str10 = updateConfigItem26 != null ? updateConfigItem26.config_code : null;
                j.d(str10);
                UpdateConfigItem updateConfigItem27 = remoteKitItem.getUpdateConfigItem();
                j.d(updateConfigItem27 != null ? updateConfigItem27.type : null);
                UpdateConfigItem updateConfigItem28 = remoteKitItem.getUpdateConfigItem();
                Integer num7 = updateConfigItem28 != null ? updateConfigItem28.type : null;
                j.d(num7);
                int iIntValue5 = num7.intValue();
                UpdateConfigItem updateConfigItem29 = remoteKitItem.getUpdateConfigItem();
                Integer num8 = updateConfigItem29 != null ? updateConfigItem29.version : null;
                j.d(num8);
                int iIntValue6 = num8.intValue();
                UpdateConfigItem updateConfigItem30 = remoteKitItem.getUpdateConfigItem();
                Integer num9 = updateConfigItem30 != null ? updateConfigItem30.version : null;
                j.d(num9);
                if (num9.intValue() > 0) {
                    UpdateConfigItem updateConfigItem31 = remoteKitItem.getUpdateConfigItem();
                    num2 = updateConfigItem31 != null ? updateConfigItem31.config_version : null;
                    j.d(num2);
                } else {
                    UpdateConfigItem updateConfigItem32 = remoteKitItem.getUpdateConfigItem();
                    num2 = updateConfigItem32 != null ? updateConfigItem32.version : null;
                    j.d(num2);
                }
                updateProgress(checkupdateInfo, new ConfigVersionInfo(str10, iIntValue5, iIntValue6, num2.intValue(), productVersion));
            } catch (Throwable th) {
                String str11 = "start update progress throwable : " + th;
                StringBuilder sb8 = new StringBuilder("Down[");
                UpdateConfigItem updateConfigItem33 = remoteKitItem.getUpdateConfigItem();
                print(str11, e.o(sb8, updateConfigItem33 != null ? updateConfigItem33.config_code : null, ']'));
            }
            zLoadKitConfig = z10;
            i9 = 1;
        }
        if (zLoadKitConfig) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.controller.getDiscreteTimeManager().updateLastCheckUpdateTimeWithSP(productId + "-lastCheckUpdateTime", jCurrentTimeMillis);
        }
        return zLoadKitConfig;
    }

    private final boolean loadAllUpdateSourceV3(List<String> keyList, Context context, List<UpdateConfigItem> updateList, String productId, CheckUpdateConfigResponse responseV3) {
        int size = updateList.size();
        ArrayList<UpdateConfigItem> arrayList = new ArrayList();
        for (Object obj : updateList) {
            if (((UpdateConfigItem) obj).version != null) {
                arrayList.add(obj);
            }
        }
        int i9 = 1;
        boolean zDownloadConfigV3 = true;
        int i10 = 0;
        for (UpdateConfigItem updateConfigItem : arrayList) {
            try {
                Integer num = updateConfigItem.version;
                int iIntValue = num == null ? 0 : num.intValue();
                String str = updateConfigItem.config_code;
                j.f(str, "it.config_code");
                int iConfigVersion = configVersion(str);
                if (iIntValue <= 0) {
                    DirConfig dirConfig = this.dirConfig;
                    String str2 = updateConfigItem.config_code;
                    j.f(str2, "it.config_code");
                    Integer num2 = updateConfigItem.version;
                    j.f(num2, "it.version");
                    dirConfig.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str2, num2.intValue());
                    DirConfig dirConfig2 = this.dirConfig;
                    String str3 = updateConfigItem.config_code;
                    j.f(str3, "it.config_code");
                    Integer num3 = updateConfigItem.version;
                    j.f(num3, "it.version");
                    dirConfig2.updateConfigVersion$com_heytap_nearx_tangramconfig(str3, num3.intValue());
                }
                i10++;
                int iIntValue2 = 3;
                if (iIntValue > 0) {
                    if (iConfigVersion == iIntValue && updateConfigItem.content == null) {
                        callOnItemExistsV3(updateConfigItem);
                    } else if (iConfigVersion > iIntValue) {
                        Integer num4 = updateConfigItem.type;
                        if (num4 != null && num4.intValue() == 3) {
                            callOnItemDeleteAndEmergenceV3(updateConfigItem, iConfigVersion);
                        } else {
                            callOnItemExistsV3(updateConfigItem);
                        }
                    } else {
                        print("start download ConfigItem: " + PrintUtilsKt.printHostDesensitize$default(updateConfigItem, null, i9, null), e.o(new StringBuilder("Down["), updateConfigItem.config_code, ']'));
                        IConfigStateListener iConfigStateListener = this.stateListener;
                        Integer num5 = updateConfigItem.type;
                        j.f(num5, "it.type");
                        int iIntValue3 = num5.intValue();
                        String str4 = updateConfigItem.config_code;
                        j.f(str4, "it.config_code");
                        iConfigStateListener.onConfigNewVersion(iIntValue3, str4, iIntValue);
                        synchronized (this.lock) {
                            this.loadingList.add(updateConfigItem.config_code);
                        }
                        zDownloadConfigV3 &= downloadConfigV3(context, updateConfigItem, responseV3);
                    }
                } else if (iIntValue == -1) {
                    Integer num6 = updateConfigItem.type;
                    if (num6 != null && num6.intValue() == 3) {
                        callOnItemDeleteAndEmergenceV3(updateConfigItem, iConfigVersion);
                    } else {
                        String moduleId = updateConfigItem.config_code;
                        Integer num7 = updateConfigItem.type;
                        if (num7 == null) {
                            DirConfig dirConfig3 = this.dirConfig;
                            j.f(moduleId, "moduleId");
                            if (new File(IFilePath.DefaultImpls.filePath$default(dirConfig3, moduleId, configVersion(moduleId), 1, null, 8, null)).exists()) {
                                iIntValue2 = 1;
                            } else if (new File(IFilePath.DefaultImpls.filePath$default(this.dirConfig, moduleId, configVersion(moduleId), 2, null, 8, null)).exists()) {
                                iIntValue2 = 2;
                            }
                        } else {
                            j.f(num7, "it.type");
                            iIntValue2 = num7.intValue();
                        }
                        DirConfig dirConfig4 = this.dirConfig;
                        j.f(moduleId, "moduleId");
                        File file = new File(IFilePath.DefaultImpls.filePath$default(dirConfig4, moduleId, configVersion(moduleId), iIntValue2, null, 8, null));
                        if (file.exists()) {
                            this.dirConfig.clearConfig$com_heytap_nearx_tangramconfig(moduleId, iIntValue2, file);
                            print("start delete local ConfigItem: " + file, "Clean");
                            IConfigStateListener iConfigStateListener2 = this.stateListener;
                            String str5 = updateConfigItem.config_code;
                            j.f(str5, "it.config_code");
                            String path = file.getPath();
                            j.f(path, "path");
                            iConfigStateListener2.onConfigUpdated(iIntValue2, str5, iIntValue, path);
                        } else {
                            print("unavailable module was found ".concat(moduleId), "Clean");
                            callOnItemDeleteAndEmergenceV3(updateConfigItem, iIntValue);
                        }
                    }
                } else if (iIntValue == -2) {
                    String str6 = updateConfigItem.config_code;
                    j.f(str6, "it.config_code");
                    callOnItemUnavailable(str6, updateConfigItem.type);
                } else if (iIntValue == 0) {
                    String strP = e.p(new StringBuilder("后台已停用配置，配置项code ["), updateConfigItem.config_code, "]，请检查对应配置项是否正确！！");
                    Logger.w$default(this.logger, "DataSource", strP, null, null, 12, null);
                    IConfigStateListener iConfigStateListener3 = this.stateListener;
                    Integer num8 = updateConfigItem.type;
                    int iIntValue4 = num8 == null ? 0 : num8.intValue();
                    String str7 = updateConfigItem.config_code;
                    j.f(str7, "it.config_code");
                    iConfigStateListener3.onConfigLoadFailed(iIntValue4, str7, -3, new IllegalArgumentException(strP));
                }
                boolean z10 = zDownloadConfigV3;
                float f3 = (i10 / size) * 100;
                if (f3 < 5.0f) {
                    f3 = 5.0f;
                }
                if (f3 >= 100.0f) {
                    f3 = 99.0f;
                }
                try {
                    print("start update progress percent : " + f3, "Down[" + updateConfigItem.config_code + ']');
                    Integer num9 = responseV3.product_version;
                    j.f(num9, "responseV3.product_version");
                    int iIntValue5 = num9.intValue();
                    List<UpdateConfigItem> list = responseV3.item;
                    j.f(list, "responseV3.item");
                    CheckupdateInfo checkupdateInfo = new CheckupdateInfo(iIntValue5, productId, keyList, cvtItemList2List(list), (int) f3);
                    String str8 = updateConfigItem.config_code;
                    j.f(str8, "it.config_code");
                    Integer num10 = updateConfigItem.type;
                    if (num10 == null) {
                        num10 = 0;
                    }
                    j.f(num10, "if (it.type == null) Con…TYPE_UNKNOWN else it.type");
                    int iIntValue6 = num10.intValue();
                    Integer num11 = updateConfigItem.version;
                    j.f(num11, "it.version");
                    int iIntValue7 = num11.intValue();
                    Integer num12 = updateConfigItem.version;
                    j.f(num12, "it.version");
                    Integer num13 = num12.intValue() > 0 ? updateConfigItem.config_version : updateConfigItem.version;
                    j.f(num13, "if (it.version > 0) it.c…g_version else it.version");
                    int iIntValue8 = num13.intValue();
                    Integer num14 = responseV3.product_version;
                    j.f(num14, "responseV3.product_version");
                    updateProgress(checkupdateInfo, new ConfigVersionInfo(str8, iIntValue6, iIntValue7, iIntValue8, num14.intValue()));
                } catch (Throwable th) {
                    print("start update progress throwable : " + th, e.o(new StringBuilder("Down["), updateConfigItem.config_code, ']'));
                }
                zDownloadConfigV3 = z10;
            } catch (Throwable unused) {
            }
            i9 = 1;
        }
        if (zDownloadConfigV3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.controller.getDiscreteTimeManager().updateLastCheckUpdateTimeWithSP(productId + "-lastCheckUpdateTime", jCurrentTimeMillis);
        }
        return zDownloadConfigV3;
    }

    private final boolean loadKitConfig(Context context, RemoteKitItem config, int productVersion) {
        String str;
        Integer num;
        Integer num2;
        Map<String, String> map;
        Integer num3;
        Integer num4;
        String str2;
        boolean z10;
        Map<String, String> map2;
        Integer num5;
        Integer num6;
        ConfigData updateConfig;
        ConfigData updateConfig2;
        UpdateConfigItem updateConfigItem = config.getUpdateConfigItem();
        TaskStat taskStatNewStat = updateConfigItem != null ? this.iLogic.newStat(updateConfigItem) : null;
        StringBuilder sb2 = new StringBuilder("KitLoad[");
        UpdateConfigItem updateConfigItem2 = config.getUpdateConfigItem();
        String strO = e.o(sb2, updateConfigItem2 != null ? updateConfigItem2.config_code : null, ']');
        try {
            SourceDownRet sourceDownRet = config.getSourceDownRet();
            if (sourceDownRet != null) {
                str2 = "config.updateConfigItem!!.version";
                try {
                    StringBuilder sb3 = new StringBuilder("解压配置项00[");
                    ConfigData updateConfig3 = sourceDownRet.getUpdateConfig();
                    sb3.append(updateConfig3 != null ? updateConfig3.getConfigId() : null);
                    sb3.append("] 并存放至 数据库");
                    print(sb3.toString(), strO);
                } catch (Throwable th) {
                    th = th;
                    str = str2;
                    if (taskStatNewStat != null) {
                        try {
                            taskStatNewStat.onException(th);
                        } catch (Throwable th2) {
                            if (taskStatNewStat.isSuccess()) {
                                DirConfig dirConfig = this.dirConfig;
                                UpdateConfigItem updateConfigItem3 = config.getUpdateConfigItem();
                                j.d(updateConfigItem3);
                                String str3 = updateConfigItem3.config_code;
                                j.f(str3, "config.updateConfigItem!!.config_code");
                                UpdateConfigItem updateConfigItem4 = config.getUpdateConfigItem();
                                j.d(updateConfigItem4);
                                Integer num7 = updateConfigItem4.version;
                                j.f(num7, str);
                                if (num7.intValue() > 0) {
                                    UpdateConfigItem updateConfigItem5 = config.getUpdateConfigItem();
                                    j.d(updateConfigItem5);
                                    num = updateConfigItem5.config_version;
                                } else {
                                    UpdateConfigItem updateConfigItem6 = config.getUpdateConfigItem();
                                    j.d(updateConfigItem6);
                                    num = updateConfigItem6.version;
                                }
                                j.f(num, "if (config.updateConfigI…pdateConfigItem!!.version");
                                dirConfig.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str3, num.intValue());
                                InnerConfigUpdateListener innerConfigUpdateListener = this.controller.getInnerConfigUpdateListener();
                                UpdateConfigItem updateConfigItem7 = config.getUpdateConfigItem();
                                j.d(updateConfigItem7);
                                String str4 = updateConfigItem7.config_code;
                                j.f(str4, "config.updateConfigItem!!.config_code");
                                UpdateConfigItem updateConfigItem8 = config.getUpdateConfigItem();
                                j.d(updateConfigItem8);
                                Integer num8 = updateConfigItem8.type;
                                j.f(num8, r19);
                                int iIntValue = num8.intValue();
                                UpdateConfigItem updateConfigItem9 = config.getUpdateConfigItem();
                                j.d(updateConfigItem9);
                                Integer num9 = updateConfigItem9.version;
                                j.f(num9, str);
                                int iIntValue2 = num9.intValue();
                                UpdateConfigItem updateConfigItem10 = config.getUpdateConfigItem();
                                j.d(updateConfigItem10);
                                Integer num10 = updateConfigItem10.version;
                                j.f(num10, str);
                                if (num10.intValue() > 0) {
                                    UpdateConfigItem updateConfigItem11 = config.getUpdateConfigItem();
                                    j.d(updateConfigItem11);
                                    num2 = updateConfigItem11.config_version;
                                } else {
                                    UpdateConfigItem updateConfigItem12 = config.getUpdateConfigItem();
                                    j.d(updateConfigItem12);
                                    num2 = updateConfigItem12.version;
                                }
                                j.f(num2, "if (config.updateConfigI…pdateConfigItem!!.version");
                                innerConfigUpdateListener.onConfigUpdateAfter(new ConfigVersionInfo(str4, iIntValue, iIntValue2, num2.intValue(), productVersion));
                            } else {
                                IConfigStateListener iConfigStateListener = this.stateListener;
                                UpdateConfigItem updateConfigItem13 = config.getUpdateConfigItem();
                                Integer num11 = updateConfigItem13 != null ? updateConfigItem13.type : null;
                                j.d(num11);
                                int iIntValue3 = num11.intValue();
                                UpdateConfigItem updateConfigItem14 = config.getUpdateConfigItem();
                                String str5 = updateConfigItem14 != null ? updateConfigItem14.config_code : null;
                                j.d(str5);
                                int taskStep = taskStatNewStat.getTaskStep();
                                StringBuilder sb4 = new StringBuilder("下载失败异常配置项：");
                                UpdateConfigItem updateConfigItem15 = config.getUpdateConfigItem();
                                sb4.append(updateConfigItem15 != null ? updateConfigItem15.config_code : null);
                                sb4.append(", 错误信息 ：message-> ");
                                sb4.append(taskStatNewStat.getErrorMessage());
                                iConfigStateListener.onConfigLoadFailed(iIntValue3, str5, taskStep, new IllegalStateException(sb4.toString()));
                            }
                            Map<String, String> map3 = taskStatNewStat.toMap(context);
                            if (map3 == null) {
                                throw th2;
                            }
                            this.iLogic.recordCustomEvent(context, r17, r16, map3);
                            throw th2;
                        }
                    }
                    if (taskStatNewStat != null) {
                        if (taskStatNewStat.isSuccess()) {
                            DirConfig dirConfig2 = this.dirConfig;
                            UpdateConfigItem updateConfigItem16 = config.getUpdateConfigItem();
                            j.d(updateConfigItem16);
                            String str6 = updateConfigItem16.config_code;
                            j.f(str6, "config.updateConfigItem!!.config_code");
                            UpdateConfigItem updateConfigItem17 = config.getUpdateConfigItem();
                            j.d(updateConfigItem17);
                            Integer num12 = updateConfigItem17.version;
                            j.f(num12, str);
                            if (num12.intValue() > 0) {
                                UpdateConfigItem updateConfigItem18 = config.getUpdateConfigItem();
                                j.d(updateConfigItem18);
                                num3 = updateConfigItem18.config_version;
                            } else {
                                UpdateConfigItem updateConfigItem19 = config.getUpdateConfigItem();
                                j.d(updateConfigItem19);
                                num3 = updateConfigItem19.version;
                            }
                            j.f(num3, "if (config.updateConfigI…pdateConfigItem!!.version");
                            dirConfig2.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str6, num3.intValue());
                            InnerConfigUpdateListener innerConfigUpdateListener2 = this.controller.getInnerConfigUpdateListener();
                            UpdateConfigItem updateConfigItem20 = config.getUpdateConfigItem();
                            j.d(updateConfigItem20);
                            String str7 = updateConfigItem20.config_code;
                            j.f(str7, "config.updateConfigItem!!.config_code");
                            UpdateConfigItem updateConfigItem21 = config.getUpdateConfigItem();
                            j.d(updateConfigItem21);
                            Integer num13 = updateConfigItem21.type;
                            j.f(num13, "config.updateConfigItem!!.type");
                            int iIntValue4 = num13.intValue();
                            UpdateConfigItem updateConfigItem22 = config.getUpdateConfigItem();
                            j.d(updateConfigItem22);
                            Integer num14 = updateConfigItem22.version;
                            j.f(num14, str);
                            int iIntValue5 = num14.intValue();
                            UpdateConfigItem updateConfigItem23 = config.getUpdateConfigItem();
                            j.d(updateConfigItem23);
                            Integer num15 = updateConfigItem23.version;
                            j.f(num15, str);
                            if (num15.intValue() > 0) {
                                UpdateConfigItem updateConfigItem24 = config.getUpdateConfigItem();
                                j.d(updateConfigItem24);
                                num4 = updateConfigItem24.config_version;
                            } else {
                                UpdateConfigItem updateConfigItem25 = config.getUpdateConfigItem();
                                j.d(updateConfigItem25);
                                num4 = updateConfigItem25.version;
                            }
                            j.f(num4, "if (config.updateConfigI…pdateConfigItem!!.version");
                            innerConfigUpdateListener2.onConfigUpdateAfter(new ConfigVersionInfo(str7, iIntValue4, iIntValue5, num4.intValue(), productVersion));
                        } else {
                            IConfigStateListener iConfigStateListener2 = this.stateListener;
                            UpdateConfigItem updateConfigItem26 = config.getUpdateConfigItem();
                            Integer num16 = updateConfigItem26 != null ? updateConfigItem26.type : null;
                            j.d(num16);
                            int iIntValue6 = num16.intValue();
                            UpdateConfigItem updateConfigItem27 = config.getUpdateConfigItem();
                            String str8 = updateConfigItem27 != null ? updateConfigItem27.config_code : null;
                            j.d(str8);
                            int taskStep2 = taskStatNewStat.getTaskStep();
                            StringBuilder sb5 = new StringBuilder("下载失败异常配置项：");
                            UpdateConfigItem updateConfigItem28 = config.getUpdateConfigItem();
                            sb5.append(updateConfigItem28 != null ? updateConfigItem28.config_code : null);
                            sb5.append(", 错误信息 ：message-> ");
                            sb5.append(taskStatNewStat.getErrorMessage());
                            iConfigStateListener2.onConfigLoadFailed(iIntValue6, str8, taskStep2, new IllegalStateException(sb5.toString()));
                        }
                    }
                    if (taskStatNewStat != null && (map = taskStatNewStat.toMap(context)) != null) {
                        this.iLogic.recordCustomEvent(context, Const.CATEGORY_STAT, Const.EVENT_STAT, map);
                    }
                    return false;
                }
            } else {
                str2 = "config.updateConfigItem!!.version";
            }
            StringBuilder sb6 = new StringBuilder("解压配置项tempConfigFile : [");
            sb6.append(sourceDownRet != null ? sourceDownRet.getTempConfigFile() : null);
            sb6.append("] 并存放至 数据库");
            print(sb6.toString(), strO);
            print("配置项downloadRet :  [" + sourceDownRet + ']', strO);
            StringBuilder sb7 = new StringBuilder("配置项downloadRet kit文件路径:  [");
            sb7.append(sourceDownRet != null ? sourceDownRet.getTempConfigFile() : null);
            sb7.append(']');
            print(sb7.toString(), strO);
            if (TextUtils.isEmpty((sourceDownRet == null || (updateConfig2 = sourceDownRet.getUpdateConfig()) == null) ? null : updateConfig2.getContent())) {
                if (sourceDownRet != null) {
                    String tempConfigFile = sourceDownRet.getTempConfigFile();
                    ConfigData updateConfig4 = sourceDownRet.getUpdateConfig();
                    sourceDownRet.setTempConfigFile(checkAndCopyFile(tempConfigFile, updateConfig4 != null ? updateConfig4.getConfigId() : null));
                }
            } else if (sourceDownRet != null) {
                sourceDownRet.setTempConfigFile(copyKitToLocal(sourceDownRet.getTempConfigFile(), sourceDownRet.getUpdateConfig()));
            }
            String tempConfigFile2 = sourceDownRet != null ? sourceDownRet.getTempConfigFile() : null;
            if (tempConfigFile2 == null || tempConfigFile2.length() == 0) {
                StringBuilder sb8 = new StringBuilder("校验配置文件结果 :  [");
                sb8.append(sourceDownRet != null ? sourceDownRet.getTempConfigFile() : null);
                sb8.append("] 失败");
                print(sb8.toString(), strO);
            }
            if (sourceDownRet != null && sourceDownRet.isDataValid()) {
                StringBuilder sb9 = new StringBuilder("配置项 [");
                sb9.append((sourceDownRet == null || (updateConfig = sourceDownRet.getUpdateConfig()) == null) ? null : updateConfig.getConfigId());
                sb9.append("]下载校验成功，文件目录为: ");
                sb9.append(sourceDownRet.getTempConfigFile());
                print(sb9.toString(), strO);
                print("配置项downloadRet :  [" + sourceDownRet + ']', strO);
                UpdateConfigItem updateConfigItem29 = config.getUpdateConfigItem();
                Integer num17 = updateConfigItem29 != null ? updateConfigItem29.type : null;
                if (num17 != null && num17.intValue() == 2) {
                    StringBuilder sb10 = new StringBuilder("开始解压配置项[");
                    ConfigData updateConfig5 = sourceDownRet.getUpdateConfig();
                    sb10.append(updateConfig5 != null ? updateConfig5.getConfigId() : null);
                    sb10.append("] 并存放至文件目录");
                    print(sb10.toString(), strO);
                    new FileHandleCloudTask(this.dirConfig, sourceDownRet, taskStatNewStat).execute();
                } else if (num17 != null && num17.intValue() == 1) {
                    StringBuilder sb11 = new StringBuilder("开始解压配置项[");
                    ConfigData updateConfig6 = sourceDownRet.getUpdateConfig();
                    sb11.append(updateConfig6 != null ? updateConfig6.getConfigId() : null);
                    sb11.append("] 并存放至 数据库");
                    print(sb11.toString(), strO);
                    print("开始解压配置项tempConfigFile+[" + sourceDownRet.getTempConfigFile() + "] 并存放至 数据库", strO);
                    new DatabaseHandleCloudTask(this.dirConfig, sourceDownRet, taskStatNewStat).execute();
                } else if (num17 != null && num17.intValue() == 3) {
                    StringBuilder sb12 = new StringBuilder("开始解压配置项[");
                    ConfigData updateConfig7 = sourceDownRet.getUpdateConfig();
                    sb12.append(updateConfig7 != null ? updateConfig7.getConfigId() : null);
                    sb12.append("] 存放至插件包目录");
                    print(sb12.toString(), strO);
                    new PluginFileHandlerCloudTask(this.dirConfig, sourceDownRet, taskStatNewStat).execute();
                } else {
                    StringBuilder sb13 = new StringBuilder("未知的配置项");
                    ConfigData updateConfig8 = sourceDownRet.getUpdateConfig();
                    sb13.append(updateConfig8 != null ? updateConfig8.getConfigId() : null);
                    sb13.append("]，解压失败");
                    print(sb13.toString(), strO);
                }
            } else if (sourceDownRet != null) {
                StringBuilder sb14 = new StringBuilder("配置项 [");
                ConfigData updateConfig9 = sourceDownRet.getUpdateConfig();
                sb14.append(updateConfig9 != null ? updateConfig9.getConfigId() : null);
                sb14.append("] 下载失败...");
                print(sb14.toString(), strO);
            }
            if (taskStatNewStat == null) {
                z10 = true;
            } else if (taskStatNewStat.isSuccess()) {
                DirConfig dirConfig3 = this.dirConfig;
                UpdateConfigItem updateConfigItem30 = config.getUpdateConfigItem();
                j.d(updateConfigItem30);
                String str9 = updateConfigItem30.config_code;
                j.f(str9, "config.updateConfigItem!!.config_code");
                UpdateConfigItem updateConfigItem31 = config.getUpdateConfigItem();
                j.d(updateConfigItem31);
                Integer num18 = updateConfigItem31.version;
                String str10 = str2;
                j.f(num18, str10);
                if (num18.intValue() > 0) {
                    UpdateConfigItem updateConfigItem32 = config.getUpdateConfigItem();
                    j.d(updateConfigItem32);
                    num5 = updateConfigItem32.config_version;
                } else {
                    UpdateConfigItem updateConfigItem33 = config.getUpdateConfigItem();
                    j.d(updateConfigItem33);
                    num5 = updateConfigItem33.version;
                }
                j.f(num5, "if (config.updateConfigI…pdateConfigItem!!.version");
                dirConfig3.updateConfigMaxVersion$com_heytap_nearx_tangramconfig(str9, num5.intValue());
                InnerConfigUpdateListener innerConfigUpdateListener3 = this.controller.getInnerConfigUpdateListener();
                UpdateConfigItem updateConfigItem34 = config.getUpdateConfigItem();
                j.d(updateConfigItem34);
                String str11 = updateConfigItem34.config_code;
                j.f(str11, "config.updateConfigItem!!.config_code");
                UpdateConfigItem updateConfigItem35 = config.getUpdateConfigItem();
                j.d(updateConfigItem35);
                Integer num19 = updateConfigItem35.type;
                j.f(num19, "config.updateConfigItem!!.type");
                int iIntValue7 = num19.intValue();
                UpdateConfigItem updateConfigItem36 = config.getUpdateConfigItem();
                j.d(updateConfigItem36);
                Integer num20 = updateConfigItem36.version;
                j.f(num20, str10);
                int iIntValue8 = num20.intValue();
                UpdateConfigItem updateConfigItem37 = config.getUpdateConfigItem();
                j.d(updateConfigItem37);
                Integer num21 = updateConfigItem37.version;
                j.f(num21, str10);
                if (num21.intValue() > 0) {
                    UpdateConfigItem updateConfigItem38 = config.getUpdateConfigItem();
                    j.d(updateConfigItem38);
                    num6 = updateConfigItem38.config_version;
                } else {
                    UpdateConfigItem updateConfigItem39 = config.getUpdateConfigItem();
                    j.d(updateConfigItem39);
                    num6 = updateConfigItem39.version;
                }
                j.f(num6, "if (config.updateConfigI…pdateConfigItem!!.version");
                innerConfigUpdateListener3.onConfigUpdateAfter(new ConfigVersionInfo(str11, iIntValue7, iIntValue8, num6.intValue(), productVersion));
                z10 = true;
            } else {
                IConfigStateListener iConfigStateListener3 = this.stateListener;
                UpdateConfigItem updateConfigItem40 = config.getUpdateConfigItem();
                Integer num22 = updateConfigItem40 != null ? updateConfigItem40.type : null;
                j.d(num22);
                int iIntValue9 = num22.intValue();
                UpdateConfigItem updateConfigItem41 = config.getUpdateConfigItem();
                String str12 = updateConfigItem41 != null ? updateConfigItem41.config_code : null;
                j.d(str12);
                int taskStep3 = taskStatNewStat.getTaskStep();
                StringBuilder sb15 = new StringBuilder("下载失败异常配置项：");
                UpdateConfigItem updateConfigItem42 = config.getUpdateConfigItem();
                sb15.append(updateConfigItem42 != null ? updateConfigItem42.config_code : null);
                sb15.append(", 错误信息 ：message-> ");
                sb15.append(taskStatNewStat.getErrorMessage());
                iConfigStateListener3.onConfigLoadFailed(iIntValue9, str12, taskStep3, new IllegalStateException(sb15.toString()));
                z10 = false;
            }
            if (taskStatNewStat == null || (map2 = taskStatNewStat.toMap(context)) == null) {
                return z10;
            }
            this.iLogic.recordCustomEvent(context, Const.CATEGORY_STAT, Const.EVENT_STAT, map2);
            return z10;
        } catch (Throwable th3) {
            th = th3;
            str = "config.updateConfigItem!!.version";
        }
    }

    private final void print(Object obj, String str) {
        Logger.d$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(ConfigsUpdateLogic configsUpdateLogic, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "DataSource";
        }
        configsUpdateLogic.print(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void requestUpdateConfigs$lambda$2(List keyOrigList, ConfigsUpdateLogic this$0, Context context, String productId, boolean z10, boolean z11) {
        j.g(keyOrigList, "$keyOrigList");
        j.g(this$0, "this$0");
        j.g(context, "$context");
        j.g(productId, "$productId");
        try {
            List<String> extConfigs = this$0.controller.getExtConfigs();
            if (extConfigs != null && !extConfigs.isEmpty() && !keyOrigList.containsAll(this$0.controller.getExtConfigs())) {
                print$default(this$0, "requestUpdateConfigs will checking keyList  " + keyOrigList, null, 1, null);
                keyOrigList = n.F0(keyOrigList, this$0.controller.getExtConfigs());
                print$default(this$0, "requestUpdateConfigs will checking keyList  " + keyOrigList, null, 1, null);
            }
        } catch (Throwable unused) {
        }
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : keyOrigList) {
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.u0(arrayList));
        for (String str2 : arrayList) {
            CheckUpdateConfigItem.Builder builder = new CheckUpdateConfigItem.Builder();
            builder.config_code = str2;
            builder.config_version = Integer.valueOf(this$0.configMaxVersion(str2));
            builder.version = Integer.valueOf(this$0.configVersion(str2));
            arrayList2.add(builder.build());
        }
        String configUpdateUrl = this$0.areaHost.getConfigUrl();
        if (configUpdateUrl == null || configUpdateUrl.length() == 0) {
            this$0.stateListener.onNetStateChanged(DeviceInfo.INSTANCE.getNetworkType(context));
            this$0.callOnItemLoadingFailed(arrayList2);
            this$0.controller.updateProgress(100);
        } else {
            List<String> listFilterConfigKey = this$0.configKeysMgr.filterConfigKey(keyOrigList);
            List<String> list = listFilterConfigKey;
            if (list == null || list.isEmpty()) {
                this$0.controller.updateProgress(100);
                return;
            }
            print$default(this$0, "requestUpdateConfigs 去重后最终配置列表 " + listFilterConfigKey, null, 1, null);
            if (this$0.controller.getKitHelper().canUseKitMode()) {
                print$default(this$0, "requestUpdateConfigs 优先kit模式获取配置 ... ...", null, 1, null);
                print$default(this$0, "requestUpdateConfigs will checking configList  " + arrayList2, null, 1, null);
                print$default(this$0, "requestUpdateConfigs will checking productId  ".concat(productId), null, 1, null);
                print$default(this$0, "requestUpdateConfigs will checking keyList  " + listFilterConfigKey, null, 1, null);
                if (!this$0.sdkCheckUpdate() || this$0.checkConfigList(keyOrigList)) {
                    print$default(this$0, "requestUpdateConfigs kit模式本地都存在产品" + productId + "配置列表" + listFilterConfigKey + ",仅kit同步", null, 1, null);
                    this$0.syncRemoteKitConfigs(context, productId, listFilterConfigKey, arrayList2);
                } else {
                    print$default(this$0, "requestUpdateConfigs kit模式中检查业务需要的配置列表中本地无缓存 ... ...", null, 1, null);
                    this$0.doCheckUpdateV3(context, arrayList2, productId, keyOrigList);
                }
                if (z10) {
                    this$0.controller.getKitHelper().checkUpdate();
                }
            } else {
                print$default(this$0, "requestUpdateConfigs 优先SDK模式获取配置 " + z11 + "... ...", null, 1, null);
                if (z11) {
                    this$0.doCheckUpdateV3(context, arrayList2, productId, listFilterConfigKey);
                }
            }
        }
        this$0.controller.setTaskRunning$com_heytap_nearx_tangramconfig(new AtomicBoolean(false));
    }

    private final boolean sdkCheckUpdate() {
        boolean zIsForceKitMode = this.controller.getKitHelper().isForceKitMode();
        print$default(this, "isForceKitMode " + zIsForceKitMode, null, 1, null);
        return !zIsForceKitMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProgress(CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo) {
        if (this.controller.getInnerConfigUpdateListener() != null) {
            this.controller.getInnerConfigUpdateListener().onConfigUpdateProgress(checkupdateInfo, configVersionInfo);
        }
    }

    public static /* synthetic */ void updateProgress$default(ConfigsUpdateLogic configsUpdateLogic, CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            configVersionInfo = new ConfigVersionInfo(false, "");
        }
        configsUpdateLogic.updateProgress(checkupdateInfo, configVersionInfo);
    }

    public final void callConfigItemLoaded(String configId, int configType, int version) {
        j.g(configId, "configId");
        synchronized (this.lock) {
            if (this.loadingList.contains(configId)) {
                this.loadingList.remove(configId);
            }
        }
    }

    public final void clear() {
        this.loadingList.clear();
        this.isCheckingModuleList.clear();
    }

    public final boolean requestUpdateConfigs(final Context context, final String productId, final List<String> keyOrigList, final boolean sync, final boolean syncConfig) {
        j.g(context, "context");
        j.g(productId, "productId");
        j.g(keyOrigList, "keyOrigList");
        Scheduler.INSTANCE.executeIO(new Runnable() { // from class: com.heytap.nearx.tangramconfig.datasource.a
            @Override // java.lang.Runnable
            public final void run() {
                ConfigsUpdateLogic.requestUpdateConfigs$lambda$2(keyOrigList, this, context, productId, syncConfig, sync);
            }
        });
        return true;
    }

    public final void syncRemoteKitConfigs(final Context context, final String productId, final List<String> keyList, List<CheckUpdateConfigItem> checkUpdateList) {
        j.g(context, "context");
        j.g(productId, "productId");
        j.g(keyList, "keyList");
        j.g(checkUpdateList, "checkUpdateList");
        try {
            String strConvConditionToJson = this.controller.getKitHelper().convConditionToJson(keyList, productId);
            if (strConvConditionToJson != null) {
                KitSdk.INSTANCE.getConfigData(context, strConvConditionToJson, new DataCallback<ConfigIpcResponse>() { // from class: com.heytap.nearx.tangramconfig.datasource.ConfigsUpdateLogic$syncRemoteKitConfigs$1$1
                    @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
                    public void callback(ConfigIpcResponse result) {
                        List<RemoteKitItem> listConvKitItems;
                        Long productMaxVersion;
                        ConfigsUpdateLogic.print$default(this.this$0, "syncRemoteKitConfigs will checking keyList : " + keyList, null, 1, null);
                        ConfigsUpdateLogic.print$default(this.this$0, "syncRemoteKitConfigs will checking result : " + result, null, 1, null);
                        if (result != null) {
                            listConvKitItems = this.this$0.controller.getKitHelper().convKitItems(result, keyList);
                        } else {
                            listConvKitItems = null;
                        }
                        ConfigsUpdateLogic.print$default(this.this$0, "syncRemoteKitConfigs will checking itemList : " + listConvKitItems, null, 1, null);
                        if (listConvKitItems != null && keyList != null && !listConvKitItems.isEmpty()) {
                            ConfigsUpdateLogic.print$default(this.this$0, "syncRemoteKitConfigs 开始加载kit模式下的配置 : " + listConvKitItems, null, 1, null);
                            ConfigsUpdateLogic configsUpdateLogic = this.this$0;
                            List<String> list = keyList;
                            Context context2 = context;
                            String str = productId;
                            Long productMaxVersion2 = result != null ? result.getProductMaxVersion() : null;
                            j.d(productMaxVersion2);
                            if (configsUpdateLogic.loadAllKitSource(list, context2, listConvKitItems, str, (int) productMaxVersion2.longValue()) && (productMaxVersion = result.getProductMaxVersion()) != null) {
                                this.this$0.dirConfig.updateProductVersion$com_heytap_nearx_tangramconfig((int) productMaxVersion.longValue());
                            }
                        }
                        try {
                            ConfigsUpdateLogic configsUpdateLogic2 = this.this$0;
                            int iProductVersion = configsUpdateLogic2.dirConfig.productVersion();
                            String str2 = productId;
                            List<String> list2 = keyList;
                            configsUpdateLogic2.updateProgress(new CheckupdateInfo(iProductVersion, str2, list2, list2, 100), new ConfigVersionInfo("updatefinish", -1, 0, 0, 0));
                        } catch (Throwable unused) {
                        }
                        this.this$0.configKeysMgr.clearConfigKey(keyList);
                    }
                });
            }
            this.controller.getKitHelper().syncStrategyConfig();
        } catch (Throwable unused) {
            print$default(this, "syncRemoteKitConfigs 发起同步失败", null, 1, null);
        }
    }
}
