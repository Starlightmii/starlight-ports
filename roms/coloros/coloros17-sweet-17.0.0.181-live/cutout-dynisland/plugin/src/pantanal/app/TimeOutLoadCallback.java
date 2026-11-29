package pantanal.app;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Dn;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class TimeOutLoadCallback implements OnLoadCallback {
    public static final Companion Companion = new Companion(null);
    private static final long SECONDS = 1000;
    private static final String TAG = "TimeOutLoadCallback";
    private final String cardLogMsg;
    private final OnLoadCallback cb;
    private final InterfaceC0206ge mainHandler$delegate;
    private final int timeOut;
    private final Runnable timeOutAction;
    private final long timeOutLimit;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TimeOutLoadCallback(String cardLogMsg, int i, OnLoadCallback cb) {
        Intrinsics.checkNotNullParameter(cardLogMsg, "cardLogMsg");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.cardLogMsg = cardLogMsg;
        this.timeOut = i;
        this.cb = cb;
        this.timeOutLimit = ((long) i) * 1000;
        this.mainHandler$delegate = a.b(new Function0<Handler>() { // from class: pantanal.app.TimeOutLoadCallback$mainHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.timeOutAction = new Dn(this, 1);
    }

    private final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeOutAction$lambda$1(TimeOutLoadCallback this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(this$0.cardLogMsg, ", load card timeout action invoke!"), false, null, false, 0, false, null, 252, null);
        Dn runnable = new Dn(this$0, 0);
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.utils.a.a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            ((Handler) com.pantanal.fundation.internal.utils.a.a.getValue()).post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeOutAction$lambda$1$lambda$0(TimeOutLoadCallback this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onError(1010, "load time out, timeout set: " + this$0.timeOut + " seconds");
    }

    @Override // pantanal.app.OnLoadCallback
    public void onCardViewCreated(Object innerCard, View view, Map<String, ? extends Object> map) {
        Object objA;
        Intrinsics.checkNotNullParameter(innerCard, "innerCard");
        Intrinsics.checkNotNullParameter(view, "view");
        ILog.DefaultImpls.i$default(Oh.b, TAG, this.cardLogMsg + ", onCardViewCreated view=" + view, false, null, false, 0, false, null, 252, null);
        try {
            this.cb.onCardViewCreated(innerCard, view, map);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, com.heytap.log.a.B("onCardViewCreated error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    @Override // pantanal.app.OnLoadCallback
    public void onError(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getMainHandler().removeCallbacks(this.timeOutAction);
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(this.cardLogMsg, ", onError called, intercept"), false, null, false, 0, false, null, 252, null);
        this.cb.onError(i, message);
    }

    @Override // pantanal.app.OnLoadCallback
    public void onFirstFrame(View view) {
        OnLoadCallback.DefaultImpls.onFirstFrame(this, view);
    }

    @Override // pantanal.app.OnLoadCallback
    public void onPreview(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.cb.onPreview(view);
    }

    @Override // pantanal.app.OnLoadCallback
    public void onSuccess(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getMainHandler().removeCallbacks(this.timeOutAction);
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(this.cardLogMsg, ", onSuccess called"), false, null, false, 0, false, null, 252, null);
        this.cb.onSuccess(view);
    }

    public final void startLoadCountDown() {
        ILog.DefaultImpls.v$default(Oh.b, TAG, this.cardLogMsg + ",startLoadCountDown,timeout = " + this.timeOut + " seconds ", false, null, false, 0, false, null, 252, null);
        if (this.timeOut >= 0) {
            getMainHandler().removeCallbacks(this.timeOutAction);
            getMainHandler().postDelayed(this.timeOutAction, this.timeOutLimit);
        }
    }
}
