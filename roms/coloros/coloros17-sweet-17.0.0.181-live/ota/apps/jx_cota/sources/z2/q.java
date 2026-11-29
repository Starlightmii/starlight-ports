package z2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10993a;

    public q(ArrayList arrayList) {
        this.f10993a = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f10993a.iterator();
    }
}
