package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends kotlin.collections.a {
    public final Iterator c;
    public final sf.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f10944e;

    public b(Iterator source, sf.b keySelector) {
        kotlin.jvm.internal.j.g(source, "source");
        kotlin.jvm.internal.j.g(keySelector, "keySelector");
        this.c = source;
        this.d = keySelector;
        this.f10944e = new HashSet();
    }

    @Override // kotlin.collections.a
    public final void a() {
        Object next;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f10853a = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.f10944e.add(this.d.invoke(next)));
        this.f10854b = next;
        this.f10853a = 1;
    }
}
