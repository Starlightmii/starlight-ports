package com.oplus.cota.main.receiver;

import a0.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import androidx.appcompat.app.m;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import f8.h;
import p4.e;
import r8.a;
import r8.g0;
import r8.h0;
import r8.q;

/* JADX INFO: loaded from: classes.dex */
public class AlarmReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            g0.a("AlarmReceiver", "---------------On action: " + intent.getAction() + intent.getStringExtra("from"));
        } catch (Exception e10) {
            g0.d("AlarmReceiver", e10.getMessage());
        }
        ArrayMap arrayMap = new ArrayMap();
        a.d(arrayMap);
        h hVar = (h) a.f8515e.f8658a.get("0");
        h hVar2 = (h) a.f8515e.f8658a.get("1");
        arrayMap.put("sim1_mcc", hVar.f5755a);
        arrayMap.put("sim1_mnc", hVar.f5756b);
        arrayMap.put("sim2_mcc", hVar2.f5755a);
        arrayMap.put("sim2_mnc", hVar2.f5756b);
        arrayMap.put("trigger_from", "send_simcard_from_polling");
        c.u(arrayMap, new StringBuilder("report sendSimcardInfo : "), "StatisticsUtil");
        a.Y0(context, "simcard_load_proof", arrayMap);
        if (!h0.g() || !a.O0(context) || h0.e("my_company") != 0) {
            if (a.N(context) == 0) {
                g0.a("AlarmReceiver", "Wait Network Reconnect");
                a.n0(context, 20211019);
                return;
            }
            Intent intent2 = new Intent("com.oplus.cota.START_SERVICE");
            intent2.putExtra("queryUpdate", true);
            intent2.putExtra("from", "AlarmReceiver," + intent.getStringExtra("from"));
            intent2.setClassName(context.getPackageName(), CotaService.class.getName());
            context.startService(intent2);
            return;
        }
        q qVarB = q.b();
        m mVar = qVarB.f8605h;
        if (mVar != null && mVar.isShowing()) {
            g0.a("CotaDialogHelper", "showNetWorkingTipsDialog: dialog is showing");
            return;
        }
        String string = context.getString(R.string.networking_tips_title);
        String string2 = context.getString(R.string.networking_tips_message);
        e eVar = new e(context, R.style.dialog_setting);
        eVar.p(string);
        eVar.g(string2);
        eVar.j(context.getString(R.string.goto_settings), new r8.h(context, 3), true);
        m mVarCreate = eVar.create();
        qVarB.f8605h = mVarCreate;
        mVarCreate.setCancelable(false);
        qVarB.f8605h.getWindow().setType(2038);
        qVarB.f8605h.show();
        eVar.e(true);
        eVar.s();
        h0.l(true);
    }
}
