package o0;

import android.graphics.Rect;
import j0.g;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f7449a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f7450b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7451c;
    public final r2.b d;

    public c(boolean z10, r2.b bVar) {
        this.f7451c = z10;
        this.d = bVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.d.getClass();
        Rect rect = this.f7449a;
        ((g) obj).e(rect);
        Rect rect2 = this.f7450b;
        ((g) obj2).e(rect2);
        int i7 = rect.top;
        int i10 = rect2.top;
        if (i7 < i10) {
            return -1;
        }
        if (i7 > i10) {
            return 1;
        }
        int i11 = rect.left;
        int i12 = rect2.left;
        boolean z10 = this.f7451c;
        if (i11 < i12) {
            return z10 ? 1 : -1;
        }
        if (i11 > i12) {
            return z10 ? -1 : 1;
        }
        int i13 = rect.bottom;
        int i14 = rect2.bottom;
        if (i13 < i14) {
            return -1;
        }
        if (i13 > i14) {
            return 1;
        }
        int i15 = rect.right;
        int i16 = rect2.right;
        if (i15 < i16) {
            return z10 ? 1 : -1;
        }
        if (i15 > i16) {
            return z10 ? -1 : 1;
        }
        return 0;
    }
}
