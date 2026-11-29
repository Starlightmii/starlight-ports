package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteString.LeafByteString f6830b;

    public j1(ByteString byteString) {
        if (!(byteString instanceof RopeByteString)) {
            this.f6829a = null;
            this.f6830b = (ByteString.LeafByteString) byteString;
            return;
        }
        RopeByteString ropeByteString = (RopeByteString) byteString;
        ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
        this.f6829a = arrayDeque;
        arrayDeque.push(ropeByteString);
        ByteString byteString2 = ropeByteString.left;
        while (byteString2 instanceof RopeByteString) {
            RopeByteString ropeByteString2 = (RopeByteString) byteString2;
            this.f6829a.push(ropeByteString2);
            byteString2 = ropeByteString2.left;
        }
        this.f6830b = (ByteString.LeafByteString) byteString2;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ByteString.LeafByteString next() {
        ByteString.LeafByteString leafByteString;
        ByteString.LeafByteString leafByteString2 = this.f6830b;
        if (leafByteString2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f6829a;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                leafByteString = null;
                break;
            }
            ByteString byteString = ((RopeByteString) arrayDeque.pop()).right;
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                arrayDeque.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            leafByteString = (ByteString.LeafByteString) byteString;
        } while (leafByteString.isEmpty());
        this.f6830b = leafByteString;
        return leafByteString2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6830b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
