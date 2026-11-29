package z2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class a extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f10891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f10893c;

    public a(s sVar, t tVar, ReferenceQueue referenceQueue) {
        super(tVar, referenceQueue);
        s3.g.c(sVar, "Argument must not be null");
        this.f10891a = sVar;
        boolean z10 = tVar.f11022a;
        this.f10893c = null;
        this.f10892b = z10;
    }
}
