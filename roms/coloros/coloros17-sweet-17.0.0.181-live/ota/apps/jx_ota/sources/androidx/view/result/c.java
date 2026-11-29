package androidx.view.result;

import android.content.Intent;
import androidx.fragment.app.h0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f356b;
    public final /* synthetic */ f c;
    public final /* synthetic */ re.c d;

    public /* synthetic */ c(f fVar, String str, re.c cVar, int i9) {
        this.f355a = i9;
        this.c = fVar;
        this.f356b = str;
        this.d = cVar;
    }

    @Override // androidx.view.result.b
    public final void a(Intent intent) throws Exception {
        switch (this.f355a) {
            case 0:
                f fVar = this.c;
                HashMap map = fVar.c;
                String str = this.f356b;
                Integer num = (Integer) map.get(str);
                h0 h0Var = (h0) this.d;
                if (num != null) {
                    fVar.f363e.add(str);
                    try {
                        fVar.b(num.intValue(), h0Var, intent);
                        return;
                    } catch (Exception e3) {
                        fVar.f363e.remove(str);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + h0Var + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                f fVar2 = this.c;
                HashMap map2 = fVar2.c;
                String str2 = this.f356b;
                Integer num2 = (Integer) map2.get(str2);
                re.c cVar = this.d;
                if (num2 != null) {
                    fVar2.f363e.add(str2);
                    try {
                        fVar2.b(num2.intValue(), cVar, intent);
                        return;
                    } catch (Exception e10) {
                        fVar2.f363e.remove(str2);
                        throw e10;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + cVar + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }
}
