package com.pantanal.server.content.exception;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.C0024a;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.W7;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0172f8 {
    public static Cm d;
    public final /* synthetic */ W7 b = AbstractC0200g8.b();
    public static final b c = new b();
    public static final InterfaceC0206ge e = kotlin.a.b(new Function0<C0024a>() { // from class: com.pantanal.server.content.exception.AbnormalCenter$abnormalDao$2
        @Override // kotlin.jvm.functions.Function0
        public final C0024a invoke() {
            return new C0024a();
        }
    });

    static {
        new a(null);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.b.b;
    }
}
