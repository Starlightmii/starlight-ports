package com.google.android.gms.common.api.internal;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.coui.appcompat.progressbar.o;
import g4.f;
import g4.l;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zza extends Fragment implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5057a = new o(6);

    static {
        new WeakHashMap();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f5057a.f4501b).values().iterator();
        while (it.hasNext()) {
            ((l) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        Iterator it = ((Map) this.f5057a.f4501b).values().iterator();
        if (it.hasNext()) {
            ((l) it.next()).getClass();
            throw null;
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        for (Map.Entry entry : ((Map) this.f5057a.f4501b).entrySet()) {
            ((l) entry.getValue()).b(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        o oVar = this.f5057a;
        oVar.getClass();
        Iterator it = ((Map) oVar.f4501b).values().iterator();
        while (it.hasNext()) {
            ((l) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        o oVar = this.f5057a;
        oVar.getClass();
        Iterator it = ((Map) oVar.f4501b).values().iterator();
        while (it.hasNext()) {
            ((l) it.next()).d();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        o oVar = this.f5057a;
        if (bundle == null) {
            oVar.getClass();
            return;
        }
        Iterator it = ((Map) oVar.f4501b).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            new Bundle();
            ((l) entry.getValue()).getClass();
            throw null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        o oVar = this.f5057a;
        oVar.getClass();
        for (l lVar : ((Map) oVar.f4501b).values()) {
            lVar.f9109a = true;
            lVar.d();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        o oVar = this.f5057a;
        oVar.getClass();
        Iterator it = ((Map) oVar.f4501b).values().iterator();
        while (it.hasNext()) {
            ((l) it.next()).c();
        }
    }
}
