package defpackage;

import android.content.Context;
import com.oplusos.romupdate.utils.a;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xb implements Runnable {
    public /* synthetic */ Context a;
    public /* synthetic */ String b;
    public /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        String str = this.b;
        String str2 = this.c;
        eg.i(context, "push_feedback");
        try {
            yb.q(a.b(context, str, str2, "NOT_QUERY"));
        } catch (Exception e) {
            nb.b("PushUtils", "push arrive upload error: " + e.getMessage());
        } finally {
            eg.h(context, "push_feedback");
        }
    }
}
