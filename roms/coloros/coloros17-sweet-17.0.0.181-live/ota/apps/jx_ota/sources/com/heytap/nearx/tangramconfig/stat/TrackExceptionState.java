package com.heytap.nearx.tangramconfig.stat;

import android.content.Context;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.track.IExceptionProcess;
import com.heytap.nearx.track.TrackExceptionCollector;
import com.heytap.nearx.visulization_assist.TrackSerializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState;", "", "context", "Landroid/content/Context;", BRPluginConfig.VERSION, "", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getVersion", "()Ljava/lang/String;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackExceptionState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile TrackExceptionState instance;
    private final Context context;
    private final String version;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", BRPluginConfig.VERSION, "Lkotlin/n;", "registerExceptionCollector", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState;", "instance", "Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState;", "getInstance", "()Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState;", "setInstance", "(Lcom/heytap/nearx/tangramconfig/stat/TrackExceptionState;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TrackExceptionState getInstance() {
            return TrackExceptionState.instance;
        }

        public final void registerExceptionCollector(Context context, String version) {
            j.g(context, "context");
            j.g(version, "version");
            if (getInstance() == null) {
                synchronized (l.a(TrackExceptionState.class)) {
                    Companion companion = TrackExceptionState.INSTANCE;
                    if (companion.getInstance() == null) {
                        companion.setInstance(new TrackExceptionState(context, version, null));
                    }
                }
            }
        }

        public final void setInstance(TrackExceptionState trackExceptionState) {
            TrackExceptionState.instance = trackExceptionState;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TrackExceptionState(Context context, String str, f fVar) {
        this(context, str);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getVersion() {
        return this.version;
    }

    private TrackExceptionState(Context context, String str) {
        this.context = context;
        this.version = str;
        TrackExceptionCollector.get(context, 20246L).setExceptionProcess(new IExceptionProcess() { // from class: com.heytap.nearx.tangramconfig.stat.TrackExceptionState.1
            @Override // com.heytap.nearx.track.IExceptionProcess
            public boolean filter(Thread p1, Throwable p6) {
                if (p6 != null) {
                    StackTraceElement[] stackTrace = p6.getStackTrace();
                    j.f(stackTrace, "it.stackTrace");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        String className = stackTraceElement.getClassName();
                        j.f(className, "stack.className");
                        if (o.a0(className, Const.PACKAGE_NAME)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.heytap.nearx.track.IExceptionProcess
            public TrackSerializable getKvProperties() {
                return null;
            }

            @Override // com.heytap.nearx.track.IExceptionProcess
            public String getModuleVersion() {
                return TrackExceptionState.this.getVersion();
            }
        });
    }
}
