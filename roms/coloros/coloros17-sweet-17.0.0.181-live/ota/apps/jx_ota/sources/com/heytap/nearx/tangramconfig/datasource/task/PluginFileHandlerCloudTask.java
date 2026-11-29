package com.heytap.nearx.tangramconfig.datasource.task;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.bean.PluginInfo;
import com.heytap.nearx.tangramconfig.bean.TapManifest;
import com.heytap.nearx.tangramconfig.datasource.c;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.io.b;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.GzipSource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001.\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/PluginFileHandlerCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "Lcom/heytap/nearx/tangramconfig/api/IFilePath;", "dirConfig", ClientDataEntity.COL_DATA, "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "<init>", "(Lcom/heytap/nearx/tangramconfig/api/IFilePath;Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;)V", "", "configName", "()Ljava/lang/String;", "zipFileName", "inData", "Ljava/io/File;", "decompress", "(Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;)Ljava/io/File;", "configFile", "Lkotlin/n;", "onConfigure", "(Ljava/io/File;)V", "file", "convertTapManifest", "(Ljava/io/File;)Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "execute", "()Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "configId", "process", "Lcom/heytap/nearx/tangramconfig/api/IFilePath;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem$delegate", "Lkotlin/Lazy;", "getConfigItem", "()Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem", "com/heytap/nearx/tangramconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1", "logic$delegate", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1;", "logic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PluginFileHandlerCloudTask implements ICloudStepTask<SourceDownRet, TapManifest> {

    /* JADX INFO: renamed from: configItem$delegate, reason: from kotlin metadata */
    private final Lazy configItem;
    private final SourceDownRet data;
    private final IFilePath dirConfig;
    private AtomicBoolean isInitializing;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final TaskStat stat;

    public PluginFileHandlerCloudTask(IFilePath dirConfig, SourceDownRet data, TaskStat taskStat) {
        j.g(dirConfig, "dirConfig");
        j.g(data, "data");
        this.dirConfig = dirConfig;
        this.data = data;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask$configItem$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final ConfigData mo43invoke() {
                ConfigData updateConfig = this.this$0.data.getUpdateConfig();
                j.d(updateConfig);
                return updateConfig;
            }
        });
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<SourceDownRet, TapManifest>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask$logic$2.1
                };
            }
        });
    }

    private final String configName() {
        return IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigItem().getConfigId() + "_plugin_temp", getConfigItem().getConfigVersion(), 2, null, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    private final TapManifest convertTapManifest(File file) throws IOException {
        File file2;
        TapManifest tapManifest;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (!file.exists() || !file.isDirectory()) {
            return new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        File[] fileArrListFiles = file.listFiles(new c(2));
        int i9 = 0;
        if (fileArrListFiles == null) {
            file2 = null;
        } else {
            if (fileArrListFiles.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            file2 = fileArrListFiles[0];
        }
        if (file2 == null || !file2.canRead()) {
            tapManifest = null;
        } else {
            byte[] bArrC = b.c(file2);
            if (bArrC.length == 0) {
                tapManifest = null;
            } else {
                tapManifest = TapManifest.ADAPTER.decode(bArrC);
            }
        }
        if (tapManifest == null) {
            tapManifest = new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        List<PluginInfo> pluginList = tapManifest.getPluginList();
        if (pluginList == null || pluginList.isEmpty()) {
            return new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        for (PluginInfo pluginInfo : tapManifest.getPluginList()) {
            String md5 = pluginInfo.getMd5();
            if (md5 == null || md5.length() == 0) {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    taskStat.onException(new RuntimeException("TapManifest中" + pluginInfo.getPluginName() + "插件文件MD5值为空...请检查TapManifest文件!"));
                }
                return new TapManifest(null, null, null, null, null, null, null, 127, null);
            }
            String md6 = pluginInfo.getMd5();
            j.d(md6);
            copyOnWriteArrayList.add(md6);
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            ArrayList arrayList = new ArrayList();
            for (File file3 : fileArrListFiles2) {
                if (!j.b(file3.getName(), Const.TAPMANIFEST)) {
                    arrayList.add(file3);
                }
            }
            for (Object obj : arrayList) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    o.t0();
                    throw null;
                }
                File pluginFile = (File) obj;
                j.f(pluginFile, "pluginFile");
                String strMd5 = UtilsKt.md5(pluginFile);
                if (!copyOnWriteArrayList.contains(strMd5)) {
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        TaskStat.setStep$default(taskStat2, -6, null, 2, null);
                    }
                    TaskStat taskStat3 = this.stat;
                    if (taskStat3 != null) {
                        taskStat3.onException(new RuntimeException(pluginFile.getName() + "文件MD5值校验失败，" + pluginFile.getName() + " MD5：" + strMd5 + " PluginInfo MD5：" + copyOnWriteArrayList + " ...请检查插件文件！"));
                    }
                    return new TapManifest(null, null, null, null, null, null, null, 127, null);
                }
                i9 = i10;
            }
        }
        return tapManifest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean convertTapManifest$lambda$2(File file) {
        return j.b(file.getName(), Const.TAPMANIFEST);
    }

    private final File decompress(SourceDownRet inData) {
        File file = new File(configName());
        File file2 = new File(zipFileName());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (inData.isDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, 2, null, 2, null);
            }
            if (!this.isInitializing.compareAndSet(false, true) && file.exists()) {
                File file3 = new File(inData.getTempConfigFile());
                if (file3.exists()) {
                    file3.delete();
                }
                return file;
            }
            try {
                BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file));
                String tempConfigFile = inData.getTempConfigFile();
                j.d(tempConfigFile);
                GzipSource gzip = Okio_api_250Kt.toGzip(Okio_api_250Kt.toSource(new File(tempConfigFile)));
                buffer.writeAll(gzip);
                buffer.flush();
                buffer.close();
                gzip.close();
                new File(inData.getTempConfigFile()).delete();
                if (UtilsKt.unzip(file, file2, this.stat)) {
                    file.delete();
                }
            } catch (Exception e3) {
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    taskStat2.onException(e3);
                }
            }
        }
        return file2;
    }

    private final ConfigData getConfigItem() {
        return (ConfigData) this.configItem.getValue();
    }

    private final PluginFileHandlerCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (PluginFileHandlerCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
    }

    private final void onConfigure(File configFile) {
        TaskStat taskStat;
        if (configFile.exists()) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                TaskStat.setStep$default(taskStat2, 3, null, 2, null);
            }
            try {
                configFile.setWritable(true);
                this.isInitializing.set(false);
                if (!configFile.canRead() || (taskStat = this.stat) == null) {
                    return;
                }
                taskStat.setStep(4, configFile.getAbsolutePath());
            } catch (SQLException e3) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.onException(e3);
                }
            }
        }
    }

    private final String zipFileName() {
        return IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigItem().getConfigId(), getConfigItem().getConfigVersion(), 3, null, 8, null);
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId */
    public String getConfigId() {
        return getConfigItem().getConfigId();
    }

    public final void enqueue(Callback<TapManifest> callback) {
        j.g(callback, "callback");
        getLogic().enqueue(callback);
    }

    public final TapManifest execute() {
        return getLogic().execute();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    public TapManifest process() throws IOException {
        File fileDecompress = decompress(this.data);
        TapManifest tapManifestConvertTapManifest = convertTapManifest(fileDecompress);
        if (!tapManifestConvertTapManifest.getPluginList().isEmpty()) {
            onConfigure(fileDecompress);
        }
        return tapManifestConvertTapManifest;
    }

    public /* synthetic */ PluginFileHandlerCloudTask(IFilePath iFilePath, SourceDownRet sourceDownRet, TaskStat taskStat, int i9, f fVar) {
        this(iFilePath, sourceDownRet, (i9 & 4) != 0 ? null : taskStat);
    }
}
