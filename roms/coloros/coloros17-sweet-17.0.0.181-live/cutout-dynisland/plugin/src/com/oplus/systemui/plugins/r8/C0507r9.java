package com.oplus.systemui.plugins.r8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0507r9 implements InterfaceC0099ci, R2, Wd {
    public final String b;
    public final com.airbnb.lottie.b c;
    public final Fb d;
    public final V2 e;
    public final C0588u6 f;
    public boolean h;
    public final Path a = new Path();
    public final Vg g = new Vg(8);

    public C0507r9(com.airbnb.lottie.b bVar, X2 x2, C0588u6 c0588u6) {
        this.b = c0588u6.a;
        this.c = bVar;
        V2 v2A = c0588u6.c.a();
        this.d = (Fb) v2A;
        V2 v2A2 = c0588u6.b.a();
        this.e = v2A2;
        this.f = c0588u6;
        x2.e(v2A);
        x2.e(v2A2);
        v2A.a(this);
        v2A2.a(this);
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            I7 i7 = (I7) arrayList.get(i);
            if (i7 instanceof C0662wo) {
                C0662wo c0662wo = (C0662wo) i7;
                if (c0662wo.c == ShapeTrimPath$Type.b) {
                    ((ArrayList) this.g.c).add(c0662wo);
                    c0662wo.d(this);
                }
            }
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        if (colorFilter == Ef.f) {
            this.d.j(c0667x1);
        } else if (colorFilter == Ef.i) {
            this.e.j(c0667x1);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        boolean z = this.h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        C0588u6 c0588u6 = this.f;
        if (c0588u6.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (c0588u6.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.e(path);
        this.h = true;
        return path;
    }
}
