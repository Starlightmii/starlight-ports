package ua;

import aa.k;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import ka.i;
import kotlinx.coroutines.internal.n;
import ta.a0;
import ta.o;
import ta.t;
import ta.w;

/* JADX INFO: loaded from: classes.dex */
public final class c extends o implements w {
    private volatile c _immediate;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f9687c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f9688e;

    public c(Handler handler, boolean z10) {
        this.f9687c = handler;
        this.d = z10;
        this._immediate = z10 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, true);
            this._immediate = cVar;
        }
        this.f9688e = cVar;
    }

    @Override // ta.o
    public final void E(k kVar, Runnable runnable) {
        if (this.f9687c.post(runnable)) {
            return;
        }
        t.a(kVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        a0.f9428b.E(kVar, runnable);
    }

    @Override // ta.o
    public final boolean F() {
        return (this.d && i.a(Looper.myLooper(), this.f9687c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f9687c == this.f9687c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f9687c);
    }

    @Override // ta.o
    public final String toString() {
        c cVar;
        String str;
        kotlinx.coroutines.scheduling.d dVar = a0.f9427a;
        c cVar2 = n.f6778a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f9688e;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f9687c.toString();
        return this.d ? a0.c.n(string, ".immediate") : string;
    }
}
