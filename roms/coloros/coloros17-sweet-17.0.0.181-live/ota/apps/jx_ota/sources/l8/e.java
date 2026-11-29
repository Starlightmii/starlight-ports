package l8;

import android.graphics.PointF;
import c8.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f11409a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f3, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f3));
    }

    public static int c(float f3, float f10) {
        int i9 = (int) f3;
        int i10 = (int) f10;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (!((i9 ^ i10) >= 0) && i12 != 0) {
            i11--;
        }
        return i9 - (i10 * i11);
    }

    public static float d(float f3, float f10, float f11) {
        return androidx.view.e.a(f10, f3, f11, f3);
    }

    public static void e(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2, k kVar) {
        if (fVar.a(i9, kVar.getName())) {
            String name = kVar.getName();
            fVar2.getClass();
            f8.f fVar3 = new f8.f(fVar2);
            fVar3.f8882a.add(name);
            f8.f fVar4 = new f8.f(fVar3);
            fVar4.f8883b = kVar;
            arrayList.add(fVar4);
        }
    }
}
