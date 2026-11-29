package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fg {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void d(Dl dl, Path path) {
        Path path2;
        path.reset();
        PointF pointF = dl.b;
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = a;
        pointF2.set(pointF.x, pointF.y);
        int i = 0;
        while (true) {
            ArrayList arrayList = dl.a;
            if (i >= arrayList.size()) {
                break;
            }
            C0256i8 c0256i8 = (C0256i8) arrayList.get(i);
            PointF pointF3 = c0256i8.a;
            boolean zEquals = pointF3.equals(pointF2);
            PointF pointF4 = c0256i8.b;
            PointF pointF5 = c0256i8.c;
            if (zEquals && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (dl.c) {
            path3.close();
        }
    }

    public static float e(float f, float f2, float f3) {
        return com.heytap.log.a.a(f2, f, f3, f);
    }

    public static void f(Ud ud, int i, ArrayList arrayList, Ud ud2, Wd wd) {
        if (ud.a(i, wd.getName())) {
            String name = wd.getName();
            Ud ud3 = new Ud(ud2);
            ud3.a.add(name);
            Ud ud4 = new Ud(ud3);
            ud4.b = wd;
            arrayList.add(ud4);
        }
    }
}
