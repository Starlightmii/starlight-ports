package androidx.lifecycle;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1834b;
    public boolean c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1833a = true;
    public final ArrayDeque d = new ArrayDeque();

    public final void a() {
        if (this.c) {
            return;
        }
        try {
            this.c = true;
            while (true) {
                ArrayDeque arrayDeque = this.d;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                if (!(this.f1834b || !this.f1833a)) {
                    break;
                }
                Runnable runnable = (Runnable) arrayDeque.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.c = false;
        }
    }
}
