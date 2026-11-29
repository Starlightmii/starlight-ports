package i;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f6283e = new HashMap();

    @Override // i.f
    public final c a(Object obj) {
        return (c) this.f6283e.get(obj);
    }

    @Override // i.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f6283e.remove(obj);
        return objB;
    }
}
