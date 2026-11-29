package com.heytap.nearx.tangramconfig.datasource;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.Env;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.device.MatchConditions;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.heytap.nearx.tangramconfig.util.ProcessProperties;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.n;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.o;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0088\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0017H\u0000¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0017H\u0000¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0004\b(\u0010\u001bJ\r\u0010*\u001a\u00020\u0017¢\u0006\u0004\b*\u0010\u001dJ\u001f\u0010-\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0017H\u0000¢\u0006\u0004\b,\u0010%J\u001f\u0010/\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0017H\u0000¢\u0006\u0004\b.\u0010%J\u001f\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020\u0017¢\u0006\u0004\b \u00101J\u001f\u00102\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020\u0017¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0017H\u0000¢\u0006\u0004\b4\u0010\u001bJ\u000f\u00103\u001a\u00020\u0017H\u0000¢\u0006\u0004\b6\u0010\u001dJ'\u0010<\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0000¢\u0006\u0004\b:\u0010;J/\u0010>\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00172\u0006\u00107\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010?J\u001b\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010@\u001a\u000208¢\u0006\u0004\bC\u0010DJ\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A¢\u0006\u0004\bC\u0010EJ\r\u0010F\u001a\u00020\u0019¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u000208H\u0002¢\u0006\u0004\bH\u0010IJ+\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170L2\u0006\u0010J\u001a\u00020\u00172\u0006\u0010K\u001a\u000208H\u0002¢\u0006\u0004\bM\u0010NJ-\u0010R\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u00172\f\u0010P\u001a\b\u0012\u0004\u0012\u00020B0O2\u0006\u0010Q\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010Q\u001a\u000208H\u0002¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u00020\u0019*\u00020\u00062\b\b\u0002\u0010[\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010^R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010_\u001a\u0004\b`\u0010aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010_\u001a\u0004\bd\u0010aR\u0017\u0010e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010\u0016R\u0016\u0010h\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010fR\u0016\u0010i\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010fR\u0014\u0010j\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010fR\u0016\u0010k\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010fR\"\u0010l\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010f\u001a\u0004\bm\u0010\u0016\"\u0004\bn\u0010XR\u0016\u0010o\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\"\u0010q\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010I\"\u0004\bt\u0010ZR\u0016\u0010u\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010cR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001b\u0010|\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010IR\u001b\u0010\u007f\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010z\u001a\u0004\b~\u0010IR\u001e\u0010\u0082\u0001\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010z\u001a\u0005\b\u0081\u0001\u0010IR\u001d\u0010@\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010z\u001a\u0005\b\u0084\u0001\u0010IR\u001e\u0010\u0087\u0001\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010z\u001a\u0005\b\u0086\u0001\u0010I¨\u0006\u0089\u0001"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/api/IFilePath;", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/tangramconfig/Env;", "env", "", Fields.PRODUCT_ID, "configRootDir", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "matchConditions", "Lcom/heytap/common/Logger;", "logger", "", "networkChangeUpdateSwitch", Fields.PROCESS_NAME_FIELD, "matchConditiones", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/Env;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;Lcom/heytap/common/Logger;ZLjava/lang/String;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;)V", "needCompatibles", "()Z", "getProductId", "()Ljava/lang/String;", "", CommandMessage.CODE, "Lkotlin/n;", "setNetWorkChangeState", "(I)V", "getNetWorkChangeState", "()I", "getNetWorkChangeSettingState", "configId", "configVersion", "isAssetsHandled$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;I)Z", "isAssetsHandled", "markAssetsHandled$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;I)V", "markAssetsHandled", Fields.PRODUCT_MAX_VERSION, "updateProductVersion$com_heytap_nearx_tangramconfig", "updateProductVersion", "productVersion", Fields.VERSION_CODE, "updateConfigVersion$com_heytap_nearx_tangramconfig", "updateConfigVersion", "updateConfigMaxVersion$com_heytap_nearx_tangramconfig", "updateConfigMaxVersion", "defaultVersion", "(Ljava/lang/String;I)I", Fields.CONFIG_MAX_VERSION, "dimen", "updateDimen$com_heytap_nearx_tangramconfig", "updateDimen", "dimen$com_heytap_nearx_tangramconfig", "configType", "Ljava/io/File;", "configFile", "clearConfig$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;ILjava/io/File;)V", "clearConfig", "endfix", "filePath", "(Ljava/lang/String;IILjava/lang/String;)Ljava/lang/String;", "fileConfigDir", "", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "validateLocalConfigs", "(Ljava/io/File;)Ljava/util/List;", "()Ljava/util/List;", "clearOtherConditionsConfig", "()V", "createTempConfigDir", "()Ljava/io/File;", Message.TYPE, Constants.MessagerConstants.CONFIG_KEY, "Lkotlin/Pair;", "configInfo", "(ILjava/io/File;)Lkotlin/Pair;", "", "configList", "file", "validateConfig", "(ILjava/util/List;Ljava/io/File;)V", "deleteConfig", "(ILjava/io/File;)V", "name", "clearSharePreferenceCache", "(Ljava/lang/String;)V", "deleteFile", "(Ljava/io/File;)V", "tag", "print", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "getMatchConditions", "()Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "Lcom/heytap/common/Logger;", "Z", "getMatchConditiones", "mProductId", "Ljava/lang/String;", "getMProductId", "configDirName", "conditionDirName", "conditionDirNames", "databasePrefix", "sharePreferenceKey", "getSharePreferenceKey", "setSharePreferenceKey", "networkChangeState", "I", "conditionDires", "Ljava/io/File;", "getConditionDires", "setConditionDires", "isComposite", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfigSp;", "dirSp", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfigSp;", "configDir$delegate", "Lkotlin/Lazy;", "getConfigDir", "configDir", "conditionDir$delegate", "getConditionDir", "conditionDir", "conditionDirs$delegate", "getConditionDirs", "conditionDirs", "fileConfigDir$delegate", "getFileConfigDir", "tempConfigDir$delegate", "getTempConfigDir", "tempConfigDir", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DirConfig implements IFilePath {
    public static final String CONFIGID_MAX_PREF = "max_";
    private static final String CONFIG_DEFAULT = "TCG@Nearx";
    private static final String CONFIG_SUFFIX = "TCG_";
    private static final String DIMEN_KEY = "ConditionsDimen";
    private static final String DIR_DATABASE = "database";
    private static final String DIR_FILE = "files";
    private static final String DIR_TEMP = "temp";
    public static final String MMKV_PREF = "mmkv";
    private static final String NEARX = "TCG_Nearx";
    private static final String PRODUCT_KEY = "ProductVersion";
    public static final String SHARED_PREF = "shared_prefs_tcg";
    private static final String SP_SUFFIX = "tcg";

    /* JADX INFO: renamed from: conditionDir$delegate, reason: from kotlin metadata */
    private final Lazy conditionDir;
    private String conditionDirName;
    private final String conditionDirNames;
    public File conditionDires;

    /* JADX INFO: renamed from: conditionDirs$delegate, reason: from kotlin metadata */
    private final Lazy conditionDirs;

    /* JADX INFO: renamed from: configDir$delegate, reason: from kotlin metadata */
    private final Lazy configDir;
    private String configDirName;
    private final Context context;
    private String databasePrefix;
    private DirConfigSp dirSp;

    /* JADX INFO: renamed from: fileConfigDir$delegate, reason: from kotlin metadata */
    private final Lazy fileConfigDir;
    private boolean isComposite;
    private final Logger logger;
    private final String mProductId;
    private final MatchConditions matchConditiones;
    private final MatchConditions matchConditions;
    private int networkChangeState;
    private final boolean networkChangeUpdateSwitch;
    private String sharePreferenceKey;

    /* JADX INFO: renamed from: tempConfigDir$delegate, reason: from kotlin metadata */
    private final Lazy tempConfigDir;
    private static final Regex REGEX = new Regex("^TCG_Nearx_[A-Za-z0-9_-]+@\\d+$");

    public DirConfig(Context context, Env env, String productId, final String configRootDir, MatchConditions matchConditions, Logger logger, boolean z10, String processName, MatchConditions matchConditions2) {
        String string;
        String string2;
        j.g(context, "context");
        j.g(env, "env");
        j.g(productId, "productId");
        j.g(configRootDir, "configRootDir");
        j.g(processName, "processName");
        this.context = context;
        this.matchConditions = matchConditions;
        this.logger = logger;
        this.networkChangeUpdateSwitch = z10;
        this.matchConditiones = matchConditions2;
        this.mProductId = productId;
        StringBuilder sb2 = new StringBuilder(NEARX);
        sb2.append((matchConditions == null || (string2 = matchConditions.toString()) == null) ? null : UtilsKt.md5(string2));
        this.conditionDirName = sb2.toString();
        StringBuilder sb3 = new StringBuilder(NEARX);
        sb3.append((matchConditions2 == null || (string = matchConditions2.toString()) == null) ? null : UtilsKt.md5(string));
        this.conditionDirNames = sb3.toString();
        this.networkChangeState = -1;
        processName = processName.length() <= 0 ? ProcessProperties.INSTANCE.getProcessName(context) : processName;
        StringBuilder sb4 = new StringBuilder(CONFIG_SUFFIX);
        sb4.append(productId);
        sb4.append('_');
        sb4.append(processName);
        sb4.append(env.isDebug() ? "_test" : "");
        this.configDirName = sb4.toString();
        StringBuilder sb5 = new StringBuilder("TCG_Nearx_");
        sb5.append(this.configDirName);
        sb5.append('_');
        this.databasePrefix = e.o(sb5, this.conditionDirName, '_');
        this.sharePreferenceKey = "TCG@Nearx_" + UtilsKt.md5(this.configDirName) + '_' + this.conditionDirName;
        StringBuilder sb6 = new StringBuilder("create configDirName : ");
        sb6.append(this.configDirName);
        print$default(this, sb6.toString(), null, 1, null);
        print$default(this, "create databasePrefix : " + this.databasePrefix, null, 1, null);
        print$default(this, "create sharePreferenceKey : " + this.sharePreferenceKey, null, 1, null);
        this.dirSp = new DirConfigSp(context, this.sharePreferenceKey);
        this.configDir = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfig$configDir$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                if (configRootDir.length() <= 0) {
                    return this.context.getDir(this.configDirName, 0);
                }
                File file = new File(configRootDir + File.separator + this.configDirName);
                DirConfig dirConfig = this;
                if (file.exists() || file.mkdirs()) {
                    return file;
                }
                DirConfig.print$default(dirConfig, "create Dir[" + file + "] failed.., use Default Dir", null, 1, null);
                StringBuilder sb7 = new StringBuilder("create 000 configDirName : ");
                sb7.append(dirConfig.configDirName);
                DirConfig.print$default(dirConfig, sb7.toString(), null, 1, null);
                return dirConfig.context.getDir(dirConfig.configDirName, 0);
            }
        });
        this.conditionDir = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfig$conditionDir$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                DirConfig dirConfig = this.this$0;
                StringBuilder sb7 = new StringBuilder("create condition dir : ");
                sb7.append(this.this$0.getConfigDir());
                String str = File.separator;
                sb7.append(str);
                sb7.append(this.this$0.conditionDirName);
                DirConfig.print$default(dirConfig, sb7.toString(), null, 1, null);
                File file = new File(this.this$0.getConfigDir() + str + this.this$0.conditionDirName);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.conditionDirs = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfig$conditionDirs$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                DirConfig dirConfig = this.this$0;
                StringBuilder sb7 = new StringBuilder("create condition dir : ");
                sb7.append(this.this$0.getConfigDir());
                String str = File.separator;
                sb7.append(str);
                sb7.append(this.this$0.conditionDirNames);
                DirConfig.print$default(dirConfig, sb7.toString(), null, 1, null);
                File file = new File(this.this$0.getConfigDir() + str + this.this$0.conditionDirNames);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.fileConfigDir = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfig$fileConfigDir$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                DirConfig dirConfig = this.this$0;
                StringBuilder sb7 = new StringBuilder("create fileConfigDir : ");
                sb7.append(this.this$0.getConditionDires());
                String str = File.separator;
                DirConfig.print$default(dirConfig, e.p(sb7, str, "files"), null, 1, null);
                File file = new File(this.this$0.getConditionDires() + str + "files");
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.tempConfigDir = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.DirConfig$tempConfigDir$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final File mo43invoke() {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.this$0.getConditionDires());
                File file = new File(e.p(sb7, File.separator, "temp"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                return file;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearConfig$lambda$5(String configId, File file, String name) {
        j.g(configId, "$configId");
        j.f(name, "name");
        return new Regex(dc.a.u("^TCG_Nearx_", configId, "@\\d+$")).matches(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearOtherConditionsConfig$lambda$26(DirConfig this$0, File file, String name) {
        j.g(this$0, "this$0");
        j.f(name, "name");
        if (!v.U(name, "TCG@Nearx_" + UtilsKt.md5(this$0.configDirName) + '_', false)) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this$0.sharePreferenceKey);
        sb2.append(".xml");
        return !name.equals(sb2.toString());
    }

    private final void clearSharePreferenceCache(String name) {
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(name, 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    private final Pair<String, Integer> configInfo(int type, File config) {
        String name = config.getName();
        j.f(name, "config.name");
        String strSubstring = name.substring(((type == 2 || type == 3) ? "TCG_Nearx_" : this.databasePrefix).length());
        j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        List listR0 = o.r0(strSubstring, new String[]{"@"});
        Object objA0 = n.A0(listR0);
        Integer numW = v.W((String) n.E0(listR0));
        return new Pair<>(objA0, Integer.valueOf(numW != null ? numW.intValue() : 0));
    }

    public static /* synthetic */ int configMaxVersion$default(DirConfig dirConfig, String str, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = Integer.MIN_VALUE;
        }
        return dirConfig.configMaxVersion(str, i9);
    }

    public static /* synthetic */ int configVersion$default(DirConfig dirConfig, String str, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = Integer.MIN_VALUE;
        }
        return dirConfig.configVersion(str, i9);
    }

    private final File createTempConfigDir() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getConditionDires());
        File file = new File(e.p(sb2, File.separator, DIR_TEMP));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private final void deleteConfig(int configType, File configFile) {
        if (configType == 1) {
            this.context.deleteDatabase(configFile.getName());
        } else {
            configFile.delete();
        }
    }

    private final void deleteFile(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File it : fileArrListFiles) {
                j.f(it, "it");
                deleteFile(it);
            }
        }
        file.delete();
    }

    private final File getConditionDir() {
        return (File) this.conditionDir.getValue();
    }

    private final File getConditionDirs() {
        return (File) this.conditionDirs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getConfigDir() {
        Object value = this.configDir.getValue();
        j.f(value, "<get-configDir>(...)");
        return (File) value;
    }

    private final File getFileConfigDir() {
        return (File) this.fileConfigDir.getValue();
    }

    private final File getTempConfigDir() {
        return (File) this.tempConfigDir.getValue();
    }

    private final void print(String str, String str2) {
        Logger logger = this.logger;
        if (logger != null) {
            Logger.d$default(logger, str2, str, null, null, 12, null);
        }
    }

    public static /* synthetic */ void print$default(DirConfig dirConfig, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str2 = "DirData";
        }
        dirConfig.print(str, str2);
    }

    private final void validateConfig(int type, List<ConfigData> configList, File file) {
        Object next;
        Pair<String, Integer> pairConfigInfo = configInfo(type, file);
        String strComponent1 = pairConfigInfo.component1();
        int iIntValue = pairConfigInfo.component2().intValue();
        Iterator<T> it = configList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!j.b(((ConfigData) next).getConfigId(), strComponent1));
        ConfigData configData = (ConfigData) next;
        if (configData == null) {
            configList.add(new ConfigData(strComponent1, type, iIntValue, 0, null));
            return;
        }
        if (configData.getConfigVersion() >= iIntValue) {
            print$default(this, "delete old data source(" + type + "): " + configData, null, 1, null);
            deleteConfig(type, file);
            return;
        }
        File file2 = new File(IFilePath.DefaultImpls.filePath$default(this, strComponent1, configData.getConfigVersion(), type, null, 8, null));
        deleteConfig(type, file2);
        print$default(this, "delete old data source(" + type + "): " + file2, null, 1, null);
        configList.add(0, new ConfigData(strComponent1, type, iIntValue, 0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean validateLocalConfigs$lambda$14(File file) {
        String name = file.getName();
        j.f(name, "file.name");
        return o.a0(name, NEARX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean validateLocalConfigs$lambda$9(File file) {
        String name = file.getName();
        j.f(name, "file.name");
        return o.a0(name, NEARX);
    }

    public final void clearConfig$com_heytap_nearx_tangramconfig(String configId, int configType, File configFile) {
        File[] fileArrListFiles;
        j.g(configId, "configId");
        j.g(configFile, "configFile");
        int i9 = 0;
        if (configType == 1) {
            String[] strArrDatabaseList = this.context.databaseList();
            j.f(strArrDatabaseList, "context.databaseList()");
            ArrayList<String> arrayList = new ArrayList();
            int length = strArrDatabaseList.length;
            while (i9 < length) {
                String name = strArrDatabaseList[i9];
                j.f(name, "name");
                if (new Regex(e.q(new StringBuilder("^"), this.databasePrefix, configId, "@\\d+$")).matches(name)) {
                    arrayList.add(name);
                }
                i9++;
            }
            for (String str : arrayList) {
                this.context.deleteDatabase(str);
                print$default(this, "delete old data source(" + configType + "): " + str, null, 1, null);
            }
        } else {
            File parentFile = configFile.getParentFile();
            if (parentFile != null && (fileArrListFiles = parentFile.listFiles(new b(configId, 0))) != null) {
                int length2 = fileArrListFiles.length;
                while (i9 < length2) {
                    File file = fileArrListFiles[i9];
                    file.delete();
                    print$default(this, "delete old data source(" + configType + "): " + file, null, 1, null);
                    i9++;
                }
            }
        }
        this.dirSp.remove(configId);
        this.dirSp.remove(CONFIGID_MAX_PREF.concat(configId));
    }

    public final void clearOtherConditionsConfig() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = getConfigDir().listFiles();
        j.f(fileArrListFiles2, "configDir.listFiles()");
        ArrayList<File> arrayList = new ArrayList();
        for (File file : fileArrListFiles2) {
            String name = file.getName();
            j.f(name, "it.name");
            if (v.U(name, NEARX, false) && !j.b(file.getName(), this.conditionDirName)) {
                arrayList.add(file);
            }
        }
        for (File it : arrayList) {
            print$default(this, "delete other conditions file source: " + it, null, 1, null);
            j.f(it, "it");
            deleteFile(it);
        }
        String[] strArrDatabaseList = this.context.databaseList();
        j.f(strArrDatabaseList, "context.databaseList()");
        ArrayList<String> arrayList2 = new ArrayList();
        for (String name2 : strArrDatabaseList) {
            j.f(name2, "name");
            if (new Regex(e.p(new StringBuilder("TCG_Nearx_"), this.configDirName, "_\\S+@\\d+$")).matches(name2) && !new Regex(e.p(new StringBuilder("^"), this.databasePrefix, "\\S+@\\d+$")).matches(name2)) {
                arrayList2.add(name2);
            }
        }
        for (String str : arrayList2) {
            print$default(this, e.D("delete other conditions data source: ", str), null, 1, null);
            this.context.deleteDatabase(str);
        }
        File spDir = this.dirSp.getSpDir();
        if (spDir == null || (fileArrListFiles = spDir.listFiles(new b(this, 1))) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            print$default(this, "delete other conditions sharedPreference: " + file2, null, 1, null);
            DirConfigSp dirConfigSp = this.dirSp;
            Context context = this.context;
            j.f(file2, "file");
            String name3 = file2.getName();
            j.f(name3, "getName(...)");
            int iI0 = o.i0(6, name3, ".");
            if (iI0 != -1) {
                name3 = name3.substring(0, iI0);
                j.f(name3, "substring(...)");
            }
            dirConfigSp.clearSharePreferenceCache(context, name3);
            file2.delete();
        }
    }

    public final int configMaxVersion(String configId, int defaultVersion) {
        j.g(configId, "configId");
        return this.dirSp.getInt(CONFIGID_MAX_PREF.concat(configId), defaultVersion);
    }

    public final int configVersion(String configId, int defaultVersion) {
        j.g(configId, "configId");
        return this.dirSp.getInt(configId, defaultVersion);
    }

    public final int dimen$com_heytap_nearx_tangramconfig() {
        return this.dirSp.getInt(DIMEN_KEY, 0);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IFilePath
    public String filePath(String configId, int configVersion, int configType, String endfix) {
        String absolutePath;
        j.g(configId, "configId");
        j.g(endfix, "endfix");
        String str = configId + '@' + configVersion;
        if (configType == 1) {
            absolutePath = this.context.getDatabasePath(this.databasePrefix + str).getAbsolutePath();
        } else if (configType == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getFileConfigDir());
            absolutePath = e.q(sb2, File.separator, "TCG_Nearx_", str);
        } else if (configType != 3) {
            absolutePath = createTempConfigDir() + File.separator + "TCG_Nearx_" + str + '_' + UUID.randomUUID() + '_' + endfix;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(getFileConfigDir());
            String str2 = File.separator;
            absolutePath = dc.a.i(sb3, str2, str2, "TCG_Nearx_", str);
        }
        j.f(absolutePath, "\"$configId@$configVersio…          }\n            }");
        return absolutePath;
    }

    public final File getConditionDires() {
        File file = this.conditionDires;
        if (file != null) {
            return file;
        }
        j.n("conditionDires");
        throw null;
    }

    public final String getMProductId() {
        return this.mProductId;
    }

    public final MatchConditions getMatchConditiones() {
        return this.matchConditiones;
    }

    public final MatchConditions getMatchConditions() {
        return this.matchConditions;
    }

    /* JADX INFO: renamed from: getNetWorkChangeSettingState, reason: from getter */
    public final boolean getNetworkChangeUpdateSwitch() {
        return this.networkChangeUpdateSwitch;
    }

    /* JADX INFO: renamed from: getNetWorkChangeState, reason: from getter */
    public final int getNetworkChangeState() {
        return this.networkChangeState;
    }

    public final String getProductId() {
        return this.mProductId;
    }

    public final String getSharePreferenceKey() {
        return this.sharePreferenceKey;
    }

    public final boolean isAssetsHandled$com_heytap_nearx_tangramconfig(String configId, int configVersion) {
        j.g(configId, "configId");
        return this.dirSp.getBoolean(configId + '_' + configVersion, false);
    }

    public final void markAssetsHandled$com_heytap_nearx_tangramconfig(String configId, int configVersion) {
        j.g(configId, "configId");
        this.dirSp.putBoolean(configId + '_' + configVersion, true);
    }

    public final boolean needCompatibles() {
        if (this.isComposite) {
            print$default(this, "needCompatibles needn't do it again !", null, 1, null);
            return true;
        }
        this.isComposite = true;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getConditionDir());
        String str = File.separator;
        File file = new File(e.p(sb2, str, DIR_FILE));
        setConditionDires(getConditionDir());
        File file2 = new File(getConditionDirs() + str + DIR_FILE);
        if (file.exists() && validateLocalConfigs(file) != null) {
            setConditionDires(getConditionDir());
            return false;
        }
        if (!file2.exists() || validateLocalConfigs(file2) == null) {
            setConditionDires(getConditionDir());
            return false;
        }
        LogUtils.d$default(LogUtils.INSTANCE, "DirConfig", "ready to use compatible config and direction !", null, new Object[0], 4, null);
        this.conditionDirName = this.conditionDirNames;
        setConditionDires(getConditionDirs());
        StringBuilder sb3 = new StringBuilder("TCG_Nearx_");
        sb3.append(this.configDirName);
        sb3.append('_');
        this.databasePrefix = e.o(sb3, this.conditionDirName, '_');
        String str2 = "TCG@Nearx_" + UtilsKt.md5(this.configDirName) + '_' + this.conditionDirName;
        this.sharePreferenceKey = str2;
        this.dirSp = new DirConfigSp(this.context, str2);
        return true;
    }

    public final int productVersion() {
        return this.dirSp.getInt(PRODUCT_KEY, 0);
    }

    public final void setConditionDires(File file) {
        j.g(file, "<set-?>");
        this.conditionDires = file;
    }

    public final void setNetWorkChangeState(int code) {
        this.networkChangeState = code;
    }

    public final void setSharePreferenceKey(String str) {
        j.g(str, "<set-?>");
        this.sharePreferenceKey = str;
    }

    public final void updateConfigMaxVersion$com_heytap_nearx_tangramconfig(String configId, int versionCode) {
        j.g(configId, "configId");
        this.dirSp.putInt(CONFIGID_MAX_PREF.concat(configId), versionCode);
    }

    public final void updateConfigVersion$com_heytap_nearx_tangramconfig(String configId, int versionCode) {
        j.g(configId, "configId");
        this.dirSp.putInt(configId, versionCode);
    }

    public final void updateDimen$com_heytap_nearx_tangramconfig(int dimen) {
        this.dirSp.putInt(DIMEN_KEY, dimen);
    }

    public final void updateProductVersion$com_heytap_nearx_tangramconfig(int productMaxVersion) {
        this.dirSp.putInt(PRODUCT_KEY, productMaxVersion);
        print("update product version. {ProductVersion -> " + productMaxVersion + '}', "DataSource");
    }

    public final List<ConfigData> validateLocalConfigs(File fileConfigDir) {
        j.g(fileConfigDir, "fileConfigDir");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        File[] fileArrListFiles = fileConfigDir.listFiles(new c(1));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                print$default(this, ">> local cached fileConfig is " + file, null, 1, null);
                if (file.isFile()) {
                    validateConfig(2, copyOnWriteArrayList, file);
                } else {
                    validateConfig(3, copyOnWriteArrayList, file);
                }
            }
        }
        String[] strArrDatabaseList = this.context.databaseList();
        j.f(strArrDatabaseList, "context.databaseList()");
        ArrayList arrayList = new ArrayList();
        for (String name : strArrDatabaseList) {
            j.f(name, "name");
            if (new Regex(e.p(new StringBuilder("^"), this.databasePrefix, "\\S+@\\d+$")).matches(name)) {
                arrayList.add(name);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            validateConfig(1, copyOnWriteArrayList, new File((String) it.next()));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (hashSet.add(((ConfigData) obj).getConfigId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<ConfigData> validateLocalConfigs() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        File[] fileArrListFiles = getFileConfigDir().listFiles(new c(0));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                print$default(this, ">> local cached fileConfig is " + file, null, 1, null);
                if (file.isFile()) {
                    validateConfig(2, copyOnWriteArrayList, file);
                } else {
                    validateConfig(3, copyOnWriteArrayList, file);
                }
            }
        }
        String[] strArrDatabaseList = this.context.databaseList();
        j.f(strArrDatabaseList, "context.databaseList()");
        ArrayList arrayList = new ArrayList();
        for (String name : strArrDatabaseList) {
            j.f(name, "name");
            if (new Regex(e.p(new StringBuilder("^"), this.databasePrefix, "\\S+@\\d+$")).matches(name)) {
                arrayList.add(name);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            validateConfig(1, copyOnWriteArrayList, new File((String) it.next()));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (hashSet.add(((ConfigData) obj).getConfigId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public /* synthetic */ DirConfig(Context context, Env env, String str, String str2, MatchConditions matchConditions, Logger logger, boolean z10, String str3, MatchConditions matchConditions2, int i9, f fVar) {
        this(context, (i9 & 2) != 0 ? Env.TEST : env, str, str2, (i9 & 16) != 0 ? null : matchConditions, (i9 & 32) != 0 ? null : logger, z10, (i9 & 128) != 0 ? "" : str3, (i9 & 256) != 0 ? null : matchConditions2);
    }
}
