package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10951b;
    public final Lambda c;

    /* JADX WARN: Multi-variable type inference failed */
    public g(j jVar, boolean z10, sf.b predicate) {
        kotlin.jvm.internal.j.g(predicate, "predicate");
        this.f10950a = jVar;
        this.f10951b = z10;
        this.c = (Lambda) predicate;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new f(this);
    }
}
