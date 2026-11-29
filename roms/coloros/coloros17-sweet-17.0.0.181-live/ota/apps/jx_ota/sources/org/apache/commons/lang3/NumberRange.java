package org.apache.commons.lang3;

import java.lang.Number;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class NumberRange<N extends Number> extends Range<N> {
    private static final long serialVersionUID = 1;

    public NumberRange(N n4, N n10, Comparator<N> comparator) {
        super(n4, n10, comparator);
    }
}
