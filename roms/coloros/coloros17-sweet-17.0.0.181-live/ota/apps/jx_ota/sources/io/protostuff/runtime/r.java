package io.protostuff.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends c7.g {
    @Override // c7.g
    public final void j(io.protostuff.b bVar, io.protostuff.q qVar, Object obj) {
        Object objNewMessage = qVar.newMessage();
        qVar.d(bVar, objNewMessage);
        if (io.protostuff.k.class == obj.getClass()) {
            ((io.protostuff.k) obj).f10001b = objNewMessage;
        } else {
            ((Collection) obj).add(objNewMessage);
        }
    }
}
