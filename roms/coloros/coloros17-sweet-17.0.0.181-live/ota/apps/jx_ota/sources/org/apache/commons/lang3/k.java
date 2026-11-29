package org.apache.commons.lang3;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Class cls = (Class) obj;
        Class cls2 = (Class) obj2;
        if (cls.equals(cls2)) {
            return;
        }
        l.f12368b.put(cls2, cls);
    }
}
