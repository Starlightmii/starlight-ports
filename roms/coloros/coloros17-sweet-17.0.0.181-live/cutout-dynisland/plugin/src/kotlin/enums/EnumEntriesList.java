package kotlin.enums;

import com.oplus.systemui.plugins.r8.AbstractC0442p;
import com.oplus.systemui.plugins.r8.C0330l;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.T9;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class EnumEntriesList<T extends Enum<T>> extends AbstractC0442p implements T9, Serializable {
    private final T[] entries;

    /* JADX WARN: Multi-variable type inference failed */
    public EnumEntriesList(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return ((Enum) F2.R(this.entries, element.ordinal())) == element;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0330l c0330l = AbstractC0442p.Companion;
        int length = this.entries.length;
        c0330l.getClass();
        C0330l.b(i, length);
        return this.entries[i];
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j
    public final int getSize() {
        return this.entries.length;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0442p, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) F2.R(this.entries, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0442p, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return indexOf(element);
    }
}
