package com.oplus.settingstilelib.application;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.ota.opex.b;
import ed.a;
import hd.r;
import ic.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import n8.g;
import n8.l;
import td.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SwitchesProvider extends ContentProvider {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f8352b = new LinkedHashMap();
    public final ArrayList c = new ArrayList();

    public abstract ArrayList a();

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        String str = providerInfo.authority;
        this.f8351a = str;
        Log.i("SwitchesProvider", str);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        String string = bundle != null ? bundle.getString("com.android.settings.keyhint") : null;
        if (TextUtils.isEmpty(string)) {
            if (!"getSwitchData".equals(str)) {
                return null;
            }
            bundle2.putParcelableList("switch_data", this.c);
            return bundle2;
        }
        r rVar = (r) this.f8352b.get(string);
        if (rVar == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "onCheckedChanged":
                boolean z10 = bundle.getBoolean("checked_state");
                if (z10) {
                    l.c("OTAEnhancedSwitchController", "set can_update_at_night 1");
                    Settings.Global.putInt(rVar.c, "can_update_at_night", 1);
                    c.b(rVar.f9692b.getContentResolver(), "can_update_at_night", 1);
                } else {
                    l.c("OTAEnhancedSwitchController", "set can_update_at_night 0");
                    Settings.Global.putInt(rVar.c, "can_update_at_night", 0);
                    c.b(rVar.f9692b.getContentResolver(), "can_update_at_night", 0);
                }
                a.m(rVar.f9692b);
                if (g.c0()) {
                    l.c("OTAEnhancedSwitchController", "when manualDownloadFlag = true, no need to reset or cancel alarm ");
                } else {
                    int iE = f.f9938f.e(-1, "update_state");
                    dc.a.m(iE, "status =  ", "OTAEnhancedSwitchController");
                    if (iE == 6 || iE == 12) {
                        if (z10 && dd.a.e(rVar.f9692b)) {
                            dd.a.l0(rVar.f9692b, "at_night_install_entry");
                        } else if (!z10) {
                            dd.a.h(rVar.f9692b);
                        }
                    }
                }
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("set_checked_error", false);
                return bundle3;
            case "getSwitchData":
                return rVar.a();
            case "isChecked":
                bundle2.putBoolean("checked_state", rVar.b());
                return bundle2;
            default:
                return null;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        ArrayList arrayListA = a();
        if (arrayListA.isEmpty()) {
            throw new IllegalArgumentException();
        }
        arrayListA.forEach(new b(this, 6));
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
