package kotlinx.coroutines.channels;

import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends i implements s {
    @Override // kotlinx.coroutines.a
    public final void c0(Throwable th, boolean z10) {
        if (this.d.k(th, false) || z10) {
            return;
        }
        a0.m(this.c, th);
    }

    @Override // kotlinx.coroutines.a
    public final void d0(Object obj) {
        this.d.f(null);
    }
}
