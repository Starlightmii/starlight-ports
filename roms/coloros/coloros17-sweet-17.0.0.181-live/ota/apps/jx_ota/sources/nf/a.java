package nf;

import kotlin.coroutines.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements kotlin.coroutines.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11915a = new a();

    @Override // kotlin.coroutines.c
    public final i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
