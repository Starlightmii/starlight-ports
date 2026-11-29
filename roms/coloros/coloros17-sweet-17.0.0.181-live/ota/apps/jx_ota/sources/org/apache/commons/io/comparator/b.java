package org.apache.commons.io.comparator;

import java.util.Comparator;
import java.util.function.IntFunction;
import org.apache.commons.io.monitor.FileEntry;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12326a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i9) {
        switch (this.f12326a) {
            case 0:
                return new Comparator[i9];
            default:
                return new FileEntry[i9];
        }
    }
}
