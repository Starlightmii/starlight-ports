package okhttp3.internal.connection;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f12151a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i referent, Throwable th) {
        super(referent);
        kotlin.jvm.internal.j.g(referent, "referent");
        this.f12151a = th;
    }
}
