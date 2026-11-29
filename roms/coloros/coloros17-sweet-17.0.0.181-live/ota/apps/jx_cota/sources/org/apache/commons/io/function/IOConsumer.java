package org.apache.commons.io.function;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOConsumer<T> {
    public static final IOConsumer<?> NOOP_IO_CONSUMER = new k();

    static <T> void forAll(IOConsumer<T> iOConsumer, Iterable<T> iterable) {
        IOStreams.forAll(IOStreams.of(iterable), iOConsumer);
    }

    static <T> void forEach(Iterable<T> iterable, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(IOStreams.of(iterable), iOConsumer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default void lambda$andThen$1(IOConsumer iOConsumer, Object obj) {
        accept(obj);
        iOConsumer.accept(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$asConsumer$2(Object obj) {
        Uncheck.accept(this, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(Object obj) {
    }

    static <T> IOConsumer<T> noop() {
        return (IOConsumer<T>) NOOP_IO_CONSUMER;
    }

    void accept(T t9);

    default IOConsumer<T> andThen(IOConsumer<? super T> iOConsumer) {
        Objects.requireNonNull(iOConsumer, "after");
        return new j(0, this, iOConsumer);
    }

    default Consumer<T> asConsumer() {
        return new v(this, 1);
    }

    static <T> void forAll(IOConsumer<T> iOConsumer, Stream<T> stream) {
        IOStreams.forAll(stream, iOConsumer, new w(1));
    }

    static <T> void forEach(Stream<T> stream, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(stream, iOConsumer);
    }

    @SafeVarargs
    static <T> void forAll(IOConsumer<T> iOConsumer, T... tArr) {
        IOStreams.forAll(IOStreams.of(tArr), iOConsumer);
    }

    static <T> void forEach(T[] tArr, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(IOStreams.of(tArr), iOConsumer);
    }
}
