package androidx.emoji2.text;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements a1.b {
    @Override // a1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // a1.b
    public final Object b(Context context) {
        Object objB;
        l lVar = new l();
        lVar.f1397a = context.getApplicationContext();
        r rVar = new r(lVar);
        rVar.f1380a = 1;
        if (i.f1383k == null) {
            synchronized (i.j) {
                try {
                    if (i.f1383k == null) {
                        i.f1383k = new i(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a1.a aVarC = a1.a.c(context);
        aVarC.getClass();
        synchronized (a1.a.f18e) {
            try {
                objB = aVarC.f19a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final androidx.lifecycle.o lifecycle = ((androidx.lifecycle.u) objB).getLifecycle();
        lifecycle.a(new androidx.lifecycle.e(this) { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.e
            public final void onResume(androidx.lifecycle.u uVar) {
                b.a(Looper.getMainLooper()).postDelayed(new m(), 500L);
                lifecycle.b(this);
            }
        });
        return Boolean.TRUE;
    }
}
