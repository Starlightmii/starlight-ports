package com.oplus.channel.server.utils;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.channel.server.ServerChannel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class WorkHandler {
    public static final Companion Companion = new Companion(null);
    private static final String NAME = "ServerChannel";
    private static final String TAG = "WorkHandler";
    private static volatile WorkHandler instance;
    private ConcurrentHashMap<Runnable, Long> delayMap;
    private volatile Handler handler;
    private final HandlerThread handlerThread;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WorkHandler getInstance() {
            WorkHandler workHandler;
            WorkHandler workHandler2 = WorkHandler.instance;
            if (workHandler2 != null) {
                return workHandler2;
            }
            synchronized (this) {
                workHandler = WorkHandler.instance;
                if (workHandler == null) {
                    workHandler = new WorkHandler(null);
                    WorkHandler.instance = workHandler;
                    LogUtil.i(WorkHandler.TAG, Intrinsics.stringPlus("getInstance, instance ", WorkHandler.instance));
                }
            }
            return workHandler;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WorkHandler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void post(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Handler handler = this.handler;
        Boolean boolValueOf = null;
        if ((handler == null ? null : Boolean.valueOf(handler.post(r))) == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    boolValueOf = Boolean.valueOf(handler2.post(r));
                }
                if (boolValueOf == null) {
                    LogUtil.d(TAG, "post handler is null, add to map.");
                    this.delayMap.put(r, 0L);
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public final void postDelayed(Runnable r, long j) {
        Intrinsics.checkNotNullParameter(r, "r");
        Handler handler = this.handler;
        Boolean boolValueOf = null;
        if ((handler == null ? null : Boolean.valueOf(handler.postDelayed(r, j))) == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    boolValueOf = Boolean.valueOf(handler2.postDelayed(r, j));
                }
                if (boolValueOf == null) {
                    LogUtil.d(TAG, "postDelayed handler is null, add to map.");
                    this.delayMap.put(r, Long.valueOf(j));
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public final void quitSafely() {
        synchronized (WorkHandler.class) {
            LogUtil.d(TAG, "quitSafely.");
            instance = null;
            this.handlerThread.quitSafely();
            this.handler = null;
            this.delayMap.clear();
            Unit unit = Unit.a;
        }
    }

    public final void removeCallbacks(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        synchronized (WorkHandler.class) {
            LogUtil.d(TAG, "removeCallbacks.");
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(r);
            }
            this.delayMap.remove(r);
        }
    }

    private WorkHandler() {
        this.delayMap = new ConcurrentHashMap<>();
        HandlerThread handlerThread = new HandlerThread() { // from class: com.oplus.channel.server.utils.WorkHandler$handlerThread$1
            {
                super(ServerChannel.TAG);
            }

            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                Object objA;
                super.onLooperPrepared();
                WorkHandler workHandler = this.this$0;
                try {
                    synchronized (WorkHandler.class) {
                        try {
                            LogUtil.d("WorkHandler", "onLooperPrepared.");
                            workHandler.handler = new Handler(getLooper());
                            for (Map.Entry entry : workHandler.delayMap.entrySet()) {
                                Handler handler = workHandler.handler;
                                if (handler != null) {
                                    handler.postDelayed((Runnable) entry.getKey(), ((Number) entry.getValue()).longValue());
                                }
                            }
                            workHandler.delayMap.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    objA = Unit.a;
                } catch (Throwable th2) {
                    objA = b.a(th2);
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    LogUtil.e("WorkHandler", Intrinsics.stringPlus("onLooperPrepared, error: ", thA.getMessage()));
                }
            }
        };
        handlerThread.start();
        Unit unit = Unit.a;
        this.handlerThread = handlerThread;
    }
}
