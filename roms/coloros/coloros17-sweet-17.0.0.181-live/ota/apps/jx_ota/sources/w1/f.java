package w1;

import android.content.Context;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements x3.a {
    public f(Context context) {
    }

    @Override // x3.a
    public long a() {
        return System.currentTimeMillis();
    }

    public void b(int i9, int i10, boolean z10) {
        StringBuilder sbT = androidx.view.e.t("result=", i9, ", newUpdateVersion=", i10, ", popResult=");
        sbT.append(z10);
        n8.l.c("OtaSelfUpdateAction", sbT.toString());
        if (z10) {
            ic.f.f9938f.s("lastSelfUpdateDialogPopTime", System.currentTimeMillis());
        }
    }

    public androidx.appcompat.widget.a c(String str) {
        if (str.isEmpty()) {
            return new androidx.appcompat.widget.a("Data is null or empty", 0, false);
        }
        try {
            int length = str.getBytes("UTF-8").length;
            return length <= 512000 ? new androidx.appcompat.widget.a(null, length, true) : new androidx.appcompat.widget.a(String.format("Data size (%d bytes) exceeds limit (%d bytes)", Integer.valueOf(length), 512000), length, false);
        } catch (UnsupportedEncodingException e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_SizeValidator", "Failed to get byte size", e3, new Object[0]);
            return new androidx.appcompat.widget.a("Failed to calculate size", 0, false);
        }
    }
}
