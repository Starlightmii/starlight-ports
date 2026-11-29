package androidx.lifecycle;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends ka.j implements ja.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1733b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(int i7, Object obj) {
        super(0);
        this.f1732a = i7;
        this.f1733b = obj;
    }

    @Override // ja.a
    public final Object invoke() {
        switch (this.f1732a) {
            case 0:
                return p0.e((a1) this.f1733b);
            default:
                return ((ArrayList) this.f1733b).iterator();
        }
    }
}
