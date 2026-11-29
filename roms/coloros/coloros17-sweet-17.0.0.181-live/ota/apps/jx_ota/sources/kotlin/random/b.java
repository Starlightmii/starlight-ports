package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.b f10933b = new a8.b(6);

    @Override // kotlin.random.a
    public final Random getImpl() {
        Object obj = this.f10933b.get();
        j.f(obj, "get(...)");
        return (Random) obj;
    }
}
