package com.oplus.systemui.plugins.shared.api;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.systemui.plugins.shared.data.model.g;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final g a;

    public d(g data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    public final Bundle a() {
        LinkedHashMap linkedHashMap = this.a.b;
        Object obj = linkedHashMap.get("oplus.AodIcon");
        Bitmap bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
        Object obj2 = linkedHashMap.get("oplus.AodTitle");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (bitmap == null || str == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("icon", bitmap.copy(Bitmap.Config.RGB_565, false));
        bundle.putString("title", str);
        Object obj3 = linkedHashMap.get("oplus.AodContent");
        bundle.putString("des", obj3 instanceof String ? (String) obj3 : null);
        return bundle;
    }

    public final String toString() {
        return "LATemplate(data=" + this.a + ")";
    }
}
