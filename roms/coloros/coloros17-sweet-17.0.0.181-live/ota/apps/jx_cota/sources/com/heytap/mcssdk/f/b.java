package com.heytap.mcssdk.f;

import android.app.NotificationManager;
import android.content.Context;
import com.heytap.mcssdk.utils.d;
import com.heytap.mcssdk.utils.f;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5081a = 1;

    private void b(Context context, f7.b bVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        map.put(bVar.f5698s, arrayList);
        com.bumptech.glide.c.v(context, map);
    }

    @Override // com.heytap.mcssdk.f.c
    public void a(final Context context, f7.a aVar, final d7.b bVar) {
        if (aVar != null && aVar.getType() == 4103) {
            final f7.b bVar2 = (f7.b) aVar;
            if (bVar != null) {
                f.b(new Runnable() { // from class: com.heytap.mcssdk.f.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        f7.b bVar3 = bVar2;
                        if (bVar3.f5697r == 1) {
                            b.this.a(context, bVar3);
                        } else {
                            bVar.a(context, bVar3);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, f7.b bVar) {
        if (context == null) {
            d.b("context is null");
            return;
        }
        d.b("Receive revokeMessage  extra : " + bVar.f5699t + "notifyId :" + bVar.f5696q + "messageId : " + bVar.f5692m);
        ((NotificationManager) context.getSystemService("notification")).cancel(bVar.f5696q);
        b(context, bVar);
    }
}
