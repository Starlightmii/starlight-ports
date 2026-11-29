package org.apache.commons.io.monitor;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileAlterationObserver f12338b;

    public /* synthetic */ b(FileAlterationObserver fileAlterationObserver, int i9) {
        this.f12337a = i9;
        this.f12338b = fileAlterationObserver;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f12337a) {
            case 0:
                androidx.view.e.y(obj);
                this.f12338b.getClass();
                throw null;
            case 1:
                androidx.view.e.y(obj);
                this.f12338b.getClass();
                throw null;
            default:
                this.f12338b.b((FileEntry) obj);
                return;
        }
    }
}
