package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.common.model.Role$RoleType;
import g5.a;
import g5.g;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class zzvh {
    private zzvh() {
        throw null;
    }

    public static final int zza(zzvh zzvhVar, a aVar) {
        Role$RoleType role$RoleType = ((g) aVar).f9151a;
        if (role$RoleType != null) {
            switch (role$RoleType.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                    return 28;
                case 5:
                    return 23;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ zzvh(f fVar) {
    }
}
