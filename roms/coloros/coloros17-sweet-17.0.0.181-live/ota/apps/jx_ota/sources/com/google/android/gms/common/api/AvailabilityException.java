package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AvailabilityException extends Exception {
    private final k.b zaa;

    public AvailabilityException(k.b bVar) {
        this.zaa = bVar;
    }

    public ConnectionResult getConnectionResult(f fVar) {
        k.b bVar = this.zaa;
        g4.a aVar = fVar.f5040e;
        i4.l.a(dc.a.u("The given API (", (String) aVar.f9083b.c, ") was not part of the availability request."), bVar.getOrDefault(aVar, null) != null);
        ConnectionResult connectionResult = (ConnectionResult) this.zaa.getOrDefault(aVar, null);
        i4.l.d(connectionResult);
        return connectionResult;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((k.g) this.zaa.keySet()).iterator();
        boolean z10 = true;
        while (true) {
            k.f fVar = (k.f) it;
            if (!fVar.hasNext()) {
                break;
            }
            g4.a aVar = (g4.a) fVar.next();
            ConnectionResult connectionResult = (ConnectionResult) this.zaa.getOrDefault(aVar, null);
            i4.l.d(connectionResult);
            z10 &= !connectionResult.k();
            arrayList.add(((String) aVar.f9083b.c) + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }

    public ConnectionResult getConnectionResult(j jVar) {
        k.b bVar = this.zaa;
        g4.a aVar = ((f) jVar).f5040e;
        i4.l.a(dc.a.u("The given API (", (String) aVar.f9083b.c, ") was not part of the availability request."), bVar.getOrDefault(aVar, null) != null);
        ConnectionResult connectionResult = (ConnectionResult) this.zaa.getOrDefault(aVar, null);
        i4.l.d(connectionResult);
        return connectionResult;
    }
}
