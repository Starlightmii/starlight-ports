package rg;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MathContext f12918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileTime f12919b;
    public static final BigDecimal c;
    public static final BigDecimal d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigDecimal f12920e;

    static {
        BigDecimal.valueOf(Long.MIN_VALUE);
        BigDecimal.valueOf(Long.MAX_VALUE);
        f12918a = new MathContext(0, RoundingMode.FLOOR);
        f12919b = FileTime.from(Instant.EPOCH);
        c = BigDecimal.valueOf(-116444736000000000L);
        d = BigDecimal.valueOf(TimeUnit.SECONDS.toNanos(1L) / 100);
        BigDecimal.valueOf(TimeUnit.MILLISECONDS.toNanos(1L) / 100);
        f12920e = BigDecimal.valueOf(100L);
    }
}
