package com.google.crypto.tink.shaded.protobuf;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparator {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.l, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.crypto.tink.shaded.protobuf.l, java.util.Iterator] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ByteString byteString = (ByteString) obj;
        ByteString byteString2 = (ByteString) obj2;
        ?? Iterator2 = byteString.iterator2();
        ?? Iterator3 = byteString2.iterator2();
        while (Iterator2.hasNext() && Iterator3.hasNext()) {
            int iCompare = Integer.compare(ByteString.access$200(Iterator2.b()), ByteString.access$200(Iterator3.b()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(byteString.size(), byteString2.size());
    }
}
