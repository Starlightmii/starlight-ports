package a8;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f152a;

    private final void a(DialogInterface dialogInterface, int i7) {
    }

    private final void b(DialogInterface dialogInterface, int i7) {
    }

    private final void c(DialogInterface dialogInterface, int i7) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f152a) {
            case 0:
                r8.t.b().f8637c = false;
                break;
            case 1:
            case 2:
            case 3:
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
