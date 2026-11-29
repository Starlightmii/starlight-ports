package com.heytap.mcssdk.d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.constant.c;
import f7.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5072c;
    private int d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private StatusBarNotification f5076h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5070a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<d> f5071b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f5073e = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f5077a = new b();

        private a() {
        }
    }

    private int a(List<d> list, int i7) {
        int size = list == null ? 0 : list.size();
        if (i7 <= 0 || size == 0) {
            return i7;
        }
        if (size < i7) {
            int i10 = i7 - size;
            list.clear();
            return i10;
        }
        for (int i11 = 0; i11 < i7; i11++) {
            list.remove((size - 1) - i11);
        }
        return 0;
    }

    private void b() {
        this.f5074f = 0;
        this.f5075g = 0;
        this.f5072c = 0;
        this.d = 0;
        this.f5071b.clear();
        this.f5073e.clear();
        this.f5076h = null;
    }

    public static b a() {
        return a.f5077a;
    }

    private void b(int i7) {
        if (i7 == -1) {
            this.f5075g++;
        } else if (i7 == 1) {
            this.f5074f++;
        }
    }

    private f7.b a(Context context, d dVar) {
        String packageName = context.getPackageName();
        String str = dVar.f5714a;
        f7.b bVar = new f7.b();
        bVar.f5692m = "";
        bVar.f5691l = packageName;
        bVar.E = str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.heytap.mcssdk.constant.d.b.f5063a, "false");
            String str2 = dVar.d;
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(com.heytap.mcssdk.constant.d.b.f5064b, str2);
            }
            bVar.f5699t = jSONObject.toString();
        } catch (JSONException unused) {
        }
        return bVar;
    }

    private void a(int i7) {
        if (i7 == 7) {
            this.f5072c++;
        } else if (i7 == 5) {
            this.d++;
        }
    }

    private void a(NotificationManager notificationManager, Context context, int i7) {
        a(com.heytap.mcssdk.d.a.a(notificationManager, context.getPackageName()), i7);
    }

    private void a(Context context, NotificationManager notificationManager, int i7) {
        a(this.f5071b, i7);
        a(context, notificationManager, this.f5071b);
    }

    private void a(Context context, NotificationManager notificationManager, List<d> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        a(context, notificationManager, jSONArray, list, arrayList);
        if (jSONArray.length() != 0) {
            try {
                jSONObject.put(com.heytap.mcssdk.constant.d.b.f5065c, jSONArray);
                PushService.getInstance().cancelNotification(jSONObject);
            } catch (JSONException unused) {
            }
        }
        if (arrayList.size() != 0) {
            HashMap map = new HashMap();
            map.put(c.a.d, arrayList);
            com.bumptech.glide.c.v(context, map);
        }
    }

    private void a(Context context, NotificationManager notificationManager, JSONArray jSONArray, List<d> list, List<f7.b> list2) {
        for (d dVar : list) {
            boolean z10 = dVar.f5717e;
            int i7 = dVar.f5720h;
            String str = dVar.f5714a;
            if (z10) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("EXTRA_MESSAGE_ID", str);
                    jSONObject.put("EXTRA_NOTIFY_ID", i7);
                    jSONArray.put(jSONObject);
                } catch (JSONException unused) {
                }
            } else {
                list2.add(a(context, dVar));
                this.f5073e.add(str);
            }
            notificationManager.cancel(i7);
        }
    }

    private void a(d dVar) {
        if (dVar.f5716c != 1) {
            return;
        }
        if (this.f5071b.size() != 0) {
            for (int size = this.f5071b.size() - 1; size >= 0; size--) {
                d dVar2 = this.f5071b.get(size);
                if (dVar.f5715b >= dVar2.f5715b && dVar.f5718f >= dVar2.f5718f) {
                    this.f5071b.add(size + 1, dVar2);
                    return;
                }
            }
        }
        this.f5071b.add(0, dVar);
    }

    private void a(g7.a aVar, boolean z10, g7.b bVar) {
        if (aVar != null) {
            aVar.a();
        }
    }

    private void a(g7.b bVar, d dVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("EXTRA_AUTO_DELETE", dVar.f5716c);
        bundle.putInt("EXTRA_IMPORTANT_LEVEL", dVar.f5715b);
        bundle.putString("EXTRA_MESSAGE_ID", dVar.f5714a);
        bundle.putLong("EXTRA_POST_TIME", System.currentTimeMillis());
        bundle.putBoolean("EXTRA_IS_MCS", false);
        bundle.putString("EXTRA_STATISTIC_DATA", dVar.d);
        throw null;
    }

    public void a(g7.b bVar, g7.a aVar) {
    }

    private void a(StatusBarNotification[] statusBarNotificationArr, int i7) {
        b();
        if (statusBarNotificationArr != null && statusBarNotificationArr.length != 0) {
            for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
                Bundle bundle = statusBarNotification.getNotification().extras;
                boolean z10 = bundle.getBoolean("EXTRA_IS_MCS", true);
                long j = bundle.getLong("EXTRA_POST_TIME", statusBarNotification.getPostTime());
                String string = bundle.getString("EXTRA_MESSAGE_ID", "");
                int i10 = bundle.getInt("EXTRA_AUTO_DELETE", 1);
                int i11 = bundle.getInt("EXTRA_IMPORTANT_LEVEL", 5);
                String string2 = bundle.getString("EXTRA_STATISTIC_DATA");
                int id = statusBarNotification.getId();
                if (i7 == id) {
                    this.f5076h = statusBarNotification;
                    return;
                }
                d dVar = new d();
                dVar.f5714a = string;
                dVar.f5715b = i11;
                dVar.f5716c = i10;
                dVar.f5717e = z10;
                dVar.f5718f = j;
                dVar.d = string2;
                dVar.f5720h = id;
                b(i10);
                a(i11);
                a(dVar);
            }
        }
        if (com.heytap.mcssdk.utils.d.g()) {
            com.heytap.mcssdk.utils.d.b("initParams : notDelete:" + this.f5075g + " canDelete : " + this.f5074f + "\n highSize : " + this.f5072c + " normalSize :" + this.d + '\n');
            StringBuilder sb = new StringBuilder("canDeleteList size : ");
            sb.append(this.f5071b.size());
            com.heytap.mcssdk.utils.d.b(sb.toString());
            for (int i12 = 0; i12 < this.f5071b.size(); i12++) {
                d dVar2 = this.f5071b.get(i12);
                StringBuilder sbS = a0.c.s("第", i12, "条消息 messageId : ");
                sbS.append(dVar2.f5714a);
                sbS.append(" importanceLevel : ");
                sbS.append(dVar2.f5715b);
                sbS.append(" autoDelete : ");
                sbS.append(dVar2.f5716c);
                sbS.append(" notifyId: ");
                sbS.append(dVar2.f5720h);
                sbS.append(" postTime:");
                sbS.append(dVar2.f5718f);
                com.heytap.mcssdk.utils.d.b(sbS.toString());
            }
        }
    }

    private boolean a(NotificationManager notificationManager, Context context, g7.b bVar, d dVar) {
        StringBuilder sb;
        if (com.heytap.mcssdk.utils.d.g()) {
            com.heytap.mcssdk.utils.d.b("dealCurrentMessage : deleteNumber" + (this.f5074f + this.f5075g) + " keepNumber : " + this.f5070a);
        }
        boolean zA = true;
        if (this.f5074f + this.f5075g < this.f5070a) {
            if (dVar.f5716c == -1) {
                sb = new StringBuilder(com.heytap.mcssdk.constant.d.a.f5061b);
            } else {
                sb = new StringBuilder(com.heytap.mcssdk.constant.d.a.f5062c);
            }
            sb.append(context.getPackageName());
            dVar.f5719g = sb.toString();
        } else if (dVar.f5716c == -1) {
            dVar.f5719g = com.heytap.mcssdk.constant.d.a.f5061b + context.getPackageName();
            int i7 = this.f5070a - this.f5075g;
            if (com.heytap.mcssdk.utils.d.g()) {
                com.heytap.mcssdk.utils.d.b("dealCurrentMessage : allowDelete :" + i7);
            }
            if (i7 > 0) {
                a(context, notificationManager, i7 - 1);
            } else {
                Notification notificationA = com.heytap.mcssdk.d.a.a(context, dVar.f5719g, bVar);
                if (notificationA != null) {
                    notificationManager.notify(4096, notificationA);
                }
            }
        } else {
            zA = a(context, notificationManager, dVar);
        }
        if (com.heytap.mcssdk.utils.d.g()) {
            com.heytap.mcssdk.utils.d.b("dealCurrentMessage : needPost :" + zA);
        }
        if (zA) {
            a(bVar, dVar);
            return zA;
        }
        com.heytap.mcssdk.g.a.a(context, c.a.f5059c, a(context, dVar));
        return zA;
    }

    private boolean a(Context context, NotificationManager notificationManager, d dVar) {
        int i7 = this.f5075g;
        int i10 = this.f5070a;
        boolean z10 = false;
        if (i7 >= i10) {
            return false;
        }
        int i11 = i10 - i7;
        if (com.heytap.mcssdk.utils.d.g()) {
            com.heytap.mcssdk.utils.d.b("judgeShowCurrentMessage : allowDelete" + i11);
        }
        int i12 = dVar.f5715b;
        if (i12 == 7 || (i12 != 5 ? this.f5072c + this.d < i11 : this.f5072c < i11)) {
            z10 = true;
        }
        if (z10) {
            a(context, notificationManager, i11 - 1);
        }
        return z10;
    }

    public boolean a(Context context, NotificationManager notificationManager, d dVar, g7.b bVar) {
        int i7 = dVar.f5716c;
        return false;
    }

    private boolean a(Context context, g7.b bVar, d dVar) {
        throw null;
    }

    private boolean a(g7.b bVar, int i7, int i10, String str, String str2) {
        PushService.getInstance().getContext();
        return false;
    }
}
