package mf;

import java.util.Comparator;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11631b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11632a;

    public /* synthetic */ a(int i9) {
        this.f11632a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11632a) {
            case 0:
                Comparable a10 = (Comparable) obj;
                Comparable b4 = (Comparable) obj2;
                j.g(a10, "a");
                j.g(b4, "b");
                return a10.compareTo(b4);
            default:
                Comparable a11 = (Comparable) obj;
                Comparable b6 = (Comparable) obj2;
                j.g(a11, "a");
                j.g(b6, "b");
                return b6.compareTo(a11);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f11632a) {
            case 0:
                return c;
            default:
                return f11631b;
        }
    }
}
