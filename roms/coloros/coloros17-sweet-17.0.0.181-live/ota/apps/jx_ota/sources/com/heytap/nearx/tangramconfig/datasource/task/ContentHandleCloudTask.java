package com.heytap.nearx.tangramconfig.datasource.task;

import android.util.Log;
import com.heytap.baselib.utils.SecurityUtils;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.heytap.nearx.tangramconfig.util.ZipUtility;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.io.b;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/ContentHandleCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "configItem", "", "publicKey", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;Ljava/lang/String;)V", "filePath", "Lkotlin/Pair;", "", "checkAndCopyFile", "(Ljava/lang/String;)Lkotlin/Pair;", "configId", "()Ljava/lang/String;", "execute", "()Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "process", "Lokio/ByteString;", "content", "writeToFile$com_heytap_nearx_tangramconfig", "(Lokio/ByteString;)Lkotlin/Pair;", "writeToFile", "byteString", "Lkotlin/n;", "writeByteStringToFile", "(Lokio/ByteString;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "Ljava/lang/String;", "com/heytap/nearx/tangramconfig/datasource/task/ContentHandleCloudTask$logic$2$1", "logic$delegate", "Lkotlin/Lazy;", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/ContentHandleCloudTask$logic$2$1;", "logic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ContentHandleCloudTask implements ICloudStepTask<UpdateConfigItem, SourceDownRet> {
    private final UpdateConfigItem configItem;
    private final DirConfig dirConfig;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final String publicKey;
    private final TaskStat stat;

    public ContentHandleCloudTask(DirConfig dirConfig, TaskStat taskStat, UpdateConfigItem configItem, String publicKey) {
        j.g(dirConfig, "dirConfig");
        j.g(configItem, "configItem");
        j.g(publicKey, "publicKey");
        this.dirConfig = dirConfig;
        this.stat = taskStat;
        this.configItem = configItem;
        this.publicKey = publicKey;
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.ContentHandleCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.ContentHandleCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<UpdateConfigItem, SourceDownRet>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.ContentHandleCloudTask$logic$2.1
                };
            }
        });
    }

    private final Pair<Boolean, String> checkAndCopyFile(String filePath) {
        if (filePath != null) {
            try {
                Log.e("CloudConfig", "checkAndCopyFile Const.STEP_VERIFY : 1");
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.setStep$default(taskStat, 1, null, 2, null);
                }
                BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(new File(filePath)));
                Log.e("CloudConfig", "checkAndCopyFile Const.STEP_VERIFY : 000");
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
                Log.e("CloudConfig", "checkAndCopyFile Const.STEP_VERIFY : 111");
                if (!SecurityUtils.ECDSA.INSTANCE.verify(byteArray2, byteArray, this.publicKey)) {
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        TaskStat.setStep$default(taskStat2, Const.STEP_CHECK_UPDATE_FAILED, null, 2, null);
                    }
                    TaskStat taskStat3 = this.stat;
                    if (taskStat3 != null) {
                        taskStat3.onException(new IllegalArgumentException("配置项文件头部签名校验失败....请检查下载配置项文件是否正常"));
                    }
                    return new Pair<>(Boolean.FALSE, null);
                }
                Log.e("CloudConfig", "checkAndCopyFile Const.STEP_VERIFY : 222");
                String strFilePath$default = IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigId(), i10, 0, "temp_config", 4, null);
                Log.e("CloudConfig", "checkAndCopyFile configFileName : " + strFilePath$default);
                BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(strFilePath$default)));
                buffer2.write(byteArray2);
                buffer2.flush();
                buffer2.close();
                new File(filePath).delete();
                Log.e("CloudConfig", "checkAndCopyFile 111 configFileName : " + strFilePath$default);
                return new Pair<>(Boolean.TRUE, strFilePath$default);
            } catch (Exception e3) {
                Log.e("CloudConfig", "checkAndCopyFile Exception : " + e3.getMessage());
                TaskStat taskStat4 = this.stat;
                if (taskStat4 != null) {
                    taskStat4.onException(e3);
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    private final ContentHandleCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (ContentHandleCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId */
    public String getConfigId() {
        return String.valueOf(this.configItem.config_code);
    }

    public final SourceDownRet execute() {
        return getLogic().execute();
    }

    public final void writeByteStringToFile(ByteString byteString, String filePath) {
        j.g(byteString, "byteString");
        j.g(filePath, "filePath");
        BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(filePath)));
        try {
            buffer.write(byteString);
            b.a(buffer, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(buffer, th);
                throw th2;
            }
        }
    }

    public final Pair<Boolean, String> writeToFile$com_heytap_nearx_tangramconfig(ByteString content) {
        j.g(content, "content");
        DirConfig dirConfig = this.dirConfig;
        String str = this.configItem.config_code;
        j.d(str);
        Integer num = this.configItem.version;
        j.d(num);
        String strFilePath$default = IFilePath.DefaultImpls.filePath$default(dirConfig, str, num.intValue(), 0, "temp_un_file", 4, null);
        DirConfig dirConfig2 = this.dirConfig;
        String str2 = this.configItem.config_code;
        j.d(str2);
        Integer num2 = this.configItem.version;
        j.d(num2);
        String strFilePath$default2 = IFilePath.DefaultImpls.filePath$default(dirConfig2, str2, num2.intValue(), 0, "temp_file", 4, null);
        Log.e("CloudConfig", "writeToFile configFileName : " + strFilePath$default2);
        Log.e("CloudConfig", "writeToFile content : " + content);
        Log.e("CloudConfig", "writeToFile content.toByteArray() : " + content.toByteArray());
        File file = new File(strFilePath$default);
        BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file));
        try {
            buffer.write(content);
            b.a(buffer, null);
            ZipUtility.zipFile(file, strFilePath$default2);
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(strFilePath$default2);
            if (file2.exists()) {
                Log.e("CloudConfig", "checkAndCopyFile " + file2.exists());
            }
            return new Pair<>(Boolean.TRUE, strFilePath$default2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(buffer, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    public SourceDownRet process() {
        String string;
        ByteString byteString = this.configItem.content;
        j.f(byteString, "configItem.content");
        Pair<Boolean, String> pairWriteToFile$com_heytap_nearx_tangramconfig = writeToFile$com_heytap_nearx_tangramconfig(byteString);
        boolean zBooleanValue = pairWriteToFile$com_heytap_nearx_tangramconfig.component1().booleanValue();
        String strComponent2 = pairWriteToFile$com_heytap_nearx_tangramconfig.component2();
        String str = this.configItem.config_code;
        j.d(str);
        Integer num = this.configItem.type;
        j.d(num);
        int iIntValue = num.intValue();
        Integer num2 = this.configItem.version;
        j.d(num2);
        int iIntValue2 = num2.intValue();
        Integer num3 = this.configItem.config_version;
        j.d(num3);
        int iIntValue3 = num3.intValue();
        ByteString byteString2 = this.configItem.content;
        if (byteString2 != null) {
            j.d(byteString2);
            string = byteString2.toString();
        } else {
            string = "";
        }
        return new SourceDownRet(zBooleanValue, strComponent2, new ConfigData(str, iIntValue, iIntValue2, iIntValue3, string));
    }

    public /* synthetic */ ContentHandleCloudTask(DirConfig dirConfig, TaskStat taskStat, UpdateConfigItem updateConfigItem, String str, int i9, f fVar) {
        this(dirConfig, (i9 & 2) != 0 ? null : taskStat, updateConfigItem, (i9 & 8) != 0 ? "" : str);
    }
}
