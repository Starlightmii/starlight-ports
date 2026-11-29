package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import r3.b;
import r3.c;
import r3.f;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory {
    public f create(c cVar) {
        Context context = ((b) cVar).f12755a;
        b bVar = (b) cVar;
        return new o3.c(context, bVar.f12756b, bVar.c);
    }
}
