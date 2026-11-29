package com.oplus.account.netrequest.intercepter;

import android.text.TextUtils;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import org.apache.commons.io.file.StandardDeleteOption;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7207a;

    public /* synthetic */ g(int i9) {
        this.f7207a = i9;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7207a) {
            case 0:
                return ((Map.Entry) obj).getValue() != null;
            case 1:
                return Objects.isNull(obj);
            case 2:
                return ((com.oplus.ota.shelf.c) obj).d == 0;
            case 3:
                return ((Integer) obj).intValue() == -1013;
            case 4:
                return ((com.oplus.ota.opex.e) obj).c;
            case 5:
                return ((com.oplus.ota.shelf.c) obj).d == 1;
            case 6:
                return ((String) obj).toUpperCase().contains("SWITCH_SLOT_ON_REBOOT".toUpperCase());
            case 7:
                return ((Integer) obj).intValue() != 0;
            case 8:
                androidx.view.e.y(obj);
                throw null;
            case 9:
                return Objects.nonNull(obj);
            case 10:
                return Objects.nonNull((ConcurrentMap) obj);
            case 11:
                return StandardDeleteOption.OVERRIDE_READ_ONLY == ((qg.e) obj);
            default:
                return TextUtils.isEmpty((String) obj);
        }
    }
}
