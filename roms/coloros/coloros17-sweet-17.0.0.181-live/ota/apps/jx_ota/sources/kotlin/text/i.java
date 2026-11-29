package kotlin.text;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends kotlin.collections.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f10973a;

    public i(k kVar) {
        this.f10973a = kVar;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        String strGroup = this.f10973a.f10974a.group(i9);
        return strGroup == null ? "" : strGroup;
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.f10973a.f10974a.groupCount() + 1;
    }

    @Override // kotlin.collections.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
