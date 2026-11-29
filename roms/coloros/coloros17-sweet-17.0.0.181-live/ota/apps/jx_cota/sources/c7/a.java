package c7;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m6.a f2707c;
    public final /* synthetic */ ExpandableBehavior d;

    public a(ExpandableBehavior expandableBehavior, View view, int i7, m6.a aVar) {
        this.d = expandableBehavior;
        this.f2705a = view;
        this.f2706b = i7;
        this.f2707c = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f2705a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.d;
        if (expandableBehavior.f4935a == this.f2706b) {
            Object obj = this.f2707c;
            expandableBehavior.a((View) obj, view, ((FloatingActionButton) obj).f4542n.f640a, false);
        }
        return false;
    }
}
