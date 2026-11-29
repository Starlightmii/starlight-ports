package com.heytap.nearx.tangramconfig.strategy;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.view.e;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.CallbackManager;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.api.IIdProvider;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.DataSourceManager;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.datasource.RemoteKitItem;
import com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.tangramconfig.datasource.task.SourceDownRet;
import com.heytap.nearx.tangramconfig.device.MatchConditions;
import com.heytap.nearx.tangramconfig.impl.CloudConfigStateListener;
import com.heytap.nearx.tangramconfig.kit.DataCallback;
import com.heytap.nearx.tangramconfig.kit.KitSdk;
import com.heytap.nearx.tangramconfig.kit.bean.ConfigIpcResponse;
import com.heytap.nearx.tangramconfig.kit.bean.GatewayIpcInfo;
import com.heytap.nearx.tangramconfig.kit.bean.IpcConfigData;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.heytap.nearx.tangramconfig.util.AppInfoUtil;
import com.heytap.nearx.tangramconfig.util.KitSPUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.j;
import kotlin.text.c;
import kotlin.text.v;
import okio.Buffer;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0013*\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\rJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\rJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\rJ%\u0010 \u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u0004\u0018\u00010\b2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\"2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u000f\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b%\u0010\nJ\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010\u0017J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0017J+\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\"2\u0006\u0010*\u001a\u00020)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\"¢\u0006\u0004\b-\u0010.J\u001f\u00103\u001a\u00020\u00132\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J)\u00103\u001a\u00020\u00132\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b3\u00107J\u0015\u00108\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u0004\u0018\u00010E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0019\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010L¨\u0006M"}, d2 = {"Lcom/heytap/nearx/tangramconfig/strategy/KitHelper;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;)V", "", "getHost", "()Ljava/lang/String;", "", "isCanAccessKit", "()Z", "content", "Lokio/ByteString;", "stringToByteString", "(Ljava/lang/String;)Lokio/ByteString;", "tag", "Lkotlin/n;", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "init", "()V", "isInitialized$com_heytap_nearx_tangramconfig", "isInitialized", "canUseKitMode", "isForceKitMode", "", BRPluginConfig.VERSION, "Lcom/heytap/nearx/tangramconfig/kit/DataCallback;", "dataCallback", "notifyProductUpdated", "(ILcom/heytap/nearx/tangramconfig/kit/DataCallback;)V", "", "configIdList", Fields.PRODUCT_ID, "convConditionToJson", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "checkUpdate", "syncStrategyConfig", "Lcom/heytap/nearx/tangramconfig/kit/bean/ConfigIpcResponse;", "configIpcResponse", "keyList", "Lcom/heytap/nearx/tangramconfig/datasource/RemoteKitItem;", "convKitItems", "(Lcom/heytap/nearx/tangramconfig/kit/bean/ConfigIpcResponse;Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configData", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "downloadRet", "loadRemoteConfigs", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;)V", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;)V", "updateProductVersion", "(I)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "getController", "()Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "getDirConfig", "()Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "TAG", "Ljava/lang/String;", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "dataSourceManager", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KitHelper {
    private final String TAG;
    private final Context context;
    private final TangramConfigCtrl controller;
    private final DataSourceManager dataSourceManager;
    private final DirConfig dirConfig;
    private final AtomicBoolean isInitialized;
    private final Logger logger;

    public KitHelper(TangramConfigCtrl controller, DirConfig dirConfig) {
        j.g(controller, "controller");
        j.g(dirConfig, "dirConfig");
        this.controller = controller;
        this.dirConfig = dirConfig;
        this.TAG = "CloudConfig-KitHelper";
        this.logger = controller.getLogger();
        this.dataSourceManager = controller.getDataSourceManager();
        this.context = controller.getContext();
        this.isInitialized = new AtomicBoolean(false);
    }

    private final String getHost() {
        TangramConfigCtrl tangramConfigCtrl = this.controller;
        AreaHost areaHost = tangramConfigCtrl != null ? (AreaHost) tangramConfigCtrl.getComponent(AreaHost.class) : null;
        if (areaHost != null) {
            Pattern patternCompile = Pattern.compile("https?://([^/:]*)");
            j.f(patternCompile, "compile(\"https?://([^/:]*)\")");
            Matcher matcher = patternCompile.matcher(areaHost.getConfigUrl());
            j.f(matcher, "pattern.matcher(areaHost?.getConfigUpdateUrl())");
            if (matcher.find()) {
                String strGroup = matcher.group(0);
                j.f(strGroup, "matcher.group(0)");
                return strGroup;
            }
        }
        return "";
    }

    private final boolean isCanAccessKit() {
        return KitSdk.INSTANCE.isMspSupportCloudCtrl(this.context) && !AppInfoUtil.INSTANCE.inBootTime() && StrategyHelper.INSTANCE.mspVersionCanSupport(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void print(Object obj, String str) {
        Logger.d$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(KitHelper kitHelper, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "DataSource";
        }
        kitHelper.print(obj, str);
    }

    private final ByteString stringToByteString(String content) {
        if (TextUtils.isEmpty(content)) {
            return null;
        }
        Buffer buffer = new Buffer();
        if (content != null) {
            buffer.writeString(content, c.f10965a);
        }
        return buffer.readByteString();
    }

    public final boolean canUseKitMode() {
        if (isInitialized$com_heytap_nearx_tangramconfig()) {
            return StrategyHelper.INSTANCE.getSupportKitMode(this.context);
        }
        return false;
    }

    public final void checkUpdate() {
        if (isInitialized$com_heytap_nearx_tangramconfig()) {
            String strConvConditionToJson = convConditionToJson();
            if (TextUtils.isEmpty(strConvConditionToJson)) {
                return;
            }
            KitSdk.INSTANCE.checkUpdateConfig(this.context, strConvConditionToJson, new DataCallback<Boolean>() { // from class: com.heytap.nearx.tangramconfig.strategy.KitHelper.checkUpdate.1
                @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
                public void callback(Boolean result) {
                    KitHelper.this.print("kit侧反馈了checkUpdateConfig result : " + result, "checkUpdateConfig");
                }
            });
            StrategyHelper.INSTANCE.syncStrategyConfig(this.context, this.controller.getProductId(), getHost());
        }
    }

    public final String convConditionToJson(List<String> configIdList, String productId) {
        IIdProvider idProvider;
        IIdProvider idProvider2;
        IIdProvider idProvider3;
        IIdProvider idProvider4;
        j.g(productId, "productId");
        DirConfig dirConfig = this.dirConfig;
        if (dirConfig == null) {
            return "";
        }
        MatchConditions matchConditions = dirConfig.getMatchConditions();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Fields.PRODUCT_ID_FIELD, productId);
            jSONObject.put(Fields.PRODUCT_MAX_VERSION_FIELD, this.dirConfig.productVersion());
            jSONObject.put("spkey", this.dirConfig.getSharePreferenceKey());
            if (configIdList != null && !configIdList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = configIdList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(Fields.CONFIG_CODE_FIELD, jSONArray);
            }
            JSONObject jSONObject2 = new JSONObject();
            j.d(matchConditions);
            jSONObject2.put(Fields.PROCESS_NAME_FIELD, matchConditions.getProcessName());
            jSONObject2.put(Fields.REGION_CODE_FIELD, matchConditions.getRegionCode());
            jSONObject2.put("package_name", matchConditions.getPackage_name());
            jSONObject2.put(Fields.VERSION_CODE_FIELD, matchConditions.getVersion_code());
            jSONObject2.put(Fields.BUILD_NUMBER_FIELD, matchConditions.getBuild_number());
            jSONObject2.put(Fields.CHANNEL_ID_FIELD, matchConditions.getChannel_id());
            jSONObject2.put(Fields.PLATFORM_BRAND_FIELD, matchConditions.getPlatform_brand());
            jSONObject2.put(Fields.PLATFORM_ANDROID_VERSION_FIELD, matchConditions.getPlatform_android_version());
            jSONObject2.put(Fields.PLATFORM_OS_VERSION_FIELD, matchConditions.getPlatform_os_version());
            jSONObject2.put("model", matchConditions.getModel());
            jSONObject2.put(Fields.ADG_FIELD, matchConditions.getAdg());
            jSONObject2.put(Fields.PREVIEW_FIELD, matchConditions.getPreview());
            jSONObject2.put(Fields.WIDTH_FIELD, matchConditions.getResolution_width());
            jSONObject2.put(Fields.HEIGHT_FIELD, matchConditions.getResolution_height());
            jSONObject2.put(Fields.VERSION_NAME_FIELD, matchConditions.getVersionName());
            Map<String, String> map = matchConditions.getMap();
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> it2 = map.keySet().iterator();
                j.e(it2, "null cannot be cast to non-null type kotlin.collections.Iterator<kotlin.String>");
                while (it2.hasNext()) {
                    String next = it2.next();
                    jSONObject3.put(next, map.get(next));
                }
                jSONObject2.put(Fields.CUSTOMMAP_FIELD, jSONObject3);
            }
            JSONObject jSONObject4 = new JSONObject();
            TangramConfigCtrl tangramConfigCtrl = this.controller;
            String duid = null;
            jSONObject4.put(Fields.IMEI_FIELD, (tangramConfigCtrl == null || (idProvider4 = tangramConfigCtrl.getIdProvider()) == null) ? null : idProvider4.getImei());
            TangramConfigCtrl tangramConfigCtrl2 = this.controller;
            jSONObject4.put(Fields.OUID_FIELD, (tangramConfigCtrl2 == null || (idProvider3 = tangramConfigCtrl2.getIdProvider()) == null) ? null : idProvider3.getOuid());
            TangramConfigCtrl tangramConfigCtrl3 = this.controller;
            jSONObject4.put(Fields.GUID_FIELD, (tangramConfigCtrl3 == null || (idProvider2 = tangramConfigCtrl3.getIdProvider()) == null) ? null : idProvider2.getGuid());
            TangramConfigCtrl tangramConfigCtrl4 = this.controller;
            if (tangramConfigCtrl4 != null && (idProvider = tangramConfigCtrl4.getIdProvider()) != null) {
                duid = idProvider.getDuid();
            }
            jSONObject4.put("duid", duid);
            jSONObject4.put(Fields.ANDROID_VERSION_FIELD, Build.VERSION.RELEASE);
            jSONObject4.put(Fields.PLATFORM_BRAND_FIELD, matchConditions.getPlatform_brand());
            jSONObject4.put("model", matchConditions.getModel());
            jSONObject4.put(Fields.OS_VERSION_FIELD, this.controller.getOSVersion());
            jSONObject.put(Fields.COMMONCONDITIONS_FIELD, jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(Fields.SDK_VERSION_CODE_FIELD, BuildConfig.SDK_VERSION_CODE);
            jSONObject5.put(Fields.HOST_URL_FIELD, getHost());
            jSONObject.put(Fields.EXTRA_PARAMS_FIELD, jSONObject5);
            jSONObject.put(Fields.MATCHCONDITIONS_FIELD, jSONObject2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject.toString();
    }

    public final List<RemoteKitItem> convKitItems(ConfigIpcResponse configIpcResponse, List<String> keyList) {
        String content;
        j.g(configIpcResponse, "configIpcResponse");
        j.g(keyList, "keyList");
        ArrayList arrayList = new ArrayList();
        if (!v.O(this.dirConfig.getProductId(), configIpcResponse.getProductId())) {
            print("kit侧反馈了不同的productid配置", "convKitItems");
            return arrayList;
        }
        Long productMaxVersion = configIpcResponse.getProductMaxVersion();
        j.d(productMaxVersion);
        if (((int) productMaxVersion.longValue()) == 0) {
            print("kit侧反馈的配置版本为0", "convKitItems");
            return arrayList;
        }
        long jProductVersion = this.dirConfig.productVersion();
        Long productMaxVersion2 = configIpcResponse.getProductMaxVersion();
        j.d(productMaxVersion2);
        if (jProductVersion > productMaxVersion2.longValue()) {
            print("kit侧反馈的配置版本低于本地的版本", "convKitItems");
            return arrayList;
        }
        if (configIpcResponse.getConfigDatas() == null) {
            print("kit侧反馈的configDatas配置为null", "convKitItems");
            return arrayList;
        }
        List<IpcConfigData> configDatas = configIpcResponse.getConfigDatas();
        j.d(configDatas);
        for (IpcConfigData ipcConfigData : configDatas) {
            RemoteKitItem remoteKitItem = new RemoteKitItem(null, null, 3, null);
            String configCode = ipcConfigData.getConfigCode();
            if (configCode != null) {
                DirConfig.configVersion$default(this.dirConfig, configCode, 0, 2, null);
            }
            String configCode2 = ipcConfigData.getConfigCode();
            remoteKitItem.setSourceDownRet(new SourceDownRet(true, ipcConfigData.getConfigUrl(), (configCode2 == null || (content = ipcConfigData.getContent()) == null) ? null : new ConfigData(configCode2, ipcConfigData.getFileType(), ipcConfigData.getVersionCode(), ipcConfigData.getConfigMaxVersion(), content)));
            String configCode3 = ipcConfigData.getConfigCode();
            Integer numValueOf = Integer.valueOf(ipcConfigData.getVersionCode());
            Integer numValueOf2 = Integer.valueOf(ipcConfigData.getFileType());
            Integer numValueOf3 = Integer.valueOf(ipcConfigData.getConfigMaxVersion());
            String content2 = ipcConfigData.getContent();
            remoteKitItem.setUpdateConfigItem(new UpdateConfigItem(configCode3, numValueOf, "", "", 0, numValueOf2, 0, numValueOf3, content2 != null ? stringToByteString(content2) : null));
            if (!keyList.isEmpty() && n.x0(ipcConfigData.getConfigCode(), keyList)) {
                arrayList = n.G0(arrayList, remoteKitItem);
            }
        }
        return arrayList;
    }

    public final TangramConfigCtrl getController() {
        return this.controller;
    }

    public final DirConfig getDirConfig() {
        return this.dirConfig;
    }

    public final void init() {
        KitSPUtils.INSTANCE.init(this.controller.getContext());
        if (isCanAccessKit()) {
            this.isInitialized.compareAndSet(false, true);
            StrategyHelper.INSTANCE.initKitMode(this.context, this.controller.getProductId(), getHost());
            CallbackManager.getInstance().register(this.context, this.controller.getProductId(), this.controller);
        }
    }

    public final boolean isForceKitMode() {
        if (!isInitialized$com_heytap_nearx_tangramconfig()) {
            return false;
        }
        boolean zIsForceKitMode = StrategyHelper.INSTANCE.isForceKitMode(this.context);
        print("固定kit模式 : " + zIsForceKitMode, this.TAG);
        return zIsForceKitMode;
    }

    public final boolean isInitialized$com_heytap_nearx_tangramconfig() {
        if (this.isInitialized.get()) {
            return true;
        }
        print("kit mode not initialized !!!", this.TAG);
        init();
        return this.isInitialized.get();
    }

    public final void loadRemoteConfigs(ConfigData configData, SourceDownRet downloadRet) {
        CloudConfigStateListener stateListener$com_heytap_nearx_tangramconfig;
        j.g(configData, "configData");
        int configType = configData.getConfigType();
        DataSourceManager dataSourceManager = this.dataSourceManager;
        if (dataSourceManager != null && (stateListener$com_heytap_nearx_tangramconfig = dataSourceManager.getStateListener$com_heytap_nearx_tangramconfig()) != null) {
            String configId = configData.getConfigId();
            j.d(configId);
            stateListener$com_heytap_nearx_tangramconfig.onConfigNewVersion(configType, configId, configData.getConfigVersion());
        }
        if (configType == 1) {
            DirConfig dirConfig = this.dirConfig;
            j.d(downloadRet);
            new DatabaseHandleCloudTask(dirConfig, downloadRet, null).execute();
        } else if (configType == 2) {
            DirConfig dirConfig2 = this.dirConfig;
            j.d(downloadRet);
            new FileHandleCloudTask(dirConfig2, downloadRet, null).execute();
        }
        this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configData.getConfigId(), configData.getConfigVersion());
        this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configData.getConfigId(), configData.getConfigMaxVersion());
        DataSourceManager dataSourceManager2 = this.dataSourceManager;
        if (dataSourceManager2 != null) {
            dataSourceManager2.validateLocalConfigs();
        }
        this.dirConfig.clearOtherConditionsConfig();
    }

    public final void notifyProductUpdated(int version, final DataCallback<String> dataCallback) throws JSONException {
        if (isInitialized$com_heytap_nearx_tangramconfig()) {
            GatewayIpcInfo gatewayIpcInfo = new GatewayIpcInfo();
            gatewayIpcInfo.setProductId(this.dirConfig.getProductId());
            gatewayIpcInfo.setProductMaxVersion(version);
            print("gateway notifytation : " + gatewayIpcInfo, this.TAG);
            gatewayIpcInfo.getExtraParmaMap().put(Fields.HOST_URL_FIELD, getHost());
            gatewayIpcInfo.getExtraParmaMap().put(Fields.SDK_VERSION_CODE_FIELD, "1217");
            print("gatewayUpdate gatewayInfo : " + gatewayIpcInfo.getExtraParmaMap() + " --- ", this.TAG);
            KitSdk.INSTANCE.gatewayUpdate(this.context, gatewayIpcInfo, new DataCallback<String>() { // from class: com.heytap.nearx.tangramconfig.strategy.KitHelper.notifyProductUpdated.1
                @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
                public void callback(String result) {
                    DataCallback<String> dataCallback2;
                    if (result == null || result.length() == 0) {
                        return;
                    }
                    KitHelper.this.print(e.D("gatewayUpdate result : ", result), KitHelper.this.TAG);
                    JSONObject jSONObject = new JSONObject(result);
                    String strOptString = jSONObject.optString(Fields.PRODUCT_ID);
                    int iOptInt = jSONObject.optInt(Fields.PRODUCT_MAX_VERSION);
                    KitHelper.this.print("gatewayUpdate productId : " + strOptString + " --- productMaxVersion : " + iOptInt, KitHelper.this.TAG);
                    KitHelper kitHelper = KitHelper.this;
                    StringBuilder sbV = e.v("gatewayUpdate productId : ", strOptString, " --- local productMaxVersion : ");
                    sbV.append(KitHelper.this.getDirConfig().productVersion());
                    kitHelper.print(sbV.toString(), KitHelper.this.TAG);
                    if (strOptString == null || strOptString.length() == 0 || iOptInt <= 0) {
                        KitHelper kitHelper2 = KitHelper.this;
                        kitHelper2.print("gatewayUpdate 产品id为空，或者产品最大版本非法", kitHelper2.TAG);
                        return;
                    }
                    if (!j.b(strOptString, KitHelper.this.getDirConfig().getProductId())) {
                        KitHelper kitHelper3 = KitHelper.this;
                        kitHelper3.print("gatewayUpdate 产品ID不符合当前云控实例对应的产品ID", kitHelper3.TAG);
                    } else {
                        if (iOptInt <= KitHelper.this.getDirConfig().productVersion() || (dataCallback2 = dataCallback) == null) {
                            return;
                        }
                        dataCallback2.callback(strOptString + ':' + iOptInt);
                    }
                }
            });
        }
    }

    public final void syncStrategyConfig() throws JSONException {
        if (isInitialized$com_heytap_nearx_tangramconfig()) {
            StrategyHelper.INSTANCE.syncStrategyConfig(this.context, this.controller.getProductId(), getHost());
        }
    }

    public final void updateProductVersion(int version) {
        this.dirConfig.updateProductVersion$com_heytap_nearx_tangramconfig(version);
    }

    public final void loadRemoteConfigs(ConfigData configData, SourceDownRet downloadRet, TaskStat stat) {
        j.g(configData, "configData");
        int configType = configData.getConfigType();
        if (configType == 1) {
            DirConfig dirConfig = this.dirConfig;
            j.d(downloadRet);
            new DatabaseHandleCloudTask(dirConfig, downloadRet, stat).execute();
        } else if (configType == 2) {
            DirConfig dirConfig2 = this.dirConfig;
            j.d(downloadRet);
            new FileHandleCloudTask(dirConfig2, downloadRet, stat).execute();
        }
        this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configData.getConfigId(), configData.getConfigVersion());
        this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configData.getConfigId(), configData.getConfigMaxVersion());
        this.dirConfig.clearOtherConditionsConfig();
    }

    public final String convConditionToJson() {
        IIdProvider idProvider;
        IIdProvider idProvider2;
        IIdProvider idProvider3;
        IIdProvider idProvider4;
        DirConfig dirConfig = this.dirConfig;
        if (dirConfig == null) {
            return "";
        }
        MatchConditions matchConditions = dirConfig.getMatchConditions();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Fields.PRODUCT_ID_FIELD, this.dirConfig.getProductId());
            jSONObject.put(Fields.PRODUCT_MAX_VERSION_FIELD, this.dirConfig.productVersion());
            jSONObject.put("spkey", this.dirConfig.getSharePreferenceKey());
            DataSourceManager dataSourceManager = this.dataSourceManager;
            j.d(dataSourceManager);
            List<String> listCheckingList = dataSourceManager.getStateListener().checkingList();
            if (listCheckingList != null && !listCheckingList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listCheckingList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(Fields.CONFIG_CODE_FIELD, jSONArray);
            }
            JSONObject jSONObject2 = new JSONObject();
            j.d(matchConditions);
            jSONObject2.put(Fields.PROCESS_NAME_FIELD, matchConditions.getProcessName());
            jSONObject2.put(Fields.REGION_CODE_FIELD, matchConditions.getRegionCode());
            jSONObject2.put("package_name", matchConditions.getPackage_name());
            jSONObject2.put(Fields.VERSION_CODE_FIELD, matchConditions.getVersion_code());
            jSONObject2.put(Fields.BUILD_NUMBER_FIELD, matchConditions.getBuild_number());
            jSONObject2.put(Fields.CHANNEL_ID_FIELD, matchConditions.getChannel_id());
            jSONObject2.put(Fields.PLATFORM_BRAND_FIELD, matchConditions.getPlatform_brand());
            jSONObject2.put(Fields.PLATFORM_ANDROID_VERSION_FIELD, matchConditions.getPlatform_android_version());
            jSONObject2.put(Fields.PLATFORM_OS_VERSION_FIELD, matchConditions.getPlatform_os_version());
            jSONObject2.put("model", matchConditions.getModel());
            jSONObject2.put(Fields.ADG_FIELD, matchConditions.getAdg());
            jSONObject2.put(Fields.PREVIEW_FIELD, matchConditions.getPreview());
            jSONObject2.put(Fields.WIDTH_FIELD, matchConditions.getResolution_width());
            jSONObject2.put(Fields.HEIGHT_FIELD, matchConditions.getResolution_height());
            jSONObject2.put(Fields.VERSION_NAME_FIELD, matchConditions.getVersionName());
            Map<String, String> map = matchConditions.getMap();
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> it2 = map.keySet().iterator();
                j.e(it2, "null cannot be cast to non-null type kotlin.collections.Iterator<kotlin.String>");
                while (it2.hasNext()) {
                    String next = it2.next();
                    jSONObject3.put(next, map.get(next));
                }
                jSONObject2.put(Fields.CUSTOMMAP_FIELD, jSONObject3);
            }
            jSONObject.put(Fields.MATCHCONDITIONS_FIELD, jSONObject2);
            JSONObject jSONObject4 = new JSONObject();
            TangramConfigCtrl tangramConfigCtrl = this.controller;
            String duid = null;
            jSONObject4.put(Fields.IMEI_FIELD, (tangramConfigCtrl == null || (idProvider4 = tangramConfigCtrl.getIdProvider()) == null) ? null : idProvider4.getImei());
            TangramConfigCtrl tangramConfigCtrl2 = this.controller;
            jSONObject4.put(Fields.OUID_FIELD, (tangramConfigCtrl2 == null || (idProvider3 = tangramConfigCtrl2.getIdProvider()) == null) ? null : idProvider3.getOuid());
            TangramConfigCtrl tangramConfigCtrl3 = this.controller;
            jSONObject4.put(Fields.GUID_FIELD, (tangramConfigCtrl3 == null || (idProvider2 = tangramConfigCtrl3.getIdProvider()) == null) ? null : idProvider2.getGuid());
            TangramConfigCtrl tangramConfigCtrl4 = this.controller;
            if (tangramConfigCtrl4 != null && (idProvider = tangramConfigCtrl4.getIdProvider()) != null) {
                duid = idProvider.getDuid();
            }
            jSONObject4.put("duid", duid);
            jSONObject4.put(Fields.ANDROID_VERSION_FIELD, Build.VERSION.RELEASE);
            jSONObject4.put(Fields.PLATFORM_BRAND_FIELD, matchConditions.getPlatform_brand());
            jSONObject4.put("model", matchConditions.getModel());
            jSONObject4.put(Fields.OS_VERSION_FIELD, this.controller.getOSVersion());
            jSONObject.put(Fields.COMMONCONDITIONS_FIELD, jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(Fields.SDK_VERSION_CODE_FIELD, BuildConfig.SDK_VERSION_CODE);
            jSONObject5.put(Fields.HOST_URL_FIELD, getHost());
            jSONObject.put(Fields.EXTRA_PARAMS_FIELD, jSONObject5);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject.toString();
    }
}
