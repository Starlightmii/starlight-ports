package uc;

import android.content.Context;
import ec.g;
import ic.f;
import java.util.HashMap;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13321a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13322b = "";
    public String c = "";
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13323e = true;

    public final boolean a() {
        return this.d;
    }

    public final boolean b() {
        return this.f13323e;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.f13322b;
    }

    public final int e(Context context, String str) {
        if (str.isEmpty()) {
            return -137;
        }
        this.f13321a = str;
        HashMap mapT = g.t(v6.a.v(context, str));
        if (mapT == null) {
            return -138;
        }
        if (!mapT.containsKey("ota_version") || !mapT.containsKey("oplus_hex_nv_id")) {
            return -140;
        }
        this.f13322b = (String) mapT.get("ota_version");
        this.c = (String) mapT.get("oplus_hex_nv_id");
        if (mapT.containsKey("forbid_ota_local_update") && ((String) mapT.get("forbid_ota_local_update")).equalsIgnoreCase("false")) {
            this.d = false;
        }
        if (mapT.containsKey("ota_root_or_debug") && ((String) mapT.get("ota_root_or_debug")).equalsIgnoreCase("false")) {
            this.f13323e = false;
        }
        boolean zC = f.f9938f.c("local_downgrade_pkg_flag", false);
        if (zC && !mapT.containsKey("forbid_ota_local_update")) {
            this.d = false;
        }
        if (zC && !mapT.containsKey("ota_root_or_debug")) {
            this.f13323e = false;
        }
        l.c("CheckForbidLocalUpdateRunnable", "PkgInfo: pkgPath=" + this.f13321a + " pkgVersion=" + this.f13322b + " pkgNv=" + this.c + " isPkgForbid=" + this.d + " isPkgRoot=" + this.f13323e);
        return -136;
    }
}
