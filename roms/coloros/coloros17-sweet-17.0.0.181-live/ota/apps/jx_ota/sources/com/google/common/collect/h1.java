package com.google.common.collect;

import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collector f6371a = Collector.of(new c1(3), new z0(0), new x0(2), new y0(2), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Collector f6372b = Collector.of(new c1(4), new z0(1), new x0(3), new y0(3), new Collector.Characteristics[0]);
    public static final Collector c = Collector.of(new c1(5), new z0(2), new x0(1), new y0(1), new Collector.Characteristics[0]);

    public static Collector a(Function function, ToIntFunction toIntFunction) {
        function.getClass();
        toIntFunction.getClass();
        return Collector.of(new c1(6), new d1(function, toIntFunction, 0), new x0(5), new y0(5), new Collector.Characteristics[0]);
    }
}
