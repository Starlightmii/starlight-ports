package x1;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f10264b;

    public e(Class cls, f0 f0Var) {
        this.f10263a = cls;
        this.f10264b = f0Var;
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) throws Throwable {
        x xVar2;
        Throwable th;
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.P(o0.WriteNullListAsEmpty);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        i0 i0Var = xVar.f10378n;
        int i10 = 0;
        xVar.l(i0Var, obj, obj2, 0);
        try {
            n0Var.write(91);
            while (i10 < length) {
                if (i10 != 0) {
                    try {
                        n0Var.write(44);
                    } catch (Throwable th2) {
                        th = th2;
                        xVar2 = xVar;
                        xVar2.f10378n = i0Var;
                        throw th;
                    }
                }
                Object obj3 = objArr[i10];
                if (obj3 == null) {
                    if (n0Var.o(o0.WriteNullStringAsEmpty) && (obj instanceof String[])) {
                        n0Var.Q("");
                    } else {
                        n0Var.b("null");
                    }
                    xVar2 = xVar;
                } else if (obj3.getClass() == this.f10263a) {
                    xVar2 = xVar;
                    this.f10264b.a(xVar2, obj3, Integer.valueOf(i10), null, 0);
                } else {
                    xVar2 = xVar;
                    xVar2.f10374i.e(obj3.getClass()).a(xVar2, obj3, Integer.valueOf(i10), null, 0);
                }
                try {
                    i10++;
                    xVar = xVar2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    xVar2.f10378n = i0Var;
                    throw th;
                }
            }
            xVar2 = xVar;
            n0Var.write(93);
            xVar2.f10378n = i0Var;
        } catch (Throwable th4) {
            th = th4;
            xVar2 = xVar;
        }
    }
}
