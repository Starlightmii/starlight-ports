package androidx.core.view;

import android.view.View;
import com.oplus.systemui.plugins.r8.C0107cq;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, KMappedMarker {
    public final Function1 b;
    public final ArrayList c = new ArrayList();
    public Iterator d;

    public a(C0107cq c0107cq, Function1 function1) {
        this.b = function1;
        this.d = c0107cq;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.d.next();
        Iterator<? extends View> itInvoke = ((ViewGroupKt$descendants$1$1) this.b).invoke(next);
        ArrayList arrayList = this.c;
        if (itInvoke != null && itInvoke.hasNext()) {
            arrayList.add(this.d);
            this.d = itInvoke;
            return next;
        }
        while (!this.d.hasNext() && !arrayList.isEmpty()) {
            this.d = (Iterator) L6.h0(arrayList);
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            if (arrayList.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            arrayList.remove(H6.R(arrayList));
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
