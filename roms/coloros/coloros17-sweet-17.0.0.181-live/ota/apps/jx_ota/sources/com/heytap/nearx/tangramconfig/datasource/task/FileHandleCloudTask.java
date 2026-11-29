package com.heytap.nearx.tangramconfig.datasource.task;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.io.File;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.GzipSource;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u001b\u0010\u0019\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/FileHandleCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", ClientDataEntity.COL_DATA, "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;)V", "configName", "()Ljava/lang/String;", "inData", "Ljava/io/File;", "decompress", "(Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;)Ljava/io/File;", "configFile", "Lkotlin/n;", "onConfigure", "(Ljava/io/File;)V", "configId", "execute", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "process", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem$delegate", "Lkotlin/Lazy;", "getConfigItem", "()Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem", "com/heytap/nearx/tangramconfig/datasource/task/FileHandleCloudTask$logic$2$1", "logic$delegate", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/FileHandleCloudTask$logic$2$1;", "logic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileHandleCloudTask implements ICloudStepTask<SourceDownRet, String> {

    /* JADX INFO: renamed from: configItem$delegate, reason: from kotlin metadata */
    private final Lazy configItem;
    private final SourceDownRet data;
    private final DirConfig dirConfig;
    private AtomicBoolean isInitializing;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final TaskStat stat;

    public FileHandleCloudTask(DirConfig dirConfig, SourceDownRet data, TaskStat taskStat) {
        j.g(dirConfig, "dirConfig");
        j.g(data, "data");
        this.dirConfig = dirConfig;
        this.data = data;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask$configItem$2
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
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<SourceDownRet, String>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.FileHandleCloudTask$logic$2.1
                };
            }
        });
    }

    private final String configName() {
        return IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigItem().getConfigId(), getConfigItem().getConfigVersion(), 2, null, 8, null);
    }

    private final File decompress(SourceDownRet inData) {
        File file = new File(configName());
        if (inData.isDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, 2, null, 2, null);
            }
            if (!this.isInitializing.compareAndSet(false, true) && file.exists()) {
                File file2 = new File(inData.getTempConfigFile());
                if (file2.exists()) {
                    file2.delete();
                }
                return file;
            }
            try {
                String content = getConfigItem().getContent();
                if (content == null || content.length() == 0) {
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file));
                    String tempConfigFile = inData.getTempConfigFile();
                    j.d(tempConfigFile);
                    GzipSource gzip = Okio_api_250Kt.toGzip(Okio_api_250Kt.toSource(new File(tempConfigFile)));
                    buffer.writeAll(gzip);
                    buffer.flush();
                    buffer.close();
                    gzip.close();
                } else {
                    BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file));
                    String tempConfigFile2 = inData.getTempConfigFile();
                    j.d(tempConfigFile2);
                    Source source = Okio_api_250Kt.toSource(new File(tempConfigFile2));
                    buffer2.writeAll(source);
                    buffer2.flush();
                    buffer2.close();
                    source.close();
                }
                new File(inData.getTempConfigFile()).delete();
            } catch (Exception e3) {
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    taskStat2.onException(e3);
                }
            }
        }
        return file;
    }

    private final ConfigData getConfigItem() {
        return (ConfigData) this.configItem.getValue();
    }

    private final FileHandleCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (FileHandleCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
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
                taskStat.setStep(4, configName());
            } catch (SQLException e3) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.onException(e3);
                }
            }
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId */
    public String getConfigId() {
        return getConfigItem().getConfigId();
    }

    public final void enqueue(Callback<String> callback) {
        j.g(callback, "callback");
        getLogic().enqueue(callback);
    }

    public final String execute() {
        return getLogic().execute();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    public String process() {
        File fileDecompress = decompress(this.data);
        onConfigure(fileDecompress);
        String absolutePath = fileDecompress.getAbsolutePath();
        j.f(absolutePath, "decompress(data).let { c…le.absolutePath\n        }");
        return absolutePath;
    }

    public /* synthetic */ FileHandleCloudTask(DirConfig dirConfig, SourceDownRet sourceDownRet, TaskStat taskStat, int i9, f fVar) {
        this(dirConfig, sourceDownRet, (i9 & 4) != 0 ? null : taskStat);
    }
}
