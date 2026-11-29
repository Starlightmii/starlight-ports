package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class fh extends eh {
    public fh(@NonNull ih ihVar, @NonNull WindowInsets windowInsets) {
        super(ihVar, windowInsets);
    }

    @Override // defpackage.hh
    @NonNull
    public ih a() {
        return ih.f(this.b.consumeDisplayCutout());
    }

    @Override // defpackage.hh
    @Nullable
    public c6 d() {
        DisplayCutout displayCutout = this.b.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        c6 c6Var = new c6();
        c6Var.a = displayCutout;
        VarHandle.storeStoreFence();
        return c6Var;
    }

    @Override // defpackage.hh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fh) {
            return Objects.equals(this.b, ((fh) obj).b);
        }
        return false;
    }

    @Override // defpackage.hh
    public int hashCode() {
        return this.b.hashCode();
    }
}
