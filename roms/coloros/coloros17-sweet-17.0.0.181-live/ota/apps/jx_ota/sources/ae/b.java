package ae;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f239a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f240b;

    public /* synthetic */ b(ce.a aVar, int i9, w1.f fVar) {
        this.f240b = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f239a) {
            case 0:
                ce.a aVar = (ce.a) this.f240b;
                aVar.getClass();
                a8.e.d("SauSelfUpdateAgent", "onCancel");
                aVar.c.d = null;
                break;
            default:
                jf.e eVar = (jf.e) this.f240b;
                eVar.f10540b = null;
                eVar.d = null;
                break;
        }
    }

    public /* synthetic */ b(jf.e eVar) {
        this.f240b = eVar;
    }
}
