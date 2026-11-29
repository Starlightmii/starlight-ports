package com.coloros.operationmanual.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import androidx.appcompat.app.l0;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u00019\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u0014\u0010\"\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0014\u0010#\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R#\u00108\u001a\n 3*\u0004\u0018\u000102028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/coloros/operationmanual/sdk/OperationManualHelper;", "", "<init>", "()V", "Lkotlin/n;", "unbindService", "clearProxyObject", "delayToUnbindService", "lockToBindService", "Landroid/os/Message;", "msg", "sendMsg", "(Landroid/os/Message;)V", "Landroid/content/Context;", "context", "", OperationManualHelper.KEY_REQUEST_TAG, "sendTag", "(Landroid/content/Context;Ljava/lang/String;)V", "", ClientDataEntity.COL_STATUS, "sendEvent", "(Landroid/content/Context;Ljava/lang/Integer;)V", "TAG", "Ljava/lang/String;", "SERVICE_ACTION", "SERVICE_PACKAGE", "", "DELAY", "J", "CODE_SEND_TAG", "I", "CODE_SEND_EVENT", "KEY_REQUEST_TAG", "KEY_REQUEST_TYPE", "KEY_REQUEST_ID", "Ljava/lang/Object;", "locker", "Ljava/lang/Object;", "Landroid/os/Messenger;", "serviceMessenger", "Landroid/os/Messenger;", "Ljava/util/concurrent/ScheduledFuture;", "scheduledFuture", "Ljava/util/concurrent/ScheduledFuture;", "appContext", "Landroid/content/Context;", "Ljava/lang/Runnable;", "unbindRunnable", "Ljava/lang/Runnable;", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "singleThreadPool$delegate", "Lkotlin/Lazy;", "getSingleThreadPool", "()Ljava/util/concurrent/ScheduledExecutorService;", "singleThreadPool", "com/coloros/operationmanual/sdk/OperationManualHelper$connection$1", "connection", "Lcom/coloros/operationmanual/sdk/OperationManualHelper$connection$1;", "operationManualSDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OperationManualHelper {
    private static final int CODE_SEND_EVENT = 101;
    private static final int CODE_SEND_TAG = 100;
    private static final long DELAY = 60000;
    private static final String KEY_REQUEST_ID = "id";
    private static final String KEY_REQUEST_TAG = "tag";
    private static final String KEY_REQUEST_TYPE = "type";
    private static final String SERVICE_ACTION = "com.coloros.operationManual.feedbackandtips.seedlingCard.service.SkillTipsService";
    private static final String SERVICE_PACKAGE = "com.coloros.operationManual";
    private static final String TAG = "OperationManualHelper";
    private static Context appContext;
    private static ScheduledFuture<?> scheduledFuture;
    private static Messenger serviceMessenger;
    public static final OperationManualHelper INSTANCE = new OperationManualHelper();
    private static final Object locker = new Object();
    private static final Runnable unbindRunnable = new b(0);

    /* JADX INFO: renamed from: singleThreadPool$delegate, reason: from kotlin metadata */
    private static final Lazy singleThreadPool = LazyKt.lazy(new sf.a() { // from class: com.coloros.operationmanual.sdk.OperationManualHelper$singleThreadPool$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ScheduledExecutorService mo43invoke() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    });
    private static final OperationManualHelper$connection$1 connection = new ServiceConnection() { // from class: com.coloros.operationmanual.sdk.OperationManualHelper$connection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            j.g(className, "className");
            j.g(service, "service");
            synchronized (OperationManualHelper.locker) {
                Log.d("OperationManualHelper", "onServiceConnected...");
                OperationManualHelper.serviceMessenger = new Messenger(service);
                OperationManualHelper.locker.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            j.g(arg0, "arg0");
            synchronized (OperationManualHelper.locker) {
                Log.d("OperationManualHelper", "onServiceDisconnected...");
                OperationManualHelper.serviceMessenger = null;
                OperationManualHelper.locker.notifyAll();
            }
        }
    };

    private OperationManualHelper() {
    }

    private final void clearProxyObject() {
        if (serviceMessenger != null) {
            synchronized (locker) {
                if (serviceMessenger != null) {
                    serviceMessenger = null;
                }
            }
        }
    }

    private final void delayToUnbindService() {
        Log.d(TAG, "unBindService delay 60000 ms");
        ScheduledFuture<?> scheduledFuture2 = scheduledFuture;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
        scheduledFuture = getSingleThreadPool().schedule(unbindRunnable, DELAY, TimeUnit.MILLISECONDS);
    }

    private final ScheduledExecutorService getSingleThreadPool() {
        return (ScheduledExecutorService) singleThreadPool.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x001f, B:14:0x0029, B:16:0x0039, B:19:0x0044, B:21:0x0060, B:22:0x0076, B:23:0x008c), top: B:30:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x001f, B:14:0x0029, B:16:0x0039, B:19:0x0044, B:21:0x0060, B:22:0x0076, B:23:0x008c), top: B:30:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x001f, B:14:0x0029, B:16:0x0039, B:19:0x0044, B:21:0x0060, B:22:0x0076, B:23:0x008c), top: B:30:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x001f, B:14:0x0029, B:16:0x0039, B:19:0x0044, B:21:0x0060, B:22:0x0076, B:23:0x008c), top: B:30:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008c A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x001f, B:14:0x0029, B:16:0x0039, B:19:0x0044, B:21:0x0060, B:22:0x0076, B:23:0x008c), top: B:30:0x000d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0044, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0060, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0076, please report this as an issue */
    private final void lockToBindService() {
        Intent intent;
        Context context;
        boolean zBindService;
        if (serviceMessenger != null) {
            Log.d(TAG, "numberService proxy object != null 1");
            return;
        }
        Object obj = locker;
        synchronized (obj) {
            try {
                Messenger messenger = serviceMessenger;
                if (messenger != null) {
                    j.d(messenger);
                    if (messenger.getBinder().isBinderAlive()) {
                        Log.d(TAG, "numberService proxy object != null 2");
                    } else {
                        intent = new Intent(SERVICE_ACTION);
                        intent.setPackage(SERVICE_PACKAGE);
                        context = appContext;
                        if (context != null) {
                            zBindService = context.bindService(intent, connection, 1);
                        } else {
                            zBindService = false;
                        }
                        if (zBindService) {
                            Log.d(TAG, "synchronizedLock mLock.wait : " + Thread.currentThread());
                            obj.wait();
                            if (serviceMessenger != null) {
                                Log.d(TAG, "synchronizedLock mLock.notify, proxy!=null thread:" + Thread.currentThread());
                            } else {
                                Log.d(TAG, "synchronizedLock mLock.notify, proxy=null thread:" + Thread.currentThread());
                            }
                        } else {
                            Log.d(TAG, "synchronizedLock bindService failed!");
                        }
                    }
                } else {
                    intent = new Intent(SERVICE_ACTION);
                    intent.setPackage(SERVICE_PACKAGE);
                    context = appContext;
                    if (context != null) {
                        zBindService = context.bindService(intent, connection, 1);
                    } else {
                        zBindService = false;
                    }
                    if (zBindService) {
                        Log.d(TAG, "synchronizedLock mLock.wait : " + Thread.currentThread());
                        obj.wait();
                        if (serviceMessenger != null) {
                            Log.d(TAG, "synchronizedLock mLock.notify, proxy!=null thread:" + Thread.currentThread());
                        } else {
                            Log.d(TAG, "synchronizedLock mLock.notify, proxy=null thread:" + Thread.currentThread());
                        }
                    } else {
                        Log.d(TAG, "synchronizedLock bindService failed!");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEvent$lambda$7(Context context, Integer num) {
        appContext = context.getApplicationContext();
        Message messageObtain = Message.obtain();
        messageObtain.what = 101;
        Bundle bundle = new Bundle();
        bundle.putInt("type", num.intValue());
        messageObtain.setData(bundle);
        Log.d(TAG, "sendEvent start type: " + num);
        INSTANCE.sendMsg(messageObtain);
    }

    private final void sendMsg(Message msg) {
        Object objM48constructorimpl;
        try {
            OperationManualHelper operationManualHelper = INSTANCE;
            operationManualHelper.lockToBindService();
            Messenger messenger = serviceMessenger;
            if (messenger != null) {
                messenger.send(msg);
            } else {
                Log.d(TAG, "serviceMessenger is null");
            }
            operationManualHelper.delayToUnbindService();
            objM48constructorimpl = Result.m48constructorimpl(Integer.valueOf(Log.d(TAG, "processSmsMessage end")));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(d.a(th));
        }
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
        if (thM51exceptionOrNullimpl != null) {
            Log.d(TAG, "processSmsMessage fail: " + thM51exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendTag$lambda$6(Context context, String str) {
        appContext = context.getApplicationContext();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        Bundle bundle = new Bundle();
        bundle.putString(KEY_REQUEST_TAG, str);
        messageObtain.setData(bundle);
        Log.d(TAG, "sendTag start: " + str);
        INSTANCE.sendMsg(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unbindRunnable$lambda$0() {
        INSTANCE.unbindService();
        scheduledFuture = null;
    }

    private final void unbindService() {
        Log.d(TAG, "unbindService...");
        if (serviceMessenger != null) {
            clearProxyObject();
            Context context = appContext;
            if (context != null) {
                context.unbindService(connection);
            }
        }
    }

    public final void sendEvent(Context context, Integer status) {
        if (context == null || status == null) {
            Log.i(TAG, "context or tag is empty");
        } else {
            getSingleThreadPool().execute(new l0(6, context, status));
        }
    }

    public final void sendTag(Context context, String tag) {
        if (context == null || tag == null) {
            Log.i(TAG, "context or tag is empty");
        } else {
            getSingleThreadPool().execute(new a(context, tag));
        }
    }
}
