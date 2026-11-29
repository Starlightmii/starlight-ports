package g;

import android.view.View;
import android.view.animation.BaseInterpolator;
import androidx.appcompat.widget.v3;
import i0.u0;
import java.util.ArrayList;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseInterpolator f5836c;
    public b0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5837e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5835b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v3 f5838f = new v3(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5834a = new ArrayList();

    public final void a() {
        if (this.f5837e) {
            ArrayList arrayList = this.f5834a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((u0) obj).b();
            }
            this.f5837e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f5837e) {
            return;
        }
        ArrayList arrayList = this.f5834a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            u0 u0Var = (u0) obj;
            long j = this.f5835b;
            if (j >= 0) {
                u0Var.c(j);
            }
            BaseInterpolator baseInterpolator = this.f5836c;
            if (baseInterpolator != null && (view = (View) u0Var.f6338a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.d != null) {
                u0Var.d(this.f5838f);
            }
            View view2 = (View) u0Var.f6338a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f5837e = true;
    }
}
