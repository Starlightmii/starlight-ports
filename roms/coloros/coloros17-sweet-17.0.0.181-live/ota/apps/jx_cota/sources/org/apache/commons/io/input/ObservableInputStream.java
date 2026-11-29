package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public class ObservableInputStream extends ProxyInputStream {
    private final List<Observer> observers;

    public static abstract class Observer {
        public void closed() {
        }

        public void data(int i7) {
        }

        public void error(IOException iOException) throws IOException {
            throw iOException;
        }

        public void finished() {
        }

        public void data(byte[] bArr, int i7, int i10) {
        }
    }

    public ObservableInputStream(InputStream inputStream) {
        this(inputStream, new ArrayList());
    }

    private void forEachObserver(IOConsumer<Observer> iOConsumer) {
        IOConsumer.forAll(iOConsumer, this.observers);
    }

    private void notify(byte[] bArr, int i7, int i10, IOException iOException) throws IOException {
        if (iOException != null) {
            noteError(iOException);
            throw iOException;
        }
        if (i10 == -1) {
            noteFinished();
        } else if (i10 > 0) {
            noteDataBytes(bArr, i7, i10);
        }
    }

    public void add(Observer observer) {
        this.observers.add(observer);
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
            e = null;
        } catch (IOException e10) {
            e = e10;
        }
        if (e == null) {
            noteClosed();
        } else {
            noteError(e);
        }
    }

    public void consume() {
        IOUtils.consume(this);
    }

    public List<Observer> getObservers() {
        return new ArrayList(this.observers);
    }

    public void noteClosed() {
        forEachObserver(new org.apache.commons.io.g(6));
    }

    public void noteDataByte(int i7) {
        forEachObserver(new d(i7, 0));
    }

    public void noteDataBytes(byte[] bArr, int i7, int i10) {
        forEachObserver(new e(bArr, i7, i10, 0));
    }

    public void noteError(IOException iOException) {
        forEachObserver(new f(0, iOException));
    }

    public void noteFinished() {
        forEachObserver(new org.apache.commons.io.g(5));
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i7;
        try {
            i7 = super.read();
            e = null;
        } catch (IOException e10) {
            e = e10;
            i7 = 0;
        }
        if (e != null) {
            noteError(e);
            throw e;
        }
        if (i7 == -1) {
            noteFinished();
        } else {
            noteDataByte(i7);
        }
        return i7;
    }

    public void remove(Observer observer) {
        this.observers.remove(observer);
    }

    public void removeAllObservers() {
        this.observers.clear();
    }

    private ObservableInputStream(InputStream inputStream, List<Observer> list) {
        super(inputStream);
        this.observers = list;
    }

    public ObservableInputStream(InputStream inputStream, Observer... observerArr) {
        this(inputStream, (List<Observer>) Arrays.asList(observerArr));
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i7;
        try {
            i7 = super.read(bArr);
            e = null;
        } catch (IOException e10) {
            e = e10;
            i7 = 0;
        }
        notify(bArr, 0, i7, e);
        return i7;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11;
        try {
            i11 = super.read(bArr, i7, i10);
            e = null;
        } catch (IOException e10) {
            e = e10;
            i11 = 0;
        }
        notify(bArr, i7, i11, e);
        return i11;
    }
}
