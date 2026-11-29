package defpackage;

import android.view.WindowInsets;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ih {
    public static final ih b = new bh().a().a.a().a.b().a.c();
    public hh a;

    public static ih f(WindowInsets windowInsets) {
        windowInsets.getClass();
        ih ihVar = new ih();
        ihVar.a = new gh(ihVar, windowInsets);
        VarHandle.storeStoreFence();
        return ihVar;
    }

    public final int a() {
        return this.a.f().d;
    }

    public final int b() {
        return this.a.f().a;
    }

    public final int c() {
        return this.a.f().c;
    }

    public final int d() {
        return this.a.f().b;
    }

    public final WindowInsets e() {
        hh hhVar = this.a;
        if (hhVar instanceof dh) {
            return ((dh) hhVar).b;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ih) {
            return Objects.equals(this.a, ((ih) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        hh hhVar = this.a;
        if (hhVar == null) {
            return 0;
        }
        return hhVar.hashCode();
    }
}
