package com.google.android.gms.internal.amapi;

import android.content.Context;
import androidx.appcompat.widget.c0;
import androidx.core.view.z;
import com.google.android.datatransport.Priority;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import jc.i;
import kotlin.jvm.internal.j;
import n3.b;
import o3.a;
import q3.f;
import ta.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzajq {
    private final Context zza;
    private final b zzb;

    public zzajq(Context context) {
        byte[] bytes;
        j.g(context, "context");
        this.zza = context;
        f.b(context.getApplicationContext());
        f fVarA = f.a();
        a aVar = a.f11984e;
        fVarA.getClass();
        Set setUnmodifiableSet = aVar != null ? Collections.unmodifiableSet(a.d) : Collections.singleton(new n3.a("proto"));
        d dVarA = q3.b.a();
        aVar.getClass();
        dVarA.c = "cct";
        String str = aVar.f11985a;
        String str2 = aVar.f11986b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            bytes = dc.a.f("1$", str, "\\", str2 == null ? "" : str2).getBytes(Charset.forName("UTF-8"));
        }
        dVarA.f13188b = bytes;
        q3.b bVarC = dVarA.c();
        n3.a aVar2 = new n3.a("proto");
        zzajp zzajpVar = new zzajp();
        if (!setUnmodifiableSet.contains(aVar2)) {
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", aVar2, setUnmodifiableSet));
        }
        this.zzb = new i(bVarC, aVar2, zzajpVar, fVarA);
    }

    public final void zza(zzbxb event) {
        j.g(event, "event");
        b bVar = this.zzb;
        Priority priority = Priority.DEFAULT;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        i iVar = (i) bVar;
        z zVar = new z(0);
        q3.b bVar2 = (q3.b) iVar.f10448a;
        zzajp zzajpVar = (zzajp) iVar.c;
        n3.a aVar = (n3.a) iVar.f10449b;
        f fVar = (f) iVar.d;
        d dVarA = q3.b.a();
        dVarA.s(bVar2.f12629a);
        dVarA.d = priority;
        dVarA.f13188b = bVar2.f12630b;
        q3.b bVarC = dVarA.c();
        c0 c0Var = new c0();
        c0Var.f719f = new HashMap();
        c0Var.d = Long.valueOf(fVar.f12638a.a());
        c0Var.f718e = Long.valueOf(fVar.f12639b.a());
        c0Var.f716a = "AMAPI_SDK";
        c0Var.c = new q3.d(aVar, (byte[]) zzajpVar.apply(event));
        c0Var.f717b = null;
        q3.a aVarF = c0Var.f();
        t3.a aVar2 = (t3.a) fVar.c;
        aVar2.getClass();
        aVar2.f13125b.execute(new bf.b(aVar2, bVarC, zVar, aVarF, 8));
    }
}
