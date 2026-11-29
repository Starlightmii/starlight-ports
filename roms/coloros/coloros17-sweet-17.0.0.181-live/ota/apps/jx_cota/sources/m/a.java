package m;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7077c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f7078a;

    static {
        if (g.d) {
            f7077c = null;
            f7076b = null;
        } else {
            f7077c = new a(false, null);
            f7076b = new a(true, null);
        }
    }

    public a(boolean z10, CancellationException cancellationException) {
        this.f7078a = cancellationException;
    }
}
