package androidx.profileinstaller;

import android.content.Context;
import com.oplus.systemui.livealert.classic.source.d;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Gc;
import com.oplus.systemui.plugins.r8.Ni;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileInstallerInitializer implements Gc {
    @Override // com.oplus.systemui.plugins.r8.Gc
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.systemui.plugins.r8.Gc
    public final Object b(Context context) {
        Ni.a(new d(10, this, context.getApplicationContext()));
        return new C0730z8(18);
    }
}
