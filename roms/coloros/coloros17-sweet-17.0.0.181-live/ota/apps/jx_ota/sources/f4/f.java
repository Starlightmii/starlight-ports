package f4;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.common.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8808b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 2);
        this.c = aVar;
        this.f8808b = context.getApplicationContext();
    }

    @Override // com.google.android.gms.internal.common.f, android.os.Handler
    public final void handleMessage(Message message) {
        int i9 = message.what;
        if (i9 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i9);
            return;
        }
        int i10 = b.f8798a;
        a aVar = this.c;
        Context context = this.f8808b;
        int iC = aVar.c(i10, context);
        AtomicBoolean atomicBoolean = c.f8800a;
        if (iC == 1 || iC == 2 || iC == 3 || iC == 9) {
            aVar.g(context, iC, aVar.b(context, iC, "n"));
        }
    }
}
