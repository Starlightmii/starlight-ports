package xf;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.i;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e1 implements d0 {
    public final Handler c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f13620f;

    public d(Handler handler, String str, boolean z10) {
        this.c = handler;
        this.d = str;
        this.f13619e = z10;
        this.f13620f = z10 ? this : new d(handler, str, true);
    }

    @Override // kotlinx.coroutines.d0
    public final h0 e(long j2, final Runnable runnable, i iVar) {
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnable, j2)) {
            return new h0() { // from class: xf.c
                @Override // kotlinx.coroutines.h0
                public final void dispose() {
                    this.f13617a.c.removeCallbacks(runnable);
                }
            };
        }
        m(iVar, runnable);
        return h1.f11142a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.c == this.c && dVar.f13619e == this.f13619e) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.coroutines.d0
    public final void f(long j2, kotlinx.coroutines.i iVar) {
        ta.a aVar = new ta.a(iVar, 1, this, false);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.c.postDelayed(aVar, j2)) {
            iVar.k(new kotlinx.coroutines.sync.b(1, this, aVar));
        } else {
            m(iVar.f11146e, aVar);
        }
    }

    @Override // kotlinx.coroutines.u
    public final void g(i iVar, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        m(iVar, runnable);
    }

    public final int hashCode() {
        return (this.f13619e ? 1231 : 1237) ^ System.identityHashCode(this.c);
    }

    @Override // kotlinx.coroutines.u
    public final boolean k(i iVar) {
        return (this.f13619e && j.b(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final void m(i iVar, Runnable runnable) {
        a0.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ag.e eVar = g0.f11138a;
        ag.d.c.g(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        d dVar;
        String str;
        ag.e eVar = g0.f11138a;
        e1 e1Var = l.f11177a;
        if (this == e1Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = ((d) e1Var).f13620f;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.d;
        if (string == null) {
            string = this.c.toString();
        }
        return this.f13619e ? androidx.view.e.l(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
