package com.oplus.systemui.plugins.r8;

import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300jp {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final Vj b;
    public volatile InterfaceC0159en c;
    public final /* synthetic */ int d;

    public C0300jp(Vj vj, int i) {
        this.d = i;
        this.b = vj;
    }

    public final InterfaceC0159en a() {
        this.b.assertNotMainThread();
        if (!this.a.compareAndSet(false, true)) {
            return this.b.compileStatement(c());
        }
        if (this.c == null) {
            this.c = this.b.compileStatement(c());
        }
        return this.c;
    }

    public void b(InterfaceC0159en interfaceC0159en, Object obj) {
        switch (this.d) {
            case 1:
                UpkEntity upkEntity = (UpkEntity) obj;
                interfaceC0159en.s(1, upkEntity.getId());
                if (upkEntity.getServiceId() == null) {
                    interfaceC0159en.n(2);
                } else {
                    interfaceC0159en.h(2, upkEntity.getServiceId());
                }
                if (upkEntity.getHashServiceId() == null) {
                    interfaceC0159en.n(3);
                } else {
                    interfaceC0159en.h(3, upkEntity.getHashServiceId());
                }
                if (upkEntity.getPackageName() == null) {
                    interfaceC0159en.n(4);
                } else {
                    interfaceC0159en.h(4, upkEntity.getPackageName());
                }
                if (upkEntity.getLabel() == null) {
                    interfaceC0159en.n(5);
                } else {
                    interfaceC0159en.h(5, upkEntity.getLabel());
                }
                if (upkEntity.getIcons() == null) {
                    interfaceC0159en.n(6);
                } else {
                    interfaceC0159en.h(6, upkEntity.getIcons());
                }
                interfaceC0159en.s(7, upkEntity.getVersionCode());
                if (upkEntity.getVersionName() == null) {
                    interfaceC0159en.n(8);
                } else {
                    interfaceC0159en.h(8, upkEntity.getVersionName());
                }
                if (upkEntity.getFilesDirectoryPath() == null) {
                    interfaceC0159en.n(9);
                } else {
                    interfaceC0159en.h(9, upkEntity.getFilesDirectoryPath());
                }
                interfaceC0159en.s(10, upkEntity.getLastLaunchTime());
                if (upkEntity.getClickJsonString() == null) {
                    interfaceC0159en.n(11);
                } else {
                    interfaceC0159en.h(11, upkEntity.getClickJsonString());
                }
                if (upkEntity.getHostPackageName() == null) {
                    interfaceC0159en.n(12);
                } else {
                    interfaceC0159en.h(12, upkEntity.getHostPackageName());
                }
                if (upkEntity.getHostComponentName() == null) {
                    interfaceC0159en.n(13);
                } else {
                    interfaceC0159en.h(13, upkEntity.getHostComponentName());
                }
                interfaceC0159en.s(14, upkEntity.getInstallTime());
                interfaceC0159en.s(15, upkEntity.getUseTemplate());
                interfaceC0159en.s(16, upkEntity.getNeedDelete());
                break;
            default:
                UpkEntity upkEntity2 = (UpkEntity) obj;
                interfaceC0159en.s(1, upkEntity2.getId());
                if (upkEntity2.getServiceId() == null) {
                    interfaceC0159en.n(2);
                } else {
                    interfaceC0159en.h(2, upkEntity2.getServiceId());
                }
                if (upkEntity2.getHashServiceId() == null) {
                    interfaceC0159en.n(3);
                } else {
                    interfaceC0159en.h(3, upkEntity2.getHashServiceId());
                }
                if (upkEntity2.getPackageName() == null) {
                    interfaceC0159en.n(4);
                } else {
                    interfaceC0159en.h(4, upkEntity2.getPackageName());
                }
                if (upkEntity2.getLabel() == null) {
                    interfaceC0159en.n(5);
                } else {
                    interfaceC0159en.h(5, upkEntity2.getLabel());
                }
                if (upkEntity2.getIcons() == null) {
                    interfaceC0159en.n(6);
                } else {
                    interfaceC0159en.h(6, upkEntity2.getIcons());
                }
                interfaceC0159en.s(7, upkEntity2.getVersionCode());
                if (upkEntity2.getVersionName() == null) {
                    interfaceC0159en.n(8);
                } else {
                    interfaceC0159en.h(8, upkEntity2.getVersionName());
                }
                if (upkEntity2.getFilesDirectoryPath() == null) {
                    interfaceC0159en.n(9);
                } else {
                    interfaceC0159en.h(9, upkEntity2.getFilesDirectoryPath());
                }
                interfaceC0159en.s(10, upkEntity2.getLastLaunchTime());
                if (upkEntity2.getClickJsonString() == null) {
                    interfaceC0159en.n(11);
                } else {
                    interfaceC0159en.h(11, upkEntity2.getClickJsonString());
                }
                if (upkEntity2.getHostPackageName() == null) {
                    interfaceC0159en.n(12);
                } else {
                    interfaceC0159en.h(12, upkEntity2.getHostPackageName());
                }
                if (upkEntity2.getHostComponentName() == null) {
                    interfaceC0159en.n(13);
                } else {
                    interfaceC0159en.h(13, upkEntity2.getHostComponentName());
                }
                interfaceC0159en.s(14, upkEntity2.getInstallTime());
                interfaceC0159en.s(15, upkEntity2.getUseTemplate());
                interfaceC0159en.s(16, upkEntity2.getNeedDelete());
                interfaceC0159en.s(17, upkEntity2.getId());
                break;
        }
    }

    public final String c() {
        switch (this.d) {
            case 0:
                return "delete from UpkEntity where need_delete = 1";
            case 1:
                return "INSERT OR REPLACE INTO `UpkEntity` (`_id`,`service_id`,`hashed_service_id`,`package_name`,`label`,`icons`,`version_code`,`version_name`,`files_directory_path`,`last_launch_time`,`click_json_string`,`host_package_name`,`host_component_name`,`install_time`,`use_template`,`need_delete`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 2:
                return "UPDATE OR ABORT `UpkEntity` SET `_id` = ?,`service_id` = ?,`hashed_service_id` = ?,`package_name` = ?,`label` = ?,`icons` = ?,`version_code` = ?,`version_name` = ?,`files_directory_path` = ?,`last_launch_time` = ?,`click_json_string` = ?,`host_package_name` = ?,`host_component_name` = ?,`install_time` = ?,`use_template` = ?,`need_delete` = ? WHERE `_id` = ?";
            case 3:
                return "delete from UpkEntity where service_id = ?";
            default:
                return "update UpkEntity set need_delete = 1 where service_id = (?) and version_code = (?)";
        }
    }

    public final void d(InterfaceC0159en interfaceC0159en) {
        if (interfaceC0159en == this.c) {
            this.a.set(false);
        }
    }
}
