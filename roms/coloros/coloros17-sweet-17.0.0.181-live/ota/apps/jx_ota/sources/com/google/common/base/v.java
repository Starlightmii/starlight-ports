package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class v extends a {
    public final Iterator c;
    public final /* synthetic */ Iterable d;

    public v(Iterable iterable) {
        this.d = iterable;
        Iterator it = iterable.iterator();
        it.getClass();
        this.c = it;
    }

    @Override // com.google.common.base.a
    public final Object a() {
        Optional optional;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f6012a = AbstractIterator$State.DONE;
                return null;
            }
            optional = (Optional) it.next();
        } while (!optional.isPresent());
        return optional.get();
    }
}
