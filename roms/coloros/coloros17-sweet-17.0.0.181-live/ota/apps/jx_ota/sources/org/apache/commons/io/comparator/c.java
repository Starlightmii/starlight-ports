package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f12328b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ c(Serializable serializable, Serializable serializable2, int i9) {
        this.f12327a = i9;
        this.f12328b = serializable;
        this.c = serializable2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12327a) {
            case 0:
                return Integer.valueOf(((Comparator) obj).compare((File) this.f12328b, (File) this.c));
            default:
                File file = (File) obj;
                FileAlterationObserver fileAlterationObserver = (FileAlterationObserver) this.f12328b;
                fileAlterationObserver.getClass();
                FileEntry fileEntryNewChildInstance = ((FileEntry) this.c).newChildInstance(file);
                fileEntryNewChildInstance.refresh(file);
                fileEntryNewChildInstance.setChildren((FileEntry[]) Stream.of((Object[]) fileAlterationObserver.c(file)).map(new c(fileAlterationObserver, fileEntryNewChildInstance, 1)).toArray(new b(1)));
                return fileEntryNewChildInstance;
        }
    }
}
