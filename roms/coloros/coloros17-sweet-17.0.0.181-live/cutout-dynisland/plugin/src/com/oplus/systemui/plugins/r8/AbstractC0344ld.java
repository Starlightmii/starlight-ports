package com.oplus.systemui.plugins.r8;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0344ld {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C0595ud c0595ud = new C0595ud(stringWriter);
            c0595ud.f = true;
            Co co = Fo.a;
            C0237hh.d(this, c0595ud);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
