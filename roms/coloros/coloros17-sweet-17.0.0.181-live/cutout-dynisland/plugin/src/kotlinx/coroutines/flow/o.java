package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Rm;
import com.oplus.systemui.plugins.r8.Tl;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Tl {
    @Override // com.oplus.systemui.plugins.r8.Tl
    public final Qa c(Rm rm) {
        return c.c(new C0667x1(13, c.g(rm, new StartedWhileSubscribed$command$1(this, null)), new StartedWhileSubscribed$command$2(2, null)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        ((o) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(LongCompanionObject.MAX_VALUE) + (Long.hashCode(0L) * 31);
    }

    public final String toString() {
        ListBuilder builder = new ListBuilder(2);
        Intrinsics.checkNotNullParameter(builder, "builder");
        return "SharingStarted.WhileSubscribed(" + L6.g0(builder.i(), null, null, null, null, 63) + ')';
    }
}
