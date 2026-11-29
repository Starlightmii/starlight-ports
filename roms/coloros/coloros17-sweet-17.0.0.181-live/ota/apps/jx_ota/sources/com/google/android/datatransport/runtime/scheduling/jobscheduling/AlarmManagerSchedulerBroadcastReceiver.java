package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import q3.b;
import q3.f;
import ta.d;
import u3.g;
import y3.a;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4940a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i9 = intent.getExtras().getInt("attemptNumber");
        f.b(context);
        d dVarA = b.a();
        dVarA.s(queryParameter);
        dVarA.d = a.b(iIntValue);
        if (queryParameter2 != null) {
            dVarA.f13188b = Base64.decode(queryParameter2, 0);
        }
        g gVar = f.a().d;
        b bVarC = dVarA.c();
        com.coloros.operationmanual.sdk.b bVar = new com.coloros.operationmanual.sdk.b(8);
        gVar.getClass();
        gVar.f13248e.execute(new gd.a(gVar, bVarC, i9, bVar));
    }
}
