package r8;

import android.content.Context;
import android.content.DialogInterface;
import android.os.PersistableBundle;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class o implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8588c;

    public /* synthetic */ o(int i7, Context context, String str) {
        this.f8586a = i7;
        this.f8587b = str;
        this.f8588c = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f8586a) {
            case 0:
                z7.e.k().s(2, true);
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(2, new a8.q(8));
                String str = this.f8587b;
                sparseArray.put(0, new n(0, str));
                z7.e.k().g(this.f8588c, str, sparseArray);
                dialogInterface.dismiss();
                break;
            default:
                g0.a("CotaDialogHelper", "wlan appointment click");
                PersistableBundle persistableBundle = new PersistableBundle();
                String str2 = this.f8587b;
                persistableBundle.putString("packageName", str2);
                int iV = a.V(str2);
                Context context = this.f8588c;
                a.d1(context, iV, persistableBundle);
                f0.j(context).q(true);
                dialogInterface.dismiss();
                break;
        }
    }
}
