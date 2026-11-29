package com.oplus.utrace.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Interval {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_WINDOW = 60000;
    private static final long MIN_CHECK_INTERVAL = 1000;
    private long checkTime;
    private long execTime;
    private final long window;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public Interval() {
        this(0L, 1, null);
    }

    private final boolean checkInternal() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.checkTime < 1000) {
            return false;
        }
        this.checkTime = jCurrentTimeMillis;
        long j = this.window;
        if (jCurrentTimeMillis / j == this.execTime / j) {
            return false;
        }
        this.execTime = jCurrentTimeMillis;
        return true;
    }

    public final boolean check() {
        return checkInternal();
    }

    public final void exec(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (checkInternal()) {
            block.invoke();
        }
    }

    public Interval(long j) {
        this.window = j;
    }

    public /* synthetic */ Interval(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 60000L : j);
    }
}
