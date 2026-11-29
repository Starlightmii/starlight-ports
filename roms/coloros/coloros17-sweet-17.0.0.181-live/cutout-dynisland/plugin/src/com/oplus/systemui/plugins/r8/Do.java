package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class Do extends AbstractC0746zo {
    public final /* synthetic */ int a;

    public /* synthetic */ Do(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) {
        switch (this.a) {
            case 0:
                return new AtomicBoolean(c0456pd.J());
            default:
                try {
                    return new AtomicInteger(c0456pd.L());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                c0595ud.L(((AtomicBoolean) obj).get());
                break;
            default:
                c0595ud.I(((AtomicInteger) obj).get());
                break;
        }
    }
}
