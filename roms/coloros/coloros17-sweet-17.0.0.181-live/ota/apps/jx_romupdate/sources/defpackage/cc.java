package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.ota.shelf.NotifyBean;
import com.oplus.ota.shelf.RUSShelfInfo;
import com.oplus.ota.shelf.RUSShelfService;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class cc extends Handler {
    public int a;
    public final /* synthetic */ dc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dc dcVar, Looper looper) {
        super(looper);
        this.b = dcVar;
        this.a = 10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z;
        ArrayList parcelableArrayList;
        String string;
        int i = message.what;
        nb.a("RUSShelfServiceImpl", "msg:" + i);
        int i2 = 0;
        switch (i) {
            case 101:
                bc bcVar = this.b.b;
                synchronized (bcVar.e) {
                    z = bcVar.b;
                    break;
                }
                int i3 = this.a;
                boolean z2 = i3 > 0;
                if (z && z2) {
                    this.a = i3 - 1;
                    nb.a("RUSShelfServiceImpl", "is running delay:150");
                    dc dcVar = this.b;
                    dcVar.d.removeMessages(101);
                    Message messageObtainMessage = dcVar.d.obtainMessage(101);
                    messageObtainMessage.setData(message.getData());
                    dcVar.d.sendMessageDelayed(messageObtainMessage, 150L);
                    return;
                }
                this.a = 10;
                bc bcVar2 = this.b.b;
                Bundle data = message.getData();
                synchronized (bcVar2) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    g8.I((Context) bcVar2.c, "sota_update_time", jCurrentTimeMillis);
                    g8.F((Context) bcVar2.c, "sota_intercept_times");
                    if (data == null) {
                        ArrayList arrayList = new ArrayList();
                        dc dcVar2 = (dc) bcVar2.g;
                        if (dcVar2 != null) {
                            dcVar2.a(arrayList, "sotaRusInstall", 2);
                        }
                        return;
                    }
                    ArrayList parcelableArrayList2 = data.getParcelableArrayList("sotaRUSConfig");
                    if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
                        nb.a("RUSShelfHelper", "infos:" + parcelableArrayList2.size() + " time:" + jCurrentTimeMillis);
                        v6 v6Var = new v6(1);
                        v6Var.b = bcVar2;
                        VarHandle.storeStoreFence();
                        int size = parcelableArrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = parcelableArrayList2.get(i4);
                            i4++;
                            RUSShelfInfo rUSShelfInfo = (RUSShelfInfo) obj;
                            for (int i5 = 0; i5 < 3 && !((Boolean) v6Var.apply(rUSShelfInfo)).booleanValue(); i5++) {
                                nb.a("RUSShelfHelper", "operation failed and retry:" + i5);
                            }
                        }
                        g8.J((Context) bcVar2.c, "need_notify_sota_update_data", bcVar2.b());
                        dc dcVar3 = (dc) bcVar2.g;
                        if (dcVar3 != null) {
                            dcVar3.a(parcelableArrayList2, "sotaRusInstall", 1);
                        }
                        return;
                    }
                    dc dcVar4 = (dc) bcVar2.g;
                    if (dcVar4 != null) {
                        dcVar4.a(parcelableArrayList2, "sotaRusInstall", 2);
                    }
                    return;
                }
            case 102:
                bc bcVar3 = this.b.b;
                bcVar3.getClass();
                ArrayList arrayList2 = new ArrayList();
                NotifyBean notifyBeanG = bcVar3.g();
                if (!(notifyBeanG == null ? false : notifyBeanG.hasBusinessCode())) {
                    nb.a("RUSShelfHelper", "data is null, not need notify.");
                    dc dcVar5 = (dc) bcVar3.g;
                    if (dcVar5 == null) {
                        return;
                    }
                    dcVar5.a(arrayList2, "sotaNotifyRUSUpdate", 3);
                    return;
                }
                List<String> list = notifyBeanG.mBusinessCode;
                bcVar3.h(list, null, false);
                try {
                    Thread.sleep(100L);
                    break;
                } catch (InterruptedException unused) {
                }
                List<String> list2 = notifyBeanG.mPackageNames;
                if (list2 != null && !list2.isEmpty()) {
                    Iterator<String> it = list2.iterator();
                    while (it.hasNext()) {
                        bcVar3.h(list, it.next(), true);
                    }
                }
                g8.F((Context) bcVar3.c, "need_notify_sota_update_data");
                dc dcVar6 = (dc) bcVar3.g;
                if (dcVar6 == null) {
                    return;
                }
                dcVar6.a(arrayList2, "sotaNotifyRUSUpdate", 1);
                return;
            case 103:
                RUSShelfService rUSShelfService = this.b.a;
                Bundle data2 = message.getData();
                ArrayList arrayList3 = new ArrayList();
                if (data2 != null && (parcelableArrayList = data2.getParcelableArrayList("sotaRUSConfig")) != null && !parcelableArrayList.isEmpty()) {
                    if (eg.d(rUSShelfService)) {
                        nb.a("DatabaseUtils", "query sota db is empty.");
                    } else {
                        int size2 = parcelableArrayList.size();
                        while (i2 < size2) {
                            Object obj2 = parcelableArrayList.get(i2);
                            i2++;
                            RUSShelfInfo rUSShelfInfo2 = (RUSShelfInfo) obj2;
                            if (TextUtils.isEmpty(rUSShelfInfo2.c)) {
                                nb.a("DatabaseUtils", "info code is empty, continue.");
                            } else {
                                try {
                                    Cursor cursorQuery = rUSShelfService.getContentResolver().query(j5.a, new String[]{"version"}, a9.d("filterName=\"", rUSShelfInfo2.c, "\""), null, null);
                                    if (cursorQuery != null) {
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                string = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                                                cursorQuery.close();
                                            }
                                            rUSShelfInfo2.e = string;
                                        } catch (Throwable th) {
                                            try {
                                                cursorQuery.close();
                                                break;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                } catch (Exception e) {
                                    nb.a("DatabaseUtils", "query version:" + e);
                                }
                                string = "";
                                rUSShelfInfo2.e = string;
                            }
                        }
                    }
                    arrayList3 = parcelableArrayList;
                }
                this.b.a(arrayList3, "sotaQueryRUSInfos", 1);
                return;
            default:
                return;
        }
    }
}
