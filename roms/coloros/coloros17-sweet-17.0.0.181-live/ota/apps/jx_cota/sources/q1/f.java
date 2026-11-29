package q1;

import android.graphics.Path;
import android.graphics.PointF;
import g1.l;
import java.util.ArrayList;
import l1.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f8409a = new PointF();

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

    public static void d(k kVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = kVar.f6921b;
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = f8409a;
        pointF2.set(pointF.x, pointF.y);
        int i7 = 0;
        while (true) {
            ArrayList arrayList = kVar.f6920a;
            if (i7 >= arrayList.size()) {
                break;
            }
            j1.a aVar = (j1.a) arrayList.get(i7);
            PointF pointF3 = aVar.f6411a;
            boolean zEquals = pointF3.equals(pointF2);
            PointF pointF4 = aVar.f6412b;
            PointF pointF5 = aVar.f6413c;
            if (zEquals && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i7++;
            path = path2;
        }
        Path path3 = path;
        if (kVar.f6922c) {
            path3.close();
        }
    }

    public static float e(float f2, float f10, float f11) {
        return okio.a.c(f10, f2, f11, f2);
    }

    public static void f(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2, l lVar) {
        if (eVar.a(i7, lVar.getName())) {
            String name = lVar.getName();
            j1.e eVar3 = new j1.e(eVar2);
            eVar3.f6433a.add(name);
            j1.e eVar4 = new j1.e(eVar3);
            eVar4.f6434b = lVar;
            arrayList.add(eVar4);
        }
    }
}
