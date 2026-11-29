package com.platform.account.net.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.b;
import com.google.gson.l;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.i0;
import okio.Buffer;
import retrofit2.j;
import s7.c;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CloudGsonRequestBodyConverter<T> implements j {
    private static final MediaType sMEDIA_TYPE = MediaType.parse("application/json; charset=UTF-8");
    private static final Charset sUTF_8 = Charset.forName("UTF-8");
    private l adapter;
    private b gson;

    public CloudGsonRequestBodyConverter(b bVar, l lVar) {
        this.gson = bVar;
        this.adapter = lVar;
    }

    @Override // retrofit2.j
    public i0 convert(T t4) throws IOException {
        Buffer buffer = new Buffer();
        c cVarI = this.gson.i(new OutputStreamWriter(buffer.outputStream(), sUTF_8));
        this.adapter.c(cVarI, t4);
        cVarI.close();
        return i0.create(sMEDIA_TYPE, buffer.readByteArray());
    }
}
