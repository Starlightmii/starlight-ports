package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import com.oplus.systemui.plugins.r8.C0064bb;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0512re;
import com.oplus.systemui.plugins.r8.C0675x9;
import com.oplus.systemui.plugins.r8.C0703y9;
import com.oplus.systemui.plugins.r8.Gc;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Ti;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiCompatInitializer implements Gc {
    @Override // com.oplus.systemui.plugins.r8.Gc
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // com.oplus.systemui.plugins.r8.Gc
    public final Object b(Context context) {
        Object objC;
        C0064bb c0064bb = new C0064bb(new Ti(context, 1));
        c0064bb.b = 1;
        if (C0675x9.j == null) {
            synchronized (C0675x9.i) {
                try {
                    if (C0675x9.j == null) {
                        C0675x9.j = new C0675x9(c0064bb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0222h2 c0222h2J = C0222h2.j(context);
        c0222h2J.getClass();
        synchronized (C0222h2.e) {
            try {
                objC = ((HashMap) c0222h2J.b).get(ProcessLifecycleInitializer.class);
                if (objC == null) {
                    objC = c0222h2J.c(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0512re c0512reA = ((InterfaceC0457pe) objC).a();
        c0512reA.a(new C0703y9(this, c0512reA));
        return Boolean.TRUE;
    }
}
