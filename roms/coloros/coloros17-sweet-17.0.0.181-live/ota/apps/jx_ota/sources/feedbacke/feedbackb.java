package feedbacke;

import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import sf.b;

/* JADX INFO: loaded from: classes2.dex */
public final class feedbackb extends Lambda implements b {
    public static final feedbackb feedbacka = new feedbackb();

    public feedbackb() {
        super(1);
    }

    @Override // sf.b
    public final Object invoke(Object obj) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
    }
}
