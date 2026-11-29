package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2290b;

    public c(int i7) {
        this.f2289a = i7;
        switch (i7) {
            case 1:
                this.f2290b = new ArrayList(3);
                break;
            default:
                this.f2290b = new ArrayList(3);
                break;
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void a(int i7) {
        switch (this.f2289a) {
            case 0:
                try {
                    ArrayList arrayList = this.f2290b;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((l) obj).a(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                try {
                    ArrayList arrayList2 = this.f2290b;
                    int size2 = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        ((l) obj2).a(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e11) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e11);
                }
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void b(int i7, int i10, float f2) {
        switch (this.f2289a) {
            case 0:
                try {
                    ArrayList arrayList = this.f2290b;
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        ((l) obj).b(i7, i10, f2);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                try {
                    ArrayList arrayList2 = this.f2290b;
                    int size2 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        ((l) obj2).b(i7, i10, f2);
                    }
                    return;
                } catch (ConcurrentModificationException e11) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e11);
                }
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void c(int i7) {
        switch (this.f2289a) {
            case 0:
                try {
                    ArrayList arrayList = this.f2290b;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((l) obj).c(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                try {
                    ArrayList arrayList2 = this.f2290b;
                    int size2 = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        ((l) obj2).c(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e11) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e11);
                }
        }
    }
}
