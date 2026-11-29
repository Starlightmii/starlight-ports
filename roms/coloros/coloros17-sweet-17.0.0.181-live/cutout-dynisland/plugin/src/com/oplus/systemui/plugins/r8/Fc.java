package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class Fc implements Iterable, KMappedMarker {
    public final /* synthetic */ int b = 1;
    public final Object c;

    public Fc(InterfaceC0464pl interfaceC0464pl) {
        this.c = interfaceC0464pl;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new C0358m((Iterator) ((Function0) this.c).invoke());
            default:
                return ((InterfaceC0464pl) this.c).iterator();
        }
    }

    public Fc(Function0 iteratorFactory) {
        Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
        this.c = iteratorFactory;
    }
}
