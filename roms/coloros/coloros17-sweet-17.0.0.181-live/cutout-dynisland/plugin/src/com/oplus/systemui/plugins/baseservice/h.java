package com.oplus.systemui.plugins.baseservice;

import android.database.ContentObserver;
import android.net.Uri;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.wrapper.provider.Settings;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ContentObserver {
    public final int a;
    public boolean b;
    public final /* synthetic */ i c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i) {
        super(iVar.d);
        this.c = iVar;
        this.a = i;
        this.b = Settings.Secure.getIntForUser(iVar.a.getContentResolver(), Settings.Secure.USER_SETUP_COMPLETE, 0, i) != 0;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        i iVar = this.c;
        int i = iVar.f;
        StringBuilder sb = new StringBuilder("onChange ");
        sb.append(uri);
        sb.append(" w/ ");
        int i2 = this.a;
        o.d("Base", "UserSetupTracker", AbstractC0517rj.k(sb, i2, i, ", cu "), null, 8);
        String str = Settings.Secure.USER_SETUP_COMPLETE;
        if (android.provider.Settings.Secure.getUriFor(str).equals(uri) && i2 == iVar.f) {
            boolean z2 = Settings.Secure.getIntForUser(iVar.a.getContentResolver(), str, 0, i2) != 0;
            HashMap map = iVar.c;
            if (map.get(Integer.valueOf(iVar.f)) != null) {
                h hVar = (h) map.get(Integer.valueOf(iVar.f));
                if (hVar == null || z2 != hVar.b) {
                    h hVar2 = (h) map.get(Integer.valueOf(iVar.f));
                    if (hVar2 != null) {
                        hVar2.b = z2;
                    }
                    Iterator it = iVar.e.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
            }
        }
    }
}
