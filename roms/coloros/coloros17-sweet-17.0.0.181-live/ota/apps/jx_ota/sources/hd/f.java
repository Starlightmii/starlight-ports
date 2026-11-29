package hd;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.id.impl.IdProviderImpl;
import com.platform.usercenter.tools.device.OpenIDHelper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f9661a = new String(new char[64]).replace("\u0000", "0");

    public static String a(Context context) {
        String string;
        ic.h hVar = new ic.h(context, 0);
        try {
            string = new IdProviderImpl().getOpenid(context, OpenIDHelper.GUID);
        } catch (Exception e3) {
            e3.printStackTrace();
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            try {
                string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception unused) {
                string = "";
            }
        }
        if (TextUtils.isEmpty(string)) {
            n8.l.d("", "guid is null, use default");
            string = new String(new char[64]).replace("\u0000", "0");
        } else {
            if (string.length() >= 2) {
                hVar.u(string.substring(string.length() - 2), "openid_guid");
            }
            int length = string.length();
            StringBuilder sb2 = new StringBuilder("the device is ");
            int i9 = length / 4;
            sb2.append(string.substring(0, i9));
            sb2.append("******");
            sb2.append(string.substring(i9 * 3));
            sb2.append(" ,the md5 device is ");
            sb2.append(n8.g.e(string));
            n8.l.c("", sb2.toString());
        }
        n8.l.d = string;
        return string;
    }

    public static void b(Context context) {
        String strReplace;
        s4.a.D(context);
        try {
            strReplace = s4.a.o();
            if (TextUtils.isEmpty(strReplace)) {
                n8.l.d("", "duid is null, use default");
                strReplace = new String(new char[64]).replace("\u0000", "0");
            }
            int length = strReplace.length();
            n8.l.c("", "the duid is " + strReplace.substring(0, length / 4) + "******" + strReplace.substring((length / 4) * 3) + " ,the md5 duid is " + n8.g.e(strReplace));
        } catch (Exception e3) {
            e3.printStackTrace();
            strReplace = new String(new char[64]).replace("\u0000", "0");
        }
        n8.l.f11879e = strReplace;
        f9661a = strReplace;
    }
}
