package pantanal.decision;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class BindClientHelper$connection$1 implements ServiceConnection {
    final /* synthetic */ BindClientHelper this$0;

    public BindClientHelper$connection$1(BindClientHelper bindClientHelper) {
        this.this$0 = bindClientHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServiceDisconnected$lambda$0(BindClientHelper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ILog.DefaultImpls.i$default(Oh.b, "UmsClientHelper", AbstractC0517rj.h(this$0.rebindCount, "onServiceDisconnected: retry bind ums client, rebindCount="), false, null, false, 0, false, null, 252, null);
        this$0.bindUmsClient(this$0.context);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ILog.DefaultImpls.i$default(Oh.b, "UmsClientHelper", "onServiceConnected name=[" + componentName + "], service=[" + iBinder + "], rebindCount=" + this.this$0.rebindCount, false, null, false, 0, false, null, 252, null);
        this.this$0.setBound(true);
        this.this$0.rebindCount = 0;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "UmsClientHelper", "onServiceDisconnected rebindCount=" + this.this$0.rebindCount + ", isDestroyed=" + this.this$0.isDestroyed + ", listSize=" + this.this$0.getListSize() + ", name=[" + componentName + "]", false, null, false, 0, false, null, 252, null);
        if (this.this$0.rebindCount > 3) {
            this.this$0.setBound(false);
            ILog.DefaultImpls.i$default(oh, "UmsClientHelper", "onServiceDisconnected: reach the max rebind count, return", false, null, false, 0, false, null, 252, null);
            return;
        }
        if (!this.this$0.isDestroyed && this.this$0.getListSize() > 0) {
            Handler retryHandler = this.this$0.getRetryHandler();
            BindClientHelper bindClientHelper = this.this$0;
            retryHandler.postDelayed(new x(5, bindClientHelper), ((long) bindClientHelper.rebindCount) * AlwaysPuller.INTERVAL_REBIND);
            this.this$0.rebindCount++;
        }
        this.this$0.setBound(false);
    }
}
