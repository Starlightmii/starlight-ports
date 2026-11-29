package b4;

import android.content.Context;
import android.util.Log;
import android.util.TypedValue;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f2610i = Log.isLoggable("DefaultParam", 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2611c;
    public final c4.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c4.f f2612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c4.g f2613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c4.h f2614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2615h;

    public w(Context context) {
        ka.i.e(context, "mContext");
        this.f2611c = context;
        c4.e eVar = c4.e.f2685c;
        c4.a aVar = new c4.a();
        aVar.f2676a = 5.0f;
        aVar.f2677b = 5.0f;
        aVar.f2678c = eVar;
        aVar.d = -1.0f;
        aVar.f2679e = -1.0f;
        this.d = aVar;
        float fX = w6.e.x(context);
        f(fX);
        g(fX);
        e(fX);
    }

    public final void a(y yVar, int i7, int i10) {
        c4.g kVar;
        c4.h nVar;
        c4.f dVar;
        if (yVar == null || (yVar.f2618a & 128) == 0) {
            this.f2615h = 0;
        } else {
            this.f2615h = yVar.d;
        }
        int i11 = this.f2615h;
        if (i11 != 0) {
            int iC = n.f.c(i11);
            if (iC != 0) {
                kVar = iC != 1 ? new c4.i() : new c4.j();
            } else {
                kVar = new c4.k();
            }
            this.f2613f = kVar;
            Context context = this.f2611c;
            ka.i.e(context, "context");
            float fRint = (int) Math.rint(TypedValue.applyDimension(1, 50.0f, context.getResources().getDisplayMetrics()));
            int iC2 = n.f.c(i11);
            if (iC2 != 0) {
                nVar = iC2 != 1 ? new c4.l(fRint) : new c4.m(fRint);
            } else {
                nVar = new c4.n(fRint);
            }
            this.f2614g = nVar;
            float fRint2 = (int) Math.rint(TypedValue.applyDimension(1, 2000.0f, context.getResources().getDisplayMetrics()));
            int iC3 = n.f.c(i11);
            if (iC3 != 0) {
                dVar = iC3 != 1 ? new c4.b(fRint2) : new c4.c(fRint2);
            } else {
                dVar = new c4.d(fRint2);
            }
            this.f2612e = dVar;
        } else {
            float f2 = i7 * i10;
            f(f2);
            g(f2);
            e(f2);
        }
        if (yVar != null) {
            int i12 = yVar.f2618a;
            int i13 = i12 & 1;
            c4.a aVar = this.d;
            if (i13 != 0) {
                aVar.f2676a = 0.0f;
            }
            if ((i12 & 2) != 0) {
                aVar.f2677b = 0.0f;
            }
            if ((i12 & 4) != 0) {
                aVar.d = 0.0f;
            }
            if ((i12 & 8) != 0) {
                aVar.f2679e = 0.0f;
            }
            if ((i12 & 16) != 0) {
                ka.i.d(null, "getDragDirection(...)");
                aVar.getClass();
                ka.i.e(null, "value");
                aVar.f2678c = null;
            }
            if ((yVar.f2618a & 32) != 0) {
                d().b(yVar.f2619b);
            }
            if ((yVar.f2618a & 64) != 0) {
                b().e(yVar.f2620c);
            }
            if ((yVar.f2618a & CpioConstants.C_IRUSR) != 0) {
                d().d();
            }
        }
        if (f2610i) {
            c4.g gVar = this.f2613f;
            if (gVar != null) {
                Log.d("DefaultParam", "configureParams TYPE: ".concat(gVar.getClass().getSimpleName()));
            } else {
                ka.i.h("mPressParams");
                throw null;
            }
        }
    }

    public final c4.f b() {
        c4.f fVar = this.f2612e;
        if (fVar != null) {
            return fVar;
        }
        ka.i.h("mDeformParams");
        throw null;
    }

    public final c4.g c() {
        c4.g gVar = this.f2613f;
        if (gVar != null) {
            return gVar;
        }
        ka.i.h("mPressParams");
        throw null;
    }

    public final c4.h d() {
        c4.h hVar = this.f2614g;
        if (hVar != null) {
            return hVar;
        }
        ka.i.h("mRubberParams");
        throw null;
    }

    public final void e(float f2) {
        c4.f bVar;
        Context context = this.f2611c;
        float fR = w6.e.r(context, 2000.0f);
        if (f2 <= w6.e.y(context)) {
            bVar = new c4.d(fR);
        } else {
            bVar = f2 >= ((float) w6.e.x(context)) ? new c4.b(fR) : new c4.c(fR);
        }
        this.f2612e = bVar;
    }

    public final void f(float f2) {
        c4.g iVar;
        Context context = this.f2611c;
        if (f2 <= w6.e.y(context)) {
            iVar = new c4.k();
        } else {
            iVar = f2 >= ((float) w6.e.x(context)) ? new c4.i() : new c4.j();
        }
        this.f2613f = iVar;
    }

    public final void g(float f2) {
        c4.h lVar;
        Context context = this.f2611c;
        float fR = w6.e.r(context, 50.0f);
        if (f2 <= w6.e.y(context)) {
            lVar = new c4.n(fR);
        } else {
            lVar = f2 >= ((float) w6.e.x(context)) ? new c4.l(fR) : new c4.m(fR);
        }
        this.f2614g = lVar;
    }
}
