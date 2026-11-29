package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.RunnableC0192g0;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.r8.Yb;
import com.oplus.systemui.plugins.r8.Zg;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Yb {
    private volatile a _immediate;
    public final Handler c;
    public final boolean d;
    public final a e;

    public a(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this._immediate = z ? this : null;
        a aVar = this._immediate;
        if (aVar == null) {
            aVar = new a(handler, true);
            this._immediate = aVar;
        }
        this.e = aVar;
    }

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        D(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.c
    public final boolean C() {
        return (this.d && Intrinsics.areEqual(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final void D(CoroutineContext coroutineContext, Runnable runnable) {
        kotlinx.coroutines.a.a(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        R8.c.A(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // com.oplus.systemui.plugins.r8.F8
    public final V8 m(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnable, j)) {
            return new V8() { // from class: com.oplus.systemui.plugins.r8.Xb
                @Override // com.oplus.systemui.plugins.r8.V8
                public final void dispose() {
                    this.b.c.removeCallbacks(runnable);
                }
            };
        }
        D(coroutineContext, runnable);
        return Zg.b;
    }

    @Override // com.oplus.systemui.plugins.r8.F8
    public final void p(long j, C5 c5) {
        final RunnableC0192g0 runnableC0192g0 = new RunnableC0192g0(4, c5, this, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnableC0192g0, j)) {
            c5.q(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Throwable th) {
                    this.this$0.c.removeCallbacks(runnableC0192g0);
                    return Unit.a;
                }
            });
        } else {
            D(c5.f, runnableC0192g0);
        }
    }

    @Override // kotlinx.coroutines.c
    public final String toString() {
        a aVar;
        String str;
        R8 r8 = R8.a;
        a aVar2 = Nf.a;
        if (this == aVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                aVar = aVar2.e;
            } catch (UnsupportedOperationException unused) {
                aVar = null;
            }
            str = this == aVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c.toString();
        return this.d ? com.heytap.log.a.f(string, ".immediate") : string;
    }
}
