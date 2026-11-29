package com.oplus.channel.server.factory;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.channel.server.ClientConfig;
import com.oplus.channel.server.IClientPuller;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.data.CommandDataManager;
import com.oplus.channel.server.utils.Constants;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.ServerDI;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.RunnableC0666x0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class AlwaysPuller implements IClientPuller {
    public static final Companion Companion = new Companion(null);
    public static final long INTERVAL_REBIND = 2000;
    public static final int MAX_REBIND_COUNT = 5;
    public static final int NOTIFY_NO_DELAY = 32768;
    public static final String TAG = "AlwaysPuller";
    private volatile int checkRebindCount;
    private final ClientConfig clientConfig;
    private final String clientName;
    private final AlwaysPuller$connection$1 connection;
    private final String contentUrl;
    private final InterfaceC0206ge context$delegate;
    private Handler handler;
    private final HandlerThread handlerThread;
    private volatile boolean isDestroyed;
    private volatile int rebindCount;
    private final String serverAuthority;
    private final IUserContext userContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AlwaysPuller(String serverAuthority, String clientName, ClientConfig clientConfig) {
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
            HandlerThread handlerThread = new HandlerThread() { // from class: com.oplus.channel.server.factory.AlwaysPuller$handlerThread$1
                {
                    super(AlwaysPuller.TAG);
                }

                @Override // android.os.HandlerThread
                public void onLooperPrepared() {
                    LogUtil.d(AlwaysPuller.TAG, "onLooperPrepared.");
                    super.onLooperPrepared();
                    this.this$0.handler = new Handler(getLooper());
                }
            };
            this.handlerThread = handlerThread;
            this.connection = new AlwaysPuller$connection$1(this);
            handlerThread.start();
            rebindClient();
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(ServerDI.TAG, Intrinsics.stringPlus("injectNullable：iUserContext exception ", thA.getMessage()));
            }
            value = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkRebindClient() {
        if (this.checkRebindCount > 5 || this.rebindCount == 0) {
            LogUtil.d(TAG, "checkRebindClient: reach the max rebind count, return");
            return;
        }
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new RunnableC0666x0(this, 0), ((long) (this.checkRebindCount + 1)) * INTERVAL_REBIND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkRebindClient$lambda-0, reason: not valid java name */
    public static final void m9checkRebindClient$lambda0(AlwaysPuller this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtil.d(TAG, Intrinsics.stringPlus("checkRebindClient, checkRebindCount=", Integer.valueOf(this$0.checkRebindCount)));
        if (this$0.isDestroyed || !this$0.getClientConfig().getNeedKeepAlive() || this$0.rebindCount <= 0) {
            return;
        }
        this$0.rebindClient();
        this$0.checkRebindCount++;
        this$0.checkRebindClient();
    }

    private final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rebindClient() {
        LogUtil.i(TAG, "rebindClient, clientName=" + getClientName() + ", aliveType=" + this.clientConfig.getAliveType() + ", needKeepAlive=" + this.clientConfig.getNeedKeepAlive());
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.clientConfig.getClientPackage(), this.clientConfig.getServiceComponent()));
        Unit unit = null;
        if (this.clientConfig.getAliveType() == 3) {
            IUserContext iUserContext = this.userContext;
            if (iUserContext != null) {
                iUserContext.bindService(intent, this.connection, 1);
                unit = Unit.a;
            }
            if (unit == null) {
                getContext().bindService(intent, this.connection, 1);
                return;
            }
            return;
        }
        IUserContext iUserContext2 = this.userContext;
        if (iUserContext2 != null) {
            iUserContext2.bindService(intent, this.connection, 33);
            unit = Unit.a;
        }
        if (unit == null) {
            getContext().bindService(intent, this.connection, 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.ServiceConnection, com.oplus.channel.server.factory.AlwaysPuller$connection$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.channel.server.IClientPuller
    public void destroy() {
        Object objA;
        Unit unit;
        LogUtil.i(TAG, "destroy");
        this.isDestroyed = true;
        try {
            objA = this.connection;
            IUserContext iUserContext = this.userContext;
            if (iUserContext == 0) {
                unit = null;
            } else {
                iUserContext.unbindService(objA);
                unit = Unit.a;
            }
            if (unit == null) {
                getContext().unbindService(objA);
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.e(TAG, Intrinsics.stringPlus("destroy, unbindService error:", thA.getMessage()));
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handlerThread.quitSafely();
    }

    public final ClientConfig getClientConfig() {
        return this.clientConfig;
    }

    @Override // com.oplus.channel.server.IClientPuller
    public String getClientName() {
        return this.clientName;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x0186  */
    /* JADX WARN: Code duplicated, block: B:64:0x018c  */
    @Override // com.oplus.channel.server.IClientPuller
    public boolean pullClient(boolean z, Object obj) throws Throwable {
        Exception e;
        Unit unit;
        LogUtil.i(TAG, "pullClient, businessTag=" + obj + ", shouldForceFetch = [" + z + "] clientName = [" + getClientName() + "], clientConfig=" + this.clientConfig);
        boolean z2 = true;
        ContentProviderClient contentProviderClient = null;
        ContentProviderClient contentProviderClient2 = null;
        if (!z) {
            String str = this.contentUrl + "/pull/" + getClientName();
            IUserContext iUserContext = this.userContext;
            if (iUserContext == null) {
                unit = null;
            } else {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(uri)");
                iUserContext.notifyChange(uri, null, 32768);
                unit = Unit.a;
            }
            if (unit == null) {
                getContext().getContentResolver().notifyChange(Uri.parse(str), (ContentObserver) null, 32768);
            }
            return true;
        }
        CommandDataManager commandDataManager = CommandDataManager.INSTANCE;
        CommandDataManager.CacheCommandData cacheCommandDataQueryCacheCommandData = commandDataManager.queryCacheCommandData(getClientName());
        try {
            if (cacheCommandDataQueryCacheCommandData != null) {
                try {
                    cacheCommandDataQueryCacheCommandData.acquireLock();
                } catch (Exception e2) {
                    e = e2;
                    LogUtil.e(TAG, "pullClient, businessTag=" + obj + ", error e = [" + e + ']');
                    if (contentProviderClient2 != null) {
                        contentProviderClient2.close();
                    }
                    if (cacheCommandDataQueryCacheCommandData != null) {
                        cacheCommandDataQueryCacheCommandData.releaseLock();
                    }
                    return false;
                }
            }
            IUserContext iUserContext2 = this.userContext;
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = iUserContext2 == null ? null : iUserContext2.acquireUnstableContentProviderClient(this.clientConfig.getProviderAuthority());
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                contentProviderClientAcquireUnstableContentProviderClient = getContext().getContentResolver().acquireUnstableContentProviderClient(this.clientConfig.getProviderAuthority());
            }
            try {
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    LogUtil.e(TAG, "pullClient, businessTag=" + obj + ", " + getClientName() + " == null");
                    if (cacheCommandDataQueryCacheCommandData == null) {
                        return false;
                    }
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                    return false;
                }
                Bundle bundleEncodeCacheCommandData = cacheCommandDataQueryCacheCommandData != null ? cacheCommandDataQueryCacheCommandData.encodeCacheCommandData(getClientName(), obj) : null;
                if (bundleEncodeCacheCommandData != null) {
                    bundleEncodeCacheCommandData.putBoolean(Constants.RESULT_BATCH_CALLBACK_SUPPORT, true);
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(Constants.METHOD_PULL, getClientName(), bundleEncodeCacheCommandData);
                    if (bundleCall != null && bundleCall.getBoolean(Constants.CONSUMED)) {
                        commandDataManager.removeCachedCommandData(getClientName(), obj);
                    }
                    LogUtil.i(TAG, "pullClient, businessTag=" + obj + ", clientName=[" + getClientName() + "] result=[" + bundleCall + ']');
                    if (bundleCall != null) {
                    }
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    if (cacheCommandDataQueryCacheCommandData == null) {
                        return z2;
                    }
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                    return z2;
                }
                LogUtil.w(TAG, "pullClient, businessTag=" + obj + ", clientName=[" + getClientName() + "] encodeCommandData = null");
                z2 = false;
                contentProviderClientAcquireUnstableContentProviderClient.close();
                if (cacheCommandDataQueryCacheCommandData == null) {
                    return z2;
                }
                cacheCommandDataQueryCacheCommandData.releaseLock();
                return z2;
            } catch (Exception e3) {
                e = e3;
                contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                LogUtil.e(TAG, "pullClient, businessTag=" + obj + ", error e = [" + e + ']');
                if (contentProviderClient2 != null) {
                    contentProviderClient2.close();
                }
                if (cacheCommandDataQueryCacheCommandData != null) {
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                if (contentProviderClient != null) {
                    contentProviderClient.close();
                }
                if (cacheCommandDataQueryCacheCommandData != null) {
                    cacheCommandDataQueryCacheCommandData.releaseLock();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
