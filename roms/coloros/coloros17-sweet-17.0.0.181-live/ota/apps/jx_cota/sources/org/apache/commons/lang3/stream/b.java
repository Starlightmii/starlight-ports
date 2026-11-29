package org.apache.commons.lang3.stream;

import java.util.List;
import java.util.StringJoiner;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7961a;

    public /* synthetic */ b(int i7) {
        this.f7961a = i7;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f7961a) {
            case 0:
                StringBuilder sb = (StringBuilder) obj;
                sb.append((CharSequence) obj2);
                return sb;
            case 1:
                return ((StringJoiner) obj).merge((StringJoiner) obj2);
            default:
                return Streams.ArrayCollector.lambda$combiner$0((List) obj, (List) obj2);
        }
    }
}
