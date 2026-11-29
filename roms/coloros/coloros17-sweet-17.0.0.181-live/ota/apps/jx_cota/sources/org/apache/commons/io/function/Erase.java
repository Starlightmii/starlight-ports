package org.apache.commons.io.function;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class Erase {
    private Erase() {
    }

    public static <T, U> void accept(IOBiConsumer<T, U> iOBiConsumer, T t9, U u2) {
        try {
            iOBiConsumer.accept(t9, u2);
        } catch (IOException e10) {
            rethrow(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, U, R> R apply(IOBiFunction<? super T, ? super U, ? extends R> iOBiFunction, T t9, U u2) {
        try {
            return iOBiFunction.apply(t9, u2);
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> int compare(IOComparator<? super T> iOComparator, T t9, T t10) {
        try {
            return iOComparator.compare(t9, t10);
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }

    public static <T> T get(IOSupplier<T> iOSupplier) {
        try {
            return iOSupplier.get();
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }

    public static <T extends Throwable> RuntimeException rethrow(Throwable th) throws Throwable {
        throw th;
    }

    public static void run(IORunnable iORunnable) {
        try {
            iORunnable.run();
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean test(IOPredicate<? super T> iOPredicate, T t9) {
        try {
            return iOPredicate.test(t9);
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }

    public static <T> void accept(IOConsumer<T> iOConsumer, T t9) {
        try {
            iOConsumer.accept(t9);
        } catch (IOException e10) {
            rethrow(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R> R apply(IOFunction<? super T, ? extends R> iOFunction, T t9) {
        try {
            return iOFunction.apply(t9);
        } catch (IOException e10) {
            throw rethrow(e10);
        }
    }
}
