package org.apache.commons.io.monitor;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileAlterationObserver f7824b;

    public /* synthetic */ b(FileAlterationObserver fileAlterationObserver, int i7) {
        this.f7823a = i7;
        this.f7824b = fileAlterationObserver;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7823a;
        FileAlterationObserver fileAlterationObserver = this.f7824b;
        switch (i7) {
            case 0:
                fileAlterationObserver.doCreate((FileEntry) obj);
                break;
            case 1:
                fileAlterationObserver.lambda$checkAndNotify$0((FileAlterationListener) obj);
                break;
            default:
                fileAlterationObserver.lambda$checkAndNotify$1((FileAlterationListener) obj);
                break;
        }
    }
}
