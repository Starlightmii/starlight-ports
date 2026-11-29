package hd;

import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9671b;
    public final /* synthetic */ Context c;

    public /* synthetic */ h(Context context, String str) {
        this.f9670a = 7;
        this.c = context;
        this.f9671b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f9670a) {
            case 0:
                ((q) this.f9671b).getClass();
                Context context = this.c;
                q.K(1, context);
                ed.a.I(context, "11", "install_dialog");
                if (n8.g.v(context, "global_dialog_install")) {
                    dd.a.E(context, "global_dialog_install");
                }
                dialogInterface.dismiss();
                break;
            case 1:
                ((q) this.f9671b).r(this.c, dialogInterface);
                break;
            case 2:
                q qVar = (q) this.f9671b;
                qVar.getClass();
                Context context2 = this.c;
                q.K(3, context2);
                ed.a.I(context2, "14", "install_dialog");
                dialogInterface.dismiss();
                n8.g.z2(context2);
                qVar.H(context2);
                break;
            case 3:
                q qVar2 = (q) this.f9671b;
                Context context3 = this.c;
                if (i9 == 0) {
                    qVar2.getClass();
                    q.K(1, context3);
                    ed.a.I(context3, "11", "install_dialog");
                    if (n8.g.v(context3, "global_dialog_install")) {
                        dd.a.E(context3, "global_dialog_install");
                    }
                    dialogInterface.dismiss();
                } else if (i9 == 1) {
                    qVar2.r(context3, dialogInterface);
                } else if (i9 == 2) {
                    qVar2.getClass();
                    q.K(3, context3);
                    ed.a.I(context3, "14", "install_dialog");
                    dialogInterface.dismiss();
                    n8.g.z2(context3);
                    qVar2.H(context3);
                } else {
                    qVar2.getClass();
                }
                break;
            case 4:
                q qVar3 = (q) this.f9671b;
                Context context4 = this.c;
                if (i9 == 0) {
                    qVar3.getClass();
                    q.q(context4, dialogInterface);
                } else if (i9 == 1) {
                    qVar3.n(context4);
                    dialogInterface.dismiss();
                } else {
                    qVar3.getClass();
                }
                break;
            case 5:
                ((q) this.f9671b).n(this.c);
                dialogInterface.dismiss();
                break;
            case 6:
                ((q) this.f9671b).getClass();
                q.q(this.c, dialogInterface);
                break;
            default:
                n8.l.c("OTADialogHelper", "user agree jump to the needed activity");
                n8.g.J1(this.c, (String) this.f9671b);
                dialogInterface.dismiss();
                break;
        }
    }

    public /* synthetic */ h(q qVar, Context context, int i9) {
        this.f9670a = i9;
        this.f9671b = qVar;
        this.c = context;
    }
}
