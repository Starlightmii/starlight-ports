package qd;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f12661b;

    public /* synthetic */ b(f fVar, int i9) {
        this.f12660a = i9;
        this.f12661b = fVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f12660a) {
            case 0:
                this.f12661b.f12671g = null;
                break;
            case 1:
                f fVar = this.f12661b;
                fVar.d = null;
                fVar.f12667a = false;
                break;
            case 2:
                f fVar2 = this.f12661b;
                fVar2.d = null;
                fVar2.f12667a = false;
                break;
            case 3:
                f fVar3 = this.f12661b;
                fVar3.d = null;
                fVar3.f12667a = false;
                break;
            default:
                this.f12661b.f12668b = null;
                break;
        }
    }
}
