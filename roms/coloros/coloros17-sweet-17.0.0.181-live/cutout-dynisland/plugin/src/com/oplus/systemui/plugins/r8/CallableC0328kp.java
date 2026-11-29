package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.os.CancellationSignal;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC0328kp implements Callable {
    public final /* synthetic */ Xj a;
    public final /* synthetic */ C0388n1 b;

    public CallableC0328kp(C0388n1 c0388n1, Xj xj) {
        this.b = c0388n1;
        this.a = xj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Cursor cursorQuery = ((SeedlingDatabase_Impl) this.b.a).query(this.a, (CancellationSignal) null);
        try {
            int iQ = AbstractC0324kl.q(cursorQuery, "_id");
            int iQ2 = AbstractC0324kl.q(cursorQuery, "service_id");
            int iQ3 = AbstractC0324kl.q(cursorQuery, "hashed_service_id");
            int iQ4 = AbstractC0324kl.q(cursorQuery, "package_name");
            int iQ5 = AbstractC0324kl.q(cursorQuery, "label");
            int iQ6 = AbstractC0324kl.q(cursorQuery, "icons");
            int iQ7 = AbstractC0324kl.q(cursorQuery, "version_code");
            int iQ8 = AbstractC0324kl.q(cursorQuery, "version_name");
            int iQ9 = AbstractC0324kl.q(cursorQuery, "files_directory_path");
            int iQ10 = AbstractC0324kl.q(cursorQuery, "last_launch_time");
            int iQ11 = AbstractC0324kl.q(cursorQuery, "click_json_string");
            int iQ12 = AbstractC0324kl.q(cursorQuery, "host_package_name");
            int iQ13 = AbstractC0324kl.q(cursorQuery, "host_component_name");
            int iQ14 = AbstractC0324kl.q(cursorQuery, "install_time");
            int iQ15 = AbstractC0324kl.q(cursorQuery, "use_template");
            int iQ16 = AbstractC0324kl.q(cursorQuery, "need_delete");
            int i = iQ14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                UpkEntity upkEntity = new UpkEntity();
                int i2 = iQ12;
                int i3 = iQ13;
                upkEntity.setId(cursorQuery.getLong(iQ));
                upkEntity.setServiceId(cursorQuery.isNull(iQ2) ? null : cursorQuery.getString(iQ2));
                upkEntity.setHashServiceId(cursorQuery.isNull(iQ3) ? null : cursorQuery.getString(iQ3));
                upkEntity.setPackageName(cursorQuery.isNull(iQ4) ? null : cursorQuery.getString(iQ4));
                upkEntity.setLabel(cursorQuery.isNull(iQ5) ? null : cursorQuery.getString(iQ5));
                upkEntity.setIcons(cursorQuery.isNull(iQ6) ? null : cursorQuery.getString(iQ6));
                upkEntity.setVersionCode(cursorQuery.getInt(iQ7));
                upkEntity.setVersionName(cursorQuery.isNull(iQ8) ? null : cursorQuery.getString(iQ8));
                upkEntity.setFilesDirectoryPath(cursorQuery.isNull(iQ9) ? null : cursorQuery.getString(iQ9));
                upkEntity.setLastLaunchTime(cursorQuery.getLong(iQ10));
                upkEntity.setClickJsonString(cursorQuery.isNull(iQ11) ? null : cursorQuery.getString(iQ11));
                iQ12 = i2;
                upkEntity.setHostPackageName(cursorQuery.isNull(iQ12) ? null : cursorQuery.getString(iQ12));
                iQ13 = i3;
                upkEntity.setHostComponentName(cursorQuery.isNull(iQ13) ? null : cursorQuery.getString(iQ13));
                int i4 = iQ3;
                int i5 = i;
                int i6 = iQ2;
                upkEntity.setInstallTime(cursorQuery.getLong(i5));
                int i7 = iQ15;
                upkEntity.setUseTemplate(cursorQuery.getInt(i7));
                int i8 = iQ16;
                upkEntity.setNeedDelete(cursorQuery.getInt(i8));
                arrayList.add(upkEntity);
                iQ15 = i7;
                iQ2 = i6;
                i = i5;
                iQ16 = i8;
                iQ3 = i4;
                iQ = iQ;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
        }
    }

    public final void finalize() {
        this.a.p();
    }
}
