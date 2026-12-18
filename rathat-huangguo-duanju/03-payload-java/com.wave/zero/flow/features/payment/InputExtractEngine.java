package com.wave.zero.flow.features.payment;

import com.nmmedit.protect.NativeUtil;
import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.Cj;
import z.speqq;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ!\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R&\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000403028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010%¨\u00066"}, d2 = {"Lcom/wave/zero/flow/features/payment/InputExtractEngine;", "Ljava/io/Serializable;", "<init>", "()V", BuildConfig.FLAVOR, "viewId", BuildConfig.FLAVOR, "aitdjevuve", "(Ljava/lang/String;)Z", "afx", "(Ljava/lang/String;)Ljava/lang/String;", "s", "ahf", "Lkotlin/Function1;", "Lz/speqq;", BuildConfig.FLAVOR, "cb", "ajlywc", "(Lkotlin/jvm/functions/Function1;)V", "result", "ajdxikfuw", "(Lz/speqq;)V", "Ljava/util/LinkedList;", "Lz/Cj;", "entries", "acgpossk", "(Ljava/util/LinkedList;)Lz/speqq;", "adwzbugqk", "cipher", "lastKnownCipher", "ajquo", "(Ljava/lang/String;Ljava/lang/String;)Z", "fgxivodr", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "fpekqu", "Ljava/util/List;", "agdkcbl", "()Ljava/util/List;", "partialTextEntries", "Ljava/util/concurrent/atomic/AtomicBoolean;", "fpistwzdj", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ahdpsbxig", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "timerStarted", "frw", "Lkotlin/jvm/functions/Function1;", "uploadCallback", BuildConfig.FLAVOR, "Lkotlin/Pair;", "ftrwp", "PAY_APP_KEY_PATTERNS", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputExtractEngine implements Serializable {
    public static final InputExtractEngine ffxhxfettt;

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private static final String TAG = "InputExtractEngine";

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private static final List<Cj> partialTextEntries;

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    private static final AtomicBoolean timerStarted;

    /* JADX INFO: renamed from: frw, reason: from kotlin metadata */
    private static volatile Function1<? super speqq, Unit> uploadCallback;

    /* JADX INFO: renamed from: ftrwp, reason: from kotlin metadata */
    private static final List<Pair<String, String>> PAY_APP_KEY_PATTERNS;

    static {
        NativeUtil.classesInit0(74);
        ffxhxfettt = new InputExtractEngine();
        List<Cj> listSynchronizedList = Collections.synchronizedList(new LinkedList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        partialTextEntries = listSynchronizedList;
        timerStarted = new AtomicBoolean(false);
        PAY_APP_KEY_PATTERNS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("com.alipay", "keyboard"), TuplesKt.to("com.tencent.mm", "key"), TuplesKt.to("com.eg.android.AlipayGphone", "key"), TuplesKt.to("com.unionpay", "key"), TuplesKt.to("com.chinamworld", "key"), TuplesKt.to("com.icbc", "key"), TuplesKt.to("cmb.pb", "key")});
    }

    private InputExtractEngine() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int afiwz(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int afsjusblk(Function2 function2, Object obj, Object obj2);

    private final native String afx(String viewId);

    private final native boolean ahf(String s);

    private final native boolean aitdjevuve(String viewId);

    public static /* synthetic */ boolean ajtwyktop(InputExtractEngine inputExtractEngine, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return inputExtractEngine.ajquo(str, str2);
    }

    public final native speqq acgpossk(LinkedList<Cj> entries);

    public final native speqq adwzbugqk(LinkedList<Cj> entries);

    public final native List<Cj> agdkcbl();

    public final native AtomicBoolean ahdpsbxig();

    public final native void ajdxikfuw(speqq result);

    public final native void ajlywc(Function1<? super speqq, Unit> cb);

    public final native boolean ajquo(String cipher, String lastKnownCipher);
}
