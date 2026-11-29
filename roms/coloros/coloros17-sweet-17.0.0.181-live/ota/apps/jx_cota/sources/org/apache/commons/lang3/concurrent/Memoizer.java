package org.apache.commons.lang3.concurrent;

import com.airbnb.lottie.d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.function.Function;
import org.apache.commons.compress.compressors.a;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.i;

/* JADX INFO: loaded from: classes.dex */
public class Memoizer<I, O> implements Computable<I, O> {
    private final ConcurrentMap<I, Future<O>> cache;
    private final Function<? super I, ? extends Future<O>> mappingFunction;
    private final boolean recalculate;

    public Memoizer(Computable<I, O> computable) {
        this((Computable) computable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Future lambda$new$1(Computable computable, Object obj) {
        return FutureTasks.run(new d(5, computable, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Future lambda$new$3(Function function, Object obj) {
        return FutureTasks.run(new d(6, function, obj));
    }

    private RuntimeException launderException(Throwable th) {
        throw new IllegalStateException("Unchecked exception", ExceptionUtils.throwUnchecked(th));
    }

    @Override // org.apache.commons.lang3.concurrent.Computable
    public O compute(I i7) {
        while (true) {
            Future<O> futureComputeIfAbsent = this.cache.computeIfAbsent(i7, this.mappingFunction);
            try {
                return futureComputeIfAbsent.get();
            } catch (CancellationException unused) {
                this.cache.remove(i7, futureComputeIfAbsent);
            } catch (ExecutionException e10) {
                if (this.recalculate) {
                    this.cache.remove(i7, futureComputeIfAbsent);
                }
                throw this.launderException(e10.getCause());
            }
        }
    }

    public Memoizer(Computable<I, O> computable, boolean z10) {
        this.cache = new ConcurrentHashMap();
        this.recalculate = z10;
        this.mappingFunction = new a(4, computable);
    }

    public Memoizer(Function<I, O> function) {
        this((Function) function, false);
    }

    public Memoizer(Function<I, O> function, boolean z10) {
        this.cache = new ConcurrentHashMap();
        this.recalculate = z10;
        this.mappingFunction = new i(function, 1);
    }
}
