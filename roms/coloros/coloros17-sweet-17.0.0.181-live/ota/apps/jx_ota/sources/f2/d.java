package f2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.support.appcompat.R$dimen;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionEvent f8793a = MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MotionEvent f8794b = MotionEvent.obtain(0, 0, 1, 0.0f, 0.0f, 0);
    public final boolean c = true;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f8796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f8797g;

    public d(View view) {
        this.d = view;
        if (view != null) {
            this.f8797g = view.getContext();
        }
        if (view != null) {
            Context context = view.getContext();
            this.f8797g = context;
            context.getResources().getDimensionPixelOffset(R$dimen.coui_min_end_value_size);
            context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_width);
            context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_height);
        }
    }

    public final void a(boolean z10) {
        e eVar;
        if (this.c) {
            if (this.f8796f == null) {
                if (this.f8797g == null) {
                    e2.a.f("COUIPressFeedbackHelper", "ensureSpringAnimation: Context is null, skip press feedback animator");
                } else {
                    a aVar = new a(this.f8797g);
                    this.f8796f = aVar;
                    Iterator it = aVar.f9026a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar = null;
                            break;
                        }
                        j1.d dVar = (j1.d) it.next();
                        if (dVar instanceof e) {
                            eVar = (e) dVar;
                            break;
                        }
                    }
                    if (eVar == null) {
                        aVar.b(new e(aVar.f10327r));
                    }
                    aVar.p(false);
                    aVar.s(false);
                    aVar.a(new b(this, 0));
                    a aVar2 = this.f8796f;
                    if (aVar2 != null) {
                        View view = this.d;
                        if (view != null) {
                            aVar2.m(view.getWidth(), this.d.getHeight());
                        } else {
                            c cVar = this.f8795e;
                            if (cVar != null) {
                                aVar2.m(cVar.getTargetWidth(), this.f8795e.getTargetHeight());
                            }
                        }
                    }
                }
            }
            a aVar3 = this.f8796f;
            if (aVar3 == null) {
                return;
            }
            if (z10) {
                aVar3.k(this.f8793a);
            } else {
                aVar3.k(this.f8794b);
            }
        }
    }

    public d(Context context) {
        this.f8797g = context;
        context.getResources().getDimensionPixelOffset(R$dimen.coui_min_end_value_size);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_width);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_height);
    }
}
