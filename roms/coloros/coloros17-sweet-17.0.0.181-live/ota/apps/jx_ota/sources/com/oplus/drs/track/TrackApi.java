package com.oplus.drs.track;

import a8.e;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.rom.sdk.comm.log.c;
import com.oplus.drs.track.init.InitState;
import com.oplus.drs.track.init.m;
import com.oplus.drs.track.routing.TrackApiRouter;
import hg.k;
import java.util.concurrent.CountDownLatch;
import kb.b;
import kb.d;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\r"}, d2 = {"Lcom/oplus/drs/track/TrackApi;", "Lkb/d;", "Lcom/oplus/drs/track/ITrackApi;", "delegate", "<init>", "(Lcom/oplus/drs/track/ITrackApi;)V", "", "appId", "(J)V", "Companion", "kb/b", "Config", "StaticConfig", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackApi extends d {
    public static final b Companion = new b();
    public static final String TAG = "TrackApi";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cJ\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/oplus/drs/track/TrackApi$Config;", "", "Lcom/oplus/drs/track/TrackConfig;", "toTrackConfig$obus_sdk_release", "()Lcom/oplus/drs/track/TrackConfig;", "toTrackConfig", "a", "Lcom/oplus/drs/track/TrackConfig;", "getDelegate$obus_sdk_release", "delegate", "Lorg/json/JSONObject;", "getCustomHead$obus_sdk_release", "()Lorg/json/JSONObject;", "customHead", "", "getChannel$obus_sdk_release", "()Ljava/lang/String;", "channel", "Lkotlin/Pair;", "getKeyAndSecret$obus_sdk_release", "()Lkotlin/Pair;", "keyAndSecret", "", "getMaxCacheSize$obus_sdk_release", "()J", "maxCacheSize", "Companion", "Builder", "com/oplus/drs/track/a", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Config {
        public static final long CACHE_SIZE_MAX = 536870912;
        public static final long CACHE_SIZE_MIN = 16777216;
        public static final a Companion = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final TrackConfig delegate;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/drs/track/TrackApi$Config$Builder;", "", "", CommandMessage.APP_KEY, CommandMessage.APP_SECRET, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "customHead", "setCustomHead", "(Lorg/json/JSONObject;)Lcom/oplus/drs/track/TrackApi$Config$Builder;", "channel", "setChannel", "(Ljava/lang/String;)Lcom/oplus/drs/track/TrackApi$Config$Builder;", "", "maxCacheSize", "setMaxCacheSize", "(J)Lcom/oplus/drs/track/TrackApi$Config$Builder;", "Lcom/oplus/drs/track/TrackApi$Config;", "build", "()Lcom/oplus/drs/track/TrackApi$Config;", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final TrackConfig.Builder f7775a;

            public Builder(String appKey, String appSecret) {
                j.g(appKey, "appKey");
                j.g(appSecret, "appSecret");
                this.f7775a = new TrackConfig.Builder(appKey, appSecret);
            }

            public final Config build() {
                return new Config(this.f7775a.build(), null);
            }

            public final Builder setChannel(String channel) {
                j.g(channel, "channel");
                this.f7775a.setChannel(channel);
                return this;
            }

            public final Builder setCustomHead(JSONObject customHead) {
                j.g(customHead, "customHead");
                this.f7775a.setCustomHead(customHead);
                return this;
            }

            public final Builder setMaxCacheSize(long maxCacheSize) {
                this.f7775a.setMaxCacheSize(maxCacheSize);
                return this;
            }
        }

        public Config(TrackConfig trackConfig, f fVar) {
            this.delegate = trackConfig;
        }

        public final String getChannel$obus_sdk_release() {
            return this.delegate.getChannel();
        }

        public final JSONObject getCustomHead$obus_sdk_release() {
            return this.delegate.getCustomHead();
        }

        /* JADX INFO: renamed from: getDelegate$obus_sdk_release, reason: from getter */
        public final TrackConfig getDelegate() {
            return this.delegate;
        }

        public final Pair<String, String> getKeyAndSecret$obus_sdk_release() {
            return this.delegate.getKeyAndSecret();
        }

        public final long getMaxCacheSize$obus_sdk_release() {
            return this.delegate.getMaxCacheSize();
        }

        public final TrackConfig toTrackConfig$obus_sdk_release() {
            return this.delegate;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackApi(ITrackApi delegate) {
        super(delegate);
        j.g(delegate, "delegate");
    }

    public static final void enableNetRequest(boolean z10) {
        Companion.getClass();
        DrsSdkCore.enableNetRequest(z10);
    }

    public static final TrackApi getInstance(long j2) {
        Companion.getClass();
        return TrackApiRouter.f7871a.getInstance(j2);
    }

    public static final TrackApi getInstanceForApp() {
        Companion.getClass();
        return TrackApiRouter.f7871a.getInstanceForApp();
    }

    public static final boolean isInit() {
        Companion.getClass();
        return m.e();
    }

    public static final void release() {
        Companion.getClass();
        Context context = e.c;
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            com.oplus.drs.rom.sdk.comm.util.a aVar = k.f9725b;
            if (aVar != null) {
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(aVar);
                }
                k.f9725b = null;
            }
        }
    }

    public static final void setInit(boolean z10) {
        Companion.getClass();
        if (z10) {
            return;
        }
        m.f7840a.set(InitState.NOT_STARTED);
        m.f7841b = new CountDownLatch(1);
        m.f7843f.clear();
        c.g("TrackApiBootstrapper", "resetForReinit called", null, new Object[0]);
    }

    public static final void staticInit(Application application, StaticConfig staticConfig) {
        Companion.getClass();
        j.g(application, "application");
        j.g(staticConfig, "staticConfig");
        m.i(application, staticConfig);
    }

    public static final void staticInitIfUninitialized(Application application, StaticConfig staticConfig) {
        Companion.getClass();
        j.g(application, "application");
        j.g(staticConfig, "staticConfig");
        m.i(application, staticConfig);
    }

    public TrackApi(long j2) {
        this(new com.oplus.drs.track.init.a(j2));
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001<J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0004R\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u0004R\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010\u0013R\u001a\u0010&\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0013R\u001a\u0010)\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b(\u0010\u0004R\u001a\u0010,\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b+\u0010\u0004R\u001a\u0010/\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010\u0011\u001a\u0004\b.\u0010\u0013R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00108\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010\u0011\u001a\u0004\b7\u0010\u0013R\u0017\u0010;\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010\u0011\u001a\u0004\b:\u0010\u0013¨\u0006="}, d2 = {"Lcom/oplus/drs/track/TrackApi$StaticConfig;", "Lcom/oplus/drs/track/IStaticConfig;", "", "toString", "()Ljava/lang/String;", "Lcom/oplus/drs/rom/sdk/comm/b;", "toClientAppConfig", "()Lcom/oplus/drs/rom/sdk/comm/b;", "a", "Ljava/lang/String;", "getRegion", "region", "b", "getFeedbackRegion", "feedbackRegion", "", "c", "Z", "getEnableLog", "()Z", "enableLog", "d", "getEnableTrackSdkCrash", "enableTrackSdkCrash", "e", "getDefaultToDeviceProtectedStorage", "defaultToDeviceProtectedStorage", "Lcom/oplus/drs/rom/sdk/comm/log/a;", "f", "Lcom/oplus/drs/rom/sdk/comm/log/a;", "getLogHook", "()Lcom/oplus/drs/rom/sdk/comm/log/a;", "logHook", "g", "getEnableTrackInCurrentProcess", "enableTrackInCurrentProcess", "h", "getEnableCacheStdid", "enableCacheStdid", "i", "getStorageFilePrefix", "storageFilePrefix", "j", "getLegacyDrainProcess", "legacyDrainProcess", "k", "getEnableLegacyDataMigration", "enableLegacyDataMigration", "", "l", "I", "getIpcIdleUnbindMinutes", "()I", "ipcIdleUnbindMinutes", "m", "getDirectMode", "directMode", "n", "getForceJsonSerialization", "forceJsonSerialization", "Builder", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class StaticConfig implements IStaticConfig {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String region;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String feedbackRegion;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean enableLog;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean enableTrackSdkCrash;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final boolean defaultToDeviceProtectedStorage;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final com.oplus.drs.rom.sdk.comm.log.a logHook;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public final boolean enableTrackInCurrentProcess;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public final boolean enableCacheStdid;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public final String storageFilePrefix;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        public final String legacyDrainProcess;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        public final boolean enableLegacyDataMigration;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        public final int ipcIdleUnbindMinutes;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        public final boolean directMode;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        public final boolean forceJsonSerialization;

        public StaticConfig(Builder builder, f fVar) {
            this.region = builder.getRegion();
            this.feedbackRegion = builder.getFeedbackRegion();
            this.enableLog = builder.getEnableLog();
            this.enableTrackSdkCrash = builder.getEnableTrackSdkCrash();
            this.defaultToDeviceProtectedStorage = builder.getDefaultToDeviceProtectedStorage();
            this.logHook = builder.getLogHook();
            this.enableTrackInCurrentProcess = builder.getEnableTrackInCurrentProcess();
            this.enableCacheStdid = builder.getEnableCacheStdId();
            this.storageFilePrefix = builder.getStorageFilePrefix();
            this.legacyDrainProcess = builder.getLegacyDrainProcess();
            this.enableLegacyDataMigration = builder.getEnableLegacyDataMigration();
            this.ipcIdleUnbindMinutes = builder.getIpcIdleUnbindMinutes();
            this.directMode = builder.getDirectMode();
            this.forceJsonSerialization = builder.getForceJsonSerialization();
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getDefaultToDeviceProtectedStorage() {
            return this.defaultToDeviceProtectedStorage;
        }

        public final boolean getDirectMode() {
            return this.directMode;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getEnableCacheStdid() {
            return this.enableCacheStdid;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getEnableLegacyDataMigration() {
            return this.enableLegacyDataMigration;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getEnableLog() {
            return this.enableLog;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getEnableTrackInCurrentProcess() {
            return this.enableTrackInCurrentProcess;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public boolean getEnableTrackSdkCrash() {
            return this.enableTrackSdkCrash;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public String getFeedbackRegion() {
            return this.feedbackRegion;
        }

        public final boolean getForceJsonSerialization() {
            return this.forceJsonSerialization;
        }

        public final int getIpcIdleUnbindMinutes() {
            return this.ipcIdleUnbindMinutes;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public String getLegacyDrainProcess() {
            return this.legacyDrainProcess;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public com.oplus.drs.rom.sdk.comm.log.a getLogHook() {
            return this.logHook;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public String getRegion() {
            return this.region;
        }

        @Override // com.oplus.drs.track.IStaticConfig
        public String getStorageFilePrefix() {
            return this.storageFilePrefix;
        }

        public final com.oplus.drs.rom.sdk.comm.b toClientAppConfig() {
            String region = getRegion();
            String feedbackRegion = getFeedbackRegion();
            com.oplus.drs.rom.sdk.comm.a aVar = new com.oplus.drs.rom.sdk.comm.a();
            com.oplus.drs.core.model.TrackType trackType = com.oplus.drs.core.model.TrackType.OBUS;
            aVar.f7674a = trackType;
            aVar.f7675b = "";
            aVar.c = "";
            aVar.d = false;
            aVar.f7676e = true;
            aVar.f7677f = false;
            aVar.f7678g = false;
            aVar.f7679h = true;
            aVar.f7680i = 10;
            aVar.f7681j = false;
            aVar.f7682k = "";
            aVar.f7683l = "";
            aVar.f7684m = true;
            aVar.f7685n = false;
            if (region != null && !region.isEmpty()) {
                aVar.f7675b = region;
                aVar.c = region;
            }
            if (feedbackRegion != null && !feedbackRegion.isEmpty()) {
                aVar.c = feedbackRegion;
            }
            aVar.d = getEnableLog();
            aVar.f7676e = getEnableTrackSdkCrash();
            aVar.f7677f = getDefaultToDeviceProtectedStorage();
            aVar.f7678g = getEnableTrackInCurrentProcess();
            aVar.f7679h = getEnableCacheStdid();
            int i9 = this.ipcIdleUnbindMinutes;
            aVar.f7680i = i9 >= 1 ? i9 : 10;
            aVar.f7681j = DrsSdkCore.isEnableNetRequest();
            String storageFilePrefix = getStorageFilePrefix();
            if (storageFilePrefix != null) {
                aVar.f7682k = storageFilePrefix;
            }
            String legacyDrainProcess = getLegacyDrainProcess();
            if (legacyDrainProcess != null) {
                aVar.f7683l = legacyDrainProcess;
            }
            aVar.f7684m = getEnableLegacyDataMigration();
            aVar.f7685n = this.forceJsonSerialization;
            aVar.f7674a = trackType;
            return new com.oplus.drs.rom.sdk.comm.b(aVar);
        }

        public String toString() {
            return "region=" + getRegion() + ", feedbackRegion = " + getFeedbackRegion() + ", enableLog=" + getEnableLog() + ", enableTrackSdkCrash=" + getEnableTrackSdkCrash() + ", defaultToDeviceProtectedStorage=" + getDefaultToDeviceProtectedStorage() + ", enableTrackInCurrentProcess=" + getEnableTrackInCurrentProcess() + ", legacyDrainProcess=" + getLegacyDrainProcess() + ", enableLegacyDataMigration=" + getEnableLegacyDataMigration() + ", directMode=" + this.directMode;
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b<\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\nJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\nJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0005R\"\u0010\u0006\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010\u0005R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000b\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u0010\f\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0012\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010,\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R\"\u0010\u0013\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010,\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\"\u0010I\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010M\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010$\u001a\u0004\bK\u0010&\"\u0004\bL\u0010\u0005R\"\u0010Q\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010$\u001a\u0004\bO\u0010&\"\u0004\bP\u0010\u0005R\"\u0010\u001d\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010,\u001a\u0004\bS\u0010.\"\u0004\bT\u00100R\"\u0010X\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010,\u001a\u0004\bV\u0010.\"\u0004\bW\u00100R\"\u0010\u001f\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010,\u001a\u0004\bZ\u0010.\"\u0004\b[\u00100¨\u0006\\"}, d2 = {"Lcom/oplus/drs/track/TrackApi$StaticConfig$Builder;", "", "", "region", "<init>", "(Ljava/lang/String;)V", "feedbackRegion", "(Ljava/lang/String;Ljava/lang/String;)V", "", "enableLog", "(Z)Lcom/oplus/drs/track/TrackApi$StaticConfig$Builder;", "enableTrackSdkCrash", "defaultToDeviceProtectedStorage", "Lcom/oplus/drs/rom/sdk/comm/log/a;", "logHook", "setLogHook", "(Lcom/oplus/drs/rom/sdk/comm/log/a;)Lcom/oplus/drs/track/TrackApi$StaticConfig$Builder;", "enable", "enableTrackInCurrentProcess", "enableCacheStdId", "", "minutes", "setIpcIdleUnbindMinutes", "(I)Lcom/oplus/drs/track/TrackApi$StaticConfig$Builder;", "dbPrefix", "setStorageFilePrefix", "(Ljava/lang/String;)Lcom/oplus/drs/track/TrackApi$StaticConfig$Builder;", "process", "setLegacyDrainProcess", "enableLegacyDataMigration", "enableDirectMode", "forceJsonSerialization", "Lcom/oplus/drs/track/TrackApi$StaticConfig;", "build", "()Lcom/oplus/drs/track/TrackApi$StaticConfig;", "a", "Ljava/lang/String;", "getRegion$obus_sdk_release", "()Ljava/lang/String;", "setRegion$obus_sdk_release", "b", "getFeedbackRegion$obus_sdk_release", "setFeedbackRegion$obus_sdk_release", "c", "Z", "getEnableLog$obus_sdk_release", "()Z", "setEnableLog$obus_sdk_release", "(Z)V", "d", "getEnableTrackSdkCrash$obus_sdk_release", "setEnableTrackSdkCrash$obus_sdk_release", "e", "getDefaultToDeviceProtectedStorage$obus_sdk_release", "setDefaultToDeviceProtectedStorage$obus_sdk_release", "f", "Lcom/oplus/drs/rom/sdk/comm/log/a;", "getLogHook$obus_sdk_release", "()Lcom/oplus/drs/rom/sdk/comm/log/a;", "setLogHook$obus_sdk_release", "(Lcom/oplus/drs/rom/sdk/comm/log/a;)V", "g", "getEnableTrackInCurrentProcess$obus_sdk_release", "setEnableTrackInCurrentProcess$obus_sdk_release", "h", "getEnableCacheStdId$obus_sdk_release", "setEnableCacheStdId$obus_sdk_release", "i", "I", "getIpcIdleUnbindMinutes$obus_sdk_release", "()I", "setIpcIdleUnbindMinutes$obus_sdk_release", "(I)V", "ipcIdleUnbindMinutes", "j", "getStorageFilePrefix$obus_sdk_release", "setStorageFilePrefix$obus_sdk_release", "storageFilePrefix", "k", "getLegacyDrainProcess$obus_sdk_release", "setLegacyDrainProcess$obus_sdk_release", "legacyDrainProcess", "l", "getEnableLegacyDataMigration$obus_sdk_release", "setEnableLegacyDataMigration$obus_sdk_release", "m", "getDirectMode$obus_sdk_release", "setDirectMode$obus_sdk_release", "directMode", "n", "getForceJsonSerialization$obus_sdk_release", "setForceJsonSerialization$obus_sdk_release", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            public String region;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            public String feedbackRegion;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public boolean enableLog;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public boolean enableTrackSdkCrash;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            public boolean defaultToDeviceProtectedStorage;

            /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
            public com.oplus.drs.rom.sdk.comm.log.a logHook;

            /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
            public boolean enableTrackInCurrentProcess;

            /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
            public boolean enableCacheStdId;

            /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
            public int ipcIdleUnbindMinutes;

            /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
            public String storageFilePrefix;

            /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
            public String legacyDrainProcess;

            /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
            public boolean enableLegacyDataMigration;

            /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
            public boolean directMode;

            /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
            public boolean forceJsonSerialization;

            public Builder(String region) {
                j.g(region, "region");
                this.region = "";
                this.feedbackRegion = "";
                this.enableTrackSdkCrash = true;
                this.logHook = mb.b.f11561a;
                this.enableCacheStdId = true;
                this.ipcIdleUnbindMinutes = 10;
                this.storageFilePrefix = "";
                this.legacyDrainProcess = "";
                this.enableLegacyDataMigration = true;
                this.region = !TextUtils.isEmpty(region) ? region : "";
                this.feedbackRegion = TextUtils.isEmpty(region) ? "" : region;
            }

            public final StaticConfig build() {
                return new StaticConfig(this, null);
            }

            public final Builder defaultToDeviceProtectedStorage(boolean defaultToDeviceProtectedStorage) {
                this.defaultToDeviceProtectedStorage = defaultToDeviceProtectedStorage;
                return this;
            }

            public final Builder enableCacheStdId(boolean enable) {
                this.enableCacheStdId = enable;
                return this;
            }

            public final Builder enableDirectMode(boolean enable) {
                this.directMode = enable;
                return this;
            }

            public final Builder enableLegacyDataMigration(boolean enable) {
                this.enableLegacyDataMigration = enable;
                return this;
            }

            public final Builder enableLog(boolean enableLog) {
                this.enableLog = enableLog;
                return this;
            }

            public final Builder enableTrackInCurrentProcess(boolean enable) {
                this.enableTrackInCurrentProcess = enable;
                return this;
            }

            public final Builder enableTrackSdkCrash(boolean enableTrackSdkCrash) {
                this.enableTrackSdkCrash = enableTrackSdkCrash;
                return this;
            }

            public final Builder forceJsonSerialization(boolean enable) {
                this.forceJsonSerialization = enable;
                return this;
            }

            /* JADX INFO: renamed from: getDefaultToDeviceProtectedStorage$obus_sdk_release, reason: from getter */
            public final boolean getDefaultToDeviceProtectedStorage() {
                return this.defaultToDeviceProtectedStorage;
            }

            /* JADX INFO: renamed from: getDirectMode$obus_sdk_release, reason: from getter */
            public final boolean getDirectMode() {
                return this.directMode;
            }

            /* JADX INFO: renamed from: getEnableCacheStdId$obus_sdk_release, reason: from getter */
            public final boolean getEnableCacheStdId() {
                return this.enableCacheStdId;
            }

            /* JADX INFO: renamed from: getEnableLegacyDataMigration$obus_sdk_release, reason: from getter */
            public final boolean getEnableLegacyDataMigration() {
                return this.enableLegacyDataMigration;
            }

            /* JADX INFO: renamed from: getEnableLog$obus_sdk_release, reason: from getter */
            public final boolean getEnableLog() {
                return this.enableLog;
            }

            /* JADX INFO: renamed from: getEnableTrackInCurrentProcess$obus_sdk_release, reason: from getter */
            public final boolean getEnableTrackInCurrentProcess() {
                return this.enableTrackInCurrentProcess;
            }

            /* JADX INFO: renamed from: getEnableTrackSdkCrash$obus_sdk_release, reason: from getter */
            public final boolean getEnableTrackSdkCrash() {
                return this.enableTrackSdkCrash;
            }

            /* JADX INFO: renamed from: getFeedbackRegion$obus_sdk_release, reason: from getter */
            public final String getFeedbackRegion() {
                return this.feedbackRegion;
            }

            /* JADX INFO: renamed from: getForceJsonSerialization$obus_sdk_release, reason: from getter */
            public final boolean getForceJsonSerialization() {
                return this.forceJsonSerialization;
            }

            /* JADX INFO: renamed from: getIpcIdleUnbindMinutes$obus_sdk_release, reason: from getter */
            public final int getIpcIdleUnbindMinutes() {
                return this.ipcIdleUnbindMinutes;
            }

            /* JADX INFO: renamed from: getLegacyDrainProcess$obus_sdk_release, reason: from getter */
            public final String getLegacyDrainProcess() {
                return this.legacyDrainProcess;
            }

            /* JADX INFO: renamed from: getLogHook$obus_sdk_release, reason: from getter */
            public final com.oplus.drs.rom.sdk.comm.log.a getLogHook() {
                return this.logHook;
            }

            /* JADX INFO: renamed from: getRegion$obus_sdk_release, reason: from getter */
            public final String getRegion() {
                return this.region;
            }

            /* JADX INFO: renamed from: getStorageFilePrefix$obus_sdk_release, reason: from getter */
            public final String getStorageFilePrefix() {
                return this.storageFilePrefix;
            }

            public final void setDefaultToDeviceProtectedStorage$obus_sdk_release(boolean z10) {
                this.defaultToDeviceProtectedStorage = z10;
            }

            public final void setDirectMode$obus_sdk_release(boolean z10) {
                this.directMode = z10;
            }

            public final void setEnableCacheStdId$obus_sdk_release(boolean z10) {
                this.enableCacheStdId = z10;
            }

            public final void setEnableLegacyDataMigration$obus_sdk_release(boolean z10) {
                this.enableLegacyDataMigration = z10;
            }

            public final void setEnableLog$obus_sdk_release(boolean z10) {
                this.enableLog = z10;
            }

            public final void setEnableTrackInCurrentProcess$obus_sdk_release(boolean z10) {
                this.enableTrackInCurrentProcess = z10;
            }

            public final void setEnableTrackSdkCrash$obus_sdk_release(boolean z10) {
                this.enableTrackSdkCrash = z10;
            }

            public final void setFeedbackRegion$obus_sdk_release(String str) {
                j.g(str, "<set-?>");
                this.feedbackRegion = str;
            }

            public final void setForceJsonSerialization$obus_sdk_release(boolean z10) {
                this.forceJsonSerialization = z10;
            }

            public final Builder setIpcIdleUnbindMinutes(int minutes) {
                if (minutes < 1) {
                    minutes = 1;
                }
                this.ipcIdleUnbindMinutes = minutes;
                return this;
            }

            public final void setIpcIdleUnbindMinutes$obus_sdk_release(int i9) {
                this.ipcIdleUnbindMinutes = i9;
            }

            public final Builder setLegacyDrainProcess(String process) {
                j.g(process, "process");
                this.legacyDrainProcess = process;
                return this;
            }

            public final void setLegacyDrainProcess$obus_sdk_release(String str) {
                j.g(str, "<set-?>");
                this.legacyDrainProcess = str;
            }

            public final Builder setLogHook(com.oplus.drs.rom.sdk.comm.log.a logHook) {
                j.g(logHook, "logHook");
                this.logHook = logHook;
                return this;
            }

            public final void setLogHook$obus_sdk_release(com.oplus.drs.rom.sdk.comm.log.a aVar) {
                j.g(aVar, "<set-?>");
                this.logHook = aVar;
            }

            public final void setRegion$obus_sdk_release(String str) {
                j.g(str, "<set-?>");
                this.region = str;
            }

            public final Builder setStorageFilePrefix(String dbPrefix) {
                j.g(dbPrefix, "dbPrefix");
                this.storageFilePrefix = dbPrefix;
                return this;
            }

            public final void setStorageFilePrefix$obus_sdk_release(String str) {
                j.g(str, "<set-?>");
                this.storageFilePrefix = str;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Builder(String region, String feedbackRegion) {
                this(region);
                j.g(region, "region");
                j.g(feedbackRegion, "feedbackRegion");
                this.feedbackRegion = TextUtils.isEmpty(feedbackRegion) ? this.region : feedbackRegion;
            }
        }
    }
}
