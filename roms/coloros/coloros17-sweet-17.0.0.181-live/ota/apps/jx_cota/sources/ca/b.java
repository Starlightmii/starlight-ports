package ca;

import aa.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements aa.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2735a = new b();

    @Override // aa.f
    public final k getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // aa.f
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
