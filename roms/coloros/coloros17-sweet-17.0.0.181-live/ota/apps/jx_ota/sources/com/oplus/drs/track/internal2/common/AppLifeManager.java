package com.oplus.drs.track.internal2.common;

import a8.e;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import com.heytap.mcssdk.mode.Message;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0004J!\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0004J\u001f\u0010(\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b*\u0010\u0014J\u0019\u0010,\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b.\u0010\u0014J\u0017\u0010/\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u0010\u0014J\u0017\u00100\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010\u0014J\u001f\u00103\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010\u0004R#\u0010;\u001a\n 7*\u0004\u0018\u000106068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?R\u001a\u0010A\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/oplus/drs/track/internal2/common/AppLifeManager;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Ltb/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/drs/track/internal2/common/c;", "backGroundListener", "Lkotlin/n;", "init", "(Landroid/content/Context;Lcom/oplus/drs/track/internal2/common/c;)V", "ensureColdStartCompensation", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "Ljava/lang/Thread;", "t", "", "e", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "listener", "addListener", "(Lcom/oplus/drs/track/internal2/common/c;)V", "removeListener", "verifySession", "", "source", "compensateMissedColdStartIfNeeded", "(Landroid/app/Activity;Ljava/lang/String;)V", "addActivity", "", "hasActivity", "(Landroid/app/Activity;)Z", "removeActivity", "handleStoppedMessage", "handleStartedMessage", "", Message.TYPE, "sendActivityHandleMessage", "(ILandroid/app/Activity;)V", "gotoBackGround", "Lw8/a;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "getMDbAdapter", "()Lw8/a;", "mDbAdapter", "Landroid/os/Handler;", "g", "getMHandler", "()Landroid/os/Handler;", "mHandler", "keyActivityCount", "Ljava/lang/String;", "getKeyActivityCount", "()Ljava/lang/String;", "isAppInBackground", "()Z", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppLifeManager implements Application.ActivityLifecycleCallbacks, tb.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f7845i = LazyKt.lazy(new sf.a() { // from class: com.oplus.drs.track.internal2.common.AppLifeManager$Companion$instance$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final AppLifeManager mo43invoke() {
            return new AppLifeManager();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f7847b;
    public volatile boolean c;
    public Application d;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Lazy mDbAdapter = LazyKt.lazy(new sf.a() { // from class: com.oplus.drs.track.internal2.common.AppLifeManager$mDbAdapter$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final w8.a mo43invoke() {
            return w8.b.a(e.s(), "drs_sdk_storage");
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f7849f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Lazy mHandler = LazyKt.lazy(new sf.a() { // from class: com.oplus.drs.track.internal2.common.AppLifeManager$mHandler$2
        {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final b mo43invoke() {
            HandlerThread handlerThread = new HandlerThread("START_END_EVENT_DATA_THREAD");
            handlerThread.start();
            return new b(this.this$0, handlerThread.getLooper());
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f7851h = new CopyOnWriteArraySet();

    private final void addActivity(Activity activity) {
        if (activity != null) {
            this.f7851h.add(Integer.valueOf(activity.hashCode()));
        }
    }

    private final void compensateMissedColdStartIfNeeded(Activity activity, String source) {
        if (this.c || !this.f7847b) {
            return;
        }
        this.c = true;
        StringBuilder sbV = androidx.view.e.v("Compensating missed cold start in ", source, ": ");
        sbV.append(activity.getClass().getSimpleName());
        com.oplus.drs.rom.sdk.comm.log.c.e("AppLifeManager", sbV.toString(), new Object[0]);
        if (hasActivity(activity)) {
            return;
        }
        sendActivityHandleMessage(1100, activity);
        addActivity(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ensureColdStartCompensation$lambda-1, reason: not valid java name */
    public static final boolean m28ensureColdStartCompensation$lambda1(AppLifeManager this$0) {
        j.g(this$0, "this$0");
        if (!this$0.c && this$0.f7847b) {
            com.oplus.drs.rom.sdk.comm.log.c.g("AppLifeManager", "Cold start: missed first onActivityStarted, compensation pending", null, new Object[0]);
        }
        return false;
    }

    private final w8.a getMDbAdapter() {
        return (w8.a) this.mDbAdapter.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler.getValue();
    }

    private final void gotoBackGround() {
        String str = nb.c.f11904b;
        w8.b bVar = nb.a.f11900b;
        String string = o9.e.c;
        if (string == null) {
            string = UUID.randomUUID().toString();
            o9.e.c = string;
            j.f(string, "randomUUID().toString().apply { sessionId = this }");
        }
        bVar.f("$backgroundSessionId", string);
        String string2 = o9.e.c;
        if (string2 == null) {
            string2 = UUID.randomUUID().toString();
            o9.e.c = string2;
            j.f(string2, "randomUUID().toString().apply { sessionId = this }");
        }
        Charset charset = kotlin.text.c.f10965a;
        byte[] bytes = string2.getBytes(charset);
        j.f(bytes, "this as java.lang.String).getBytes(charset)");
        com.oplus.drs.rom.sdk.comm.log.c.e("AppExitReasonHelper", "recordSessionIDAndTime ".concat(new String(bytes, charset)), new Object[0]);
        com.oplus.drs.rom.sdk.comm.log.c.b("AppLifeManager", "In background, upload all data", new Object[0]);
        for (c cVar : this.f7849f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStartedMessage(Activity activity) throws JSONException {
        this.f7846a = getMDbAdapter().getInt("activity_count", 0);
        w8.a mDbAdapter = getMDbAdapter();
        int i9 = this.f7846a + 1;
        this.f7846a = i9;
        mDbAdapter.putInt("activity_count", i9);
        String str = nb.c.f11904b;
        int i10 = this.f7846a;
        j.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i10 != 1 || Math.abs(jCurrentTimeMillis - nb.c.f11903a) < 30000) {
            return;
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("SessionIdHelper", "updateSessionId", new Object[0]);
        o9.e.c = UUID.randomUUID().toString();
        String strC = nb.a.f11900b.c("$backgroundSessionId", "");
        nb.a.f11899a = strC;
        if (strC != null && strC.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            com.oplus.drs.rom.sdk.comm.log.c.e("AppExitReasonHelper", androidx.view.e.o(new StringBuilder("getExitSessionID spRecord "), nb.a.f11899a, ' '), new Object[0]);
            jSONObject.put("$backgroundSessionId", nb.a.f11899a);
            nb.c.c("$app_exit", jSONObject);
        }
        String name = activity.getClass().getName();
        com.oplus.drs.rom.sdk.comm.log.c.b("ClientVisitHelper", "client start, start a track event, currentScreen=[" + name + ']', new Object[0]);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("$previousScreen", nb.c.f11904b);
        jSONObject2.put("$currentScreen", name);
        nb.c.c("$app_start", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStoppedMessage(Activity activity) {
        String str = nb.c.f11904b;
        j.g(activity, "activity");
        nb.c.f11903a = System.currentTimeMillis();
        nb.c.f11904b = activity.getClass().getName();
        int i9 = 0;
        int i10 = getMDbAdapter().getInt("activity_count", 0);
        this.f7846a = i10;
        if (i10 > 0) {
            i9 = i10 - 1;
            this.f7846a = i9;
        }
        this.f7846a = i9;
        getMDbAdapter().putInt("activity_count", this.f7846a);
        if (isAppInBackground()) {
            gotoBackGround();
        }
    }

    private final boolean hasActivity(Activity activity) {
        if (activity != null) {
            return this.f7851h.contains(Integer.valueOf(activity.hashCode()));
        }
        return false;
    }

    private final boolean isAppInBackground() {
        return this.f7846a == 0;
    }

    private final void removeActivity(Activity activity) {
        if (activity != null) {
            this.f7851h.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    private final void sendActivityHandleMessage(int type, Activity activity) {
        android.os.Message messageObtainMessage = getMHandler().obtainMessage();
        j.f(messageObtainMessage, "mHandler.obtainMessage()");
        WeakReference weakReference = new WeakReference(activity);
        messageObtainMessage.what = type;
        messageObtainMessage.obj = weakReference;
        getMHandler().sendMessage(messageObtainMessage);
    }

    private final void verifySession() {
        if (e.d) {
            getMDbAdapter().putInt("activity_count", 0);
        }
        StringBuilder sb2 = new StringBuilder("session=");
        if (v6.a.f13365a == null) {
            v6.a.f13365a = UUID.randomUUID().toString();
        }
        sb2.append(v6.a.f13365a);
        com.oplus.drs.rom.sdk.comm.log.c.f("AppLifeManager", sb2.toString(), new Object[0]);
    }

    public final void addListener(c listener) {
        j.g(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f7849f;
        if (copyOnWriteArrayList.contains(listener)) {
            return;
        }
        copyOnWriteArrayList.add(listener);
    }

    public final void ensureColdStartCompensation() {
        if (j.b(Looper.myLooper(), Looper.getMainLooper())) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.oplus.drs.track.internal2.common.a
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    return AppLifeManager.m28ensureColdStartCompensation$lambda1(this.f7852a);
                }
            });
        }
    }

    public final String getKeyActivityCount() {
        return "activity_count";
    }

    public final void init(Context context, c backGroundListener) {
        j.g(context, "context");
        j.g(backGroundListener, "backGroundListener");
        synchronized (this) {
            try {
                if (this.f7847b) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("AppLifeManager", "lifecycleManager init fail, application is null", null, new Object[0]);
                    return;
                }
                com.oplus.drs.rom.sdk.comm.log.c.f("AppLifeManager", "init application lifecycleManager", new Object[0]);
                this.d = application;
                verifySession();
                Application application2 = this.d;
                if (application2 == null) {
                    j.n("application");
                    throw null;
                }
                application2.registerActivityLifecycleCallbacks(this);
                this.f7847b = true;
                addListener(backGroundListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        j.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        j.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        j.g(activity, "activity");
        compensateMissedColdStartIfNeeded(activity, "onPaused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        j.g(activity, "activity");
        compensateMissedColdStartIfNeeded(activity, "onResumed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        j.g(activity, "activity");
        j.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        j.g(activity, "activity");
        this.c = true;
        if (hasActivity(activity)) {
            return;
        }
        sendActivityHandleMessage(1100, activity);
        addActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        j.g(activity, "activity");
        if (hasActivity(activity)) {
            sendActivityHandleMessage(1200, activity);
            removeActivity(activity);
        }
    }

    public final void removeListener(c listener) {
        j.g(listener, "listener");
        this.f7849f.remove(listener);
    }

    @Override // tb.a
    public void uncaughtException(Thread t4, Throwable e3) {
        j.g(t4, "t");
        j.g(e3, "e");
        getMDbAdapter().putInt("activity_count", 0);
    }
}
