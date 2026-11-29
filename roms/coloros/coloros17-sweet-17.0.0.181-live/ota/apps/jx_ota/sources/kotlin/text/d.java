package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10967a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10968b;
    public int c;
    public vf.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f10970f;

    public d(e eVar) {
        this.f10970f = eVar;
        int i9 = hg.c.i(eVar.f10972b, eVar.f10971a.length());
        this.f10968b = i9;
        this.c = i9;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.Lambda, sf.c] */
    public final void a() {
        Pair pair;
        int i9 = this.c;
        if (i9 < 0) {
            this.f10967a = 0;
            this.d = null;
            return;
        }
        e eVar = this.f10970f;
        int i10 = eVar.c;
        String str = eVar.f10971a;
        if (i10 > 0) {
            int i11 = this.f10969e + 1;
            this.f10969e = i11;
            if (i11 >= i10) {
                this.d = new vf.c(this.f10968b, o.b0(str), 1);
                this.c = -1;
            } else if (i9 > str.length() && (pair = (Pair) eVar.d.invoke(str, Integer.valueOf(this.c))) != null) {
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                this.d = hg.c.W(this.f10968b, iIntValue);
                int i12 = iIntValue + iIntValue2;
                this.f10968b = i12;
                this.c = i12 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.d = new vf.c(this.f10968b, o.b0(str), 1);
                this.c = -1;
            }
        } else if (i9 > str.length()) {
            this.d = new vf.c(this.f10968b, o.b0(str), 1);
            this.c = -1;
        } else {
            int iIntValue3 = ((Number) pair.component1()).intValue();
            int iIntValue4 = ((Number) pair.component2()).intValue();
            this.d = hg.c.W(this.f10968b, iIntValue3);
            int i13 = iIntValue3 + iIntValue4;
            this.f10968b = i13;
            this.c = i13 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f10967a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10967a == -1) {
            a();
        }
        return this.f10967a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f10967a == -1) {
            a();
        }
        if (this.f10967a == 0) {
            throw new NoSuchElementException();
        }
        vf.c cVar = this.d;
        kotlin.jvm.internal.j.e(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.d = null;
        this.f10967a = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
