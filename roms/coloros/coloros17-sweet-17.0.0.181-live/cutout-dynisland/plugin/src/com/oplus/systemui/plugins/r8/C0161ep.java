package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0161ep {
    public static C0161ep a;

    public com.pantanal.server.content.upkmanage.protocol.a a() {
        com.pantanal.server.content.upkmanage.protocol.a aVar;
        com.pantanal.server.content.upkmanage.protocol.a aVar2 = com.pantanal.server.content.upkmanage.protocol.a.e;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this) {
            aVar = com.pantanal.server.content.upkmanage.protocol.a.e;
            if (aVar == null) {
                aVar = new com.pantanal.server.content.upkmanage.protocol.a();
                com.pantanal.server.content.upkmanage.protocol.a.e = aVar;
            }
        }
        return aVar;
    }
}
