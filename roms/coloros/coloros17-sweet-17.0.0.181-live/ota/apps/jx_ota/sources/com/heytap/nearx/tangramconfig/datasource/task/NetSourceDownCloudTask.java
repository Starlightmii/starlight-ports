package com.heytap.nearx.tangramconfig.datasource.task;

import com.allawn.cryptography.entity.ExceptionCode;
import com.heytap.baselib.utils.SecurityUtils;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.net.ICloudHttpClient;
import com.heytap.nearx.tangramconfig.net.IRequest;
import com.heytap.nearx.tangramconfig.net.IResponse;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\b*\u0001'\u0018\u0000 -2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/NetSourceDownCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "client", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "configItem", "", "publicKey", "", "retryTimeOut", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;Ljava/lang/String;I)V", "downloadFile", "()Ljava/lang/String;", "filePath", "Lkotlin/Pair;", "", "checkAndCopyFile", "(Ljava/lang/String;)Lkotlin/Pair;", "configId", "execute", "()Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "Lkotlin/n;", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "process", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "Ljava/lang/String;", "I", "com/heytap/nearx/tangramconfig/datasource/task/NetSourceDownCloudTask$logic$2$1", "logic$delegate", "Lkotlin/Lazy;", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/NetSourceDownCloudTask$logic$2$1;", "logic", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NetSourceDownCloudTask implements ICloudStepTask<UpdateConfigItem, SourceDownRet> {
    public static final int CONFIG_CODE_LEN_BYTES = 2;
    public static final int CONFIG_CODE_VERSION_BYTES = 4;
    public static final int CONFIG_TYPE_BYTES = 1;
    private final ICloudHttpClient client;
    private final UpdateConfigItem configItem;
    private final DirConfig dirConfig;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final String publicKey;
    private final int retryTimeOut;
    private final TaskStat stat;

    public NetSourceDownCloudTask(DirConfig dirConfig, ICloudHttpClient client, TaskStat taskStat, UpdateConfigItem configItem, String publicKey, int i9) {
        j.g(dirConfig, "dirConfig");
        j.g(client, "client");
        j.g(configItem, "configItem");
        j.g(publicKey, "publicKey");
        this.dirConfig = dirConfig;
        this.client = client;
        this.stat = taskStat;
        this.configItem = configItem;
        this.publicKey = publicKey;
        this.retryTimeOut = i9;
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.NetSourceDownCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.NetSourceDownCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<UpdateConfigItem, SourceDownRet>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.NetSourceDownCloudTask$logic$2.1
                };
            }
        });
    }

    private final Pair<Boolean, String> checkAndCopyFile(String filePath) {
        if (filePath != null) {
            try {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.setStep$default(taskStat, 1, null, 2, null);
                }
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
                if (SecurityUtils.ECDSA.INSTANCE.verify(byteArray2, byteArray, this.publicKey)) {
                    String strFilePath$default = IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigId(), i10, 0, "temp_config", 4, null);
                    BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(strFilePath$default)));
                    buffer2.write(byteArray2);
                    buffer2.flush();
                    buffer2.close();
                    new File(filePath).delete();
                    return new Pair<>(Boolean.TRUE, strFilePath$default);
                }
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    TaskStat.setStep$default(taskStat2, Const.STEP_CHECK_UPDATE_FAILED, null, 2, null);
                }
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.onException(new IllegalArgumentException("配置项文件头部签名校验失败....请检查下载配置项文件是否正常"));
                }
                return new Pair<>(Boolean.FALSE, null);
            } catch (Exception e3) {
                TaskStat taskStat4 = this.stat;
                if (taskStat4 != null) {
                    taskStat4.onException(e3);
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    private final String downloadFile() {
        try {
            String str = this.configItem.url;
            if (str != null) {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.setStep$default(taskStat, 0, null, 2, null);
                }
                IRequest.Builder builderUrl = new IRequest.Builder().url(str);
                int i9 = this.retryTimeOut;
                if (i9 > 30000) {
                    i9 = 30000;
                }
                IResponse iResponseSendRequest = this.client.sendRequest(builderUrl.setTimeOut(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, i9, -1).build());
                if (iResponseSendRequest.isSuccess()) {
                    DirConfig dirConfig = this.dirConfig;
                    String str2 = this.configItem.config_code;
                    j.d(str2);
                    Integer num = this.configItem.version;
                    j.d(num);
                    String strFilePath$default = IFilePath.DefaultImpls.filePath$default(dirConfig, str2, num.intValue(), 0, "temp_file", 4, null);
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(strFilePath$default)));
                    byte[] bArrBody = iResponseSendRequest.body();
                    if (bArrBody != null) {
                        buffer.write(bArrBody);
                    }
                    buffer.flush();
                    buffer.close();
                    return strFilePath$default;
                }
            }
        } catch (Exception e3) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                taskStat2.onException(e3);
            }
        }
        return null;
    }

    private final NetSourceDownCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (NetSourceDownCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId */
    public String getConfigId() {
        return String.valueOf(this.configItem.config_code);
    }

    public final void enqueue(Callback<SourceDownRet> callback) {
        j.g(callback, "callback");
        getLogic().enqueue(callback);
    }

    public final SourceDownRet execute() {
        return getLogic().execute();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    public SourceDownRet process() {
        String string;
        Pair<Boolean, String> pairCheckAndCopyFile = checkAndCopyFile(downloadFile());
        boolean zBooleanValue = pairCheckAndCopyFile.component1().booleanValue();
        String strComponent2 = pairCheckAndCopyFile.component2();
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
        ByteString byteString = this.configItem.content;
        if (byteString != null) {
            j.d(byteString);
            string = byteString.toString();
        } else {
            string = "";
        }
        return new SourceDownRet(zBooleanValue, strComponent2, new ConfigData(str, iIntValue, iIntValue2, iIntValue3, string));
    }

    public /* synthetic */ NetSourceDownCloudTask(DirConfig dirConfig, ICloudHttpClient iCloudHttpClient, TaskStat taskStat, UpdateConfigItem updateConfigItem, String str, int i9, int i10, f fVar) {
        this(dirConfig, iCloudHttpClient, (i10 & 4) != 0 ? null : taskStat, updateConfigItem, (i10 & 16) != 0 ? "" : str, (i10 & 32) != 0 ? 30000 : i9);
    }
}
