package r8;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.util.ArrayMap;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.CompanyNetWorkingTipsDialogActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8557b;

    public /* synthetic */ h(Context context, int i7) {
        this.f8556a = i7;
        this.f8557b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        f8.b bVar = f8.b.TYPE_COMPANY;
        Context context = this.f8557b;
        switch (this.f8556a) {
            case 0:
                a.v1(context, "click_from_dialog");
                ((x) a.f8516f.get(bVar)).e(Boolean.TRUE, "pref.company_appointment_upgrade");
                CompanyDownloadActivity.A(context);
                dialogInterface.dismiss();
                break;
            case 1:
                a.g1(context);
                ((x) a.f8516f.get(bVar)).e(Boolean.FALSE, "pref.company_appointment_upgrade");
                dialogInterface.dismiss();
                if ((context instanceof Activity) && !a.r0()) {
                    ((Activity) context).finish();
                    break;
                }
                break;
            case 2:
                OplusOperatorManager.getInstance().registerCotaObserver(((CotaApplication) context.getApplicationContext()).f5247b);
                ArrayMap arrayMap = h0.f8558a;
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "cotaRollback");
                    bundle.putString("component_name", "my_company");
                    g0.b("OplusOperatorInterface", "company rollback");
                    OplusOperatorManager.getInstance().handleCotaCmd(bundle);
                } catch (Exception e10) {
                    g0.b("OplusOperatorInterface", e10.getMessage());
                }
                dialogInterface.dismiss();
                break;
            case 3:
                Intent intent = new Intent(context, (Class<?>) CompanyNetWorkingTipsDialogActivity.class);
                intent.setFlags(335544320);
                context.startActivity(intent);
                break;
            case 4:
                a.t1(context, "click_from_notification");
                a.W0(context);
                break;
            default:
                if (!t.b().f8637c) {
                    f0.j(context).c();
                    f0.j(context).n();
                } else {
                    f0.j(context).c();
                    f0.j(context).r();
                }
                break;
        }
    }
}
