package ta;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9437c = AtomicIntegerFieldUpdater.newUpdater(e.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public e(d dVar, Throwable th, boolean z10) {
        super(th, z10);
        this._resumed = 0;
    }
}
