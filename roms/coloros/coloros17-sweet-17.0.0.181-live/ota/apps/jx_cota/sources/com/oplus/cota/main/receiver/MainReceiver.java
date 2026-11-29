package com.oplus.cota.main.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.os.UserManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.oplus.cota.main.service.CotaService;
import f8.h;
import java.util.HashMap;
import ka.i;
import r8.a;
import r8.g0;
import r8.k0;
import r8.n0;
import r8.t;
import r8.w;

/* JADX INFO: loaded from: classes.dex */
public class MainReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5266a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        g0.a("MainReceiver", "On action: " + action);
        if (!"oplus.intent.action.COTA_SIM_STATE_CHANGED".equals(action)) {
            if ("android.intent.action.TIME_SET".equals(action)) {
                Intent intent2 = new Intent(context, (Class<?>) CotaService.class);
                intent2.setAction("com.oplus.cota.COTA_SIM_STATE_CHANGED");
                intent2.putExtra("from", "timeChanged");
                intent2.putExtras(intent);
                context.startService(intent2);
                return;
            }
            return;
        }
        int intExtra = intent.getIntExtra("slot", -1);
        if (intExtra >= 0) {
            try {
                String stringExtra = intent.getStringExtra("mcc");
                String stringExtra2 = intent.getStringExtra("mnc");
                String stringExtra3 = intent.getStringExtra("gid1");
                String stringExtra4 = intent.getStringExtra("gid2");
                String strValueOf = String.valueOf(intExtra);
                String stringExtra5 = intent.getStringExtra("spn");
                String stringExtra6 = intent.getStringExtra("cdmaimsi");
                String stringExtra7 = intent.getStringExtra("lteimsi");
                SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = ((SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoForSimSlotIndex(intExtra);
                String iccId = activeSubscriptionInfoForSimSlotIndex != null ? activeSubscriptionInfoForSimSlotIndex.getIccId() : "";
                h hVar = new h();
                hVar.f5761h = strValueOf;
                hVar.f5755a = stringExtra;
                hVar.f5756b = stringExtra2;
                hVar.f5757c = stringExtra5;
                hVar.d = stringExtra3;
                hVar.f5758e = stringExtra4;
                hVar.f5759f = stringExtra7;
                hVar.f5760g = stringExtra6;
                hVar.f5762i = iccId;
                w wVar = a.f8515e;
                wVar.getClass();
                boolean zA = i.a(strValueOf, "0");
                HashMap map = wVar.f8658a;
                if (zA) {
                    map.put("0", hVar);
                } else if (i.a(strValueOf, "1")) {
                    map.put("1", hVar);
                }
                if (a.D0() && intExtra == a.G(context)) {
                    t.b().f8646n = (h) a.f8515e.f8658a.get(strValueOf);
                    Object obj = k0.f8569b;
                    a.L().a(2);
                }
                s8.a.f9099a.execute(new androidx.appcompat.app.t(6, context, hVar));
            } catch (Exception e10) {
                g0.d("MainReceiver", "handleSimCardUpdateFromIntent: " + e10.getMessage());
            }
        }
        if (!((UserManager) n0.f(context).f8585a).isUserUnlocked()) {
            a.f8515e.d(Long.valueOf(SystemClock.elapsedRealtime()), "pref.query_refuse_time");
            return;
        }
        a.f8515e.d(0L, "pref.query_refuse_time");
        Intent intent3 = new Intent(context, (Class<?>) CotaService.class);
        intent3.setAction("com.oplus.cota.COTA_SIM_STATE_CHANGED");
        intent3.putExtra("from", "simChanged");
        intent3.putExtras(intent);
        context.startService(intent3);
    }
}
