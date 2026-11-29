package td;

import android.provider.BaseColumns;
import android.provider.Settings;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements BaseColumns {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f13201a;

    static {
        f13201a = ud.a.f13332a ? "com.oplus.appplatform.settings" : "com.heytap.appplatform.settings";
        Settings.System.getUriFor("video_call");
        Settings.System.getUriFor("sip_call");
        Settings.System.getUriFor("mms_notification");
        Settings.System.getUriFor("ringtone_sim2");
        Settings.System.getUriFor("notification_sim2");
        Settings.System.getUriFor("calendar_sound");
    }
}
