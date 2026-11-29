package kotlinx.coroutines.channels;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/channels/TickerMode;", "", "FIXED_PERIOD", "FIXED_DELAY", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TickerMode {
    public static final TickerMode FIXED_DELAY;
    public static final TickerMode FIXED_PERIOD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ TickerMode[] f11008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f11009b;

    static {
        TickerMode tickerMode = new TickerMode("FIXED_PERIOD", 0);
        FIXED_PERIOD = tickerMode;
        TickerMode tickerMode2 = new TickerMode("FIXED_DELAY", 1);
        FIXED_DELAY = tickerMode2;
        TickerMode[] tickerModeArr = {tickerMode, tickerMode2};
        f11008a = tickerModeArr;
        f11009b = kotlin.enums.b.a(tickerModeArr);
    }

    public static kotlin.enums.a getEntries() {
        return f11009b;
    }

    public static TickerMode valueOf(String str) {
        return (TickerMode) Enum.valueOf(TickerMode.class, str);
    }

    public static TickerMode[] values() {
        return (TickerMode[]) f11008a.clone();
    }
}
