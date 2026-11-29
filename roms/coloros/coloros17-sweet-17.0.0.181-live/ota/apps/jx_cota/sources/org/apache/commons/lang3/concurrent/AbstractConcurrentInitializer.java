package org.apache.commons.lang3.concurrent;

import java.lang.Exception;
import java.util.Objects;
import org.apache.commons.lang3.builder.AbstractSupplier;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.function.FailableConsumer;
import org.apache.commons.lang3.function.FailableSupplier;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractConcurrentInitializer<T, E extends Exception> implements ConcurrentInitializer<T> {
    private final FailableConsumer<? super T, ? extends Exception> closer;
    private final FailableSupplier<? extends T, ? extends Exception> initializer;

    public static abstract class AbstractBuilder<I extends AbstractConcurrentInitializer<T, E>, T, B extends AbstractBuilder<I, T, B, E>, E extends Exception> extends AbstractSupplier<I, B, E> {
        private FailableConsumer<T, ? extends Exception> closer = FailableConsumer.nop();
        private FailableSupplier<T, ? extends Exception> initializer = FailableSupplier.nul();

        public FailableConsumer<T, ? extends Exception> getCloser() {
            return this.closer;
        }

        public FailableSupplier<T, ? extends Exception> getInitializer() {
            return this.initializer;
        }

        public B setCloser(FailableConsumer<T, ? extends Exception> failableConsumer) {
            if (failableConsumer == null) {
                failableConsumer = FailableConsumer.nop();
            }
            this.closer = failableConsumer;
            return asThis();
        }

        public B setInitializer(FailableSupplier<T, ? extends Exception> failableSupplier) {
            if (failableSupplier == null) {
                failableSupplier = FailableSupplier.nul();
            }
            this.initializer = failableSupplier;
            return asThis();
        }
    }

    public AbstractConcurrentInitializer() {
        this(FailableSupplier.nul(), FailableConsumer.nop());
    }

    public void close() throws ConcurrentException {
        if (isInitialized()) {
            try {
                this.closer.accept(get());
            } catch (Exception e10) {
                throw new ConcurrentException(ExceptionUtils.throwUnchecked(e10));
            }
        }
    }

    public abstract E getTypedException(Exception exc);

    public T initialize() throws Exception {
        try {
            return this.initializer.get();
        } catch (Exception e10) {
            ExceptionUtils.throwUnchecked(e10);
            Exception typedException = getTypedException(e10);
            if (typedException.getClass().isAssignableFrom(e10.getClass())) {
                throw e10;
            }
            throw typedException;
        }
    }

    public abstract boolean isInitialized();

    public AbstractConcurrentInitializer(FailableSupplier<? extends T, ? extends Exception> failableSupplier, FailableConsumer<? super T, ? extends Exception> failableConsumer) {
        Objects.requireNonNull(failableConsumer, "closer");
        this.closer = failableConsumer;
        Objects.requireNonNull(failableSupplier, "initializer");
        this.initializer = failableSupplier;
    }
}
