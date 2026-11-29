package h9;

import android.provider.BaseColumns;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements BaseColumns {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6282a;

    static {
        f6282a = i9.a.f6389a ? "com.oplus.appplatform.settings" : null;
        Settings.System.getUriFor("video_call");
        Settings.System.getUriFor("sip_call");
        Settings.System.getUriFor("mms_notification");
        Settings.System.getUriFor("ringtone_sim2");
        Settings.System.getUriFor("notification_sim2");
        Settings.System.getUriFor("calendar_sound");
    }
}
