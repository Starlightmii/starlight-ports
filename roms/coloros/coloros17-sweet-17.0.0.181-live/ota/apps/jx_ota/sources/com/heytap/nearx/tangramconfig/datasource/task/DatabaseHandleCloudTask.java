package com.heytap.nearx.tangramconfig.datasource.task;

import android.database.sqlite.SQLiteDatabase;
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
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.GzipSource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001+\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u0019\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u001b2\u0018\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/DatabaseHandleCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lkotlin/Pair;", "", "", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", ClientDataEntity.COL_DATA, "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;)V", "databasePath", "()Ljava/lang/String;", "inData", "Ljava/io/File;", "decompress", "(Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;)Ljava/io/File;", "databaseFile", "onConfigure", "(Ljava/io/File;)Z", "configId", "execute", "()Lkotlin/Pair;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "Lkotlin/n;", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "process", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem$delegate", "Lkotlin/Lazy;", "getConfigItem", "()Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configItem", "com/heytap/nearx/tangramconfig/datasource/task/DatabaseHandleCloudTask$logic$2$1", "logic$delegate", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/DatabaseHandleCloudTask$logic$2$1;", "logic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DatabaseHandleCloudTask implements ICloudStepTask<SourceDownRet, Pair<? extends Boolean, ? extends String>> {

    /* JADX INFO: renamed from: configItem$delegate, reason: from kotlin metadata */
    private final Lazy configItem;
    private final SourceDownRet data;
    private final DirConfig dirConfig;
    private AtomicBoolean isInitializing;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final TaskStat stat;

    public DatabaseHandleCloudTask(DirConfig dirConfig, SourceDownRet data, TaskStat taskStat) {
        j.g(dirConfig, "dirConfig");
        j.g(data, "data");
        this.dirConfig = dirConfig;
        this.data = data;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask$configItem$2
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
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<SourceDownRet, Pair<? extends Boolean, ? extends String>>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.DatabaseHandleCloudTask$logic$2.1
                };
            }
        });
    }

    private final String databasePath() {
        return IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigItem().getConfigId(), getConfigItem().getConfigVersion(), getConfigItem().getConfigType(), null, 8, null);
    }

    private final File decompress(SourceDownRet inData) {
        if (inData.isDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, 2, null, 2, null);
            }
            boolean zCompareAndSet = this.isInitializing.compareAndSet(false, true);
            File file = new File(databasePath());
            if (!zCompareAndSet && file.exists()) {
                File file2 = new File(inData.getTempConfigFile());
                if (file2.exists()) {
                    file2.delete();
                }
                return file;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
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
                return file;
            } catch (Exception e3) {
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    taskStat2.onException(e3);
                }
            }
        }
        return null;
    }

    private final ConfigData getConfigItem() {
        return (ConfigData) this.configItem.getValue();
    }

    private final DatabaseHandleCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (DatabaseHandleCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
    }

    private final boolean onConfigure(File databaseFile) {
        if (databaseFile.exists()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, 3, null, 2, null);
            }
            try {
                databaseFile.setWritable(true);
                SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databaseFile.getAbsolutePath(), null, 1);
                this.isInitializing.set(false);
                if (sQLiteDatabaseOpenDatabase.isOpen()) {
                    sQLiteDatabaseOpenDatabase.close();
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        taskStat2.setStep(4, databasePath());
                    }
                    return true;
                }
            } catch (SQLException e3) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.onException(e3);
                }
            }
        }
        return false;
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId */
    public String getConfigId() {
        return getConfigItem().getConfigId();
    }

    public final void enqueue(Callback<Pair<Boolean, String>> callback) {
        j.g(callback, "callback");
        getLogic().enqueue(callback);
    }

    public final Pair<Boolean, String> execute() {
        return (Pair) getLogic().execute();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    public Pair<? extends Boolean, ? extends String> process() {
        File fileDecompress = decompress(this.data);
        return new Pair<>(Boolean.valueOf(fileDecompress != null ? onConfigure(fileDecompress) : false), databasePath());
    }

    public /* synthetic */ DatabaseHandleCloudTask(DirConfig dirConfig, SourceDownRet sourceDownRet, TaskStat taskStat, int i9, f fVar) {
        this(dirConfig, sourceDownRet, (i9 & 4) != 0 ? null : taskStat);
    }
}
