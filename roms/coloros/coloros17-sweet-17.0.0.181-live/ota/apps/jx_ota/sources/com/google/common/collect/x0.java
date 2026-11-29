package com.google.common.collect;

import java.util.Arrays;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6531a;

    public /* synthetic */ x0(int i9) {
        this.f6531a = i9;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f6531a) {
            case 0:
                t2 t2Var = (t2) obj;
                t2Var.k((t2) obj2);
                return t2Var;
            case 1:
                t3 t3Var = (t3) obj;
                t3Var.getClass();
                for (Range range : ((t3) obj2).f6497a) {
                    com.google.common.base.y.i(!range.isEmpty(), "range must not be empty, but was %s", range);
                    t3Var.f6497a.add(range);
                }
                return t3Var;
            case 2:
                a3 a3Var = (a3) obj;
                a3 a3Var2 = (a3) obj2;
                a3Var.getClass();
                a3Var.e(a3Var2.f6519b, a3Var2.f6518a);
                return a3Var;
            case 3:
                return ((u3) obj).i((u3) obj2);
            case 4:
                q3 q3Var = (q3) obj;
                q3Var.f6464a.addAll(((q3) obj2).f6464a);
                return q3Var;
            case 5:
                a7 a7Var = (a7) obj;
                a7Var.addAll((a7) obj2);
                return a7Var;
            case 6:
                return ((e3) obj).e((e3) obj2);
            case 7:
                a4 a4Var = (a4) obj;
                a4Var.l((a4) obj2);
                return a4Var;
            case 8:
                b3 b3Var = (b3) obj;
                b3Var.a((b3) obj2);
                return b3Var;
            case 9:
                v3 v3Var = (v3) obj;
                v3Var.a((v3) obj2);
                return v3Var;
            case 10:
                t6 t6Var = (t6) obj;
                t6Var.putAll((t6) obj2);
                return t6Var;
            case 11:
                y3 y3Var = (y3) obj;
                y3 y3Var2 = (y3) obj2;
                int i9 = y3Var.f6321b + y3Var2.f6321b;
                Object[] objArr = y3Var.d;
                if (i9 > objArr.length) {
                    int iC = x2.c(objArr.length, i9);
                    y3Var.d = Arrays.copyOf(y3Var.d, iC);
                    y3Var.f6547e = Arrays.copyOf(y3Var.f6547e, iC);
                }
                System.arraycopy(y3Var2.d, 0, y3Var.d, y3Var.f6321b, y3Var2.f6321b);
                System.arraycopy(y3Var2.f6547e, 0, y3Var.f6547e, y3Var.f6321b, y3Var2.f6321b);
                y3Var.f6321b += y3Var2.f6321b;
                return y3Var;
            case 12:
                a7 a7Var2 = (a7) obj;
                int i10 = ImmutableSortedMultiset.f6218e;
                a7Var2.addAll((a7) obj2);
                return a7Var2;
            default:
                b4 b4Var = (b4) obj;
                b4Var.f6282a.addAll(((b4) obj2).f6282a);
                return b4Var;
        }
    }
}
