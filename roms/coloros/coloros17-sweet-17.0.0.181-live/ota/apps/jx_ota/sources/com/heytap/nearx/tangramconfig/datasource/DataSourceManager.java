package com.heytap.nearx.tangramconfig.datasource;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.common.Logger;
import com.heytap.env.TestEnv;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.IHardcodeSources;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.LocalSourceCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.LogicDispatcher;
import com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.SourceDownRet;
import com.heytap.nearx.tangramconfig.device.MatchConditions;
import com.heytap.nearx.tangramconfig.impl.CloudConfigStateListener;
import com.heytap.nearx.tangramconfig.net.ICloudHttpClient;
import com.heytap.nearx.tangramconfig.retry.DefaultRetryPolicy;
import com.heytap.nearx.tangramconfig.retry.IRetryPolicy;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 x2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001xBA\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b)\u0010&JY\u00101\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2$\u0010.\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0-\u0012\u0004\u0012\u00020\u001a0,H\u0000¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b1\u00102J)\u00107\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0006\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020#H\u0000¢\u0006\u0004\b5\u00106J\u001d\u0010:\u001a\u00020\u001a2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\b9\u0010 J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010?J;\u0010C\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00062\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0015H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020\u00062\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u0002H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020FH\u0016¢\u0006\u0004\bN\u0010OJ'\u0010T\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\bH\u0000¢\u0006\u0004\bR\u0010SJ\u000f\u0010W\u001a\u00020\u001aH\u0000¢\u0006\u0004\bU\u0010VJ\u000f\u0010Y\u001a\u00020\u001aH\u0000¢\u0006\u0004\bX\u0010VJ\u001f\u0010\\\u001a\n [*\u0004\u0018\u00010Z0Z2\u0006\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010]J+\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\n [*\u0004\u0018\u00010\u00060\u0006H\u0002¢\u0006\u0004\b`\u0010aJ\u001d\u0010d\u001a\u00020\u001a*\u00020b2\b\b\u0002\u0010c\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010hR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010iR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010jR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010kR(\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010k\u001a\u0004\bm\u00102\"\u0004\bn\u0010 R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010hR\u001a\u0010o\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010\u0014R\u001d\u0010w\u001a\u0004\u0018\u00010r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v¨\u0006y"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "Lcom/heytap/nearx/tangramconfig/datasource/ILogic;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "", Fields.PRODUCT_ID, "", "sampleRatio", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "matchConditions", "", "defaultConfigs", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/String;ILcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;Ljava/util/List;)V", "Lcom/heytap/nearx/tangramconfig/impl/CloudConfigStateListener;", "getStateListener", "()Lcom/heytap/nearx/tangramconfig/impl/CloudConfigStateListener;", "", "matchConditionsMap$com_heytap_nearx_tangramconfig", "()Ljava/util/Map;", "matchConditionsMap", "dimen", "Lkotlin/n;", "changeConditions$com_heytap_nearx_tangramconfig", "(I)V", "changeConditions", "keyList", "mergeConfigList", "(Ljava/util/List;)V", "Landroid/content/Context;", "context", "", "sync", "checkUpdate", "(Landroid/content/Context;Ljava/util/List;Z)Z", "configIsNotAllExist", "()Z", "syncKitConfigs", "Lcom/heytap/nearx/tangramconfig/api/IHardcodeSources;", "localConfigs", "Lkotlin/Function2;", "Lkotlin/Function0;", "callback", "validateLocalConfigs$com_heytap_nearx_tangramconfig", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lsf/c;)V", "validateLocalConfigs", "()Ljava/util/List;", "configId", "networkEnable", "preloadIfConfigUnExists$com_heytap_nearx_tangramconfig", "(Landroid/content/Context;Ljava/lang/String;Z)V", "preloadIfConfigUnExists", "configList", "onConfigBuild$com_heytap_nearx_tangramconfig", "onConfigBuild", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "configItem", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "newStat", "(Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;)Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "categoryId", DcsCompatEventConverter.EVT_EVENT_ID, "map", "recordCustomEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "msg", "", "throwable", "onUnexpectedException", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "result", "onResult", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;)V", "t", "onFailure", "(Ljava/lang/Throwable;)V", "configType", BRPluginConfig.VERSION, "callOnConfigChecked$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;II)V", "callOnConfigChecked", "callOnCheckFailed$com_heytap_nearx_tangramconfig", "()V", "callOnCheckFailed", "destroy$com_heytap_nearx_tangramconfig", "destroy", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "kotlin.jvm.PlatformType", "trace", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "copyAssetsConfigs", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;", "signatureKey", "()Ljava/lang/String;", "", "tag", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/String;", "I", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "Ljava/util/List;", "allKeyList", "getAllKeyList", "setAllKeyList", "stateListener", "Lcom/heytap/nearx/tangramconfig/impl/CloudConfigStateListener;", "getStateListener$com_heytap_nearx_tangramconfig", "Lcom/heytap/nearx/tangramconfig/datasource/ConfigsUpdateLogic;", "configsLogic$delegate", "Lkotlin/Lazy;", "getConfigsLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/ConfigsUpdateLogic;", "configsLogic", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DataSourceManager implements Callback<ConfigData>, ILogic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<String> allKeyList;

    /* JADX INFO: renamed from: configsLogic$delegate, reason: from kotlin metadata */
    private final Lazy configsLogic;
    private final TangramConfigCtrl controller;
    private List<String> defaultConfigs;
    private int dimen;
    private final DirConfig dirConfig;
    private final MatchConditions matchConditions;
    private final String productId;
    private final int sampleRatio;
    private final CloudConfigStateListener stateListener;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JE\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager$Companion;", "", "()V", "create", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "controller", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Fields.PRODUCT_ID, "", "sampleRatio", "", "dirConfig", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "matchConditions", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "defaultConfigs", "", "create$com_heytap_nearx_tangramconfig", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ DataSourceManager create$com_heytap_nearx_tangramconfig$default(Companion companion, TangramConfigCtrl tangramConfigCtrl, String str, int i9, DirConfig dirConfig, MatchConditions matchConditions, List list, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                i9 = 0;
            }
            return companion.create$com_heytap_nearx_tangramconfig(tangramConfigCtrl, str, i9, dirConfig, matchConditions, list);
        }

        public final DataSourceManager create$com_heytap_nearx_tangramconfig(TangramConfigCtrl controller, String productId, int sampleRatio, DirConfig dirConfig, MatchConditions matchConditions, List<String> defaultConfigs) {
            j.g(controller, "controller");
            j.g(productId, "productId");
            j.g(dirConfig, "dirConfig");
            j.g(matchConditions, "matchConditions");
            j.g(defaultConfigs, "defaultConfigs");
            return new DataSourceManager(controller, productId, sampleRatio, dirConfig, matchConditions, defaultConfigs, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DataSourceManager(TangramConfigCtrl tangramConfigCtrl, String str, int i9, DirConfig dirConfig, MatchConditions matchConditions, List list, f fVar) {
        this(tangramConfigCtrl, str, i9, dirConfig, matchConditions, list);
    }

    public static /* synthetic */ boolean checkUpdate$default(DataSourceManager dataSourceManager, Context context, List list, boolean z10, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z10 = true;
        }
        return dataSourceManager.checkUpdate(context, list, z10);
    }

    private final List<ConfigData> copyAssetsConfigs(Context context, List<? extends IHardcodeSources> localConfigs) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (IHardcodeSources iHardcodeSources : localConfigs) {
            try {
                DirConfig dirConfig = this.dirConfig;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(iHardcodeSources.sourceBytes());
                String strSignatureKey = signatureKey();
                j.f(strSignatureKey, "signatureKey()");
                SourceDownRet sourceDownRetExecute = new LocalSourceCloudTask(dirConfig, byteArrayInputStream, strSignatureKey, new sf.b() { // from class: com.heytap.nearx.tangramconfig.datasource.DataSourceManager$copyAssetsConfigs$1$result$1
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public final ConfigTrace invoke(String configId) {
                        j.g(configId, "configId");
                        ConfigTrace configTraceTrace = this.this$0.trace(configId);
                        j.f(configTraceTrace, "trace(configId)");
                        return configTraceTrace;
                    }
                }).execute();
                if (sourceDownRetExecute.isDataValid()) {
                    ConfigData updateConfig = sourceDownRetExecute.getUpdateConfig();
                    j.d(updateConfig);
                    int configType = updateConfig.getConfigType();
                    if (configType == 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Local unzip ConfigItem[");
                        ConfigData updateConfig2 = sourceDownRetExecute.getUpdateConfig();
                        sb2.append(updateConfig2 != null ? updateConfig2.getConfigId() : null);
                        sb2.append("] and copy to database dir: ");
                        sb2.append(sourceDownRetExecute);
                        print(sb2.toString(), "Asset");
                        new DatabaseHandleCloudTask(this.dirConfig, sourceDownRetExecute, null).execute();
                    } else if (configType == 2) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Local unzip ConfigItem[");
                        ConfigData updateConfig3 = sourceDownRetExecute.getUpdateConfig();
                        sb3.append(updateConfig3 != null ? updateConfig3.getConfigId() : null);
                        sb3.append("] and copy to file dir: ");
                        sb3.append(sourceDownRetExecute);
                        print(sb3.toString(), "Asset");
                        new FileHandleCloudTask(this.dirConfig, sourceDownRetExecute, null).execute();
                    } else if (configType == 3) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Local unzip ConfigItem[");
                        ConfigData updateConfig4 = sourceDownRetExecute.getUpdateConfig();
                        sb4.append(updateConfig4 != null ? updateConfig4.getConfigId() : null);
                        sb4.append("] and copy to ZipFile dir: ");
                        sb4.append(sourceDownRetExecute);
                        print(sb4.toString(), "Asset");
                        new PluginFileHandlerCloudTask(this.dirConfig, sourceDownRetExecute, null).execute();
                    }
                    ConfigData updateConfig5 = sourceDownRetExecute.getUpdateConfig();
                    j.d(updateConfig5);
                    copyOnWriteArrayList.add(updateConfig5);
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Local ConfigItem[");
                    ConfigData updateConfig6 = sourceDownRetExecute.getUpdateConfig();
                    sb5.append(updateConfig6 != null ? updateConfig6.getConfigId() : null);
                    sb5.append("] ,");
                    sb5.append(sourceDownRetExecute);
                    sb5.append(" taskName:LocalSourceCloudTask checkFileFailed");
                    print(sb5.toString(), "Asset");
                }
            } catch (Exception e3) {
                print("copy default assetConfigs failed: " + e3, "Asset");
                TangramConfigCtrl tangramConfigCtrl = this.controller;
                String message = e3.getMessage();
                tangramConfigCtrl.onUnexpectedException(message != null ? message : "copy default assetConfigs failed: ", e3);
            }
        }
        return copyOnWriteArrayList;
    }

    private final ConfigsUpdateLogic getConfigsLogic() {
        return (ConfigsUpdateLogic) this.configsLogic.getValue();
    }

    public static /* synthetic */ void preloadIfConfigUnExists$com_heytap_nearx_tangramconfig$default(DataSourceManager dataSourceManager, Context context, String str, boolean z10, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z10 = true;
        }
        dataSourceManager.preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(context, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void print(Object obj, String str) {
        Logger.d$default(this.controller.getLogger(), str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(DataSourceManager dataSourceManager, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "DataSource";
        }
        dataSourceManager.print(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String signatureKey() {
        return this.controller.debuggable() ? TestEnv.cloudConfigSignatureKey() : "3059301306072a8648ce3d020106082a8648ce3d0301070342000458cb8f2f16eb356643b9bc7b7251091dc62d40bebe6daedc0572f93faaeeaa30d0972756dae4e181a450e195e3c41aecdafdcb9bfef9739427edeb5eec8d39da";
    }

    public static /* synthetic */ boolean syncKitConfigs$default(DataSourceManager dataSourceManager, Context context, List list, boolean z10, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z10 = true;
        }
        return dataSourceManager.syncKitConfigs(context, list, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConfigTrace trace(String configId) {
        return this.stateListener.trace(configId);
    }

    public final synchronized void callOnCheckFailed$com_heytap_nearx_tangramconfig() {
        for (String it : this.stateListener.checkingList()) {
            CloudConfigStateListener cloudConfigStateListener = this.stateListener;
            j.f(it, "it");
            cloudConfigStateListener.onConfigLoadFailed(0, it, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
        }
    }

    public final void callOnConfigChecked$com_heytap_nearx_tangramconfig(String configId, int configType, int version) {
        j.g(configId, "configId");
        this.controller.onConfigItemChecked(configType, configId, version);
    }

    public final void changeConditions$com_heytap_nearx_tangramconfig(int dimen) {
        int iDimen$com_heytap_nearx_tangramconfig = this.dirConfig.dimen$com_heytap_nearx_tangramconfig();
        this.dimen = iDimen$com_heytap_nearx_tangramconfig;
        if (iDimen$com_heytap_nearx_tangramconfig != dimen) {
            this.dimen = dimen;
            this.dirConfig.updateDimen$com_heytap_nearx_tangramconfig(dimen);
        }
    }

    public final boolean checkUpdate(Context context, List<String> keyList, boolean sync) {
        j.g(context, "context");
        j.g(keyList, "keyList");
        ArrayList arrayListF0 = n.F0(n.F0(keyList, this.stateListener.checkingList()), this.defaultConfigs);
        this.allKeyList = arrayListF0;
        if (arrayListF0.isEmpty()) {
            this.controller.updateProgress(100);
            return false;
        }
        ConfigsUpdateLogic configsLogic = getConfigsLogic();
        if (configsLogic != null) {
            return configsLogic.requestUpdateConfigs(context, this.productId, n.y0(arrayListF0), (16 & 8) != 0 ? true : sync, (16 & 16) != 0);
        }
        return false;
    }

    public final boolean configIsNotAllExist() {
        try {
            List<String> listY0 = n.y0(n.F0(n.F0(this.allKeyList, this.stateListener.checkingList()), this.defaultConfigs));
            print$default(this, "检查的配置列表 : " + listY0, null, 1, null);
            List list = listY0;
            if (list != null && !list.isEmpty()) {
                for (String str : listY0) {
                    if (!TextUtils.isEmpty(str) && this.dirConfig.configMaxVersion(str, Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                        print$default(this, "说明存在未拉取过的配置,满足立即请求, 120s限制将不会阻塞", null, 1, null);
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void destroy$com_heytap_nearx_tangramconfig() {
        ConfigsUpdateLogic configsLogic = getConfigsLogic();
        if (configsLogic != null) {
            configsLogic.clear();
        }
    }

    public final List<String> getAllKeyList() {
        return this.allKeyList;
    }

    public final CloudConfigStateListener getStateListener() {
        return this.stateListener;
    }

    public final CloudConfigStateListener getStateListener$com_heytap_nearx_tangramconfig() {
        return this.stateListener;
    }

    public final Map<String, String> matchConditionsMap$com_heytap_nearx_tangramconfig() {
        return this.matchConditions.toMap();
    }

    public final void mergeConfigList(List<String> keyList) {
        j.g(keyList, "keyList");
        List<String> list = keyList;
        if (list.isEmpty() || this.defaultConfigs.containsAll(list)) {
            return;
        }
        this.defaultConfigs = n.F0(this.defaultConfigs, keyList);
    }

    @Override // com.heytap.nearx.tangramconfig.datasource.ILogic
    public TaskStat newStat(UpdateConfigItem configItem) {
        j.g(configItem, "configItem");
        TaskStat.Companion companion = TaskStat.INSTANCE;
        int i9 = this.sampleRatio;
        String str = this.productId;
        String str2 = configItem.config_code;
        j.d(str2);
        Integer num = configItem.type;
        j.d(num);
        int iIntValue = num.intValue();
        Integer num2 = configItem.version;
        j.d(num2);
        return companion.newStat(i9, str, str2, iIntValue, num2.intValue(), this.matchConditions.getPackage_name(), this.matchConditions.toMap(), this.controller, this.stateListener, new sf.b() { // from class: com.heytap.nearx.tangramconfig.datasource.DataSourceManager.newStat.1
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(String it) {
                j.g(it, "it");
                DataSourceManager.this.print(it, "TASK");
            }
        });
    }

    public final void onConfigBuild$com_heytap_nearx_tangramconfig(List<String> configList) {
        j.g(configList, "configList");
        this.stateListener.onConfigBuild(configList);
    }

    @Override // com.heytap.nearx.tangramconfig.api.Callback
    public void onFailure(Throwable t4) {
        j.g(t4, "t");
        print$default(this, "on config Data loaded failure: " + t4, null, 1, null);
    }

    @Override // com.heytap.nearx.tangramconfig.api.ExceptionHandler
    public void onUnexpectedException(String msg, Throwable throwable) {
        j.g(msg, "msg");
        j.g(throwable, "throwable");
        this.controller.onUnexpectedException(msg, throwable);
    }

    public final void preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(Context context, String configId, boolean networkEnable) {
        j.g(context, "context");
        j.g(configId, "configId");
        if (DirConfig.configVersion$default(this.dirConfig, configId, 0, 2, null) > 0 || LogicDispatcher.INSTANCE.getInstance().existRunningLogic(configId)) {
            return;
        }
        if (!networkEnable) {
            this.stateListener.onConfigLoadFailed(0, configId, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
        } else if (!this.controller.getIsGatewayUpdate() || this.dirConfig.productVersion() == 0) {
            this.controller.innerForceUpdate(false, e.E(configId));
        } else {
            LogUtils.d$default(LogUtils.INSTANCE, "preloadIfConfigUnExists", "不进行请求更新", null, new Object[0], 4, null);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.StatHandler
    public void recordCustomEvent(Context context, String categoryId, String eventId, Map<String, String> map) {
        j.g(context, "context");
        j.g(categoryId, "categoryId");
        j.g(eventId, "eventId");
        j.g(map, "map");
        this.controller.recordCustomEvent(context, categoryId, eventId, map);
    }

    public final void setAllKeyList(List<String> list) {
        j.g(list, "<set-?>");
        this.allKeyList = list;
    }

    public final boolean syncKitConfigs(Context context, List<String> keyList, boolean sync) {
        ConfigsUpdateLogic configsLogic;
        j.g(context, "context");
        j.g(keyList, "keyList");
        if (!this.controller.getKitHelper().canUseKitMode()) {
            return false;
        }
        ArrayList arrayListF0 = n.F0(n.F0(keyList, this.stateListener.checkingList()), this.defaultConfigs);
        if (arrayListF0.isEmpty() || (configsLogic = getConfigsLogic()) == null) {
            return false;
        }
        return configsLogic.requestUpdateConfigs(context, this.productId, n.y0(arrayListF0), sync, false);
    }

    public final List<ConfigData> validateLocalConfigs() {
        List<ConfigData> copyOnWriteArrayList;
        print("start checkout local configFiles and do merge when duplicated.", "DataSource");
        try {
            copyOnWriteArrayList = this.dirConfig.validateLocalConfigs();
        } catch (Exception e3) {
            print("checkUpdateRequest failed, reason is " + e3, "Request");
            TangramConfigCtrl tangramConfigCtrl = this.controller;
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            tangramConfigCtrl.onUnexpectedException(message, e3);
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        print("refresh local configs and newConfigList is " + copyOnWriteArrayList, "DataSource");
        return copyOnWriteArrayList;
    }

    public final void validateLocalConfigs$com_heytap_nearx_tangramconfig(Context context, List<? extends IHardcodeSources> localConfigs, List<String> defaultConfigs, sf.c callback) {
        j.g(context, "context");
        j.g(localConfigs, "localConfigs");
        j.g(defaultConfigs, "defaultConfigs");
        j.g(callback, "callback");
        this.stateListener.onConfigBuild(defaultConfigs);
        this.stateListener.onHardCodeLoaded(copyAssetsConfigs(context, localConfigs));
        final List<ConfigData> listValidateLocalConfigs = validateLocalConfigs();
        callback.invoke(listValidateLocalConfigs, new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DataSourceManager$validateLocalConfigs$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m17invoke();
                return kotlin.n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m17invoke() {
                this.this$0.getStateListener$com_heytap_nearx_tangramconfig().onCacheConfigLoaded(listValidateLocalConfigs);
            }
        });
    }

    private DataSourceManager(TangramConfigCtrl tangramConfigCtrl, String str, int i9, DirConfig dirConfig, MatchConditions matchConditions, List<String> list) {
        this.controller = tangramConfigCtrl;
        this.productId = str;
        this.sampleRatio = i9;
        this.dirConfig = dirConfig;
        this.matchConditions = matchConditions;
        this.defaultConfigs = list;
        this.allKeyList = new CopyOnWriteArrayList();
        this.stateListener = new CloudConfigStateListener(this, dirConfig, tangramConfigCtrl.getLogger());
        this.configsLogic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DataSourceManager$configsLogic$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final ConfigsUpdateLogic mo43invoke() {
                ICloudHttpClient iCloudHttpClient = (ICloudHttpClient) this.this$0.controller.getComponent(ICloudHttpClient.class);
                if (iCloudHttpClient == null) {
                    iCloudHttpClient = ICloudHttpClient.INSTANCE.getDEFAULT();
                }
                ICloudHttpClient iCloudHttpClient2 = iCloudHttpClient;
                AreaHost areaHost = (AreaHost) this.this$0.controller.getComponent(AreaHost.class);
                IRetryPolicy defaultRetryPolicy = (IRetryPolicy) this.this$0.controller.getComponent(IRetryPolicy.class);
                if (defaultRetryPolicy == null) {
                    defaultRetryPolicy = new DefaultRetryPolicy();
                }
                IRetryPolicy iRetryPolicy = defaultRetryPolicy;
                if (areaHost == null) {
                    return null;
                }
                DataSourceManager dataSourceManager = this.this$0;
                CheckUpdateRequestV5 checkUpdateRequestV5 = new CheckUpdateRequestV5(iCloudHttpClient2, dataSourceManager.controller, dataSourceManager.productId, dataSourceManager.matchConditions);
                DirConfig dirConfig2 = dataSourceManager.dirConfig;
                TangramConfigCtrl tangramConfigCtrl2 = dataSourceManager.controller;
                CloudConfigStateListener stateListener$com_heytap_nearx_tangramconfig = dataSourceManager.getStateListener$com_heytap_nearx_tangramconfig();
                String strSignatureKey = dataSourceManager.signatureKey();
                j.f(strSignatureKey, "signatureKey()");
                return new ConfigsUpdateLogic(checkUpdateRequestV5, dirConfig2, tangramConfigCtrl2, stateListener$com_heytap_nearx_tangramconfig, iCloudHttpClient2, areaHost, iRetryPolicy, strSignatureKey, dataSourceManager);
            }
        });
    }

    @Override // com.heytap.nearx.tangramconfig.api.Callback
    public void onResult(ConfigData result) {
        j.g(result, "result");
        ConfigsUpdateLogic configsLogic = getConfigsLogic();
        if (configsLogic != null) {
            configsLogic.callConfigItemLoaded(result.getConfigId(), result.getConfigType(), result.getConfigVersion());
        }
    }

    public /* synthetic */ DataSourceManager(TangramConfigCtrl tangramConfigCtrl, String str, int i9, DirConfig dirConfig, MatchConditions matchConditions, List list, int i10, f fVar) {
        this(tangramConfigCtrl, str, (i10 & 4) != 0 ? 0 : i9, dirConfig, matchConditions, list);
    }
}
