package io.protostuff.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;

/* JADX INFO: loaded from: classes2.dex */
public final class m1 {
    public static final k9.a c = new k9.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10091a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GenericDeclaration f10092b;

    public m1(Class cls) {
        this.f10092b = cls;
    }

    public static c a(int i9, boolean z10, n0 n0Var) {
        switch (i9) {
            case 1:
                return z10 ? n0Var.f10118r : n0Var.f10119s;
            case 2:
            default:
                throw new RuntimeException("Should not happen.");
            case 3:
                return z10 ? n0Var.f10121u : n0Var.f10122v;
            case 4:
                return z10 ? n0Var.x : n0Var.f10124y;
            case 5:
                return z10 ? n0Var.A : n0Var.B;
            case 6:
                return z10 ? n0Var.D : n0Var.E;
            case 7:
                return z10 ? n0Var.G : n0Var.H;
            case 8:
                return z10 ? n0Var.J : n0Var.K;
            case 9:
                return n0Var.M;
            case 10:
                return n0Var.N;
            case 11:
                return n0Var.O;
            case 12:
                return n0Var.P;
            case 13:
                return n0Var.Q;
            case 14:
                return n0Var.R;
        }
    }

    public final Object b() {
        switch (this.f10091a) {
            case 0:
                try {
                    return n1.f10136m.invoke(null, (Class) this.f10092b, Object.class);
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            default:
                try {
                    return ((Constructor) this.f10092b).newInstance(null);
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    public m1(Constructor constructor) {
        this.f10092b = constructor;
        constructor.setAccessible(true);
    }
}
