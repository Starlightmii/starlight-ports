package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ug {
    public final ArrayList a;
    public long b = -1;
    public Interpolator c;
    public vg d;
    public boolean e;
    public final ef f;

    public ug() {
        ef efVar = new ef(1);
        efVar.g = this;
        efVar.e = false;
        efVar.f = 0;
        VarHandle.storeStoreFence();
        this.f = efVar;
        this.a = new ArrayList();
    }

    public final void a() {
        if (this.e) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((tg) obj).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tg tgVar = (tg) obj;
            long j = this.b;
            if (j >= 0) {
                tgVar.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) tgVar.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                tgVar.d(this.f);
            }
            View view2 = (View) tgVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
