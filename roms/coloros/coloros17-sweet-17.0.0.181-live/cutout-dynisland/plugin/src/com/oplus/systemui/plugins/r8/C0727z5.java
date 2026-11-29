package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0727z5 extends A5 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ C0727z5(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.A5
    public final void b(Throwable th) {
        switch (this.b) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) this.c).cancel(false);
                }
                break;
            case 1:
                ((V8) this.c).dispose();
                break;
            default:
                ((Function1) this.c).invoke(th);
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                b((Throwable) obj);
                break;
            case 1:
                b((Throwable) obj);
                break;
            default:
                b((Throwable) obj);
                break;
        }
        return Unit.a;
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.c) + ']';
            case 1:
                return "DisposeOnCancel[" + ((V8) this.c) + ']';
            default:
                return "InvokeOnCancel[" + ((Function1) this.c).getClass().getSimpleName() + '@' + AbstractC0423o8.t(this) + ']';
        }
    }
}
