package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f6268b;
    public final /* synthetic */ Function c;

    public /* synthetic */ a1(Function function, Function function2, int i9) {
        this.f6267a = i9;
        this.f6268b = function;
        this.c = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f6267a) {
            case 0:
                ((q3) obj).b((Range) this.f6268b.apply(obj2), this.c.apply(obj2));
                break;
            case 1:
                ((e3) obj).g(this.f6268b.apply(obj2), this.c.apply(obj2));
                break;
            case 2:
                ((b3) obj).g(this.f6268b.apply(obj2), this.c.apply(obj2));
                break;
            case 3:
                ((v3) obj).g(this.f6268b.apply(obj2), this.c.apply(obj2));
                break;
            case 4:
                final Collection collection = ((t6) obj).get(this.f6268b.apply(obj2));
                Stream stream = (Stream) this.c.apply(obj2);
                Objects.requireNonNull(collection);
                stream.forEachOrdered(new Consumer() { // from class: com.google.common.collect.g1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        collection.add(obj3);
                    }
                });
                break;
            case 5:
                y3 y3Var = (y3) obj;
                Object objApply = this.f6268b.apply(obj2);
                Object objApply2 = this.c.apply(obj2);
                int i9 = y3Var.f6321b + 1;
                Object[] objArr = y3Var.d;
                if (i9 > objArr.length) {
                    int iC = x2.c(objArr.length, i9);
                    y3Var.d = Arrays.copyOf(y3Var.d, iC);
                    y3Var.f6547e = Arrays.copyOf(y3Var.f6547e, iC);
                }
                u6.n(objApply, objApply2);
                Object[] objArr2 = y3Var.d;
                int i10 = y3Var.f6321b;
                objArr2[i10] = objApply;
                y3Var.f6547e[i10] = objApply2;
                y3Var.f6321b = i10 + 1;
                break;
            default:
                ((t2) obj).l(this.f6268b.apply(obj2), this.c.apply(obj2));
                break;
        }
    }
}
