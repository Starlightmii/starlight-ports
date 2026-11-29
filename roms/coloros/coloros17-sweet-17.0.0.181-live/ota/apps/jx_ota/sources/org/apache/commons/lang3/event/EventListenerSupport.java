package org.apache.commons.lang3.event;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.lang3.ObjectUtils$Null;
import org.apache.commons.lang3.e;
import org.apache.commons.lang3.l;
import org.apache.commons.lang3.n;
import vg.a;

/* JADX INFO: loaded from: classes2.dex */
public class EventListenerSupport<L> implements Serializable {
    private static final long serialVersionUID = 3593265990380473632L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f12360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object[] f12361b;
    private List<L> listeners;

    private EventListenerSupport() {
        this.listeners = new CopyOnWriteArrayList();
    }

    public static <T> EventListenerSupport<T> create(Class<T> cls) {
        return new EventListenerSupport<>(cls);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Object[] objArr = (Object[]) objectInputStream.readObject();
        this.listeners = new CopyOnWriteArrayList(objArr);
        ObjectUtils$Null objectUtils$Null = n.f12371a;
        Class<?> cls = objArr == null ? null : objArr.getClass();
        HashMap map = l.f12367a;
        Class<?> componentType = cls != null ? cls.getComponentType() : null;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        this.f12361b = (Object[]) Array.newInstance(componentType, 0);
        this.f12360a = componentType.cast(Proxy.newProxyInstance(contextClassLoader, new Class[]{componentType}, createInvocationHandler()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
        for (L l4 : this.listeners) {
            try {
                objectOutputStream2.writeObject(l4);
                arrayList.add(l4);
            } catch (IOException unused) {
                objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
            }
        }
        objectOutputStream.writeObject(arrayList.toArray(this.f12361b));
    }

    public void addListener(L l4) {
        addListener(l4, true);
    }

    public InvocationHandler createInvocationHandler() {
        return new a(this);
    }

    public L fire() {
        return (L) this.f12360a;
    }

    public int getListenerCount() {
        return this.listeners.size();
    }

    public L[] getListeners() {
        return (L[]) this.listeners.toArray(this.f12361b);
    }

    public void removeListener(L l4) {
        List<L> list = this.listeners;
        Objects.requireNonNull(l4, "listener");
        list.remove(l4);
    }

    public void addListener(L l4, boolean z10) {
        Objects.requireNonNull(l4, "listener");
        if (z10 || !this.listeners.contains(l4)) {
            this.listeners.add(l4);
        }
    }

    public EventListenerSupport(Class<L> cls) {
        this(cls, Thread.currentThread().getContextClassLoader());
    }

    public EventListenerSupport(Class<L> cls, ClassLoader classLoader) {
        this();
        Objects.requireNonNull(cls, "listenerInterface");
        Objects.requireNonNull(classLoader, "classLoader");
        boolean zIsInterface = cls.isInterface();
        Object[] objArr = {cls.getName()};
        if (!zIsInterface) {
            throw new IllegalArgumentException(e.c(objArr) ? "Class %s is not an interface" : String.format("Class %s is not an interface", objArr));
        }
        this.f12361b = (Object[]) Array.newInstance((Class<?>) cls, 0);
        this.f12360a = cls.cast(Proxy.newProxyInstance(classLoader, new Class[]{cls}, createInvocationHandler()));
    }
}
