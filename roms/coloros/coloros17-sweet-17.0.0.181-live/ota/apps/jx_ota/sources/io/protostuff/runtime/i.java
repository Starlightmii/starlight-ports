package io.protostuff.runtime;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements io.protostuff.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10075a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10076b;

    public i(n nVar) {
        this.f10076b = nVar;
    }

    @Override // io.protostuff.l
    public final Map newMessage() {
        switch (this.f10075a) {
            case 0:
                return (Map) ((m1) this.f10076b).b();
            default:
                return new EnumMap(((n) this.f10076b).f10096a);
        }
    }

    public i(Class cls) {
        this.f10076b = n1.b(cls);
    }
}
