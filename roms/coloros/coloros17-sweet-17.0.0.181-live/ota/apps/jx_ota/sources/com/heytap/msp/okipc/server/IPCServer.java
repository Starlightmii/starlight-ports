package com.heytap.msp.okipc.server;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.aidl.IChannelCallback;
import com.heytap.msp.okipc.exception.IPCServerRejectedException;
import com.heytap.msp.okipc.exception.IPCServerRouteException;
import com.heytap.msp.okipc.server.routing.Route;
import com.heytap.msp.okipc.server.routing.Routing;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class IPCServer {
    private static final String TAG = "IPC_LOG_SER";
    private Context context;
    private IErrorHandler errorHandler;
    private ServerEventListener eventListener;
    private Executor executor;
    private Route route;
    private volatile boolean started;

    public static class Holder {

        @SuppressLint({"StaticFieldLeak"})
        private static final IPCServer INSTANCE = new IPCServer();

        private Holder() {
        }
    }

    public static void dispatchCall(Bundle bundle) {
        IPCServer iPCServer = getInstance();
        if (iPCServer.started) {
            iPCServer.dispatch(bundle);
        } else {
            Log.e(TAG, "IPCServer not initialized. Call IPCServer.getInstance().start() first.");
        }
    }

    public static IPCServer getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IPCServerCall preProcessInWorkerThread(int i9, Bundle bundle, ServerEventListener serverEventListener) {
        try {
            IPCServerCall iPCServerCallServerParse = IPCServerCall.serverParse(IPCRawRequest.fromClient(bundle.getBundle(Constants.KIT_REQUEST)), IChannelCallback.Stub.asInterface(bundle.getBinder(Constants.KIT_CALLBACK)), serverEventListener);
            String[] packagesForUid = this.context.getPackageManager().getPackagesForUid(i9);
            String callingPkg = iPCServerCallServerParse.request().getCallingPkg();
            boolean z10 = false;
            if (packagesForUid != null) {
                for (String str : packagesForUid) {
                    if (str.equals(callingPkg)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (packagesForUid != null && z10) {
                serverEventListener.onCallParsed(iPCServerCallServerParse);
                return iPCServerCallServerParse;
            }
            throw new RuntimeException("Invalid calling package: " + callingPkg + " for uid " + i9);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public void dispatch(final Bundle bundle) {
        final int callingUid = Binder.getCallingUid();
        this.eventListener.onCallReceived(callingUid);
        this.executor.execute(new Runnable() { // from class: com.heytap.msp.okipc.server.IPCServer.2
            @Override // java.lang.Runnable
            public void run() {
                IPCServerCall iPCServerCallPreProcessInWorkerThread = null;
                try {
                    IPCServer iPCServer = IPCServer.this;
                    iPCServerCallPreProcessInWorkerThread = iPCServer.preProcessInWorkerThread(callingUid, bundle, iPCServer.eventListener);
                    IPCServer.this.execute(iPCServerCallPreProcessInWorkerThread);
                } catch (IPCServerRejectedException e3) {
                    IPCServer.this.eventListener.onCallFailed(iPCServerCallPreProcessInWorkerThread, e3);
                    if (iPCServerCallPreProcessInWorkerThread != null) {
                        iPCServerCallPreProcessInWorkerThread.respond(e3);
                    }
                    if (IPCServer.this.errorHandler != null) {
                        IPCServer.this.errorHandler.handleError(e3);
                    }
                } catch (Throwable th) {
                    IPCServer.this.eventListener.onCallFailed(iPCServerCallPreProcessInWorkerThread, th);
                    if (IPCServer.this.errorHandler != null) {
                        IPCServer.this.errorHandler.handleError(th);
                    }
                }
            }
        });
    }

    public void execute(IPCServerCall iPCServerCall) {
        this.eventListener.onCallExecuteStart(iPCServerCall);
        try {
            if (this.route != null) {
                this.eventListener.onRouteDispatch(iPCServerCall, iPCServerCall.request().path);
                new Routing(this.route, iPCServerCall).dispatch();
                this.eventListener.onCallExecuteEnd(iPCServerCall);
            } else {
                IPCServerRouteException iPCServerRouteException = new IPCServerRouteException("no route registered for path " + iPCServerCall.request().path);
                this.eventListener.onCallFailed(iPCServerCall, iPCServerRouteException);
                iPCServerCall.respond(iPCServerRouteException);
            }
        } catch (Throwable th) {
            this.eventListener.onCallFailed(iPCServerCall, th);
            throw th;
        }
    }

    public Context getContext() {
        return this.context;
    }

    public IErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    public ServerEventListener getEventListener() {
        return this.eventListener;
    }

    public Executor getExecutor() {
        return this.executor;
    }

    public Route getRoute() {
        return this.route;
    }

    public boolean isStarted() {
        return this.started;
    }

    public IPCServer setEventListener(ServerEventListener serverEventListener) {
        if (serverEventListener == null) {
            serverEventListener = ServerEventListener.NONE;
        }
        this.eventListener = serverEventListener;
        return this;
    }

    public IPCServer start(Context context, Route route, Executor executor) {
        return start(context, route, executor, null);
    }

    private IPCServer() {
        this.eventListener = ServerEventListener.NONE;
        this.started = false;
    }

    public synchronized IPCServer start(Context context, Route route, Executor executor, IErrorHandler iErrorHandler) {
        if (this.started) {
            Log.w(TAG, "IPCServer already started, ignoring start call");
            return this;
        }
        this.eventListener.onServerStarting();
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
            if (!(context instanceof Application)) {
                context = null;
            }
        }
        if (context == null) {
            throw new RuntimeException("context is not application or applicationContext is null");
        }
        this.context = context;
        this.route = route;
        if (executor == null) {
            throw new IllegalArgumentException("executor must not be null");
        }
        this.executor = executor;
        this.errorHandler = iErrorHandler;
        this.started = true;
        this.eventListener.onServerStarted();
        if (this.errorHandler == null) {
            this.errorHandler = new IErrorHandler() { // from class: com.heytap.msp.okipc.server.IPCServer.1
                @Override // com.heytap.msp.okipc.IErrorHandler
                public void handleError(Throwable th) {
                    Log.e(IPCServer.TAG, "respond", th);
                }
            };
        }
        return this;
    }
}
