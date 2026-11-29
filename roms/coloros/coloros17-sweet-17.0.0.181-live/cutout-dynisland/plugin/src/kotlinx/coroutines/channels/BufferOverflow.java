package kotlinx.coroutines.channels;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class BufferOverflow {
    public static final BufferOverflow b;
    public static final BufferOverflow c;
    public static final BufferOverflow d;
    public static final /* synthetic */ BufferOverflow[] e;

    static {
        BufferOverflow bufferOverflow = new BufferOverflow("SUSPEND", 0);
        b = bufferOverflow;
        BufferOverflow bufferOverflow2 = new BufferOverflow("DROP_OLDEST", 1);
        c = bufferOverflow2;
        BufferOverflow bufferOverflow3 = new BufferOverflow("DROP_LATEST", 2);
        d = bufferOverflow3;
        e = new BufferOverflow[]{bufferOverflow, bufferOverflow2, bufferOverflow3};
    }

    public static BufferOverflow valueOf(String str) {
        return (BufferOverflow) Enum.valueOf(BufferOverflow.class, str);
    }

    public static BufferOverflow[] values() {
        return (BufferOverflow[]) e.clone();
    }
}
