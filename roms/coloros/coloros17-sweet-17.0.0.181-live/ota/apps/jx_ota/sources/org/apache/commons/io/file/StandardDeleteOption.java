package org.apache.commons.io.file;

import com.oplus.account.netrequest.intercepter.g;
import java.util.stream.Stream;
import og.h;
import qg.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class StandardDeleteOption implements e {
    public static final StandardDeleteOption OVERRIDE_READ_ONLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ StandardDeleteOption[] f12329a;

    static {
        StandardDeleteOption standardDeleteOption = new StandardDeleteOption("OVERRIDE_READ_ONLY", 0);
        OVERRIDE_READ_ONLY = standardDeleteOption;
        f12329a = new StandardDeleteOption[]{standardDeleteOption};
    }

    public static boolean overrideReadOnly(e[] eVarArr) {
        byte[] bArr = h.f12065a;
        if ((eVarArr == null ? 0 : eVarArr.length) == 0) {
            return false;
        }
        return Stream.of((Object[]) eVarArr).anyMatch(new g(11));
    }

    public static StandardDeleteOption valueOf(String str) {
        return (StandardDeleteOption) Enum.valueOf(StandardDeleteOption.class, str);
    }

    public static StandardDeleteOption[] values() {
        return (StandardDeleteOption[]) f12329a.clone();
    }
}
