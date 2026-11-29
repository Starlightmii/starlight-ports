package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Bd;
import com.oplus.systemui.plugins.r8.Id;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference extends PropertyReference {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public abstract /* synthetic */ Id getGetter();

    public abstract /* synthetic */ Bd getSetter();

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
