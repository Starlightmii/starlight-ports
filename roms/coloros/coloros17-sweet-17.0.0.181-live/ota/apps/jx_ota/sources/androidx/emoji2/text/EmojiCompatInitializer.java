package androidx.emoji2.text;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.y;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements l0.b {
    @Override // l0.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // l0.b
    public final Object b(Context context) {
        Object objB;
        r rVar = new r(new m(context, 0));
        rVar.f1553a = 1;
        if (j.f1558j == null) {
            synchronized (j.f1557i) {
                try {
                    if (j.f1558j == null) {
                        j.f1558j = new j(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        l0.a aVarC = l0.a.c(context);
        aVarC.getClass();
        synchronized (l0.a.f11308e) {
            try {
                objB = aVarC.f11309a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final androidx.lifecycle.r lifecycle = ((y) objB).getLifecycle();
        lifecycle.a(new androidx.lifecycle.g() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.g
            public final void onResume(y yVar) {
                EmojiCompatInitializer.this.getClass();
                b.a(Looper.getMainLooper()).postDelayed(new n(0), 500L);
                lifecycle.b(this);
            }
        });
        return Boolean.TRUE;
    }
}
