package pa;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Iterable, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f8291a = (char) e.s(1, 0, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8292b = 1;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f8291a, this.f8292b);
    }
}
