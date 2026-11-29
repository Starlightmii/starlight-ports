package androidx.appcompat.widget;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i0.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f642c;

    public a(FloatingActionButton floatingActionButton) {
        this.f640a = false;
        this.f641b = 0;
        this.f642c = floatingActionButton;
    }

    @Override // i0.v0
    public void a() {
        this.f640a = true;
    }

    @Override // i0.v0
    public void onAnimationEnd() {
        if (this.f640a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f642c;
        actionBarContextView.f474f = null;
        super/*android.view.View*/.setVisibility(this.f641b);
    }

    @Override // i0.v0
    public void onAnimationStart() {
        super/*android.view.View*/.setVisibility(0);
        this.f640a = false;
    }

    public a() {
        this.f641b = 0;
        this.f640a = false;
        this.f642c = new HashMap();
    }

    public a(ActionBarContextView actionBarContextView) {
        this.f642c = actionBarContextView;
        this.f640a = false;
    }
}
