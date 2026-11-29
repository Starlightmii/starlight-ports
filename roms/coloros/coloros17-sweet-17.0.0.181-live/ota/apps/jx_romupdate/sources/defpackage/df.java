package defpackage;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.j;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class df implements View.OnClickListener {
    public u0 a;
    public /* synthetic */ j b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.b;
        Window.Callback callback = jVar.k;
        if (callback == null || !jVar.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.a);
    }
}
