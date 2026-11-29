package com.oplus.systemui.plugins.r8;

import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ N0(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 1:
                return fr.j(Float.valueOf(((InterfaceC0232hc) obj).getTime()), Float.valueOf(((InterfaceC0232hc) obj2).getTime()));
            case 2:
                return ((M6) obj2).b() - ((M6) obj).b();
            case 3:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 4:
                return ((C0131dm) obj).b - ((C0131dm) obj2).b;
            case 5:
                return fr.j(Float.valueOf(((ServiceInfo) obj2).getScore()), Float.valueOf(((ServiceInfo) obj).getScore()));
            case 6:
                UpkEntity upkEntity = (UpkEntity) obj;
                UpkEntity upkEntity2 = (UpkEntity) obj2;
                return fr.j(Long.valueOf(upkEntity.getLastLaunchTime() != 0 ? upkEntity.getLastLaunchTime() : upkEntity.getInstallTime()), Long.valueOf(upkEntity2.getLastLaunchTime() != 0 ? upkEntity2.getLastLaunchTime() : upkEntity2.getInstallTime()));
            default:
                UpkEntity upkEntity3 = (UpkEntity) obj;
                UpkEntity upkEntity4 = (UpkEntity) obj2;
                return fr.j(Long.valueOf(upkEntity3.getLastLaunchTime() != 0 ? upkEntity3.getLastLaunchTime() : upkEntity3.getInstallTime()), Long.valueOf(upkEntity4.getLastLaunchTime() != 0 ? upkEntity4.getLastLaunchTime() : upkEntity4.getInstallTime()));
        }
    }
}
