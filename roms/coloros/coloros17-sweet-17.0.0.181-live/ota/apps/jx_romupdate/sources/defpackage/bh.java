package defpackage;

import android.graphics.Insets;
import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class bh extends ch {
    public final WindowInsets.Builder a;

    public bh(@NonNull ih ihVar) {
        WindowInsets windowInsetsE = ihVar.e();
        this.a = windowInsetsE != null ? new WindowInsets.Builder(windowInsetsE) : new WindowInsets.Builder();
    }

    @Override // defpackage.ch
    @NonNull
    public ih a() {
        return ih.f(this.a.build());
    }

    public void b(@NonNull j8 j8Var) {
        this.a.setSystemWindowInsets(Insets.of(j8Var.a, j8Var.b, j8Var.c, j8Var.d));
    }

    public bh() {
        this.a = new WindowInsets.Builder();
    }
}
