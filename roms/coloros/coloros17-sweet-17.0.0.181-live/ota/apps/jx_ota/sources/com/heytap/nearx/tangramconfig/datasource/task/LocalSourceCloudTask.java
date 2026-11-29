package com.heytap.nearx.tangramconfig.datasource.task;

import com.heytap.baselib.utils.SecurityUtils;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.c;
import okio.BufferedSink;
import okio.BufferedSource;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0001\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/LocalSourceCloudTask;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Ljava/io/InputStream;", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "inputStream", "", "publicKey", "Lkotlin/Function1;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "newTrace", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Ljava/io/InputStream;Ljava/lang/String;Lsf/b;)V", "checkAndCopyStream", "(Ljava/io/InputStream;)Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "configId", "()Ljava/lang/String;", "execute", "()Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "Lkotlin/n;", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "process", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Ljava/io/InputStream;", "Ljava/lang/String;", "Lsf/b;", "com/heytap/nearx/tangramconfig/datasource/task/LocalSourceCloudTask$logic$2$1", "logic$delegate", "Lkotlin/Lazy;", "getLogic", "()Lcom/heytap/nearx/tangramconfig/datasource/task/LocalSourceCloudTask$logic$2$1;", "logic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LocalSourceCloudTask implements ICloudStepTask<InputStream, SourceDownRet> {
    private String configId;
    private final DirConfig dirConfig;
    private final InputStream inputStream;

    /* JADX INFO: renamed from: logic$delegate, reason: from kotlin metadata */
    private final Lazy logic;
    private final b newTrace;
    private final String publicKey;

    public LocalSourceCloudTask(DirConfig dirConfig, InputStream inputStream, String publicKey, b newTrace) {
        j.g(dirConfig, "dirConfig");
        j.g(inputStream, "inputStream");
        j.g(publicKey, "publicKey");
        j.g(newTrace, "newTrace");
        this.dirConfig = dirConfig;
        this.inputStream = inputStream;
        this.publicKey = publicKey;
        this.newTrace = newTrace;
        this.configId = "";
        this.logic = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.LocalSourceCloudTask$logic$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.nearx.tangramconfig.datasource.task.LocalSourceCloudTask$logic$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new RealExecutor<InputStream, SourceDownRet>(this.this$0) { // from class: com.heytap.nearx.tangramconfig.datasource.task.LocalSourceCloudTask$logic$2.1
                };
            }
        });
    }

    private final ConfigTrace checkAndCopyStream(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(inputStream));
                buffer.readShort();
                buffer.readShort();
                int i9 = buffer.readInt();
                short s3 = buffer.readShort();
                byte[] byteArray = buffer.readByteArray(s3);
                int i10 = buffer.readInt();
                byte b4 = buffer.readByte();
                byte[] byteArray2 = buffer.readByteArray(((i9 - 2) - s3) - 5);
                byte[] byteArray3 = buffer.readByteArray();
                buffer.close();
                String str = new String(byteArray, c.f10965a);
                this.configId = str;
                if (this.dirConfig.isAssetsHandled$com_heytap_nearx_tangramconfig(str, i10)) {
                    return null;
                }
                int iConfigVersion$default = DirConfig.configVersion$default(this.dirConfig, this.configId, 0, 2, null);
                String strFilePath$default = IFilePath.DefaultImpls.filePath$default(this.dirConfig, this.configId, iConfigVersion$default, b4, null, 8, null);
                if (iConfigVersion$default >= i10 && new File(strFilePath$default).exists()) {
                    ConfigTrace configTrace = (ConfigTrace) this.newTrace.invoke(this.configId);
                    configTrace.setConfigType(b4);
                    configTrace.setConfigVersion(iConfigVersion$default);
                    configTrace.setConfigPath(strFilePath$default);
                    return null;
                }
                if (!SecurityUtils.ECDSA.INSTANCE.verify(byteArray3, byteArray2, this.publicKey)) {
                    return null;
                }
                String strFilePath$default2 = IFilePath.DefaultImpls.filePath$default(this.dirConfig, this.configId, i10, 0, "temp_config", 4, null);
                BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(strFilePath$default2)));
                buffer2.write(byteArray3);
                buffer2.flush();
                buffer2.close();
                Object objInvoke = this.newTrace.invoke(this.configId);
                ConfigTrace configTrace2 = (ConfigTrace) objInvoke;
                configTrace2.setConfigType(b4);
                configTrace2.setConfigVersion(i10);
                configTrace2.setConfigPath(strFilePath$default2);
                configTrace2.getDirConfig().markAssetsHandled$com_heytap_nearx_tangramconfig(configTrace2.getConfigId(), i10);
                return (ConfigTrace) objInvoke;
            } catch (Exception unused) {
            } finally {
                inputStream.close();
            }
        }
        return null;
    }

    private final LocalSourceCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (LocalSourceCloudTask$logic$2.AnonymousClass1) this.logic.getValue();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudStepTask
    /* JADX INFO: renamed from: configId, reason: from getter */
    public String getConfigId() {
        return this.configId;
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
    public SourceDownRet process() throws IOException {
        ConfigTrace configTraceCheckAndCopyStream = checkAndCopyStream(this.inputStream);
        return configTraceCheckAndCopyStream == null ? new SourceDownRet(false, "", null) : new SourceDownRet(true, configTraceCheckAndCopyStream.getConfigPath(), new ConfigData(configTraceCheckAndCopyStream.getConfigId(), configTraceCheckAndCopyStream.getConfigType(), configTraceCheckAndCopyStream.getConfigVersion(), 0, null));
    }

    public /* synthetic */ LocalSourceCloudTask(DirConfig dirConfig, InputStream inputStream, String str, b bVar, int i9, f fVar) {
        this(dirConfig, inputStream, (i9 & 4) != 0 ? "" : str, bVar);
    }
}
