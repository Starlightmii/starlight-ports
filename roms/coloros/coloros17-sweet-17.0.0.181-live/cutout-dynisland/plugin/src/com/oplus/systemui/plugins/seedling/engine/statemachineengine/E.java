package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Iterable, KMappedMarker {
    public final ArrayList b = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return L6.r0(this.b).iterator();
    }
}
