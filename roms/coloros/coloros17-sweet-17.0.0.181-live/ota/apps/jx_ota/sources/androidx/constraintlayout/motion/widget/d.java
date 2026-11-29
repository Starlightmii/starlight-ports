package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.core.view.t0;
import java.util.Comparator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f989a;

    public /* synthetic */ d(int i9) {
        this.f989a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i9 = -1;
        switch (this.f989a) {
            case 0:
                androidx.view.e.y(obj);
                androidx.view.e.y(obj2);
                throw null;
            case 1:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 2:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 3:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 4:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 5:
                int i10 = ((io.protostuff.runtime.o) obj).f10140a;
                int i11 = ((io.protostuff.runtime.o) obj2).f10140a;
                if (i10 < i11) {
                    return -1;
                }
                return i10 == i11 ? 0 : 1;
            case 6:
                return ((m.i) obj).f11500b - ((m.i) obj2).f11500b;
            case 7:
                String a10 = (String) obj;
                String b4 = (String) obj2;
                kotlin.jvm.internal.j.g(a10, "a");
                kotlin.jvm.internal.j.g(b4, "b");
                int iMin = Math.min(a10.length(), b4.length());
                int i12 = 4;
                while (true) {
                    if (i12 >= iMin) {
                        int length = a10.length();
                        int length2 = b4.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length >= length2) {
                        }
                    } else {
                        char cCharAt = a10.charAt(i12);
                        char cCharAt2 = b4.charAt(i12);
                        if (cCharAt == cCharAt2) {
                            i12++;
                        } else if (kotlin.jvm.internal.j.i(cCharAt, cCharAt2) >= 0) {
                        }
                    }
                    return i9;
                }
                i9 = 1;
                return i9;
            case 8:
                WeakHashMap weakHashMap = t0.f1408a;
                float fM = androidx.core.view.k0.m((View) obj);
                float fM2 = androidx.core.view.k0.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            default:
                return ((p0.f) obj).f12496a - ((p0.f) obj2).f12496a;
        }
    }
}
