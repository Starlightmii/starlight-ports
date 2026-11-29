package pantanal.decision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class BindClientHelper {
    public static final Companion Companion = new Companion(null);
    private static final long INTERVAL_REBIND = 2000;
    private static final int MAX_REBIND_COUNT = 3;
    private static final String TAG = "UmsClientHelper";
    private static final String UMS_SERVICE_COMPONENT = "com.oplus.pantanal.ums.cardservice.service.CardComponentService";
    private final BindClientHelper$connection$1 connection;
    private final Context context;
    private volatile boolean isBound;
    private volatile boolean isDestroyed;
    private volatile boolean isHandlerInitialized;
    private volatile int listSize;
    private volatile int rebindCount;
    private final InterfaceC0206ge retryHandler$delegate;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BindClientHelper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getRetryHandler() {
        return (Handler) this.retryHandler$delegate.getValue();
    }

    public final void bindUmsClient(Context context) {
        Object objA;
        if (context == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "bindUmsClient context is null", false, null, false, 0, false, null, 252, null);
            return;
        }
        this.isDestroyed = false;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.pantanal.ums", UMS_SERVICE_COMPONENT));
        try {
            context.bindService(intent, this.connection, 1);
            this.isBound = true;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("bindUmsClient error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final int getListSize() {
        return this.listSize;
    }

    public final boolean isBound() {
        return this.isBound;
    }

    public final void setBound(boolean z) {
        this.isBound = z;
    }

    public final void setListSize(int i) {
        this.listSize = i;
    }

    public final void unbindUmsClient(Context context) {
        Object objA;
        if (context == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "unbindUmsClient context is null", false, null, false, 0, false, null, 252, null);
            return;
        }
        this.isDestroyed = true;
        try {
            context.unbindService(this.connection);
            this.isBound = false;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("unbindUmsClient error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        if (this.isHandlerInitialized) {
            getRetryHandler().removeCallbacksAndMessages(null);
        }
    }

    public BindClientHelper(Context context) {
        this.context = context;
        this.retryHandler$delegate = kotlin.a.b(new Function0<Handler>() { // from class: pantanal.decision.BindClientHelper$retryHandler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                this.this$0.isHandlerInitialized = true;
                return new Handler(Looper.getMainLooper());
            }
        });
        this.connection = new BindClientHelper$connection$1(this);
    }

    public /* synthetic */ BindClientHelper(Context context, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : context);
    }
}
