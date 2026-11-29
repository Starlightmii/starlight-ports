package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedObject implements Serializable {
    private static final long serialVersionUID = 0;
    final Object delegate;
    final Object mutex;

    public Synchronized$SynchronizedObject(Object obj, Object obj2) {
        obj.getClass();
        this.delegate = obj;
        this.mutex = obj2 == null ? this : obj2;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        synchronized (this.mutex) {
            objectOutputStream.defaultWriteObject();
        }
    }

    public Object delegate() {
        return this.delegate;
    }

    public String toString() {
        String string;
        synchronized (this.mutex) {
            string = this.delegate.toString();
        }
        return string;
    }
}
