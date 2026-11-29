package com.oplus.channel.server.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
public final class AliveClientUtil {
    public static final Companion Companion = new Companion(null);
    public static final String PULL_ALIVE_SERVICE_NAME = "com.oplus.channel.client.service.PullAliveService";
    public static final String TAG = "AliveClientUtil";
    private static final long TIME_OUT_IN_SECOND = 5;
    private final InterfaceC0206ge context$delegate;
    private CountDownLatch countDownLatch;
    private ServiceConnection mConnection;
    private final IUserContext userContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AliveClientUtil() {
        Object value;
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
            this.mConnection = new ServiceConnection() { // from class: com.oplus.channel.server.utils.AliveClientUtil$mConnection$1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    LogUtil.d(AliveClientUtil.TAG, "onServiceConnected:[" + componentName + ']');
                    CountDownLatch countDownLatch = this.this$0.countDownLatch;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                    this.this$0.unbindService();
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    LogUtil.d(AliveClientUtil.TAG, "onServiceDisconnected:[" + componentName + ']');
                }
            };
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(ServerDI.TAG, Intrinsics.stringPlus("injectNullable：iUserContext exception ", thA.getMessage()));
            }
            value = null;
        }
    }

    private final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindService() {
        Object objA;
        Unit unit;
        try {
            IUserContext iUserContext = this.userContext;
            if (iUserContext == null) {
                unit = null;
            } else {
                iUserContext.unbindService(this.mConnection);
                unit = Unit.a;
            }
            if (unit == null) {
                getContext().unbindService(this.mConnection);
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.d(TAG, Intrinsics.stringPlus("unbindService() e:", thA.getMessage()));
        }
    }

    public final Boolean bindService(String packageName) {
        Unit unit;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        LogUtil.d(TAG, Intrinsics.stringPlus("bindService: ", packageName));
        if (!PullAliveServiceAboutUtil.isLessThanVersionQ()) {
            LogUtil.d(TAG, "bindService is not op");
            return Boolean.FALSE;
        }
        try {
            this.countDownLatch = new CountDownLatch(1);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(packageName, PULL_ALIVE_SERVICE_NAME));
            IUserContext iUserContext = this.userContext;
            if (iUserContext == null) {
                unit = null;
            } else {
                iUserContext.bindService(intent, this.mConnection, 1);
                unit = Unit.a;
            }
            if (unit == null) {
                getContext().bindService(intent, this.mConnection, 1);
            }
            CountDownLatch countDownLatch = this.countDownLatch;
            if (countDownLatch == null) {
                return null;
            }
            return Boolean.valueOf(countDownLatch.await(TIME_OUT_IN_SECOND, TimeUnit.SECONDS));
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(TAG, Intrinsics.stringPlus("bindService() e:", thA.getMessage()));
            }
            return Boolean.FALSE;
        }
    }
}
