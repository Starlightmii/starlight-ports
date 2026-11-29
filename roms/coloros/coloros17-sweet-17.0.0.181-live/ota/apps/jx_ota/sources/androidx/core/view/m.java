package androidx.core.view;

import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements androidx.lifecycle.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1397b;

    public /* synthetic */ m(Object obj, int i9) {
        this.f1396a = i9;
        this.f1397b = obj;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(androidx.lifecycle.y yVar, Lifecycle$Event lifecycle$Event) {
        switch (this.f1396a) {
            case 0:
                Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
                o oVar = (o) this.f1397b;
                if (lifecycle$Event != lifecycle$Event2) {
                    oVar.getClass();
                } else {
                    oVar.a();
                }
                break;
            default:
                androidx.appcompat.widget.b0 this$0 = (androidx.appcompat.widget.b0) this.f1397b;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    this$0.f700e = true;
                } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    this$0.f700e = false;
                }
                break;
        }
    }
}
