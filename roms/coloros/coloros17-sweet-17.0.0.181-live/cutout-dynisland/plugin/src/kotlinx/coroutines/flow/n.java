package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.C0240hk;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Rm;
import com.oplus.systemui.plugins.r8.Tl;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Tl {
    @Override // com.oplus.systemui.plugins.r8.Tl
    public final Qa c(Rm rm) {
        return new C0240hk(new StartedLazily$command$1(rm, null));
    }

    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
