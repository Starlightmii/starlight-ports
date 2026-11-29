package u7;

import android.graphics.PointF;
import java.util.ArrayList;
import k7.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f9682a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f2, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f2));
    }

    public static int c(float f2, float f10) {
        int i7 = (int) f2;
        int i10 = (int) f10;
        int i11 = i7 / i10;
        int i12 = i7 % i10;
        if (!((i7 ^ i10) >= 0) && i12 != 0) {
            i11--;
        }
        return i7 - (i10 * i11);
    }

    public static float d(float f2, float f10, float f11) {
        return okio.a.c(f10, f2, f11, f2);
    }

    public static void e(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2, k kVar) {
        if (fVar.a(i7, kVar.getName())) {
            String name = kVar.getName();
            n7.f fVar3 = new n7.f(fVar2);
            fVar3.f7337a.add(name);
            n7.f fVar4 = new n7.f(fVar3);
            fVar4.f7338b = kVar;
            arrayList.add(fVar4);
        }
    }
}
