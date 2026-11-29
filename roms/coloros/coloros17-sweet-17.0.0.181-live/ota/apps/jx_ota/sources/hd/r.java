package hd;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.OTAApplication;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9692b;
    public final ContentResolver c = OTAApplication.f7930i.getContentResolver();

    public r(Context context) {
        this.f9692b = context;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("com.android.settings.category", "com.oplus.settings.category.ia.strengthen_service");
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("com.oplus.settings.visibility_uri", null);
        }
        String string = new Uri.Builder().scheme("content").authority(this.f9691a).build().toString();
        bundle.putString("com.android.settings.keyhint", "key_enhanced_service");
        bundle.putString("com.android.settings.switch_uri", string);
        return bundle;
    }

    public final boolean b() {
        if (Settings.Global.getInt(this.c, "can_update_at_night", 0) == 1) {
            n8.l.c("OTAEnhancedSwitchController", "at night set switch true");
            return true;
        }
        n8.l.c("OTAEnhancedSwitchController", "at night switch false");
        return false;
    }
}
