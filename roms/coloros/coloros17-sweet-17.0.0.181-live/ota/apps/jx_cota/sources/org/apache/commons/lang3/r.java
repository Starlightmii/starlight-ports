package org.apache.commons.lang3;

import java.util.List;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return Streams.ArrayCollector.lambda$combiner$0((List) obj, (List) obj2);
    }
}
