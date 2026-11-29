package org.apache.commons.lang3.stream;

import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public class IntStreams {
    public static IntStream range(int i7) {
        return IntStream.range(0, i7);
    }

    public static IntStream rangeClosed(int i7) {
        return IntStream.rangeClosed(0, i7);
    }
}
