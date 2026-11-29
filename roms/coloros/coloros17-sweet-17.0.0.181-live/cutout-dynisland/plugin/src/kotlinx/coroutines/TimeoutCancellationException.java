package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.En;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class TimeoutCancellationException extends CancellationException {
    public final transient En b;

    public TimeoutCancellationException(String str, En en) {
        super(str);
        this.b = en;
    }
}
