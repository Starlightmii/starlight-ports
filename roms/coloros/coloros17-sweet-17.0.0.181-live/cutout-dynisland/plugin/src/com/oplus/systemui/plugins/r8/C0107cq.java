package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0107cq implements Iterator, KMutableIterator {
    public int b;
    public final /* synthetic */ ViewGroup c;

    public C0107cq(ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.c.getChildCount();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        this.b = i + 1;
        View childAt = this.c.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.b - 1;
        this.b = i;
        this.c.removeViewAt(i);
    }
}
