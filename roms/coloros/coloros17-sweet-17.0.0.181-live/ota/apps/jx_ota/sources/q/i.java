package q;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.heytap.mcssdk.mode.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12579a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f12581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f12582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f12583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12584h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a8.d f12586j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f12588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f12589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f12590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Notification f12591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f12592p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12580b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f12585i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12587k = false;

    public i(Context context) {
        Notification notification = new Notification();
        this.f12591o = notification;
        this.f12579a = context;
        this.f12589m = null;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f12584h = 0;
        this.f12592p = new ArrayList();
        this.f12590n = true;
    }

    public static CharSequence b(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    public final Notification a() {
        Bundle bundle;
        int i9;
        int i10;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        Notification.Builder builder = new Notification.Builder(this.f12579a, this.f12589m);
        Notification notification = this.f12591o;
        int i11 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f12581e).setContentText(this.f12582f).setContentInfo(null).setContentIntent(this.f12583g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        builder.setSubText(null).setUsesChronometer(false).setPriority(this.f12584h);
        for (h hVar : this.f12580b) {
            if (hVar.f12575b == null && (i10 = hVar.f12576e) != 0) {
                hVar.f12575b = IconCompat.a(i10);
            }
            IconCompat iconCompat = hVar.f12575b;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat != null ? v.d.c(iconCompat, null) : null, hVar.f12577f, hVar.f12578g);
            Bundle bundle3 = hVar.f12574a;
            Bundle bundle4 = bundle3 != null ? new Bundle(bundle3) : new Bundle();
            boolean z10 = hVar.c;
            bundle4.putBoolean("android.support.allowGeneratedReplies", z10);
            builder2.setAllowGeneratedReplies(z10);
            bundle4.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            builder2.setContextual(false);
            builder2.setAuthenticationRequired(false);
            bundle4.putBoolean("android.support.action.showsUserInterface", hVar.d);
            builder2.addExtras(bundle4);
            builder.addAction(builder2.build());
        }
        Bundle bundle5 = this.f12588l;
        if (bundle5 != null) {
            bundle2.putAll(bundle5);
        }
        builder.setShowWhen(this.f12585i);
        builder.setLocalOnly(this.f12587k).setGroup(null).setGroupSummary(false).setSortKey(null);
        builder.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList = this.f12592p;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builder.addPerson((String) it.next());
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2.size() > 0) {
            if (this.f12588l == null) {
                this.f12588l = new Bundle();
            }
            Bundle bundle6 = this.f12588l.getBundle("android.car.EXTENSIONS");
            if (bundle6 == null) {
                bundle6 = new Bundle();
            }
            Bundle bundle7 = new Bundle(bundle6);
            Bundle bundle8 = new Bundle();
            int i12 = 0;
            while (i12 < arrayList2.size()) {
                String string = Integer.toString(i12);
                h hVar2 = (h) arrayList2.get(i12);
                Bundle bundle9 = new Bundle();
                if (hVar2.f12575b == null && (i9 = hVar2.f12576e) != 0) {
                    hVar2.f12575b = IconCompat.a(i9);
                }
                IconCompat iconCompat2 = hVar2.f12575b;
                bundle9.putInt("icon", iconCompat2 != null ? iconCompat2.b() : i11);
                bundle9.putCharSequence(Message.TITLE, hVar2.f12577f);
                bundle9.putParcelable("actionIntent", hVar2.f12578g);
                Bundle bundle10 = hVar2.f12574a;
                Bundle bundle11 = bundle10 != null ? new Bundle(bundle10) : new Bundle();
                bundle11.putBoolean("android.support.allowGeneratedReplies", hVar2.c);
                bundle9.putBundle("extras", bundle11);
                bundle9.putParcelableArray("remoteInputs", null);
                bundle9.putBoolean("showsUserInterface", hVar2.d);
                bundle9.putInt("semanticAction", 0);
                bundle8.putBundle(string, bundle9);
                i12++;
                i11 = 0;
            }
            bundle6.putBundle("invisible_actions", bundle8);
            bundle7.putBundle("invisible_actions", bundle8);
            if (this.f12588l == null) {
                this.f12588l = new Bundle();
            }
            this.f12588l.putBundle("android.car.EXTENSIONS", bundle6);
            bundle2.putBundle("android.car.EXTENSIONS", bundle7);
        }
        builder.setExtras(this.f12588l).setRemoteInputHistory(null);
        builder.setBadgeIconType(0).setSettingsText(null).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(this.f12589m)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it2 = this.c.iterator();
        if (it2.hasNext()) {
            throw androidx.view.e.e(it2);
        }
        builder.setAllowSystemGeneratedContextualActions(this.f12590n);
        builder.setBubbleMetadata(null);
        a8.d dVar = this.f12586j;
        if (dVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) dVar.c);
        }
        Notification notificationBuild = builder.build();
        if (dVar != null) {
            this.f12586j.getClass();
        }
        if (dVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final void c(a8.d dVar) {
        if (this.f12586j != dVar) {
            this.f12586j = dVar;
            if (((i) dVar.f167b) != this) {
                dVar.f167b = this;
                c(dVar);
            }
        }
    }
}
