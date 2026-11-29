package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends kotlin.coroutines.a implements kotlin.coroutines.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f11254b = new t(kotlin.coroutines.d.f10886a, new s());

    public u() {
        super(kotlin.coroutines.d.f10886a);
    }

    public abstract void g(kotlin.coroutines.i iVar, Runnable runnable);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.g] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // kotlin.coroutines.a, kotlin.coroutines.i
    public final kotlin.coroutines.g get(kotlin.coroutines.h key) {
        ?? r6;
        kotlin.jvm.internal.j.g(key, "key");
        if (key instanceof t) {
            t tVar = (t) key;
            kotlin.coroutines.h hVar = this.f10885a;
            if (hVar != tVar && tVar.f11253b != hVar) {
                return null;
            }
            kotlin.coroutines.g gVar = (kotlin.coroutines.g) tVar.f11252a.invoke(this);
            r6 = gVar;
            if (gVar == null) {
                return null;
            }
        } else if (kotlin.coroutines.d.f10886a != key) {
            this = this;
            r6 = 0;
        }
        this = this;
        return r6;
    }

    public void j(kotlin.coroutines.i iVar, Runnable runnable) {
        g(iVar, runnable);
    }

    public boolean k(kotlin.coroutines.i iVar) {
        return !(this instanceof q1);
    }

    public u l(int i9, String str) {
        kotlinx.coroutines.internal.a.c(i9);
        return new kotlinx.coroutines.internal.f(this, i9, str);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.i
    public final kotlin.coroutines.i minusKey(kotlin.coroutines.h key) {
        kotlin.jvm.internal.j.g(key, "key");
        if (!(key instanceof t)) {
            return kotlin.coroutines.d.f10886a == key ? EmptyCoroutineContext.INSTANCE : this;
        }
        t tVar = (t) key;
        kotlin.coroutines.h hVar = this.f10885a;
        return ((hVar == tVar || tVar.f11253b == hVar) && ((kotlin.coroutines.g) tVar.f11252a.invoke(this)) != null) ? EmptyCoroutineContext.INSTANCE : this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + a0.j(this);
    }
}
