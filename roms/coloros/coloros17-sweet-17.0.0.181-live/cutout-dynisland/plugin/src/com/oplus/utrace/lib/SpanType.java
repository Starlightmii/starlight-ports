package com.oplus.utrace.lib;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum SpanType {
    CodeSpans(1),
    IntentTrace(2);

    public static final Companion Companion = new Companion(null);
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final SpanType find(int i) {
            for (SpanType spanType : SpanType.values()) {
                if (spanType.getValue() == i) {
                    if (spanType == null) {
                        return SpanType.CodeSpans;
                    }
                    return spanType;
                }
            }
            spanType = null;
            if (spanType == null) {
                return SpanType.CodeSpans;
            }
            return spanType;
        }

        private Companion() {
        }
    }

    SpanType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* synthetic */ SpanType(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
