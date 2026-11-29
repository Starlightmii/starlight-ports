package org.apache.commons.io.monitor;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileEntry f7822b;

    public /* synthetic */ a(FileEntry fileEntry, int i7) {
        this.f7821a = i7;
        this.f7822b = fileEntry;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7821a;
        FileEntry fileEntry = this.f7822b;
        FileAlterationListener fileAlterationListener = (FileAlterationListener) obj;
        switch (i7) {
            case 0:
                FileAlterationObserver.lambda$doCreate$2(fileEntry, fileAlterationListener);
                break;
            default:
                FileAlterationObserver.lambda$doDelete$3(fileEntry, fileAlterationListener);
                break;
        }
    }
}
