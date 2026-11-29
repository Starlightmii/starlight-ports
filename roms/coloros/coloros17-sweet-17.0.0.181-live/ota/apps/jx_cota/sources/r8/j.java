package r8;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.cota.R;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f8565c;

    public j(q qVar, Context context, boolean z10) {
        this.f8565c = qVar;
        this.f8563a = context;
        this.f8564b = z10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        q qVar = this.f8565c;
        qVar.getClass();
        Context context = this.f8563a;
        String string = context.getString(R.string.company_apps_clear_second_confirm_title);
        String string2 = context.getString(R.string.company_apps_clear_second_confirm_content);
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.p(string);
        eVar.g(string2);
        eVar.h(R.string.cancel, new k(qVar, context, 1));
        eVar.m(R.string.company_apps_clear_onekey, new h(context, 2));
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setCancelable(false);
        if (this.f8564b) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
        dialogInterface.dismiss();
    }
}
