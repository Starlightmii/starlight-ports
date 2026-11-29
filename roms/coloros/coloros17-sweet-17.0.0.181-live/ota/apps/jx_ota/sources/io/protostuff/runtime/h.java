package io.protostuff.runtime;

import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements io.protostuff.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10069a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10070b;

    public h(n nVar) {
        this.f10070b = nVar;
    }

    @Override // io.protostuff.e
    public final Collection newMessage() {
        switch (this.f10069a) {
            case 0:
                return (Collection) ((m1) this.f10070b).b();
            default:
                return EnumSet.noneOf(((n) this.f10070b).f10096a);
        }
    }

    public h(Class cls) {
        this.f10070b = n1.b(cls);
    }
}
