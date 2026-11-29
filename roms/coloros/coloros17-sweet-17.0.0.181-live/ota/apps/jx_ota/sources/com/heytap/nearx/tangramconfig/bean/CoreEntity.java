package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.BuildConfig;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0003\b\u0099\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ¤\u00032\u00020\u0001:\u0002¤\u0003B÷\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0005\u0012\b\b\u0002\u0010\"\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\b\b\u0002\u0010$\u001a\u00020\u0005\u0012\b\b\u0002\u0010%\u001a\u00020\u0005\u0012\b\b\u0002\u0010&\u001a\u00020\u0005\u0012\b\b\u0002\u0010'\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u0005\u0012\b\b\u0002\u0010)\u001a\u00020\u0005\u0012\b\b\u0002\u0010*\u001a\u00020\u0005\u0012\b\b\u0002\u0010+\u001a\u00020\u0005\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\b\b\u0002\u0010-\u001a\u00020\u0005\u0012\b\b\u0002\u0010.\u001a\u00020\u0005\u0012\b\b\u0002\u0010/\u001a\u00020\u0005\u0012\b\b\u0002\u00100\u001a\u00020\u0005\u0012\b\b\u0002\u00101\u001a\u00020\u0005\u0012\b\b\u0002\u00102\u001a\u00020\u0005\u0012\b\b\u0002\u00103\u001a\u00020\u0005\u0012\b\b\u0002\u00104\u001a\u00020\u0005\u0012\b\b\u0002\u00105\u001a\u00020\u0005\u0012\b\b\u0002\u00106\u001a\u00020\u0005\u0012\b\b\u0002\u00107\u001a\u00020\u0005\u0012\b\b\u0002\u00108\u001a\u00020\u0005\u0012\b\b\u0002\u00109\u001a\u00020\u0005\u0012\b\b\u0002\u0010:\u001a\u00020\u0005\u0012\b\b\u0002\u0010;\u001a\u00020\u0005\u0012\b\b\u0002\u0010<\u001a\u00020\u0005\u0012\b\b\u0002\u0010=\u001a\u00020\u0005\u0012\b\b\u0002\u0010>\u001a\u00020\u0005\u0012\b\b\u0002\u0010?\u001a\u00020\u0005\u0012\b\b\u0002\u0010@\u001a\u00020\u0005\u0012\b\b\u0002\u0010A\u001a\u00020\u0005\u0012\b\b\u0002\u0010B\u001a\u00020\u0005\u0012\b\b\u0002\u0010C\u001a\u00020\u0005\u0012\b\b\u0002\u0010D\u001a\u00020\u0005\u0012\b\b\u0002\u0010E\u001a\u00020\u0005\u0012\b\b\u0002\u0010F\u001a\u00020\u0005\u0012\b\b\u0002\u0010G\u001a\u00020\u0005\u0012\b\b\u0002\u0010H\u001a\u00020\u0005\u0012\b\b\u0002\u0010I\u001a\u00020\u0005\u0012\b\b\u0002\u0010J\u001a\u00020\u0005\u0012\b\b\u0002\u0010K\u001a\u00020\u0005\u0012\b\b\u0002\u0010L\u001a\u00020\u0005\u0012\b\b\u0002\u0010M\u001a\u00020\u0005\u0012\b\b\u0002\u0010N\u001a\u00020\u0005\u0012\b\b\u0002\u0010O\u001a\u00020\u0005\u0012\b\b\u0002\u0010P\u001a\u00020\u0005\u0012\b\b\u0002\u0010Q\u001a\u00020\u0005\u0012\b\b\u0002\u0010R\u001a\u00020\u0005\u0012\b\b\u0002\u0010S\u001a\u00020\u0005\u0012\b\b\u0002\u0010T\u001a\u00020\u0005\u0012\b\b\u0002\u0010U\u001a\u00020\u0005\u0012\b\b\u0002\u0010V\u001a\u00020\u0005\u0012\b\b\u0002\u0010W\u001a\u00020\u0005\u0012\b\b\u0002\u0010X\u001a\u00020\u0005\u0012\b\b\u0002\u0010Y\u001a\u00020\u0005\u0012\b\b\u0002\u0010Z\u001a\u00020\u0005\u0012\b\b\u0002\u0010[\u001a\u00020\u0005\u0012\b\b\u0002\u0010\\\u001a\u00020\u0005\u0012\b\b\u0002\u0010]\u001a\u00020\u0005\u0012\b\b\u0002\u0010^\u001a\u00020\u0005\u0012\b\b\u0002\u0010_\u001a\u00020\u0005\u0012\b\b\u0002\u0010`\u001a\u00020\u0005\u0012\b\b\u0002\u0010a\u001a\u00020\u0005\u0012\b\b\u0002\u0010b\u001a\u00020\u0005\u0012\b\b\u0002\u0010c\u001a\u00020\u0005\u0012\b\b\u0002\u0010d\u001a\u00020\u0005\u0012\b\b\u0002\u0010e\u001a\u00020\u0005\u0012\b\b\u0002\u0010f\u001a\u00020\u0005\u0012\b\b\u0002\u0010g\u001a\u00020\u0005\u0012\b\b\u0002\u0010h\u001a\u00020\u0005¢\u0006\u0002\u0010iJ\n\u0010¸\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010¹\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010º\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010»\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010¼\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010½\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010¾\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010¿\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010À\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Á\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Â\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ã\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ä\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Å\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Æ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ç\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010È\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010É\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ê\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ë\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ì\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Í\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Î\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ï\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ð\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ñ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ò\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ó\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ô\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Õ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ö\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010×\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ø\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ù\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ú\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Û\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ü\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Ý\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010Þ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ß\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010à\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010á\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010â\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ã\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ä\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010å\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010æ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ç\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010è\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010é\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ê\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ë\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ì\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010í\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010î\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ï\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ð\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ñ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ò\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ó\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ô\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010õ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ö\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010÷\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ø\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ù\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ú\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010û\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ü\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ý\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010þ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010ÿ\u0002\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0080\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0081\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0082\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0083\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0084\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0085\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0086\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0087\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0088\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0089\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008a\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008b\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008c\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008d\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008e\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008f\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0090\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0091\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0092\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0093\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0094\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0095\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0096\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0097\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0098\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0099\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009a\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009b\u0003\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009c\u0003\u001a\u00020\u0005HÆ\u0003Jü\u0007\u0010\u009d\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u00052\b\b\u0002\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020\u00052\b\b\u0002\u00104\u001a\u00020\u00052\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u00052\b\b\u0002\u00107\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u00020\u00052\b\b\u0002\u0010;\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020\u00052\b\b\u0002\u0010=\u001a\u00020\u00052\b\b\u0002\u0010>\u001a\u00020\u00052\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00052\b\b\u0002\u0010A\u001a\u00020\u00052\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010C\u001a\u00020\u00052\b\b\u0002\u0010D\u001a\u00020\u00052\b\b\u0002\u0010E\u001a\u00020\u00052\b\b\u0002\u0010F\u001a\u00020\u00052\b\b\u0002\u0010G\u001a\u00020\u00052\b\b\u0002\u0010H\u001a\u00020\u00052\b\b\u0002\u0010I\u001a\u00020\u00052\b\b\u0002\u0010J\u001a\u00020\u00052\b\b\u0002\u0010K\u001a\u00020\u00052\b\b\u0002\u0010L\u001a\u00020\u00052\b\b\u0002\u0010M\u001a\u00020\u00052\b\b\u0002\u0010N\u001a\u00020\u00052\b\b\u0002\u0010O\u001a\u00020\u00052\b\b\u0002\u0010P\u001a\u00020\u00052\b\b\u0002\u0010Q\u001a\u00020\u00052\b\b\u0002\u0010R\u001a\u00020\u00052\b\b\u0002\u0010S\u001a\u00020\u00052\b\b\u0002\u0010T\u001a\u00020\u00052\b\b\u0002\u0010U\u001a\u00020\u00052\b\b\u0002\u0010V\u001a\u00020\u00052\b\b\u0002\u0010W\u001a\u00020\u00052\b\b\u0002\u0010X\u001a\u00020\u00052\b\b\u0002\u0010Y\u001a\u00020\u00052\b\b\u0002\u0010Z\u001a\u00020\u00052\b\b\u0002\u0010[\u001a\u00020\u00052\b\b\u0002\u0010\\\u001a\u00020\u00052\b\b\u0002\u0010]\u001a\u00020\u00052\b\b\u0002\u0010^\u001a\u00020\u00052\b\b\u0002\u0010_\u001a\u00020\u00052\b\b\u0002\u0010`\u001a\u00020\u00052\b\b\u0002\u0010a\u001a\u00020\u00052\b\b\u0002\u0010b\u001a\u00020\u00052\b\b\u0002\u0010c\u001a\u00020\u00052\b\b\u0002\u0010d\u001a\u00020\u00052\b\b\u0002\u0010e\u001a\u00020\u00052\b\b\u0002\u0010f\u001a\u00020\u00052\b\b\u0002\u0010g\u001a\u00020\u00052\b\b\u0002\u0010h\u001a\u00020\u0005HÆ\u0001J\u0016\u0010\u009e\u0003\u001a\u00030\u009f\u00032\t\u0010 \u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010¡\u0003\u001a\u00030¢\u0003HÖ\u0001J\n\u0010£\u0003\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010o\"\u0004\bs\u0010qR\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010o\"\u0004\bw\u0010qR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010o\"\u0004\by\u0010qR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010o\"\u0004\b{\u0010qR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010o\"\u0004\b}\u0010qR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010o\"\u0004\b\u007f\u0010qR\u001c\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010o\"\u0005\b\u0081\u0001\u0010qR\u001c\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010o\"\u0005\b\u0083\u0001\u0010qR\u001c\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010o\"\u0005\b\u0085\u0001\u0010qR\u001c\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010o\"\u0005\b\u0087\u0001\u0010qR\u001c\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010o\"\u0005\b\u0089\u0001\u0010qR\u001c\u0010\u0018\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010o\"\u0005\b\u008b\u0001\u0010qR\u001c\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010o\"\u0005\b\u008d\u0001\u0010qR\u001c\u0010\u001a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010o\"\u0005\b\u008f\u0001\u0010qR\u001c\u0010\u001b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010o\"\u0005\b\u0091\u0001\u0010qR\u001c\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010o\"\u0005\b\u0093\u0001\u0010qR\u001c\u0010\u001d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010o\"\u0005\b\u0095\u0001\u0010qR\u001c\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010o\"\u0005\b\u0097\u0001\u0010qR\u001c\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010o\"\u0005\b\u0099\u0001\u0010qR\u001c\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010o\"\u0005\b\u009b\u0001\u0010qR\u001c\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010o\"\u0005\b\u009d\u0001\u0010qR\u001c\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010o\"\u0005\b\u009f\u0001\u0010qR\u001c\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010o\"\u0005\b¡\u0001\u0010qR\u001c\u0010#\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010o\"\u0005\b£\u0001\u0010qR\u001c\u0010$\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010o\"\u0005\b¥\u0001\u0010qR\u001c\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010o\"\u0005\b§\u0001\u0010qR\u001c\u0010&\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010o\"\u0005\b©\u0001\u0010qR\u001c\u0010'\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0001\u0010o\"\u0005\b«\u0001\u0010qR\u001c\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0001\u0010o\"\u0005\b\u00ad\u0001\u0010qR\u001c\u0010)\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010o\"\u0005\b¯\u0001\u0010qR\u001c\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0001\u0010o\"\u0005\b±\u0001\u0010qR\u001c\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010o\"\u0005\b³\u0001\u0010qR\u001c\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0001\u0010o\"\u0005\bµ\u0001\u0010qR\u001c\u0010,\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010o\"\u0005\b·\u0001\u0010qR\u001c\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¸\u0001\u0010o\"\u0005\b¹\u0001\u0010qR\u001c\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bº\u0001\u0010o\"\u0005\b»\u0001\u0010qR\u001c\u0010/\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010o\"\u0005\b½\u0001\u0010qR\u001c\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010o\"\u0005\b¿\u0001\u0010qR\u001c\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÀ\u0001\u0010o\"\u0005\bÁ\u0001\u0010qR\u001c\u00102\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010o\"\u0005\bÃ\u0001\u0010qR\u001c\u00103\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010o\"\u0005\bÅ\u0001\u0010qR\u001c\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0001\u0010o\"\u0005\bÇ\u0001\u0010qR\u001c\u00105\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÈ\u0001\u0010o\"\u0005\bÉ\u0001\u0010qR\u001c\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010o\"\u0005\bË\u0001\u0010qR\u001c\u00106\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0001\u0010o\"\u0005\bÍ\u0001\u0010qR\u001c\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÎ\u0001\u0010o\"\u0005\bÏ\u0001\u0010qR\u001c\u00108\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÐ\u0001\u0010o\"\u0005\bÑ\u0001\u0010qR\u001c\u00109\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010o\"\u0005\bÓ\u0001\u0010qR\u001c\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010o\"\u0005\bÕ\u0001\u0010qR\u001c\u0010;\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0001\u0010o\"\u0005\b×\u0001\u0010qR\u001c\u0010<\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010o\"\u0005\bÙ\u0001\u0010qR\u001c\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÚ\u0001\u0010o\"\u0005\bÛ\u0001\u0010qR\u001c\u0010>\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÜ\u0001\u0010o\"\u0005\bÝ\u0001\u0010qR\u001c\u0010?\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÞ\u0001\u0010o\"\u0005\bß\u0001\u0010qR\u001c\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bà\u0001\u0010o\"\u0005\bá\u0001\u0010qR\u001c\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bâ\u0001\u0010o\"\u0005\bã\u0001\u0010qR\u001c\u0010A\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bä\u0001\u0010o\"\u0005\bå\u0001\u0010qR\u001c\u0010B\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bæ\u0001\u0010o\"\u0005\bç\u0001\u0010qR\u001c\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bè\u0001\u0010o\"\u0005\bé\u0001\u0010qR\u001c\u0010D\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bê\u0001\u0010o\"\u0005\bë\u0001\u0010qR\u001c\u0010E\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bì\u0001\u0010o\"\u0005\bí\u0001\u0010qR\u001c\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bî\u0001\u0010o\"\u0005\bï\u0001\u0010qR\u001c\u0010G\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bð\u0001\u0010o\"\u0005\bñ\u0001\u0010qR\u001c\u0010H\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bò\u0001\u0010o\"\u0005\bó\u0001\u0010qR\u001c\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bô\u0001\u0010o\"\u0005\bõ\u0001\u0010qR\u001c\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bö\u0001\u0010o\"\u0005\b÷\u0001\u0010qR\u001c\u0010J\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bø\u0001\u0010o\"\u0005\bù\u0001\u0010qR\u001c\u0010K\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bú\u0001\u0010o\"\u0005\bû\u0001\u0010qR\u001c\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bü\u0001\u0010o\"\u0005\bý\u0001\u0010qR\u001c\u0010M\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bþ\u0001\u0010o\"\u0005\bÿ\u0001\u0010qR\u001c\u0010N\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0002\u0010o\"\u0005\b\u0081\u0002\u0010qR\u001c\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0002\u0010o\"\u0005\b\u0083\u0002\u0010qR\u001c\u0010P\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0002\u0010o\"\u0005\b\u0085\u0002\u0010qR\u001c\u0010Q\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0002\u0010o\"\u0005\b\u0087\u0002\u0010qR\u001c\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010o\"\u0005\b\u0089\u0002\u0010qR\u001c\u0010S\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0002\u0010o\"\u0005\b\u008b\u0002\u0010qR\u001c\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0002\u0010o\"\u0005\b\u008d\u0002\u0010qR\u001c\u0010T\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0002\u0010o\"\u0005\b\u008f\u0002\u0010qR\u001c\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0002\u0010o\"\u0005\b\u0091\u0002\u0010qR\u001c\u0010V\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0002\u0010o\"\u0005\b\u0093\u0002\u0010qR\u001c\u0010W\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0002\u0010o\"\u0005\b\u0095\u0002\u0010qR\u001c\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0002\u0010o\"\u0005\b\u0097\u0002\u0010qR\u001c\u0010Y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0002\u0010o\"\u0005\b\u0099\u0002\u0010qR\u001c\u0010Z\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0002\u0010o\"\u0005\b\u009b\u0002\u0010qR\u001c\u0010[\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0002\u0010o\"\u0005\b\u009d\u0002\u0010qR\u001c\u0010\\\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0002\u0010o\"\u0005\b\u009f\u0002\u0010qR\u001c\u0010]\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0002\u0010o\"\u0005\b¡\u0002\u0010qR\u001c\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0002\u0010o\"\u0005\b£\u0002\u0010qR\u001c\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0002\u0010o\"\u0005\b¥\u0002\u0010qR\u001c\u0010_\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0002\u0010o\"\u0005\b§\u0002\u0010qR\u001c\u0010`\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0002\u0010o\"\u0005\b©\u0002\u0010qR\u001c\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0002\u0010o\"\u0005\b«\u0002\u0010qR\u001c\u0010b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0002\u0010o\"\u0005\b\u00ad\u0002\u0010qR\u001c\u0010c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0002\u0010o\"\u0005\b¯\u0002\u0010qR\u001c\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0002\u0010o\"\u0005\b±\u0002\u0010qR\u001c\u0010e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0002\u0010o\"\u0005\b³\u0002\u0010qR\u001c\u0010f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0002\u0010o\"\u0005\bµ\u0002\u0010qR\u001c\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0002\u0010o\"\u0005\b·\u0002\u0010q¨\u0006¥\u0003"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/CoreEntity;", "", "_id", "", CoreEntity.DATA1, "", CoreEntity.DATA2, CoreEntity.DATA3, CoreEntity.DATA4, CoreEntity.DATA5, CoreEntity.DATA6, CoreEntity.DATA7, CoreEntity.DATA8, CoreEntity.DATA9, CoreEntity.DATA10, CoreEntity.DATA11, CoreEntity.DATA12, CoreEntity.DATA13, CoreEntity.DATA14, CoreEntity.DATA15, CoreEntity.DATA16, CoreEntity.DATA17, CoreEntity.DATA18, CoreEntity.DATA19, CoreEntity.DATA20, CoreEntity.DATA21, CoreEntity.DATA22, CoreEntity.DATA23, CoreEntity.DATA24, CoreEntity.DATA25, CoreEntity.DATA26, CoreEntity.DATA27, CoreEntity.DATA28, CoreEntity.DATA29, CoreEntity.DATA30, CoreEntity.DATA31, CoreEntity.DATA32, CoreEntity.DATA33, CoreEntity.DATA34, CoreEntity.DATA35, CoreEntity.DATA36, CoreEntity.DATA37, CoreEntity.DATA38, CoreEntity.DATA39, CoreEntity.DATA40, CoreEntity.DATA41, CoreEntity.DATA42, CoreEntity.DATA43, CoreEntity.DATA44, CoreEntity.DATA45, CoreEntity.DATA46, CoreEntity.DATA47, CoreEntity.DATA48, CoreEntity.DATA49, CoreEntity.DATA50, CoreEntity.DATA51, CoreEntity.DATA52, CoreEntity.DATA53, CoreEntity.DATA54, CoreEntity.DATA55, CoreEntity.DATA56, CoreEntity.DATA57, CoreEntity.DATA58, CoreEntity.DATA59, CoreEntity.DATA60, CoreEntity.DATA61, CoreEntity.DATA62, CoreEntity.DATA63, CoreEntity.DATA64, CoreEntity.DATA65, CoreEntity.DATA66, CoreEntity.DATA67, CoreEntity.DATA68, CoreEntity.DATA69, CoreEntity.DATA70, CoreEntity.DATA71, CoreEntity.DATA72, CoreEntity.DATA73, CoreEntity.DATA74, CoreEntity.DATA75, CoreEntity.DATA76, CoreEntity.DATA77, CoreEntity.DATA78, CoreEntity.DATA79, CoreEntity.DATA80, CoreEntity.DATA81, CoreEntity.DATA82, CoreEntity.DATA83, CoreEntity.DATA84, CoreEntity.DATA85, CoreEntity.DATA86, CoreEntity.DATA87, CoreEntity.DATA88, CoreEntity.DATA89, CoreEntity.DATA90, CoreEntity.DATA91, CoreEntity.DATA92, CoreEntity.DATA93, CoreEntity.DATA94, CoreEntity.DATA95, CoreEntity.DATA96, CoreEntity.DATA97, CoreEntity.DATA98, CoreEntity.DATA99, CoreEntity.DATA100, "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()J", "set_id", "(J)V", "getData1", "()Ljava/lang/String;", "setData1", "(Ljava/lang/String;)V", "getData10", "setData10", "getData100", "setData100", "getData11", "setData11", "getData12", "setData12", "getData13", "setData13", "getData14", "setData14", "getData15", "setData15", "getData16", "setData16", "getData17", "setData17", "getData18", "setData18", "getData19", "setData19", "getData2", "setData2", "getData20", "setData20", "getData21", "setData21", "getData22", "setData22", "getData23", "setData23", "getData24", "setData24", "getData25", "setData25", "getData26", "setData26", "getData27", "setData27", "getData28", "setData28", "getData29", "setData29", "getData3", "setData3", "getData30", "setData30", "getData31", "setData31", "getData32", "setData32", "getData33", "setData33", "getData34", "setData34", "getData35", "setData35", "getData36", "setData36", "getData37", "setData37", "getData38", "setData38", "getData39", "setData39", "getData4", "setData4", "getData40", "setData40", "getData41", "setData41", "getData42", "setData42", "getData43", "setData43", "getData44", "setData44", "getData45", "setData45", "getData46", "setData46", "getData47", "setData47", "getData48", "setData48", "getData49", "setData49", "getData5", "setData5", "getData50", "setData50", "getData51", "setData51", "getData52", "setData52", "getData53", "setData53", "getData54", "setData54", "getData55", "setData55", "getData56", "setData56", "getData57", "setData57", "getData58", "setData58", "getData59", "setData59", "getData6", "setData6", "getData60", "setData60", "getData61", "setData61", "getData62", "setData62", "getData63", "setData63", "getData64", "setData64", "getData65", "setData65", "getData66", "setData66", "getData67", "setData67", "getData68", "setData68", "getData69", "setData69", "getData7", "setData7", "getData70", "setData70", "getData71", "setData71", "getData72", "setData72", "getData73", "setData73", "getData74", "setData74", "getData75", "setData75", "getData76", "setData76", "getData77", "setData77", "getData78", "setData78", "getData79", "setData79", "getData8", "setData8", "getData80", "setData80", "getData81", "setData81", "getData82", "setData82", "getData83", "setData83", "getData84", "setData84", "getData85", "setData85", "getData86", "setData86", "getData87", "setData87", "getData88", "setData88", "getData89", "setData89", "getData9", "setData9", "getData90", "setData90", "getData91", "setData91", "getData92", "setData92", "getData93", "setData93", "getData94", "setData94", "getData95", "setData95", "getData96", "setData96", "getData97", "setData97", "getData98", "setData98", "getData99", "setData99", "component1", "component10", "component100", "component101", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component6", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component7", "component70", "component71", "component72", "component73", "component74", "component75", "component76", "component77", "component78", "component79", "component8", "component80", "component81", "component82", "component83", "component84", "component85", "component86", "component87", "component88", "component89", "component9", "component90", "component91", "component92", "component93", "component94", "component95", "component96", "component97", "component98", "component99", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CoreEntity {
    public static final String DATA1 = "data1";
    public static final String DATA10 = "data10";
    public static final String DATA100 = "data100";
    public static final String DATA11 = "data11";
    public static final String DATA12 = "data12";
    public static final String DATA13 = "data13";
    public static final String DATA14 = "data14";
    public static final String DATA15 = "data15";
    public static final String DATA16 = "data16";
    public static final String DATA17 = "data17";
    public static final String DATA18 = "data18";
    public static final String DATA19 = "data19";
    public static final String DATA2 = "data2";
    public static final String DATA20 = "data20";
    public static final String DATA21 = "data21";
    public static final String DATA22 = "data22";
    public static final String DATA23 = "data23";
    public static final String DATA24 = "data24";
    public static final String DATA25 = "data25";
    public static final String DATA26 = "data26";
    public static final String DATA27 = "data27";
    public static final String DATA28 = "data28";
    public static final String DATA29 = "data29";
    public static final String DATA3 = "data3";
    public static final String DATA30 = "data30";
    public static final String DATA31 = "data31";
    public static final String DATA32 = "data32";
    public static final String DATA33 = "data33";
    public static final String DATA34 = "data34";
    public static final String DATA35 = "data35";
    public static final String DATA36 = "data36";
    public static final String DATA37 = "data37";
    public static final String DATA38 = "data38";
    public static final String DATA39 = "data39";
    public static final String DATA4 = "data4";
    public static final String DATA40 = "data40";
    public static final String DATA41 = "data41";
    public static final String DATA42 = "data42";
    public static final String DATA43 = "data43";
    public static final String DATA44 = "data44";
    public static final String DATA45 = "data45";
    public static final String DATA46 = "data46";
    public static final String DATA47 = "data47";
    public static final String DATA48 = "data48";
    public static final String DATA49 = "data49";
    public static final String DATA5 = "data5";
    public static final String DATA50 = "data50";
    public static final String DATA51 = "data51";
    public static final String DATA52 = "data52";
    public static final String DATA53 = "data53";
    public static final String DATA54 = "data54";
    public static final String DATA55 = "data55";
    public static final String DATA56 = "data56";
    public static final String DATA57 = "data57";
    public static final String DATA58 = "data58";
    public static final String DATA59 = "data59";
    public static final String DATA6 = "data6";
    public static final String DATA60 = "data60";
    public static final String DATA61 = "data61";
    public static final String DATA62 = "data62";
    public static final String DATA63 = "data63";
    public static final String DATA64 = "data64";
    public static final String DATA65 = "data65";
    public static final String DATA66 = "data66";
    public static final String DATA67 = "data67";
    public static final String DATA68 = "data68";
    public static final String DATA69 = "data69";
    public static final String DATA7 = "data7";
    public static final String DATA70 = "data70";
    public static final String DATA71 = "data71";
    public static final String DATA72 = "data72";
    public static final String DATA73 = "data73";
    public static final String DATA74 = "data74";
    public static final String DATA75 = "data75";
    public static final String DATA76 = "data76";
    public static final String DATA77 = "data77";
    public static final String DATA78 = "data78";
    public static final String DATA79 = "data79";
    public static final String DATA8 = "data8";
    public static final String DATA80 = "data80";
    public static final String DATA81 = "data81";
    public static final String DATA82 = "data82";
    public static final String DATA83 = "data83";
    public static final String DATA84 = "data84";
    public static final String DATA85 = "data85";
    public static final String DATA86 = "data86";
    public static final String DATA87 = "data87";
    public static final String DATA88 = "data88";
    public static final String DATA89 = "data89";
    public static final String DATA9 = "data9";
    public static final String DATA90 = "data90";
    public static final String DATA91 = "data91";
    public static final String DATA92 = "data92";
    public static final String DATA93 = "data93";
    public static final String DATA94 = "data94";
    public static final String DATA95 = "data95";
    public static final String DATA96 = "data96";
    public static final String DATA97 = "data97";
    public static final String DATA98 = "data98";
    public static final String DATA99 = "data99";
    public static final String ID = "_id";
    public static final String TABLE = "hey_config";
    private long _id;
    private String data1;
    private String data10;
    private String data100;
    private String data11;
    private String data12;
    private String data13;
    private String data14;
    private String data15;
    private String data16;
    private String data17;
    private String data18;
    private String data19;
    private String data2;
    private String data20;
    private String data21;
    private String data22;
    private String data23;
    private String data24;
    private String data25;
    private String data26;
    private String data27;
    private String data28;
    private String data29;
    private String data3;
    private String data30;
    private String data31;
    private String data32;
    private String data33;
    private String data34;
    private String data35;
    private String data36;
    private String data37;
    private String data38;
    private String data39;
    private String data4;
    private String data40;
    private String data41;
    private String data42;
    private String data43;
    private String data44;
    private String data45;
    private String data46;
    private String data47;
    private String data48;
    private String data49;
    private String data5;
    private String data50;
    private String data51;
    private String data52;
    private String data53;
    private String data54;
    private String data55;
    private String data56;
    private String data57;
    private String data58;
    private String data59;
    private String data6;
    private String data60;
    private String data61;
    private String data62;
    private String data63;
    private String data64;
    private String data65;
    private String data66;
    private String data67;
    private String data68;
    private String data69;
    private String data7;
    private String data70;
    private String data71;
    private String data72;
    private String data73;
    private String data74;
    private String data75;
    private String data76;
    private String data77;
    private String data78;
    private String data79;
    private String data8;
    private String data80;
    private String data81;
    private String data82;
    private String data83;
    private String data84;
    private String data85;
    private String data86;
    private String data87;
    private String data88;
    private String data89;
    private String data9;
    private String data90;
    private String data91;
    private String data92;
    private String data93;
    private String data94;
    private String data95;
    private String data96;
    private String data97;
    private String data98;
    private String data99;

    public CoreEntity() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -1, 31, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getData9() {
        return this.data9;
    }

    /* JADX INFO: renamed from: component100, reason: from getter */
    public final String getData99() {
        return this.data99;
    }

    /* JADX INFO: renamed from: component101, reason: from getter */
    public final String getData100() {
        return this.data100;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getData10() {
        return this.data10;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getData11() {
        return this.data11;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getData12() {
        return this.data12;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getData13() {
        return this.data13;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getData14() {
        return this.data14;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getData15() {
        return this.data15;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getData16() {
        return this.data16;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getData17() {
        return this.data17;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getData18() {
        return this.data18;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getData1() {
        return this.data1;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getData19() {
        return this.data19;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getData20() {
        return this.data20;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getData21() {
        return this.data21;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getData22() {
        return this.data22;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getData23() {
        return this.data23;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getData24() {
        return this.data24;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getData25() {
        return this.data25;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getData26() {
        return this.data26;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getData27() {
        return this.data27;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getData28() {
        return this.data28;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getData2() {
        return this.data2;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getData29() {
        return this.data29;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getData30() {
        return this.data30;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getData31() {
        return this.data31;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getData32() {
        return this.data32;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getData33() {
        return this.data33;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getData34() {
        return this.data34;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getData35() {
        return this.data35;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getData36() {
        return this.data36;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getData37() {
        return this.data37;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getData38() {
        return this.data38;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getData3() {
        return this.data3;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getData39() {
        return this.data39;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getData40() {
        return this.data40;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getData41() {
        return this.data41;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getData42() {
        return this.data42;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getData43() {
        return this.data43;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getData44() {
        return this.data44;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getData45() {
        return this.data45;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getData46() {
        return this.data46;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getData47() {
        return this.data47;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final String getData48() {
        return this.data48;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getData4() {
        return this.data4;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final String getData49() {
        return this.data49;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final String getData50() {
        return this.data50;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getData51() {
        return this.data51;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getData52() {
        return this.data52;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getData53() {
        return this.data53;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getData54() {
        return this.data54;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final String getData55() {
        return this.data55;
    }

    /* JADX INFO: renamed from: component57, reason: from getter */
    public final String getData56() {
        return this.data56;
    }

    /* JADX INFO: renamed from: component58, reason: from getter */
    public final String getData57() {
        return this.data57;
    }

    /* JADX INFO: renamed from: component59, reason: from getter */
    public final String getData58() {
        return this.data58;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getData5() {
        return this.data5;
    }

    /* JADX INFO: renamed from: component60, reason: from getter */
    public final String getData59() {
        return this.data59;
    }

    /* JADX INFO: renamed from: component61, reason: from getter */
    public final String getData60() {
        return this.data60;
    }

    /* JADX INFO: renamed from: component62, reason: from getter */
    public final String getData61() {
        return this.data61;
    }

    /* JADX INFO: renamed from: component63, reason: from getter */
    public final String getData62() {
        return this.data62;
    }

    /* JADX INFO: renamed from: component64, reason: from getter */
    public final String getData63() {
        return this.data63;
    }

    /* JADX INFO: renamed from: component65, reason: from getter */
    public final String getData64() {
        return this.data64;
    }

    /* JADX INFO: renamed from: component66, reason: from getter */
    public final String getData65() {
        return this.data65;
    }

    /* JADX INFO: renamed from: component67, reason: from getter */
    public final String getData66() {
        return this.data66;
    }

    /* JADX INFO: renamed from: component68, reason: from getter */
    public final String getData67() {
        return this.data67;
    }

    /* JADX INFO: renamed from: component69, reason: from getter */
    public final String getData68() {
        return this.data68;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getData6() {
        return this.data6;
    }

    /* JADX INFO: renamed from: component70, reason: from getter */
    public final String getData69() {
        return this.data69;
    }

    /* JADX INFO: renamed from: component71, reason: from getter */
    public final String getData70() {
        return this.data70;
    }

    /* JADX INFO: renamed from: component72, reason: from getter */
    public final String getData71() {
        return this.data71;
    }

    /* JADX INFO: renamed from: component73, reason: from getter */
    public final String getData72() {
        return this.data72;
    }

    /* JADX INFO: renamed from: component74, reason: from getter */
    public final String getData73() {
        return this.data73;
    }

    /* JADX INFO: renamed from: component75, reason: from getter */
    public final String getData74() {
        return this.data74;
    }

    /* JADX INFO: renamed from: component76, reason: from getter */
    public final String getData75() {
        return this.data75;
    }

    /* JADX INFO: renamed from: component77, reason: from getter */
    public final String getData76() {
        return this.data76;
    }

    /* JADX INFO: renamed from: component78, reason: from getter */
    public final String getData77() {
        return this.data77;
    }

    /* JADX INFO: renamed from: component79, reason: from getter */
    public final String getData78() {
        return this.data78;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getData7() {
        return this.data7;
    }

    /* JADX INFO: renamed from: component80, reason: from getter */
    public final String getData79() {
        return this.data79;
    }

    /* JADX INFO: renamed from: component81, reason: from getter */
    public final String getData80() {
        return this.data80;
    }

    /* JADX INFO: renamed from: component82, reason: from getter */
    public final String getData81() {
        return this.data81;
    }

    /* JADX INFO: renamed from: component83, reason: from getter */
    public final String getData82() {
        return this.data82;
    }

    /* JADX INFO: renamed from: component84, reason: from getter */
    public final String getData83() {
        return this.data83;
    }

    /* JADX INFO: renamed from: component85, reason: from getter */
    public final String getData84() {
        return this.data84;
    }

    /* JADX INFO: renamed from: component86, reason: from getter */
    public final String getData85() {
        return this.data85;
    }

    /* JADX INFO: renamed from: component87, reason: from getter */
    public final String getData86() {
        return this.data86;
    }

    /* JADX INFO: renamed from: component88, reason: from getter */
    public final String getData87() {
        return this.data87;
    }

    /* JADX INFO: renamed from: component89, reason: from getter */
    public final String getData88() {
        return this.data88;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getData8() {
        return this.data8;
    }

    /* JADX INFO: renamed from: component90, reason: from getter */
    public final String getData89() {
        return this.data89;
    }

    /* JADX INFO: renamed from: component91, reason: from getter */
    public final String getData90() {
        return this.data90;
    }

    /* JADX INFO: renamed from: component92, reason: from getter */
    public final String getData91() {
        return this.data91;
    }

    /* JADX INFO: renamed from: component93, reason: from getter */
    public final String getData92() {
        return this.data92;
    }

    /* JADX INFO: renamed from: component94, reason: from getter */
    public final String getData93() {
        return this.data93;
    }

    /* JADX INFO: renamed from: component95, reason: from getter */
    public final String getData94() {
        return this.data94;
    }

    /* JADX INFO: renamed from: component96, reason: from getter */
    public final String getData95() {
        return this.data95;
    }

    /* JADX INFO: renamed from: component97, reason: from getter */
    public final String getData96() {
        return this.data96;
    }

    /* JADX INFO: renamed from: component98, reason: from getter */
    public final String getData97() {
        return this.data97;
    }

    /* JADX INFO: renamed from: component99, reason: from getter */
    public final String getData98() {
        return this.data98;
    }

    public final CoreEntity copy(long _id, String data1, String data2, String data3, String data4, String data5, String data6, String data7, String data8, String data9, String data10, String data11, String data12, String data13, String data14, String data15, String data16, String data17, String data18, String data19, String data20, String data21, String data22, String data23, String data24, String data25, String data26, String data27, String data28, String data29, String data30, String data31, String data32, String data33, String data34, String data35, String data36, String data37, String data38, String data39, String data40, String data41, String data42, String data43, String data44, String data45, String data46, String data47, String data48, String data49, String data50, String data51, String data52, String data53, String data54, String data55, String data56, String data57, String data58, String data59, String data60, String data61, String data62, String data63, String data64, String data65, String data66, String data67, String data68, String data69, String data70, String data71, String data72, String data73, String data74, String data75, String data76, String data77, String data78, String data79, String data80, String data81, String data82, String data83, String data84, String data85, String data86, String data87, String data88, String data89, String data90, String data91, String data92, String data93, String data94, String data95, String data96, String data97, String data98, String data99, String data100) {
        j.g(data1, "data1");
        j.g(data2, "data2");
        j.g(data3, "data3");
        j.g(data4, "data4");
        j.g(data5, "data5");
        j.g(data6, "data6");
        j.g(data7, "data7");
        j.g(data8, "data8");
        j.g(data9, "data9");
        j.g(data10, "data10");
        j.g(data11, "data11");
        j.g(data12, "data12");
        j.g(data13, "data13");
        j.g(data14, "data14");
        j.g(data15, "data15");
        j.g(data16, "data16");
        j.g(data17, "data17");
        j.g(data18, "data18");
        j.g(data19, "data19");
        j.g(data20, "data20");
        j.g(data21, "data21");
        j.g(data22, "data22");
        j.g(data23, "data23");
        j.g(data24, "data24");
        j.g(data25, "data25");
        j.g(data26, "data26");
        j.g(data27, "data27");
        j.g(data28, "data28");
        j.g(data29, "data29");
        j.g(data30, "data30");
        j.g(data31, "data31");
        j.g(data32, "data32");
        j.g(data33, "data33");
        j.g(data34, "data34");
        j.g(data35, "data35");
        j.g(data36, "data36");
        j.g(data37, "data37");
        j.g(data38, "data38");
        j.g(data39, "data39");
        j.g(data40, "data40");
        j.g(data41, "data41");
        j.g(data42, "data42");
        j.g(data43, "data43");
        j.g(data44, "data44");
        j.g(data45, "data45");
        j.g(data46, "data46");
        j.g(data47, "data47");
        j.g(data48, "data48");
        j.g(data49, "data49");
        j.g(data50, "data50");
        j.g(data51, "data51");
        j.g(data52, "data52");
        j.g(data53, "data53");
        j.g(data54, "data54");
        j.g(data55, "data55");
        j.g(data56, "data56");
        j.g(data57, "data57");
        j.g(data58, "data58");
        j.g(data59, "data59");
        j.g(data60, "data60");
        j.g(data61, "data61");
        j.g(data62, "data62");
        j.g(data63, "data63");
        j.g(data64, "data64");
        j.g(data65, "data65");
        j.g(data66, "data66");
        j.g(data67, "data67");
        j.g(data68, "data68");
        j.g(data69, "data69");
        j.g(data70, "data70");
        j.g(data71, "data71");
        j.g(data72, "data72");
        j.g(data73, "data73");
        j.g(data74, "data74");
        j.g(data75, "data75");
        j.g(data76, "data76");
        j.g(data77, "data77");
        j.g(data78, "data78");
        j.g(data79, "data79");
        j.g(data80, "data80");
        j.g(data81, "data81");
        j.g(data82, "data82");
        j.g(data83, "data83");
        j.g(data84, "data84");
        j.g(data85, "data85");
        j.g(data86, "data86");
        j.g(data87, "data87");
        j.g(data88, "data88");
        j.g(data89, "data89");
        j.g(data90, "data90");
        j.g(data91, "data91");
        j.g(data92, "data92");
        j.g(data93, "data93");
        j.g(data94, "data94");
        j.g(data95, "data95");
        j.g(data96, "data96");
        j.g(data97, "data97");
        j.g(data98, "data98");
        j.g(data99, "data99");
        j.g(data100, "data100");
        return new CoreEntity(_id, data1, data2, data3, data4, data5, data6, data7, data8, data9, data10, data11, data12, data13, data14, data15, data16, data17, data18, data19, data20, data21, data22, data23, data24, data25, data26, data27, data28, data29, data30, data31, data32, data33, data34, data35, data36, data37, data38, data39, data40, data41, data42, data43, data44, data45, data46, data47, data48, data49, data50, data51, data52, data53, data54, data55, data56, data57, data58, data59, data60, data61, data62, data63, data64, data65, data66, data67, data68, data69, data70, data71, data72, data73, data74, data75, data76, data77, data78, data79, data80, data81, data82, data83, data84, data85, data86, data87, data88, data89, data90, data91, data92, data93, data94, data95, data96, data97, data98, data99, data100);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreEntity)) {
            return false;
        }
        CoreEntity coreEntity = (CoreEntity) other;
        return this._id == coreEntity._id && j.b(this.data1, coreEntity.data1) && j.b(this.data2, coreEntity.data2) && j.b(this.data3, coreEntity.data3) && j.b(this.data4, coreEntity.data4) && j.b(this.data5, coreEntity.data5) && j.b(this.data6, coreEntity.data6) && j.b(this.data7, coreEntity.data7) && j.b(this.data8, coreEntity.data8) && j.b(this.data9, coreEntity.data9) && j.b(this.data10, coreEntity.data10) && j.b(this.data11, coreEntity.data11) && j.b(this.data12, coreEntity.data12) && j.b(this.data13, coreEntity.data13) && j.b(this.data14, coreEntity.data14) && j.b(this.data15, coreEntity.data15) && j.b(this.data16, coreEntity.data16) && j.b(this.data17, coreEntity.data17) && j.b(this.data18, coreEntity.data18) && j.b(this.data19, coreEntity.data19) && j.b(this.data20, coreEntity.data20) && j.b(this.data21, coreEntity.data21) && j.b(this.data22, coreEntity.data22) && j.b(this.data23, coreEntity.data23) && j.b(this.data24, coreEntity.data24) && j.b(this.data25, coreEntity.data25) && j.b(this.data26, coreEntity.data26) && j.b(this.data27, coreEntity.data27) && j.b(this.data28, coreEntity.data28) && j.b(this.data29, coreEntity.data29) && j.b(this.data30, coreEntity.data30) && j.b(this.data31, coreEntity.data31) && j.b(this.data32, coreEntity.data32) && j.b(this.data33, coreEntity.data33) && j.b(this.data34, coreEntity.data34) && j.b(this.data35, coreEntity.data35) && j.b(this.data36, coreEntity.data36) && j.b(this.data37, coreEntity.data37) && j.b(this.data38, coreEntity.data38) && j.b(this.data39, coreEntity.data39) && j.b(this.data40, coreEntity.data40) && j.b(this.data41, coreEntity.data41) && j.b(this.data42, coreEntity.data42) && j.b(this.data43, coreEntity.data43) && j.b(this.data44, coreEntity.data44) && j.b(this.data45, coreEntity.data45) && j.b(this.data46, coreEntity.data46) && j.b(this.data47, coreEntity.data47) && j.b(this.data48, coreEntity.data48) && j.b(this.data49, coreEntity.data49) && j.b(this.data50, coreEntity.data50) && j.b(this.data51, coreEntity.data51) && j.b(this.data52, coreEntity.data52) && j.b(this.data53, coreEntity.data53) && j.b(this.data54, coreEntity.data54) && j.b(this.data55, coreEntity.data55) && j.b(this.data56, coreEntity.data56) && j.b(this.data57, coreEntity.data57) && j.b(this.data58, coreEntity.data58) && j.b(this.data59, coreEntity.data59) && j.b(this.data60, coreEntity.data60) && j.b(this.data61, coreEntity.data61) && j.b(this.data62, coreEntity.data62) && j.b(this.data63, coreEntity.data63) && j.b(this.data64, coreEntity.data64) && j.b(this.data65, coreEntity.data65) && j.b(this.data66, coreEntity.data66) && j.b(this.data67, coreEntity.data67) && j.b(this.data68, coreEntity.data68) && j.b(this.data69, coreEntity.data69) && j.b(this.data70, coreEntity.data70) && j.b(this.data71, coreEntity.data71) && j.b(this.data72, coreEntity.data72) && j.b(this.data73, coreEntity.data73) && j.b(this.data74, coreEntity.data74) && j.b(this.data75, coreEntity.data75) && j.b(this.data76, coreEntity.data76) && j.b(this.data77, coreEntity.data77) && j.b(this.data78, coreEntity.data78) && j.b(this.data79, coreEntity.data79) && j.b(this.data80, coreEntity.data80) && j.b(this.data81, coreEntity.data81) && j.b(this.data82, coreEntity.data82) && j.b(this.data83, coreEntity.data83) && j.b(this.data84, coreEntity.data84) && j.b(this.data85, coreEntity.data85) && j.b(this.data86, coreEntity.data86) && j.b(this.data87, coreEntity.data87) && j.b(this.data88, coreEntity.data88) && j.b(this.data89, coreEntity.data89) && j.b(this.data90, coreEntity.data90) && j.b(this.data91, coreEntity.data91) && j.b(this.data92, coreEntity.data92) && j.b(this.data93, coreEntity.data93) && j.b(this.data94, coreEntity.data94) && j.b(this.data95, coreEntity.data95) && j.b(this.data96, coreEntity.data96) && j.b(this.data97, coreEntity.data97) && j.b(this.data98, coreEntity.data98) && j.b(this.data99, coreEntity.data99) && j.b(this.data100, coreEntity.data100);
    }

    public final String getData1() {
        return this.data1;
    }

    public final String getData10() {
        return this.data10;
    }

    public final String getData100() {
        return this.data100;
    }

    public final String getData11() {
        return this.data11;
    }

    public final String getData12() {
        return this.data12;
    }

    public final String getData13() {
        return this.data13;
    }

    public final String getData14() {
        return this.data14;
    }

    public final String getData15() {
        return this.data15;
    }

    public final String getData16() {
        return this.data16;
    }

    public final String getData17() {
        return this.data17;
    }

    public final String getData18() {
        return this.data18;
    }

    public final String getData19() {
        return this.data19;
    }

    public final String getData2() {
        return this.data2;
    }

    public final String getData20() {
        return this.data20;
    }

    public final String getData21() {
        return this.data21;
    }

    public final String getData22() {
        return this.data22;
    }

    public final String getData23() {
        return this.data23;
    }

    public final String getData24() {
        return this.data24;
    }

    public final String getData25() {
        return this.data25;
    }

    public final String getData26() {
        return this.data26;
    }

    public final String getData27() {
        return this.data27;
    }

    public final String getData28() {
        return this.data28;
    }

    public final String getData29() {
        return this.data29;
    }

    public final String getData3() {
        return this.data3;
    }

    public final String getData30() {
        return this.data30;
    }

    public final String getData31() {
        return this.data31;
    }

    public final String getData32() {
        return this.data32;
    }

    public final String getData33() {
        return this.data33;
    }

    public final String getData34() {
        return this.data34;
    }

    public final String getData35() {
        return this.data35;
    }

    public final String getData36() {
        return this.data36;
    }

    public final String getData37() {
        return this.data37;
    }

    public final String getData38() {
        return this.data38;
    }

    public final String getData39() {
        return this.data39;
    }

    public final String getData4() {
        return this.data4;
    }

    public final String getData40() {
        return this.data40;
    }

    public final String getData41() {
        return this.data41;
    }

    public final String getData42() {
        return this.data42;
    }

    public final String getData43() {
        return this.data43;
    }

    public final String getData44() {
        return this.data44;
    }

    public final String getData45() {
        return this.data45;
    }

    public final String getData46() {
        return this.data46;
    }

    public final String getData47() {
        return this.data47;
    }

    public final String getData48() {
        return this.data48;
    }

    public final String getData49() {
        return this.data49;
    }

    public final String getData5() {
        return this.data5;
    }

    public final String getData50() {
        return this.data50;
    }

    public final String getData51() {
        return this.data51;
    }

    public final String getData52() {
        return this.data52;
    }

    public final String getData53() {
        return this.data53;
    }

    public final String getData54() {
        return this.data54;
    }

    public final String getData55() {
        return this.data55;
    }

    public final String getData56() {
        return this.data56;
    }

    public final String getData57() {
        return this.data57;
    }

    public final String getData58() {
        return this.data58;
    }

    public final String getData59() {
        return this.data59;
    }

    public final String getData6() {
        return this.data6;
    }

    public final String getData60() {
        return this.data60;
    }

    public final String getData61() {
        return this.data61;
    }

    public final String getData62() {
        return this.data62;
    }

    public final String getData63() {
        return this.data63;
    }

    public final String getData64() {
        return this.data64;
    }

    public final String getData65() {
        return this.data65;
    }

    public final String getData66() {
        return this.data66;
    }

    public final String getData67() {
        return this.data67;
    }

    public final String getData68() {
        return this.data68;
    }

    public final String getData69() {
        return this.data69;
    }

    public final String getData7() {
        return this.data7;
    }

    public final String getData70() {
        return this.data70;
    }

    public final String getData71() {
        return this.data71;
    }

    public final String getData72() {
        return this.data72;
    }

    public final String getData73() {
        return this.data73;
    }

    public final String getData74() {
        return this.data74;
    }

    public final String getData75() {
        return this.data75;
    }

    public final String getData76() {
        return this.data76;
    }

    public final String getData77() {
        return this.data77;
    }

    public final String getData78() {
        return this.data78;
    }

    public final String getData79() {
        return this.data79;
    }

    public final String getData8() {
        return this.data8;
    }

    public final String getData80() {
        return this.data80;
    }

    public final String getData81() {
        return this.data81;
    }

    public final String getData82() {
        return this.data82;
    }

    public final String getData83() {
        return this.data83;
    }

    public final String getData84() {
        return this.data84;
    }

    public final String getData85() {
        return this.data85;
    }

    public final String getData86() {
        return this.data86;
    }

    public final String getData87() {
        return this.data87;
    }

    public final String getData88() {
        return this.data88;
    }

    public final String getData89() {
        return this.data89;
    }

    public final String getData9() {
        return this.data9;
    }

    public final String getData90() {
        return this.data90;
    }

    public final String getData91() {
        return this.data91;
    }

    public final String getData92() {
        return this.data92;
    }

    public final String getData93() {
        return this.data93;
    }

    public final String getData94() {
        return this.data94;
    }

    public final String getData95() {
        return this.data95;
    }

    public final String getData96() {
        return this.data96;
    }

    public final String getData97() {
        return this.data97;
    }

    public final String getData98() {
        return this.data98;
    }

    public final String getData99() {
        return this.data99;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        return this.data100.hashCode() + a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(a.b(Long.hashCode(this._id) * 31, 31, this.data1), 31, this.data2), 31, this.data3), 31, this.data4), 31, this.data5), 31, this.data6), 31, this.data7), 31, this.data8), 31, this.data9), 31, this.data10), 31, this.data11), 31, this.data12), 31, this.data13), 31, this.data14), 31, this.data15), 31, this.data16), 31, this.data17), 31, this.data18), 31, this.data19), 31, this.data20), 31, this.data21), 31, this.data22), 31, this.data23), 31, this.data24), 31, this.data25), 31, this.data26), 31, this.data27), 31, this.data28), 31, this.data29), 31, this.data30), 31, this.data31), 31, this.data32), 31, this.data33), 31, this.data34), 31, this.data35), 31, this.data36), 31, this.data37), 31, this.data38), 31, this.data39), 31, this.data40), 31, this.data41), 31, this.data42), 31, this.data43), 31, this.data44), 31, this.data45), 31, this.data46), 31, this.data47), 31, this.data48), 31, this.data49), 31, this.data50), 31, this.data51), 31, this.data52), 31, this.data53), 31, this.data54), 31, this.data55), 31, this.data56), 31, this.data57), 31, this.data58), 31, this.data59), 31, this.data60), 31, this.data61), 31, this.data62), 31, this.data63), 31, this.data64), 31, this.data65), 31, this.data66), 31, this.data67), 31, this.data68), 31, this.data69), 31, this.data70), 31, this.data71), 31, this.data72), 31, this.data73), 31, this.data74), 31, this.data75), 31, this.data76), 31, this.data77), 31, this.data78), 31, this.data79), 31, this.data80), 31, this.data81), 31, this.data82), 31, this.data83), 31, this.data84), 31, this.data85), 31, this.data86), 31, this.data87), 31, this.data88), 31, this.data89), 31, this.data90), 31, this.data91), 31, this.data92), 31, this.data93), 31, this.data94), 31, this.data95), 31, this.data96), 31, this.data97), 31, this.data98), 31, this.data99);
    }

    public final void setData1(String str) {
        j.g(str, "<set-?>");
        this.data1 = str;
    }

    public final void setData10(String str) {
        j.g(str, "<set-?>");
        this.data10 = str;
    }

    public final void setData100(String str) {
        j.g(str, "<set-?>");
        this.data100 = str;
    }

    public final void setData11(String str) {
        j.g(str, "<set-?>");
        this.data11 = str;
    }

    public final void setData12(String str) {
        j.g(str, "<set-?>");
        this.data12 = str;
    }

    public final void setData13(String str) {
        j.g(str, "<set-?>");
        this.data13 = str;
    }

    public final void setData14(String str) {
        j.g(str, "<set-?>");
        this.data14 = str;
    }

    public final void setData15(String str) {
        j.g(str, "<set-?>");
        this.data15 = str;
    }

    public final void setData16(String str) {
        j.g(str, "<set-?>");
        this.data16 = str;
    }

    public final void setData17(String str) {
        j.g(str, "<set-?>");
        this.data17 = str;
    }

    public final void setData18(String str) {
        j.g(str, "<set-?>");
        this.data18 = str;
    }

    public final void setData19(String str) {
        j.g(str, "<set-?>");
        this.data19 = str;
    }

    public final void setData2(String str) {
        j.g(str, "<set-?>");
        this.data2 = str;
    }

    public final void setData20(String str) {
        j.g(str, "<set-?>");
        this.data20 = str;
    }

    public final void setData21(String str) {
        j.g(str, "<set-?>");
        this.data21 = str;
    }

    public final void setData22(String str) {
        j.g(str, "<set-?>");
        this.data22 = str;
    }

    public final void setData23(String str) {
        j.g(str, "<set-?>");
        this.data23 = str;
    }

    public final void setData24(String str) {
        j.g(str, "<set-?>");
        this.data24 = str;
    }

    public final void setData25(String str) {
        j.g(str, "<set-?>");
        this.data25 = str;
    }

    public final void setData26(String str) {
        j.g(str, "<set-?>");
        this.data26 = str;
    }

    public final void setData27(String str) {
        j.g(str, "<set-?>");
        this.data27 = str;
    }

    public final void setData28(String str) {
        j.g(str, "<set-?>");
        this.data28 = str;
    }

    public final void setData29(String str) {
        j.g(str, "<set-?>");
        this.data29 = str;
    }

    public final void setData3(String str) {
        j.g(str, "<set-?>");
        this.data3 = str;
    }

    public final void setData30(String str) {
        j.g(str, "<set-?>");
        this.data30 = str;
    }

    public final void setData31(String str) {
        j.g(str, "<set-?>");
        this.data31 = str;
    }

    public final void setData32(String str) {
        j.g(str, "<set-?>");
        this.data32 = str;
    }

    public final void setData33(String str) {
        j.g(str, "<set-?>");
        this.data33 = str;
    }

    public final void setData34(String str) {
        j.g(str, "<set-?>");
        this.data34 = str;
    }

    public final void setData35(String str) {
        j.g(str, "<set-?>");
        this.data35 = str;
    }

    public final void setData36(String str) {
        j.g(str, "<set-?>");
        this.data36 = str;
    }

    public final void setData37(String str) {
        j.g(str, "<set-?>");
        this.data37 = str;
    }

    public final void setData38(String str) {
        j.g(str, "<set-?>");
        this.data38 = str;
    }

    public final void setData39(String str) {
        j.g(str, "<set-?>");
        this.data39 = str;
    }

    public final void setData4(String str) {
        j.g(str, "<set-?>");
        this.data4 = str;
    }

    public final void setData40(String str) {
        j.g(str, "<set-?>");
        this.data40 = str;
    }

    public final void setData41(String str) {
        j.g(str, "<set-?>");
        this.data41 = str;
    }

    public final void setData42(String str) {
        j.g(str, "<set-?>");
        this.data42 = str;
    }

    public final void setData43(String str) {
        j.g(str, "<set-?>");
        this.data43 = str;
    }

    public final void setData44(String str) {
        j.g(str, "<set-?>");
        this.data44 = str;
    }

    public final void setData45(String str) {
        j.g(str, "<set-?>");
        this.data45 = str;
    }

    public final void setData46(String str) {
        j.g(str, "<set-?>");
        this.data46 = str;
    }

    public final void setData47(String str) {
        j.g(str, "<set-?>");
        this.data47 = str;
    }

    public final void setData48(String str) {
        j.g(str, "<set-?>");
        this.data48 = str;
    }

    public final void setData49(String str) {
        j.g(str, "<set-?>");
        this.data49 = str;
    }

    public final void setData5(String str) {
        j.g(str, "<set-?>");
        this.data5 = str;
    }

    public final void setData50(String str) {
        j.g(str, "<set-?>");
        this.data50 = str;
    }

    public final void setData51(String str) {
        j.g(str, "<set-?>");
        this.data51 = str;
    }

    public final void setData52(String str) {
        j.g(str, "<set-?>");
        this.data52 = str;
    }

    public final void setData53(String str) {
        j.g(str, "<set-?>");
        this.data53 = str;
    }

    public final void setData54(String str) {
        j.g(str, "<set-?>");
        this.data54 = str;
    }

    public final void setData55(String str) {
        j.g(str, "<set-?>");
        this.data55 = str;
    }

    public final void setData56(String str) {
        j.g(str, "<set-?>");
        this.data56 = str;
    }

    public final void setData57(String str) {
        j.g(str, "<set-?>");
        this.data57 = str;
    }

    public final void setData58(String str) {
        j.g(str, "<set-?>");
        this.data58 = str;
    }

    public final void setData59(String str) {
        j.g(str, "<set-?>");
        this.data59 = str;
    }

    public final void setData6(String str) {
        j.g(str, "<set-?>");
        this.data6 = str;
    }

    public final void setData60(String str) {
        j.g(str, "<set-?>");
        this.data60 = str;
    }

    public final void setData61(String str) {
        j.g(str, "<set-?>");
        this.data61 = str;
    }

    public final void setData62(String str) {
        j.g(str, "<set-?>");
        this.data62 = str;
    }

    public final void setData63(String str) {
        j.g(str, "<set-?>");
        this.data63 = str;
    }

    public final void setData64(String str) {
        j.g(str, "<set-?>");
        this.data64 = str;
    }

    public final void setData65(String str) {
        j.g(str, "<set-?>");
        this.data65 = str;
    }

    public final void setData66(String str) {
        j.g(str, "<set-?>");
        this.data66 = str;
    }

    public final void setData67(String str) {
        j.g(str, "<set-?>");
        this.data67 = str;
    }

    public final void setData68(String str) {
        j.g(str, "<set-?>");
        this.data68 = str;
    }

    public final void setData69(String str) {
        j.g(str, "<set-?>");
        this.data69 = str;
    }

    public final void setData7(String str) {
        j.g(str, "<set-?>");
        this.data7 = str;
    }

    public final void setData70(String str) {
        j.g(str, "<set-?>");
        this.data70 = str;
    }

    public final void setData71(String str) {
        j.g(str, "<set-?>");
        this.data71 = str;
    }

    public final void setData72(String str) {
        j.g(str, "<set-?>");
        this.data72 = str;
    }

    public final void setData73(String str) {
        j.g(str, "<set-?>");
        this.data73 = str;
    }

    public final void setData74(String str) {
        j.g(str, "<set-?>");
        this.data74 = str;
    }

    public final void setData75(String str) {
        j.g(str, "<set-?>");
        this.data75 = str;
    }

    public final void setData76(String str) {
        j.g(str, "<set-?>");
        this.data76 = str;
    }

    public final void setData77(String str) {
        j.g(str, "<set-?>");
        this.data77 = str;
    }

    public final void setData78(String str) {
        j.g(str, "<set-?>");
        this.data78 = str;
    }

    public final void setData79(String str) {
        j.g(str, "<set-?>");
        this.data79 = str;
    }

    public final void setData8(String str) {
        j.g(str, "<set-?>");
        this.data8 = str;
    }

    public final void setData80(String str) {
        j.g(str, "<set-?>");
        this.data80 = str;
    }

    public final void setData81(String str) {
        j.g(str, "<set-?>");
        this.data81 = str;
    }

    public final void setData82(String str) {
        j.g(str, "<set-?>");
        this.data82 = str;
    }

    public final void setData83(String str) {
        j.g(str, "<set-?>");
        this.data83 = str;
    }

    public final void setData84(String str) {
        j.g(str, "<set-?>");
        this.data84 = str;
    }

    public final void setData85(String str) {
        j.g(str, "<set-?>");
        this.data85 = str;
    }

    public final void setData86(String str) {
        j.g(str, "<set-?>");
        this.data86 = str;
    }

    public final void setData87(String str) {
        j.g(str, "<set-?>");
        this.data87 = str;
    }

    public final void setData88(String str) {
        j.g(str, "<set-?>");
        this.data88 = str;
    }

    public final void setData89(String str) {
        j.g(str, "<set-?>");
        this.data89 = str;
    }

    public final void setData9(String str) {
        j.g(str, "<set-?>");
        this.data9 = str;
    }

    public final void setData90(String str) {
        j.g(str, "<set-?>");
        this.data90 = str;
    }

    public final void setData91(String str) {
        j.g(str, "<set-?>");
        this.data91 = str;
    }

    public final void setData92(String str) {
        j.g(str, "<set-?>");
        this.data92 = str;
    }

    public final void setData93(String str) {
        j.g(str, "<set-?>");
        this.data93 = str;
    }

    public final void setData94(String str) {
        j.g(str, "<set-?>");
        this.data94 = str;
    }

    public final void setData95(String str) {
        j.g(str, "<set-?>");
        this.data95 = str;
    }

    public final void setData96(String str) {
        j.g(str, "<set-?>");
        this.data96 = str;
    }

    public final void setData97(String str) {
        j.g(str, "<set-?>");
        this.data97 = str;
    }

    public final void setData98(String str) {
        j.g(str, "<set-?>");
        this.data98 = str;
    }

    public final void setData99(String str) {
        j.g(str, "<set-?>");
        this.data99 = str;
    }

    public final void set_id(long j2) {
        this._id = j2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CoreEntity(_id=");
        sb2.append(this._id);
        sb2.append(", data1=");
        sb2.append(this.data1);
        sb2.append(", data2=");
        sb2.append(this.data2);
        sb2.append(", data3=");
        sb2.append(this.data3);
        sb2.append(", data4=");
        sb2.append(this.data4);
        sb2.append(", data5=");
        sb2.append(this.data5);
        sb2.append(", data6=");
        sb2.append(this.data6);
        sb2.append(", data7=");
        sb2.append(this.data7);
        sb2.append(", data8=");
        sb2.append(this.data8);
        sb2.append(", data9=");
        sb2.append(this.data9);
        sb2.append(", data10=");
        sb2.append(this.data10);
        sb2.append(", data11=");
        sb2.append(this.data11);
        sb2.append(", data12=");
        sb2.append(this.data12);
        sb2.append(", data13=");
        sb2.append(this.data13);
        sb2.append(", data14=");
        sb2.append(this.data14);
        sb2.append(", data15=");
        sb2.append(this.data15);
        sb2.append(", data16=");
        sb2.append(this.data16);
        sb2.append(", data17=");
        sb2.append(this.data17);
        sb2.append(", data18=");
        sb2.append(this.data18);
        sb2.append(", data19=");
        sb2.append(this.data19);
        sb2.append(", data20=");
        sb2.append(this.data20);
        sb2.append(", data21=");
        sb2.append(this.data21);
        sb2.append(", data22=");
        sb2.append(this.data22);
        sb2.append(", data23=");
        sb2.append(this.data23);
        sb2.append(", data24=");
        sb2.append(this.data24);
        sb2.append(", data25=");
        sb2.append(this.data25);
        sb2.append(", data26=");
        sb2.append(this.data26);
        sb2.append(", data27=");
        sb2.append(this.data27);
        sb2.append(", data28=");
        sb2.append(this.data28);
        sb2.append(", data29=");
        sb2.append(this.data29);
        sb2.append(", data30=");
        sb2.append(this.data30);
        sb2.append(", data31=");
        sb2.append(this.data31);
        sb2.append(", data32=");
        sb2.append(this.data32);
        sb2.append(", data33=");
        sb2.append(this.data33);
        sb2.append(", data34=");
        sb2.append(this.data34);
        sb2.append(", data35=");
        sb2.append(this.data35);
        sb2.append(", data36=");
        sb2.append(this.data36);
        sb2.append(", data37=");
        sb2.append(this.data37);
        sb2.append(", data38=");
        sb2.append(this.data38);
        sb2.append(", data39=");
        sb2.append(this.data39);
        sb2.append(", data40=");
        sb2.append(this.data40);
        sb2.append(", data41=");
        sb2.append(this.data41);
        sb2.append(", data42=");
        sb2.append(this.data42);
        sb2.append(", data43=");
        sb2.append(this.data43);
        sb2.append(", data44=");
        sb2.append(this.data44);
        sb2.append(", data45=");
        sb2.append(this.data45);
        sb2.append(", data46=");
        sb2.append(this.data46);
        sb2.append(", data47=");
        sb2.append(this.data47);
        sb2.append(", data48=");
        sb2.append(this.data48);
        sb2.append(", data49=");
        sb2.append(this.data49);
        sb2.append(", data50=");
        sb2.append(this.data50);
        sb2.append(", data51=");
        sb2.append(this.data51);
        sb2.append(", data52=");
        sb2.append(this.data52);
        sb2.append(", data53=");
        sb2.append(this.data53);
        sb2.append(", data54=");
        sb2.append(this.data54);
        sb2.append(", data55=");
        sb2.append(this.data55);
        sb2.append(", data56=");
        sb2.append(this.data56);
        sb2.append(", data57=");
        sb2.append(this.data57);
        sb2.append(", data58=");
        sb2.append(this.data58);
        sb2.append(", data59=");
        sb2.append(this.data59);
        sb2.append(", data60=");
        sb2.append(this.data60);
        sb2.append(", data61=");
        sb2.append(this.data61);
        sb2.append(", data62=");
        sb2.append(this.data62);
        sb2.append(", data63=");
        sb2.append(this.data63);
        sb2.append(", data64=");
        sb2.append(this.data64);
        sb2.append(", data65=");
        sb2.append(this.data65);
        sb2.append(", data66=");
        sb2.append(this.data66);
        sb2.append(", data67=");
        sb2.append(this.data67);
        sb2.append(", data68=");
        sb2.append(this.data68);
        sb2.append(", data69=");
        sb2.append(this.data69);
        sb2.append(", data70=");
        sb2.append(this.data70);
        sb2.append(", data71=");
        sb2.append(this.data71);
        sb2.append(", data72=");
        sb2.append(this.data72);
        sb2.append(", data73=");
        sb2.append(this.data73);
        sb2.append(", data74=");
        sb2.append(this.data74);
        sb2.append(", data75=");
        sb2.append(this.data75);
        sb2.append(", data76=");
        sb2.append(this.data76);
        sb2.append(", data77=");
        sb2.append(this.data77);
        sb2.append(", data78=");
        sb2.append(this.data78);
        sb2.append(", data79=");
        sb2.append(this.data79);
        sb2.append(", data80=");
        sb2.append(this.data80);
        sb2.append(", data81=");
        sb2.append(this.data81);
        sb2.append(", data82=");
        sb2.append(this.data82);
        sb2.append(", data83=");
        sb2.append(this.data83);
        sb2.append(", data84=");
        sb2.append(this.data84);
        sb2.append(", data85=");
        sb2.append(this.data85);
        sb2.append(", data86=");
        sb2.append(this.data86);
        sb2.append(", data87=");
        sb2.append(this.data87);
        sb2.append(", data88=");
        sb2.append(this.data88);
        sb2.append(", data89=");
        sb2.append(this.data89);
        sb2.append(", data90=");
        sb2.append(this.data90);
        sb2.append(", data91=");
        sb2.append(this.data91);
        sb2.append(", data92=");
        sb2.append(this.data92);
        sb2.append(", data93=");
        sb2.append(this.data93);
        sb2.append(", data94=");
        sb2.append(this.data94);
        sb2.append(", data95=");
        sb2.append(this.data95);
        sb2.append(", data96=");
        sb2.append(this.data96);
        sb2.append(", data97=");
        sb2.append(this.data97);
        sb2.append(", data98=");
        sb2.append(this.data98);
        sb2.append(", data99=");
        sb2.append(this.data99);
        sb2.append(", data100=");
        return e.o(sb2, this.data100, ')');
    }

    public CoreEntity(long j2, String data1, String data2, String data3, String data4, String data5, String data6, String data7, String data8, String data9, String data10, String data11, String data12, String data13, String data14, String data15, String data16, String data17, String data18, String data19, String data20, String data21, String data22, String data23, String data24, String data25, String data26, String data27, String data28, String data29, String data30, String data31, String data32, String data33, String data34, String data35, String data36, String data37, String data38, String data39, String data40, String data41, String data42, String data43, String data44, String data45, String data46, String data47, String data48, String data49, String data50, String data51, String data52, String data53, String data54, String data55, String data56, String data57, String data58, String data59, String data60, String data61, String data62, String data63, String data64, String data65, String data66, String data67, String data68, String data69, String data70, String data71, String data72, String data73, String data74, String data75, String data76, String data77, String data78, String data79, String data80, String data81, String data82, String data83, String data84, String data85, String data86, String data87, String data88, String data89, String data90, String data91, String data92, String data93, String data94, String data95, String data96, String data97, String data98, String data99, String data100) {
        j.g(data1, "data1");
        j.g(data2, "data2");
        j.g(data3, "data3");
        j.g(data4, "data4");
        j.g(data5, "data5");
        j.g(data6, "data6");
        j.g(data7, "data7");
        j.g(data8, "data8");
        j.g(data9, "data9");
        j.g(data10, "data10");
        j.g(data11, "data11");
        j.g(data12, "data12");
        j.g(data13, "data13");
        j.g(data14, "data14");
        j.g(data15, "data15");
        j.g(data16, "data16");
        j.g(data17, "data17");
        j.g(data18, "data18");
        j.g(data19, "data19");
        j.g(data20, "data20");
        j.g(data21, "data21");
        j.g(data22, "data22");
        j.g(data23, "data23");
        j.g(data24, "data24");
        j.g(data25, "data25");
        j.g(data26, "data26");
        j.g(data27, "data27");
        j.g(data28, "data28");
        j.g(data29, "data29");
        j.g(data30, "data30");
        j.g(data31, "data31");
        j.g(data32, "data32");
        j.g(data33, "data33");
        j.g(data34, "data34");
        j.g(data35, "data35");
        j.g(data36, "data36");
        j.g(data37, "data37");
        j.g(data38, "data38");
        j.g(data39, "data39");
        j.g(data40, "data40");
        j.g(data41, "data41");
        j.g(data42, "data42");
        j.g(data43, "data43");
        j.g(data44, "data44");
        j.g(data45, "data45");
        j.g(data46, "data46");
        j.g(data47, "data47");
        j.g(data48, "data48");
        j.g(data49, "data49");
        j.g(data50, "data50");
        j.g(data51, "data51");
        j.g(data52, "data52");
        j.g(data53, "data53");
        j.g(data54, "data54");
        j.g(data55, "data55");
        j.g(data56, "data56");
        j.g(data57, "data57");
        j.g(data58, "data58");
        j.g(data59, "data59");
        j.g(data60, "data60");
        j.g(data61, "data61");
        j.g(data62, "data62");
        j.g(data63, "data63");
        j.g(data64, "data64");
        j.g(data65, "data65");
        j.g(data66, "data66");
        j.g(data67, "data67");
        j.g(data68, "data68");
        j.g(data69, "data69");
        j.g(data70, "data70");
        j.g(data71, "data71");
        j.g(data72, "data72");
        j.g(data73, "data73");
        j.g(data74, "data74");
        j.g(data75, "data75");
        j.g(data76, "data76");
        j.g(data77, "data77");
        j.g(data78, "data78");
        j.g(data79, "data79");
        j.g(data80, "data80");
        j.g(data81, "data81");
        j.g(data82, "data82");
        j.g(data83, "data83");
        j.g(data84, "data84");
        j.g(data85, "data85");
        j.g(data86, "data86");
        j.g(data87, "data87");
        j.g(data88, "data88");
        j.g(data89, "data89");
        j.g(data90, "data90");
        j.g(data91, "data91");
        j.g(data92, "data92");
        j.g(data93, "data93");
        j.g(data94, "data94");
        j.g(data95, "data95");
        j.g(data96, "data96");
        j.g(data97, "data97");
        j.g(data98, "data98");
        j.g(data99, "data99");
        j.g(data100, "data100");
        this._id = j2;
        this.data1 = data1;
        this.data2 = data2;
        this.data3 = data3;
        this.data4 = data4;
        this.data5 = data5;
        this.data6 = data6;
        this.data7 = data7;
        this.data8 = data8;
        this.data9 = data9;
        this.data10 = data10;
        this.data11 = data11;
        this.data12 = data12;
        this.data13 = data13;
        this.data14 = data14;
        this.data15 = data15;
        this.data16 = data16;
        this.data17 = data17;
        this.data18 = data18;
        this.data19 = data19;
        this.data20 = data20;
        this.data21 = data21;
        this.data22 = data22;
        this.data23 = data23;
        this.data24 = data24;
        this.data25 = data25;
        this.data26 = data26;
        this.data27 = data27;
        this.data28 = data28;
        this.data29 = data29;
        this.data30 = data30;
        this.data31 = data31;
        this.data32 = data32;
        this.data33 = data33;
        this.data34 = data34;
        this.data35 = data35;
        this.data36 = data36;
        this.data37 = data37;
        this.data38 = data38;
        this.data39 = data39;
        this.data40 = data40;
        this.data41 = data41;
        this.data42 = data42;
        this.data43 = data43;
        this.data44 = data44;
        this.data45 = data45;
        this.data46 = data46;
        this.data47 = data47;
        this.data48 = data48;
        this.data49 = data49;
        this.data50 = data50;
        this.data51 = data51;
        this.data52 = data52;
        this.data53 = data53;
        this.data54 = data54;
        this.data55 = data55;
        this.data56 = data56;
        this.data57 = data57;
        this.data58 = data58;
        this.data59 = data59;
        this.data60 = data60;
        this.data61 = data61;
        this.data62 = data62;
        this.data63 = data63;
        this.data64 = data64;
        this.data65 = data65;
        this.data66 = data66;
        this.data67 = data67;
        this.data68 = data68;
        this.data69 = data69;
        this.data70 = data70;
        this.data71 = data71;
        this.data72 = data72;
        this.data73 = data73;
        this.data74 = data74;
        this.data75 = data75;
        this.data76 = data76;
        this.data77 = data77;
        this.data78 = data78;
        this.data79 = data79;
        this.data80 = data80;
        this.data81 = data81;
        this.data82 = data82;
        this.data83 = data83;
        this.data84 = data84;
        this.data85 = data85;
        this.data86 = data86;
        this.data87 = data87;
        this.data88 = data88;
        this.data89 = data89;
        this.data90 = data90;
        this.data91 = data91;
        this.data92 = data92;
        this.data93 = data93;
        this.data94 = data94;
        this.data95 = data95;
        this.data96 = data96;
        this.data97 = data97;
        this.data98 = data98;
        this.data99 = data99;
        this.data100 = data100;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CoreEntity(long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, String str61, String str62, String str63, String str64, String str65, String str66, String str67, String str68, String str69, String str70, String str71, String str72, String str73, String str74, String str75, String str76, String str77, String str78, String str79, String str80, String str81, String str82, String str83, String str84, String str85, String str86, String str87, String str88, String str89, String str90, String str91, String str92, String str93, String str94, String str95, String str96, String str97, String str98, String str99, String str100, int i9, int i10, int i11, int i12, f fVar) {
        long j3 = (i9 & 1) != 0 ? 0L : j2;
        String str101 = (i9 & 2) != 0 ? "" : str;
        String str102 = (i9 & 4) != 0 ? "" : str2;
        String str103 = (i9 & 8) != 0 ? "" : str3;
        String str104 = (i9 & 16) != 0 ? "" : str4;
        String str105 = (i9 & 32) != 0 ? "" : str5;
        String str106 = (i9 & 64) != 0 ? "" : str6;
        String str107 = (i9 & 128) != 0 ? "" : str7;
        String str108 = (i9 & 256) != 0 ? "" : str8;
        String str109 = (i9 & 512) != 0 ? "" : str9;
        String str110 = (i9 & Segment.SHARE_MINIMUM) != 0 ? "" : str10;
        String str111 = (i9 & 2048) != 0 ? "" : str11;
        String str112 = (i9 & 4096) != 0 ? "" : str12;
        String str113 = (i9 & Segment.SIZE) != 0 ? "" : str13;
        String str114 = (i9 & 16384) != 0 ? "" : str14;
        String str115 = (i9 & 32768) != 0 ? "" : str15;
        String str116 = (i9 & 65536) != 0 ? "" : str16;
        String str117 = (i9 & 131072) != 0 ? "" : str17;
        String str118 = (i9 & 262144) != 0 ? "" : str18;
        String str119 = (i9 & 524288) != 0 ? "" : str19;
        String str120 = (i9 & 1048576) != 0 ? "" : str20;
        String str121 = (i9 & 2097152) != 0 ? "" : str21;
        String str122 = (i9 & 4194304) != 0 ? "" : str22;
        String str123 = (i9 & 8388608) != 0 ? "" : str23;
        String str124 = (i9 & 16777216) != 0 ? "" : str24;
        String str125 = (i9 & 33554432) != 0 ? "" : str25;
        String str126 = (i9 & 67108864) != 0 ? "" : str26;
        String str127 = (i9 & 134217728) != 0 ? "" : str27;
        String str128 = (i9 & 268435456) != 0 ? "" : str28;
        String str129 = (i9 & 536870912) != 0 ? "" : str29;
        String str130 = (i9 & 1073741824) != 0 ? "" : str30;
        String str131 = (i9 & Integer.MIN_VALUE) != 0 ? "" : str31;
        this(j3, str101, str102, str103, str104, str105, str106, str107, str108, str109, str110, str111, str112, str113, str114, str115, str116, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, (i10 & 1) != 0 ? "" : str32, (i10 & 2) != 0 ? "" : str33, (i10 & 4) != 0 ? "" : str34, (i10 & 8) != 0 ? "" : str35, (i10 & 16) != 0 ? "" : str36, (i10 & 32) != 0 ? "" : str37, (i10 & 64) != 0 ? "" : str38, (i10 & 128) != 0 ? "" : str39, (i10 & 256) != 0 ? "" : str40, (i10 & 512) != 0 ? "" : str41, (i10 & Segment.SHARE_MINIMUM) != 0 ? "" : str42, (i10 & 2048) != 0 ? "" : str43, (i10 & 4096) != 0 ? "" : str44, (i10 & Segment.SIZE) != 0 ? "" : str45, (i10 & 16384) != 0 ? "" : str46, (i10 & 32768) != 0 ? "" : str47, (i10 & 65536) != 0 ? "" : str48, (i10 & 131072) != 0 ? "" : str49, (i10 & 262144) != 0 ? "" : str50, (i10 & 524288) != 0 ? "" : str51, (i10 & 1048576) != 0 ? "" : str52, (i10 & 2097152) != 0 ? "" : str53, (i10 & 4194304) != 0 ? "" : str54, (i10 & 8388608) != 0 ? "" : str55, (i10 & 16777216) != 0 ? "" : str56, (i10 & 33554432) != 0 ? "" : str57, (i10 & 67108864) != 0 ? "" : str58, (i10 & 134217728) != 0 ? "" : str59, (i10 & 268435456) != 0 ? "" : str60, (i10 & 536870912) != 0 ? "" : str61, (i10 & 1073741824) != 0 ? "" : str62, (i10 & Integer.MIN_VALUE) != 0 ? "" : str63, (i11 & 1) != 0 ? "" : str64, (i11 & 2) != 0 ? "" : str65, (i11 & 4) != 0 ? "" : str66, (i11 & 8) != 0 ? "" : str67, (i11 & 16) != 0 ? "" : str68, (i11 & 32) != 0 ? "" : str69, (i11 & 64) != 0 ? "" : str70, (i11 & 128) != 0 ? "" : str71, (i11 & 256) != 0 ? "" : str72, (i11 & 512) != 0 ? "" : str73, (i11 & Segment.SHARE_MINIMUM) != 0 ? "" : str74, (i11 & 2048) != 0 ? "" : str75, (i11 & 4096) != 0 ? "" : str76, (i11 & Segment.SIZE) != 0 ? "" : str77, (i11 & 16384) != 0 ? "" : str78, (i11 & 32768) != 0 ? "" : str79, (i11 & 65536) != 0 ? "" : str80, (i11 & 131072) != 0 ? "" : str81, (i11 & 262144) != 0 ? "" : str82, (i11 & 524288) != 0 ? "" : str83, (i11 & 1048576) != 0 ? "" : str84, (i11 & 2097152) != 0 ? "" : str85, (i11 & 4194304) != 0 ? "" : str86, (i11 & 8388608) != 0 ? "" : str87, (i11 & 16777216) != 0 ? "" : str88, (i11 & 33554432) != 0 ? "" : str89, (i11 & 67108864) != 0 ? "" : str90, (i11 & 134217728) != 0 ? "" : str91, (i11 & 268435456) != 0 ? "" : str92, (i11 & 536870912) != 0 ? "" : str93, (i11 & 1073741824) != 0 ? "" : str94, (i11 & Integer.MIN_VALUE) != 0 ? "" : str95, (i12 & 1) != 0 ? "" : str96, (i12 & 2) != 0 ? "" : str97, (i12 & 4) != 0 ? "" : str98, (i12 & 8) != 0 ? "" : str99, (i12 & 16) != 0 ? "" : str100);
    }
}
