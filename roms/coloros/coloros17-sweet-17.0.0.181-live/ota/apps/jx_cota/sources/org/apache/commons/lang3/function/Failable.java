package org.apache.commons.lang3.function;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.stream.Streams;

/* JADX INFO: loaded from: classes.dex */
public class Failable {
    private Failable() {
    }

    public static <T, U, E extends Throwable> void accept(final FailableBiConsumer<T, U, E> failableBiConsumer, final T t9, final U u2) {
        run(new FailableRunnable() { // from class: org.apache.commons.lang3.function.j
            @Override // org.apache.commons.lang3.function.FailableRunnable
            public final void run() {
                failableBiConsumer.accept(t9, u2);
            }
        });
    }

    public static <T, U, R, E extends Throwable> R apply(final FailableBiFunction<T, U, R, E> failableBiFunction, final T t9, final U u2) {
        return (R) get(new FailableSupplier() { // from class: org.apache.commons.lang3.function.k
            @Override // org.apache.commons.lang3.function.FailableSupplier
            public final Object get() {
                return failableBiFunction.apply(t9, u2);
            }
        });
    }

    public static <E extends Throwable> double applyAsDouble(final FailableDoubleBinaryOperator<E> failableDoubleBinaryOperator, final double d, final double d2) {
        return getAsDouble(new FailableDoubleSupplier() { // from class: org.apache.commons.lang3.function.f
            @Override // org.apache.commons.lang3.function.FailableDoubleSupplier
            public final double getAsDouble() {
                return failableDoubleBinaryOperator.applyAsDouble(d, d2);
            }
        });
    }

    public static <T, U> BiConsumer<T, U> asBiConsumer(FailableBiConsumer<T, U, ?> failableBiConsumer) {
        return new org.apache.commons.compress.archivers.tar.a(2, failableBiConsumer);
    }

    public static <T, U, R> BiFunction<T, U, R> asBiFunction(FailableBiFunction<T, U, R, ?> failableBiFunction) {
        return new org.apache.commons.lang3.l(1, failableBiFunction);
    }

    public static <T, U> BiPredicate<T, U> asBiPredicate(FailableBiPredicate<T, U, ?> failableBiPredicate) {
        return new org.apache.commons.lang3.k(1, failableBiPredicate);
    }

    public static <V> Callable<V> asCallable(FailableCallable<V, ?> failableCallable) {
        return new com.oplus.anim.r(2, failableCallable);
    }

    public static <T> Consumer<T> asConsumer(FailableConsumer<T, ?> failableConsumer) {
        return new org.apache.commons.compress.archivers.d(18, failableConsumer);
    }

    public static <T, R> Function<T, R> asFunction(FailableFunction<T, R, ?> failableFunction) {
        return new org.apache.commons.compress.compressors.a(6, failableFunction);
    }

    public static <T> Predicate<T> asPredicate(FailablePredicate<T, ?> failablePredicate) {
        return new org.apache.commons.compress.archivers.zip.c(12, failablePredicate);
    }

    public static Runnable asRunnable(FailableRunnable<?> failableRunnable) {
        return new androidx.activity.b(15, failableRunnable);
    }

    public static <T> Supplier<T> asSupplier(FailableSupplier<T, ?> failableSupplier) {
        return new org.apache.commons.io.l(4, failableSupplier);
    }

    public static <V, E extends Throwable> V call(final FailableCallable<V, E> failableCallable) {
        Objects.requireNonNull(failableCallable);
        return (V) get(new FailableSupplier() { // from class: org.apache.commons.lang3.function.h
            @Override // org.apache.commons.lang3.function.FailableSupplier
            public final Object get() {
                return failableCallable.call();
            }
        });
    }

