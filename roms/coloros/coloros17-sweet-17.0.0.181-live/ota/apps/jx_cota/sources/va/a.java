package va;

import kotlinx.coroutines.internal.j;
import r8.y;
import ta.t;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements g {
    public final y d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ta.d f9876e;

    public a(y yVar, ta.d dVar) {
        this.d = yVar;
        this.f9876e = dVar;
    }

    public final n1.c o(Object obj) {
        Boolean bool = Boolean.TRUE;
        Object obj2 = this.d.f8691b;
        if (this.f9876e.u(bool, null) == null) {
            return null;
        }
        return t.f9473a;
    }

    @Override // kotlinx.coroutines.internal.j
    public final String toString() {
        return "ReceiveHasNext@" + t.e(this);
    }
}
