package com.heytap.msp.okipc.client;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.IPCMethod;
import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.IPCRawRealCall;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.aidl.IChannel;
import com.heytap.msp.okipc.client.exception.ProviderNotFoundException;
import com.heytap.msp.okipc.client.exception.ServiceNotFoundException;
import com.heytap.msp.okipc.exception.IPCUnknownException;
import com.heytap.msp.okipc.interceptor.Chain;
import com.heytap.msp.okipc.interceptor.Interceptor;
import com.heytap.msp.okipc.interceptor.StandardListChain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class IPCClient implements IIPCClient, IPCRawCall.Factory<IPCClientCall> {
    private static volatile IErrorHandler sErrorHandler;
    public Context context;
    private final String defaultAction;
    private final String defaultAuth;
    private EventListener.Factory eventListenerFactory;
    private final List<IPCClientInterceptor> interceptors;
    private final Executor receiveExecutor;
    private final Executor sendExecutor;
    private final String targetPkg;

    /* JADX INFO: renamed from: com.heytap.msp.okipc.client.IPCClient$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$msp$okipc$IPCMethod;

        static {
            int[] iArr = new int[IPCMethod.values().length];
            $SwitchMap$com$heytap$msp$okipc$IPCMethod = iArr;
            try {
                iArr[IPCMethod.Service.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$msp$okipc$IPCMethod[IPCMethod.Provider.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class CallServerInterceptor implements Interceptor<IPCRawRequest, Void, IPCRawRealCall> {
        private final IPCClient client;

        public CallServerInterceptor(IPCClient iPCClient) {
            this.client = iPCClient;
        }

        private IChannel acquireChannel(IPCRawRealCall iPCRawRealCall, IPCRawRequest iPCRawRequest, EventListener eventListener) {
            IChannel iChannelBindService;
            IChannel iChannelChannel = BinderManager.getInstance().channel();
            if (!IPCClient.checkChannel(iChannelChannel)) {
                synchronized (IPCClient.class) {
                    try {
                        iChannelChannel = BinderManager.getInstance().channel();
                        if (!IPCClient.checkChannel(iChannelChannel)) {
                            int i9 = AnonymousClass4.$SwitchMap$com$heytap$msp$okipc$IPCMethod[iPCRawRequest.getType().ordinal()];
                            if (i9 == 1) {
                                iChannelBindService = IPCClient.this.bindService(iPCRawRealCall);
                            } else if (i9 != 2) {
                                IErrorHandler errorHandler = IPCClient.getErrorHandler();
                                if (errorHandler != null) {
                                    errorHandler.handleError(new IllegalArgumentException("client ipc unknown type = " + iPCRawRequest.getType()));
                                }
                            } else {
                                IBinder iBinderUseProvider = IPCClient.this.useProvider(iPCRawRealCall);
                                if (iBinderUseProvider != null) {
                                    iChannelBindService = BinderManager.getInstance().cacheBinder(iBinderUseProvider);
                                }
                            }
                            iChannelChannel = iChannelBindService;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return iChannelChannel;
        }

        private void handleConnectionFailed(IPCRawRealCall iPCRawRealCall, IPCRawRequest iPCRawRequest) {
            int i9 = AnonymousClass4.$SwitchMap$com$heytap$msp$okipc$IPCMethod[iPCRawRequest.getType().ordinal()];
            if (i9 == 1) {
                iPCRawRealCall.respond(new ServiceNotFoundException("service not found, request =" + iPCRawRequest));
            } else if (i9 != 2) {
                iPCRawRealCall.respond(new IPCUnknownException("error ipc type, request =" + iPCRawRequest));
            } else {
                iPCRawRealCall.respond(new ProviderNotFoundException("provider not found, request =" + iPCRawRequest));
            }
        }

        @Override // com.heytap.msp.okipc.interceptor.Interceptor
        public Void intercept(Chain<IPCRawRequest, Void, IPCRawRealCall> chain) {
            IPCRawRealCall iPCRawRealCallCall = chain.call();
            IPCRawRequest iPCRawRequestRequest = chain.request();
            EventListener eventListenerListener = this.client.listener(iPCRawRealCallCall);
            IChannel iChannelAcquireChannel = acquireChannel(iPCRawRealCallCall, iPCRawRequestRequest, eventListenerListener);
            if (iChannelAcquireChannel == null) {
                handleConnectionFailed(iPCRawRealCallCall, iPCRawRequestRequest);
                return null;
            }
            eventListenerListener.connectionAcquired(iPCRawRealCallCall);
            try {
                eventListenerListener.requestStart(iPCRawRealCallCall);
                iChannelAcquireChannel.call(iPCRawRealCallCall.bundle());
                eventListenerListener.requestEnd(iPCRawRealCallCall);
                return null;
            } catch (RemoteException e3) {
                eventListenerListener.requestFailed(iPCRawRealCallCall, e3);
                iPCRawRealCallCall.respond(e3);
                return null;
            } catch (Throwable th) {
                eventListenerListener.requestFailed(iPCRawRealCallCall, th);
                iPCRawRealCallCall.respond(th);
                return null;
            }
        }
    }

    public IPCClient(Context context) {
        this(context, null, null, null, 1, IPCClientExecutorFactory.createDefaultSendExecutor(), IPCClientExecutorFactory.createDefaultReceiveExecutor(), Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IChannel bindService(final IPCRawRealCall iPCRawRealCall) {
        listener(iPCRawRealCall).connectStart(iPCRawRealCall);
        boolean z10 = true;
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Intent intent = new Intent(iPCRawRealCall.request().getAuthOrAction());
            intent.setPackage(this.targetPkg);
            this.context.bindService(intent, new ServiceConnection() { // from class: com.heytap.msp.okipc.client.IPCClient.3
                @Override // android.content.ServiceConnection
                public void onNullBinding(ComponentName componentName) {
                    countDownLatch.countDown();
                }

                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    BinderManager.getInstance().cacheBinder(intent, this, iBinder);
                    IPCClient.this.listener(iPCRawRealCall).connectEnd(iPCRawRealCall);
                    countDownLatch.countDown();
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    IPCClient.this.listener(iPCRawRealCall).disconnect(iPCRawRealCall);
                    countDownLatch.countDown();
                    iPCRawRealCall.binderDied();
                }
            }, 1);
            countDownLatch.await(5L, TimeUnit.SECONDS);
            z10 = false;
        } catch (Throwable th) {
            listener(iPCRawRealCall).connectFailed(iPCRawRealCall, th);
            iPCRawRealCall.respond(new ServiceNotFoundException("service not found, request = " + iPCRawRealCall.request(), th));
        }
        IChannel iChannelChannel = BinderManager.getInstance().channel();
        if (!z10 && iChannelChannel == null) {
            listener(iPCRawRealCall).connectFailed(iPCRawRealCall, new ServiceNotFoundException("Bind failed"));
        }
        return iChannelChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkChannel(IChannel iChannel) {
        return iChannel != null && iChannel.asBinder().isBinderAlive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execute(IPCRawRealCall iPCRawRealCall) {
        listener(iPCRawRealCall).callStart(iPCRawRealCall);
        ArrayList arrayList = new ArrayList(this.interceptors.size() + 1);
        arrayList.addAll(this.interceptors);
        arrayList.add(new CallServerInterceptor(this));
        try {
            new StandardListChain(arrayList, 0, iPCRawRealCall.request(), iPCRawRealCall).proceed(iPCRawRealCall.request());
        } catch (Throwable th) {
            listener(iPCRawRealCall).callFailed(iPCRawRealCall, th);
            iPCRawRealCall.respond(th);
        }
    }

    public static IErrorHandler getErrorHandler() {
        return sErrorHandler;
    }

    public static void handleUncaughtError(Throwable th) {
        IErrorHandler iErrorHandler = sErrorHandler;
        if (iErrorHandler != null) {
            iErrorHandler.handleError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EventListener listener(IPCRawRealCall iPCRawRealCall) {
        return iPCRawRealCall instanceof IPCClientCall ? ((IPCClientCall) iPCRawRealCall).getEventListener() : EventListener.NONE;
    }

    public static void setErrorHandler(IErrorHandler iErrorHandler) {
        sErrorHandler = iErrorHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IBinder useProvider(IPCRawRealCall iPCRawRealCall) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Cursor cursorQuery;
        boolean z10;
        IBinder iBinder;
        listener(iPCRawRealCall).connectStart(iPCRawRealCall);
        IBinder binder = null;
        IBinder iBinder2 = null;
        Cursor cursor = null;
        try {
            contentProviderClientAcquireUnstableContentProviderClient = this.context.getContentResolver().acquireUnstableContentProviderClient(iPCRawRealCall.request().providerAuth());
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(iPCRawRealCall.request().providerAuth(), null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            binder = cursorQuery.getExtras().getBinder("ipc");
                        } catch (Throwable th) {
                            th = th;
                            try {
                                listener(iPCRawRealCall).connectFailed(iPCRawRealCall, th);
                                iPCRawRealCall.respond(th);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                                z10 = true;
                            } catch (Throwable th2) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                                throw th2;
                            }
                        }
                    }
                    iBinder = binder;
                    cursor = cursorQuery;
                } catch (Throwable th3) {
                    th = th3;
                    cursorQuery = null;
                }
            } else {
                iBinder = null;
            }
            if (cursor != null) {
                cursor.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            z10 = false;
            iBinder2 = iBinder;
        } catch (Throwable th4) {
            th = th4;
            contentProviderClientAcquireUnstableContentProviderClient = null;
            cursorQuery = null;
        }
        if (iBinder2 != null) {
            listener(iPCRawRealCall).connectEnd(iPCRawRealCall);
        } else if (!z10) {
            listener(iPCRawRealCall).connectFailed(iPCRawRealCall, new ProviderNotFoundException("Provider not found"));
        }
        return iBinder2;
    }

    @Deprecated
    public Executor currentExecutor() {
        return this.sendExecutor;
    }

    @Override // com.heytap.msp.okipc.client.IIPCClient
    public void enqueue(final IPCRawRealCall iPCRawRealCall) {
        try {
            this.sendExecutor.execute(new Runnable() { // from class: com.heytap.msp.okipc.client.IPCClient.2
                @Override // java.lang.Runnable
                public void run() {
                    IPCClient.this.execute(iPCRawRealCall);
                }
            });
        } catch (RejectedExecutionException e3) {
            iPCRawRealCall.respond(e3);
        }
    }

    public List<IPCClientInterceptor> getInterceptors() {
        return this.interceptors;
    }

    public Executor getReceiveExecutor() {
        return this.receiveExecutor;
    }

    public Executor getSendExecutor() {
        return this.sendExecutor;
    }

    public void setEventListenerFactory(EventListener.Factory factory) {
        this.eventListenerFactory = factory;
    }

    public String targetPkg() {
        return this.targetPkg;
    }

    public int unbind() {
        return BinderManager.getInstance().unbind(this.context);
    }

    @Override // com.heytap.msp.okipc.IPCRawCall.Factory
    public IPCClientCall newCall(IPCRawRequest iPCRawRequest) {
        iPCRawRequest.updateCallingPkg(this.context.getPackageName());
        iPCRawRequest.needFixAuthOrAction(this.defaultAuth, this.defaultAction);
        IPCClientCall iPCClientCall = new IPCClientCall(this, iPCRawRequest);
        iPCClientCall.setEventListener(this.eventListenerFactory.create(iPCClientCall));
        return iPCClientCall;
    }

    public IPCClient(Context context, String str, String str2, String str3) {
        this(context, str, str2, str3, 1, IPCClientExecutorFactory.createDefaultSendExecutor(), IPCClientExecutorFactory.createDefaultReceiveExecutor(), Collections.emptyList());
    }

    public IPCClient(Context context, Executor executor) {
        this(context, null, null, null, 1, executor, executor, Collections.emptyList());
    }

    public IPCClient(Context context, String str, String str2, String str3, Executor executor, Executor executor2) {
        this(context, str, str2, str3, 1, executor, executor2, Collections.emptyList());
    }

    public IPCClient(Context context, String str, String str2, String str3, int i9, Executor executor, Executor executor2, List<IPCClientInterceptor> list) {
        List<IPCClientInterceptor> listEmptyList;
        this.eventListenerFactory = new EventListener.Factory() { // from class: com.heytap.msp.okipc.client.IPCClient.1
            @Override // com.heytap.msp.okipc.client.EventListener.Factory
            public EventListener create(IPCRawCall iPCRawCall) {
                return EventListener.NONE;
            }
        };
        this.context = context;
        this.sendExecutor = executor;
        this.receiveExecutor = executor2;
        this.defaultAction = str2;
        this.defaultAuth = str3;
        this.targetPkg = str;
        if (list != null) {
            listEmptyList = Collections.unmodifiableList(new ArrayList(list));
        } else {
            listEmptyList = Collections.emptyList();
        }
        this.interceptors = listEmptyList;
    }
}
