package g;

import android.view.View;
import android.view.animation.BaseInterpolator;
import androidx.appcompat.widget.x3;
import androidx.core.view.z0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public BaseInterpolator c;
    public a8.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9014e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9013b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x3 f9015f = new x3(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9012a = new ArrayList();

    public final void a() {
        if (this.f9014e) {
            Iterator it = this.f9012a.iterator();
            while (it.hasNext()) {
                ((z0) it.next()).b();
            }
            this.f9014e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f9014e) {
            return;
        }
        for (z0 z0Var : this.f9012a) {
            long j2 = this.f9013b;
            if (j2 >= 0) {
                z0Var.c(j2);
            }
            BaseInterpolator baseInterpolator = this.c;
            if (baseInterpolator != null && (view = (View) z0Var.f1417a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.d != null) {
                z0Var.d(this.f9015f);
            }
            View view2 = (View) z0Var.f1417a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f9014e = true;
    }
}