    public static <T, E extends Throwable> T get(FailableSupplier<T, E> failableSupplier) {
        try {
            return failableSupplier.get();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E extends Throwable> boolean getAsBoolean(FailableBooleanSupplier<E> failableBooleanSupplier) {
        try {
            return failableBooleanSupplier.getAsBoolean();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E extends Throwable> double getAsDouble(FailableDoubleSupplier<E> failableDoubleSupplier) {
        try {
            return failableDoubleSupplier.getAsDouble();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E extends Throwable> int getAsInt(FailableIntSupplier<E> failableIntSupplier) {
        try {
            return failableIntSupplier.getAsInt();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E extends Throwable> long getAsLong(FailableLongSupplier<E> failableLongSupplier) {
        try {
            return failableLongSupplier.getAsLong();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E extends Throwable> short getAsShort(FailableShortSupplier<E> failableShortSupplier) {
        try {
            return failableShortSupplier.getAsShort();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static RuntimeException rethrow(Throwable th) {
        Objects.requireNonNull(th, "throwable");
        ExceptionUtils.throwUnchecked(th);
        if (th instanceof IOException) {
            throw new UncheckedIOException((IOException) th);
        }
        throw new UndeclaredThrowableException(th);
    }

    public static <E extends Throwable> void run(FailableRunnable<E> failableRunnable) {
        try {
            failableRunnable.run();
        } catch (Throwable th) {
            throw rethrow(th);
        }
    }

    public static <E> Streams.FailableStream<E> stream(Collection<E> collection) {
        return new Streams.FailableStream<>(collection.stream());
    }

    public static <T, U, E extends Throwable> boolean test(FailableBiPredicate<T, U, E> failableBiPredicate, T t9, U u2) {
        return getAsBoolean(new org.apache.commons.io.file.c(failableBiPredicate, t9, u2, 5));
    }

    @SafeVarargs
    public static void tryWithResources(FailableRunnable<? extends Throwable> failableRunnable, FailableConsumer<Throwable, ? extends Throwable> failableConsumer, FailableRunnable<? extends Throwable>... failableRunnableArr) {
        if (failableConsumer == null) {
            failableConsumer = new e();
        }
        Streams.of(failableRunnableArr).forEach(new org.apache.commons.compress.archivers.zip.f(3));
        try {
            failableRunnable.run();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        if (failableRunnableArr != null) {
            for (FailableRunnable<? extends Throwable> failableRunnable2 : failableRunnableArr) {
                try {
                    failableRunnable2.run();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
            }
        }
        if (th != null) {
            try {
                failableConsumer.accept(th);
            } catch (Throwable th3) {
                throw rethrow(th3);
            }
        }
    }

    public static <T, E extends Throwable> void accept(final FailableConsumer<T, E> failableConsumer, final T t9) {
        run(new FailableRunnable() { // from class: org.apache.commons.lang3.function.g
            @Override // org.apache.commons.lang3.function.FailableRunnable
            public final void run() {
                failableConsumer.accept(t9);
            }
        });
    }

    public static <T, R, E extends Throwable> R apply(final FailableFunction<T, R, E> failableFunction, final T t9) {
        return (R) get(new FailableSupplier() { // from class: org.apache.commons.lang3.function.i
            @Override // org.apache.commons.lang3.function.FailableSupplier
            public final Object get() {
                return failableFunction.apply(t9);
            }
        });
    }

    public static <T> Streams.FailableStream<T> stream(Stream<T> stream) {
        return new Streams.FailableStream<>(stream);
    }

    public static <T, E extends Throwable> boolean test(FailablePredicate<T, E> failablePredicate, T t9) {
        return getAsBoolean(new org.apache.commons.io.i(14, failablePredicate, t9));
    }

    public static <E extends Throwable> void accept(final FailableDoubleConsumer<E> failableDoubleConsumer, final double d) {
        run(new FailableRunnable() { // from class: org.apache.commons.lang3.function.d
            @Override // org.apache.commons.lang3.function.FailableRunnable
            public final void run() {
                failableDoubleConsumer.accept(d);
            }
        });
    }

    public static <E extends Throwable> void accept(FailableIntConsumer<E> failableIntConsumer, int i7) {
        run(new org.apache.commons.lang3.m(i7, 1, failableIntConsumer));
    }

    public static <E extends Throwable> void accept(final FailableLongConsumer<E> failableLongConsumer, final long j) {
        run(new FailableRunnable() { // from class: org.apache.commons.lang3.function.c
            @Override // org.apache.commons.lang3.function.FailableRunnable
            public final void run() {
                failableLongConsumer.accept(j);
            }
        });
    }

    @SafeVarargs
    public static void tryWithResources(FailableRunnable<? extends Throwable> failableRunnable, FailableRunnable<? extends Throwable>... failableRunnableArr) {
        tryWithResources(failableRunnable, null, failableRunnableArr);
    }
}
