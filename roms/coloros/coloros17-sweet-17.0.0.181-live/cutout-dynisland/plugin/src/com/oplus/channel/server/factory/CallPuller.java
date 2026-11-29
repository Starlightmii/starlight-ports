package com.oplus.channel.server.factory;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.channel.server.ClientConfig;
import com.oplus.channel.server.IClientPuller;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.ServerChannel;
import com.oplus.channel.server.data.CommandDataManager;
import com.oplus.channel.server.statistics.PullDataManager;
import com.oplus.channel.server.utils.AliveClientUtil;
import com.oplus.channel.server.utils.AsyncCallExecutor;
import com.oplus.channel.server.utils.Constants;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.ServerDI;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
public final class CallPuller implements IClientPuller {
    public static final Companion Companion = new Companion(null);
    public static final int MAX_RETRY_COUNT = 5;
    public static final int NOTIFY_NO_DELAY = 32768;
    public static final String TAG = "CallPuller";
    private final InterfaceC0206ge aliveClientUtil$delegate;
    private final ClientConfig clientConfig;
    private final String clientName;
    private final String contentUrl;
    private final InterfaceC0206ge context$delegate;
    private ContentProviderClient providerClient;
    private AtomicInteger retryCount;
    private final String serverAuthority;
    private final IUserContext userContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CallPuller(String serverAuthority, String clientName, ClientConfig clientConfig) {
        Object value;
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.serverAuthority = serverAuthority;
        this.clientName = clientName;
        this.clientConfig = clientConfig;
        ServerDI serverDI = ServerDI.INSTANCE;
        if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            throw new IllegalStateException("the class are not injected");
        }
        InterfaceC0206ge interfaceC0206ge = serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
        if (interfaceC0206ge == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
        }
        this.context$delegate = interfaceC0206ge;
        try {
            if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class)) == null) {
                throw new IllegalStateException("the class are not injected");
            }
            InterfaceC0206ge interfaceC0206ge2 = serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class));
            if (interfaceC0206ge2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
            }
            value = interfaceC0206ge2.getValue();
            this.userContext = (IUserContext) value;
            this.contentUrl = Intrinsics.stringPlus("content://", this.serverAuthority);
            this.aliveClientUtil$delegate = a.b(new Function0<AliveClientUtil>() { // from class: com.oplus.channel.server.factory.CallPuller$aliveClientUtil$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final AliveClientUtil invoke() {
                    return new AliveClientUtil();
                }
            });
            this.retryCount = new AtomicInteger(0);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(ServerDI.TAG, Intrinsics.stringPlus("injectNullable：iUserContext exception ", thA.getMessage()));
            }
            value = null;
        }
    }

    private final void aliveClient() {
        if (this.providerClient == null && Intrinsics.areEqual(getAliveClientUtil().bindService(this.clientConfig.getClientPackage()), Boolean.TRUE)) {
            changeProviderClient();
        }
    }

    private final void asyncCallPull(final Object obj) {
        AsyncCallExecutor.Companion.getINSTANCE().run(getClientName(), new Function0<Unit>() { // from class: com.oplus.channel.server.factory.CallPuller.asyncCallPull.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PullDataManager.INSTANCE.createChannelState(CallPuller.this.getContext(), CallPuller.this.toString(), CallPuller.this.callPull(obj), CallPuller.this.clientConfig.getClientPackage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean callPull(Object obj) {
        CommandDataManager commandDataManager = CommandDataManager.INSTANCE;
        CommandDataManager.CacheCommandData cacheCommandDataQueryCacheCommandData = commandDataManager.queryCacheCommandData(getClientName());
        synchronized (this) {
            LogUtil.d(TAG, "callPull, businessTag=" + obj + ", " + getClientName());
            try {
                if (cacheCommandDataQueryCacheCommandData != null) {
                    try {
                        cacheCommandDataQueryCacheCommandData.acquireLock();
                    } catch (Exception e) {
                        LogUtil.e(TAG, "callPull, businessTag=" + obj + ", " + getClientName() + ", error e = [" + ((Object) e.getMessage()) + ']');
                        LogUtil.d(TAG, "callPull, businessTag=" + obj + " finally:" + getClientName());
                        ContentProviderClient contentProviderClient = this.providerClient;
                        if (contentProviderClient != null) {
                            contentProviderClient.close();
                        }
                        if (cacheCommandDataQueryCacheCommandData != null) {
                            cacheCommandDataQueryCacheCommandData.releaseLock();
                        }
                        return false;
                    }
                }
                changeProviderClient();
                unfreezeClient();
                aliveClient();
                if (this.providerClient == null) {
                    LogUtil.e(TAG, "callPull, businessTag=" + obj + ", " + getClientName() + " == null");
                    LogUtil.d(TAG, "callPull, businessTag=" + obj + " finally:" + getClientName());
                    ContentProviderClient contentProviderClient2 = this.providerClient;
                    if (contentProviderClient2 != null) {
                        contentProviderClient2.close();
                    }
                    if (cacheCommandDataQueryCacheCommandData != null) {
                        cacheCommandDataQueryCacheCommandData.releaseLock();
                    }
                    return false;
                }
                Bundle bundleCall = null;
                Bundle bundleEncodeCacheCommandData = cacheCommandDataQueryCacheCommandData == null ? null : cacheCommandDataQueryCacheCommandData.encodeCacheCommandData(getClientName(), obj);
                if (bundleEncodeCacheCommandData != null) {
                    bundleEncodeCacheCommandData.putBoolean(Constants.RESULT_BATCH_CALLBACK_SUPPORT, true);
                    ContentProviderClient contentProviderClient3 = this.providerClient;
                    if (contentProviderClient3 != null) {
                        bundleCall = contentProviderClient3.call(Constants.METHOD_PULL, getClientName(), bundleEncodeCacheCommandData);
                    }
                    if (bundleCall != null && bundleCall.getBoolean(Constants.CONSUMED)) {
                        commandDataManager.removeCachedCommandData(getClientName(), obj);
                    }
                    LogUtil.i(TAG, "callPull, businessTag=" + obj + ", " + getClientName() + " result:" + bundleCall);
                } else {
                    LogUtil.i(TAG, "callPull, businessTag=" + obj + ", " + getClientName() + " encodeCommandData:null");
                }
                LogUtil.d(TAG, "callPull, businessTag=" + obj + " finally:" + getClientName());
                ContentProviderClient contentProviderClient4 = this.providerClient;
                if (contentProviderClient4 != null) {
                    contentProviderClient4.close();
                }
                if (cacheCommandDataQueryCacheCommandData != null) {
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                }
                return true;
            } catch (Throwable th) {
                LogUtil.d(TAG, "callPull, businessTag=" + obj + " finally:" + getClientName());
                ContentProviderClient contentProviderClient5 = this.providerClient;
                if (contentProviderClient5 != null) {
                    contentProviderClient5.close();
                }
                if (cacheCommandDataQueryCacheCommandData != null) {
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                }
                throw th;
            }
        }
    }

    private final void changeProviderClient() {
        String providerAuthority = this.clientConfig.getProviderAuthority();
        IUserContext iUserContext = this.userContext;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = iUserContext == null ? null : iUserContext.acquireUnstableContentProviderClient(providerAuthority);
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            contentProviderClientAcquireUnstableContentProviderClient = getContext().getContentResolver().acquireUnstableContentProviderClient(providerAuthority);
        }
        this.providerClient = contentProviderClientAcquireUnstableContentProviderClient;
        StringBuilder sbO = com.heytap.log.a.o("changeProviderClient, providerAuthority: ", providerAuthority, ", providerClient: ");
        sbO.append(this.providerClient);
        sbO.append(", userContext=");
        sbO.append(this.userContext);
        LogUtil.i(TAG, sbO.toString());
    }

    private final AliveClientUtil getAliveClientUtil() {
        return (AliveClientUtil) this.aliveClientUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    private final void unfreezeClient() {
        SystemApiClient systemApiClient;
        if (this.providerClient == null && (systemApiClient = ServerChannel.INSTANCE.getSystemApiClient()) != null && systemApiClient.unfreezeClientPackage(getContext(), this.clientConfig.getClientPackage())) {
            changeProviderClient();
        }
    }

    @Override // com.oplus.channel.server.IClientPuller
    public void destroy() {
    }

    @Override // com.oplus.channel.server.IClientPuller
    public String getClientName() {
        return this.clientName;
    }

    @Override // com.oplus.channel.server.IClientPuller
    public boolean pullClient(boolean z, Object obj) {
        Unit unit;
        LogUtil.d(TAG, "pullClient, businessTag=" + obj + ", shouldForceFetch=[" + z + "] clientName=[" + getClientName() + "] clientConfig=[" + this.clientConfig + ']');
        if (z) {
            asyncCallPull(obj);
            return true;
        }
        if (!this.clientConfig.getNeedNotify()) {
            return false;
        }
        LogUtil.i(TAG, "notifyChange, businessTag=" + obj + ", clientName=" + getClientName());
        IUserContext iUserContext = this.userContext;
        if (iUserContext == null) {
            unit = null;
        } else {
            Uri uri = Uri.parse(this.contentUrl + "/pull/" + getClientName());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(\"$contentUrl/$METHOD_PULL/$clientName\")");
            iUserContext.notifyChange(uri, null, 32768);
            unit = Unit.a;
        }
        if (unit != null) {
            return false;
        }
        getContext().getContentResolver().notifyChange(Uri.parse(this.contentUrl + "/pull/" + getClientName()), (ContentObserver) null, 32768);
        return false;
    }
}
