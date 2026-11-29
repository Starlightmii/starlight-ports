package com.oplus.utrace.utils;

import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class TimeSupplier {
    public static final Companion Companion = new Companion(null);
    private static TimeSupplier instance = new TimeSupplier();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TimeSupplier getInstance() {
            return TimeSupplier.instance;
        }

        public final void setInstance(TimeSupplier timeSupplier) {
            Intrinsics.checkNotNullParameter(timeSupplier, "<set-?>");
            TimeSupplier.instance = timeSupplier;
        }

        private Companion() {
        }
    }

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
