package com.wave.zero.flow.inject;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;
import z.C0205bx;
import z.Hb;
import z.Nj;
import z.Xl;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 X2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 ¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 ¢\u0006\u0004\b#\u0010\"J\u001f\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060%0$¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u000bJ\u0015\u0010*\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0012J\u0080\u0001\u00102\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062:\b\u0002\u00100\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\t\u0018\u00010+2%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u000e¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000207H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00192\u0006\u0010:\u001a\u0002072\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\t2\u0006\u0010:\u001a\u000207H\u0002¢\u0006\u0004\b?\u0010<J\u000f\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bO\u0010LR\u0014\u0010S\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/wave/zero/flow/inject/acgpossk;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "packageName", "html", BuildConfig.FLAVOR, "bsocljmojg", "(Ljava/lang/String;Ljava/lang/String;)V", "bbsaicu", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "awabjxeyau", "(Ljava/lang/String;)Z", "ahf", "(Ljava/lang/String;)V", "ayfrdqeyh", "()Z", "serverHttpUrl", "deviceId", "Lkotlin/Function1;", "onComplete", BuildConfig.FLAVOR, "retryCount", "ajquo", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V", "bd", "()V", "bolzggiu", BuildConfig.FLAVOR, "anhzavru", "()Ljava/util/Set;", "aqgh", BuildConfig.FLAVOR, "Lkotlin/Pair;", "apnge", "()Ljava/util/List;", "templateId", "ajdxikfuw", "aitdjevuve", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Nj.KEY_NAME, "done", Nj.KEY_TOTAL, "onProgress", "successCount", "bfbyn", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "keepHtml", "bjbfx", "(Ljava/lang/String;Z)V", "Lorg/json/JSONArray;", "ayvgesiiaw", "()Lorg/json/JSONArray;", acgpossk.aitdjevuve, "bej", "(Lorg/json/JSONArray;)V", "aklt", "(Lorg/json/JSONArray;Ljava/lang/String;)I", "bqyxran", "bcllp", "aatfw", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "abwuff", "Lkotlin/Lazy;", "avhryddcoh", "()Landroid/content/SharedPreferences;", "prefs", "Ljava/io/File;", "acgpossk", "ap", "()Ljava/io/File;", "configFile", "adwzbugqk", "atann", "htmlDir", "afiwz", "Ljava/lang/Object;", "configLock", "Lkotlinx/coroutines/CoroutineScope;", "afsjusblk", "Lkotlinx/coroutines/CoroutineScope;", "scope", "afx", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class acgpossk {

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String agdkcbl = "PayloadConfig";
    private static final String ahdpsbxig = "injection_configs";
    private static final String ahf = "initialized";
    private static final String aitdjevuve = "configs";
    private static final int ajdxikfuw = 15000;
    private static volatile acgpossk ajlywc;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private final Lazy configFile;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final Lazy htmlDir;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private final Object configLock;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.wave.zero.flow.inject.acgpossk$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/wave/zero/flow/inject/acgpossk$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/wave/zero/flow/inject/acgpossk;", "aatfw", "(Landroid/content/Context;)Lcom/wave/zero/flow/inject/acgpossk;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "PREFS_NAME", "KEY_INITIALIZED", "KEY_CONFIGS", BuildConfig.FLAVOR, "FETCH_TIMEOUT_MS", "I", "instance", "Lcom/wave/zero/flow/inject/acgpossk;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final acgpossk aatfw(Context context) {
            acgpossk acgposskVar;
            Intrinsics.checkNotNullParameter(context, "context");
            acgpossk acgposskVar2 = acgpossk.ajlywc;
            if (acgposskVar2 != null) {
                return acgposskVar2;
            }
            synchronized (this) {
                acgposskVar = acgpossk.ajlywc;
                if (acgposskVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    acgposskVar = new acgpossk(applicationContext);
                    acgpossk.ajlywc = acgposskVar;
                }
            }
            return acgposskVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$fetchInitialConfigsIfNeeded$1", f = "PayloadConfigCtrl.kt", i = {0, 1, 2, 3, 4, 5, 6}, l = {176, 182, 189, 196, 199, 206, 209}, m = "invokeSuspend", n = {"connection", "connection", "connection", "connection", "connection", "connection", "connection"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
    public static final class abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object ffxhxfettt;
        int fgxivodr;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ int fpistwzdj;
        final /* synthetic */ acgpossk frw;
        final /* synthetic */ String ftrwp;
        final /* synthetic */ Function1<Boolean, Unit> fubqnfu;

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$fetchInitialConfigsIfNeeded$1$3", f = "PayloadConfigCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ Function1<Boolean, Unit> fgxivodr;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public aatfw(Function1<? super Boolean, Unit> function1, Continuation<? super aatfw> continuation) {
                super(2, continuation);
                this.fgxivodr = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new aatfw(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Boolean, Unit> function1 = this.fgxivodr;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.wave.zero.flow.inject.acgpossk$abwuff$abwuff, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$fetchInitialConfigsIfNeeded$1$5", f = "PayloadConfigCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0016abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ Function1<Boolean, Unit> fgxivodr;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0016abwuff(Function1<? super Boolean, Unit> function1, Continuation<? super C0016abwuff> continuation) {
                super(2, continuation);
                this.fgxivodr = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0016abwuff(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Boolean, Unit> function1 = this.fgxivodr;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0016abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.wave.zero.flow.inject.acgpossk$abwuff$acgpossk, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$fetchInitialConfigsIfNeeded$1$6", f = "PayloadConfigCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0017acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ Function1<Boolean, Unit> fgxivodr;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0017acgpossk(Function1<? super Boolean, Unit> function1, Continuation<? super C0017acgpossk> continuation) {
                super(2, continuation);
                this.fgxivodr = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0017acgpossk(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Boolean, Unit> function1 = this.fgxivodr;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0017acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$fetchInitialConfigsIfNeeded$1$7", f = "PayloadConfigCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ Function1<Boolean, Unit> fgxivodr;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public adwzbugqk(Function1<? super Boolean, Unit> function1, Continuation<? super adwzbugqk> continuation) {
                super(2, continuation);
                this.fgxivodr = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new adwzbugqk(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Boolean, Unit> function1 = this.fgxivodr;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public abwuff(String str, int i, acgpossk acgposskVar, String str2, Function1<? super Boolean, Unit> function1, Continuation<? super abwuff> continuation) {
            super(2, continuation);
            this.fpekqu = str;
            this.fpistwzdj = i;
            this.frw = acgposskVar;
            this.ftrwp = str2;
            this.fubqnfu = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new abwuff(this.fpekqu, this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:112:0x0274  */
        /* JADX WARN: Code duplicated, block: B:119:0x02a6 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #4 {all -> 0x0047, blocks: (B:15:0x003e, B:110:0x0270, B:117:0x0281, B:119:0x02a6, B:125:0x02c6, B:22:0x0055, B:104:0x0246, B:25:0x0061, B:87:0x0207, B:28:0x006f, B:77:0x01c1, B:31:0x007b, B:62:0x018b), top: B:137:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:125:0x02c6 A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0047, blocks: (B:15:0x003e, B:110:0x0270, B:117:0x0281, B:119:0x02a6, B:125:0x02c6, B:22:0x0055, B:104:0x0246, B:25:0x0061, B:87:0x0207, B:28:0x006f, B:77:0x01c1, B:31:0x007b, B:62:0x018b), top: B:137:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:128:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:131:0x02e2  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r11v3 */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v6, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v38, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v44 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /* JADX WARN: Type inference failed for: r3v46 */
        /* JADX WARN: Type inference failed for: r3v47 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j;
            int i;
            Object objWithContext;
            ?? r11;
            ?? r12;
            ?? r13;
            Object objWithContext2;
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            JSONArray jSONArray;
            Object objWithContext3;
            HttpURLConnection httpURLConnection3;
            HttpURLConnection httpURLConnection4;
            Object objWithContext4;
            HttpURLConnection httpURLConnection5;
            ?? r3 = "注入配置返回空列表 重试以确认 retry=";
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r14 = 0;
            try {
                try {
                    try {
                        try {
                            switch (this.fgxivodr) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    try {
                                        URLConnection uRLConnectionOpenConnection = new URL(this.fpekqu + "/p/l").openConnection();
                                        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                        HttpURLConnection httpURLConnection6 = (HttpURLConnection) uRLConnectionOpenConnection;
                                        String str = this.ftrwp;
                                        httpURLConnection6.setRequestMethod("GET");
                                        httpURLConnection6.setConnectTimeout(acgpossk.ajdxikfuw);
                                        httpURLConnection6.setReadTimeout(acgpossk.ajdxikfuw);
                                        httpURLConnection6.setRequestProperty("X-K", str);
                                        httpURLConnection6.setRequestProperty("Content-Type", "application/json");
                                        String strAatfw = Xl.INSTANCE.aatfw();
                                        if (strAatfw.length() > 0) {
                                            try {
                                                httpURLConnection6.setRequestProperty("X-T", strAatfw);
                                            } catch (Exception e) {
                                                e = e;
                                                r3 = 0;
                                                j = C0205bx.ccuvjvbsoz;
                                                Hb.aatfw.afsjusblk(acgpossk.agdkcbl, "获取全局注入配置失败 retry=" + this.fpistwzdj + ": " + e.getMessage());
                                                i = this.fpistwzdj;
                                                if (i < 2) {
                                                    this.ffxhxfettt = r3;
                                                    this.fgxivodr = 6;
                                                    if (DelayKt.delay(((long) (i + 1)) * j, this) != coroutine_suspended) {
                                                        r12 = r3;
                                                        this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                                        r13 = r12;
                                                        if (r13 != 0) {
                                                            r13.disconnect();
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                } else {
                                                    MainCoroutineDispatcher main = Dispatchers.getMain();
                                                    adwzbugqk adwzbugqkVar = new adwzbugqk(this.fubqnfu, null);
                                                    this.ffxhxfettt = r3;
                                                    this.fgxivodr = 7;
                                                    objWithContext = BuildersKt.withContext(main, adwzbugqkVar, this);
                                                    if (objWithContext != coroutine_suspended) {
                                                        r11 = r3;
                                                        r13 = r11;
                                                        if (r13 != 0) {
                                                            r13.disconnect();
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                return coroutine_suspended;
                                            }
                                        }
                                        try {
                                            try {
                                                int responseCode = httpURLConnection6.getResponseCode();
                                                Hb hb = Hb.aatfw;
                                                j = C0205bx.ccuvjvbsoz;
                                                try {
                                                    hb.adwzbugqk(acgpossk.agdkcbl, "注入配置响应 code=" + responseCode + " retry=" + this.fpistwzdj);
                                                    if (responseCode == 200) {
                                                        InputStream inputStream = httpURLConnection6.getInputStream();
                                                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
                                                        try {
                                                            String text = TextStreamsKt.readText(bufferedReader);
                                                            CloseableKt.closeFinally(bufferedReader, null);
                                                            try {
                                                                jSONArray = new JSONArray(text);
                                                            } catch (Exception unused) {
                                                                jSONArray = new JSONArray();
                                                            }
                                                            Hb hb2 = Hb.aatfw;
                                                            hb2.adwzbugqk(acgpossk.agdkcbl, "注入配置拉取成功 count=" + jSONArray.length() + " responseLen=" + text.length());
                                                            if (jSONArray.length() > 0) {
                                                                Object obj2 = this.frw.configLock;
                                                                acgpossk acgposskVar = this.frw;
                                                                synchronized (obj2) {
                                                                    acgposskVar.bqyxran(jSONArray);
                                                                    Unit unit = Unit.INSTANCE;
                                                                }
                                                                this.frw.bcllp();
                                                                hb2.adwzbugqk(acgpossk.agdkcbl, "注入配置已标记初始化完成");
                                                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                                                aatfw aatfwVar = new aatfw(this.fubqnfu, null);
                                                                this.ffxhxfettt = httpURLConnection6;
                                                                this.fgxivodr = 1;
                                                                objWithContext4 = BuildersKt.withContext(main2, aatfwVar, this);
                                                                if (objWithContext4 != coroutine_suspended) {
                                                                    httpURLConnection5 = httpURLConnection6;
                                                                    r3 = httpURLConnection5;
                                                                    if (r3 != 0) {
                                                                        r3.disconnect();
                                                                    }
                                                                    return Unit.INSTANCE;
                                                                }
                                                            } else {
                                                                int i2 = this.fpistwzdj;
                                                                if (i2 < 2) {
                                                                    hb2.adwzbugqk(acgpossk.agdkcbl, "注入配置返回空列表 重试以确认 retry=" + i2);
                                                                    long j2 = ((long) (this.fpistwzdj + 1)) * C0205bx.ccuvjvbsoz;
                                                                    this.ffxhxfettt = httpURLConnection6;
                                                                    this.fgxivodr = 2;
                                                                    if (DelayKt.delay(j2, this) != coroutine_suspended) {
                                                                        httpURLConnection4 = httpURLConnection6;
                                                                        this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                        r3 = httpURLConnection4;
                                                                        if (r3 != 0) {
                                                                            r3.disconnect();
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                } else {
                                                                    hb2.adwzbugqk(acgpossk.agdkcbl, "注入配置重试后仍为空 确认无任务 标记初始化");
                                                                    Object obj3 = this.frw.configLock;
                                                                    acgpossk acgposskVar2 = this.frw;
                                                                    synchronized (obj3) {
                                                                        acgposskVar2.bqyxran(jSONArray);
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                    }
                                                                    this.frw.bcllp();
                                                                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                                                                    C0016abwuff c0016abwuff = new C0016abwuff(this.fubqnfu, null);
                                                                    this.ffxhxfettt = httpURLConnection6;
                                                                    this.fgxivodr = 3;
                                                                    objWithContext3 = BuildersKt.withContext(main3, c0016abwuff, this);
                                                                    if (objWithContext3 != coroutine_suspended) {
                                                                        httpURLConnection3 = httpURLConnection6;
                                                                        r3 = httpURLConnection3;
                                                                        if (r3 != 0) {
                                                                            r3.disconnect();
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        } catch (Throwable th) {
                                                            try {
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                CloseableKt.closeFinally(bufferedReader, th);
                                                                throw th2;
                                                            }
                                                        }
                                                    } else {
                                                        hb.afsjusblk(acgpossk.agdkcbl, "初始同步注入配置失败 code=" + responseCode + " retry=" + this.fpistwzdj);
                                                        int i3 = this.fpistwzdj;
                                                        if (i3 < 2) {
                                                            long j3 = ((long) (i3 + 1)) * C0205bx.ccuvjvbsoz;
                                                            this.ffxhxfettt = httpURLConnection6;
                                                            this.fgxivodr = 4;
                                                            if (DelayKt.delay(j3, this) != coroutine_suspended) {
                                                                httpURLConnection2 = httpURLConnection6;
                                                                this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                                                Unit unit4 = Unit.INSTANCE;
                                                                r3 = httpURLConnection2;
                                                                if (r3 != 0) {
                                                                    r3.disconnect();
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                                                            C0017acgpossk c0017acgpossk = new C0017acgpossk(this.fubqnfu, null);
                                                            this.ffxhxfettt = httpURLConnection6;
                                                            this.fgxivodr = 5;
                                                            objWithContext2 = BuildersKt.withContext(main4, c0017acgpossk, this);
                                                            if (objWithContext2 != coroutine_suspended) {
                                                                httpURLConnection = httpURLConnection6;
                                                                r3 = httpURLConnection;
                                                                if (r3 != 0) {
                                                                    r3.disconnect();
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    r3 = httpURLConnection6;
                                                    Hb.aatfw.afsjusblk(acgpossk.agdkcbl, "获取全局注入配置失败 retry=" + this.fpistwzdj + ": " + e.getMessage());
                                                    i = this.fpistwzdj;
                                                    if (i < 2) {
                                                        this.ffxhxfettt = r3;
                                                        this.fgxivodr = 6;
                                                        if (DelayKt.delay(((long) (i + 1)) * j, this) != coroutine_suspended) {
                                                            r12 = r3;
                                                            this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                                            r13 = r12;
                                                            if (r13 != 0) {
                                                                r13.disconnect();
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        MainCoroutineDispatcher main5 = Dispatchers.getMain();
                                                        adwzbugqk adwzbugqkVar2 = new adwzbugqk(this.fubqnfu, null);
                                                        this.ffxhxfettt = r3;
                                                        this.fgxivodr = 7;
                                                        objWithContext = BuildersKt.withContext(main5, adwzbugqkVar2, this);
                                                        if (objWithContext != coroutine_suspended) {
                                                            r11 = r3;
                                                            r13 = r11;
                                                            if (r13 != 0) {
                                                                r13.disconnect();
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r14 = httpURLConnection6;
                                                if (r14 != 0) {
                                                    r14.disconnect();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            j = C0205bx.ccuvjvbsoz;
                                        }
                                        break;
                                    } catch (Exception e4) {
                                        e = e4;
                                        j = C0205bx.ccuvjvbsoz;
                                        r3 = 0;
                                    }
                                    return coroutine_suspended;
                                case 1:
                                    HttpURLConnection httpURLConnection7 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    objWithContext4 = obj;
                                    j = C0205bx.ccuvjvbsoz;
                                    httpURLConnection5 = httpURLConnection7;
                                    r3 = httpURLConnection5;
                                    if (r3 != 0) {
                                        r3.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 2:
                                    HttpURLConnection httpURLConnection8 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    j = C0205bx.ccuvjvbsoz;
                                    httpURLConnection4 = httpURLConnection8;
                                    this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                    Unit unit5 = Unit.INSTANCE;
                                    r3 = httpURLConnection4;
                                    if (r3 != 0) {
                                        r3.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 3:
                                    HttpURLConnection httpURLConnection9 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    objWithContext3 = obj;
                                    j = C0205bx.ccuvjvbsoz;
                                    httpURLConnection3 = httpURLConnection9;
                                    r3 = httpURLConnection3;
                                    if (r3 != 0) {
                                        r3.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 4:
                                    HttpURLConnection httpURLConnection10 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    j = C0205bx.ccuvjvbsoz;
                                    httpURLConnection2 = httpURLConnection10;
                                    this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                    Unit unit6 = Unit.INSTANCE;
                                    r3 = httpURLConnection2;
                                    if (r3 != 0) {
                                        r3.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 5:
                                    HttpURLConnection httpURLConnection11 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    objWithContext2 = obj;
                                    j = C0205bx.ccuvjvbsoz;
                                    httpURLConnection = httpURLConnection11;
                                    r3 = httpURLConnection;
                                    if (r3 != 0) {
                                        r3.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 6:
                                    HttpURLConnection httpURLConnection12 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    r12 = httpURLConnection12;
                                    this.frw.ajquo(this.fpekqu, this.ftrwp, this.fubqnfu, this.fpistwzdj + 1);
                                    r13 = r12;
                                    if (r13 != 0) {
                                        r13.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                case 7:
                                    HttpURLConnection httpURLConnection13 = (HttpURLConnection) this.ffxhxfettt;
                                    ResultKt.throwOnFailure(obj);
                                    objWithContext = obj;
                                    r11 = httpURLConnection13;
                                    r13 = r11;
                                    if (r13 != 0) {
                                        r13.disconnect();
                                    }
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Exception e6) {
                        e = e6;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r14 = "注入配置返回空列表 重试以确认 retry=";
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.wave.zero.flow.inject.acgpossk$acgpossk, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.PayloadConfigCtrl$predownloadAllHtml$1", f = "PayloadConfigCtrl.kt", i = {0, 0}, l = {390}, m = "invokeSuspend", n = {"needDownload", "successCount"}, s = {"L$0", "I$0"})
    public static final class C0018acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object ffxhxfettt;
        Object fgxivodr;
        int fpekqu;
        int fpistwzdj;
        int frw;
        final /* synthetic */ Function1<Integer, Unit> fubqnfu;
        final /* synthetic */ String futhmnkn;
        final /* synthetic */ Function2<Integer, Integer, Unit> fxjvw;
        final /* synthetic */ String fxwdeqg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0018acgpossk(Function1<? super Integer, Unit> function1, String str, Function2<? super Integer, ? super Integer, Unit> function2, String str2, Continuation<? super C0018acgpossk> continuation) {
            super(2, continuation);
            this.fubqnfu = function1;
            this.futhmnkn = str;
            this.fxjvw = function2;
            this.fxwdeqg = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return acgpossk.this.new C0018acgpossk(this.fubqnfu, this.futhmnkn, this.fxjvw, this.fxwdeqg, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            Iterator it;
            int i2;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.frw;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                List list2 = CollectionsKt.toList(acgpossk.this.aqgh());
                acgpossk acgposskVar = acgpossk.this;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (!acgposskVar.awabjxeyau((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                i = 0;
                if (arrayList.isEmpty()) {
                    Function1<Integer, Unit> function1 = this.fubqnfu;
                    if (function1 != null) {
                        function1.invoke(Boxing.boxInt(0));
                    }
                    return Unit.INSTANCE;
                }
                it = arrayList.iterator();
                i2 = 0;
                list = arrayList;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.fpistwzdj;
                int i4 = this.fpekqu;
                it = (Iterator) this.fgxivodr;
                list = (List) this.ffxhxfettt;
                ResultKt.throwOnFailure(obj);
                i2 = i4;
            }
            while (it.hasNext()) {
                int i5 = i + 1;
                String str = (String) it.next();
                HttpURLConnection httpURLConnection = null;
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = new URL(this.futhmnkn + "/p/lh?pkg=" + URLEncoder.encode(str, "UTF-8")).openConnection();
                        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
                        String str2 = this.fxwdeqg;
                        httpURLConnection2.setRequestMethod("GET");
                        httpURLConnection2.setConnectTimeout(acgpossk.ajdxikfuw);
                        httpURLConnection2.setReadTimeout(acgpossk.ajdxikfuw);
                        httpURLConnection2.setRequestProperty("X-K", str2);
                        String strAatfw = Xl.INSTANCE.aatfw();
                        if (strAatfw.length() > 0) {
                            httpURLConnection2.setRequestProperty("X-T", strAatfw);
                        }
                        try {
                            if (httpURLConnection2.getResponseCode() == 200) {
                                InputStream inputStream = httpURLConnection2.getInputStream();
                                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
                                try {
                                    String text = TextStreamsKt.readText(bufferedReader);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    String strOptString = new JSONObject(text).optString("htmlContent", BuildConfig.FLAVOR);
                                    Intrinsics.checkNotNull(strOptString);
                                    if (strOptString.length() > 0) {
                                        acgpossk.this.bsocljmojg(str, strOptString);
                                        i2++;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            }
                            httpURLConnection2.disconnect();
                        } catch (Exception e) {
                            e = e;
                            httpURLConnection = httpURLConnection2;
                            Hb.aatfw.afsjusblk(acgpossk.agdkcbl, "预下载HTML失败 pkg=" + str + ": " + e.getMessage());
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                Function2<Integer, Integer, Unit> function2 = this.fxjvw;
                if (function2 != null) {
                    function2.invoke(Boxing.boxInt(i5), Boxing.boxInt(list.size()));
                }
                if (i < list.size() - 1) {
                    this.ffxhxfettt = list;
                    this.fgxivodr = it;
                    this.fpekqu = i2;
                    this.fpistwzdj = i5;
                    this.frw = 1;
                    if (DelayKt.delay(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                i = i5;
            }
            Function1<Integer, Unit> function3 = this.fubqnfu;
            if (function3 != null) {
                function3.invoke(Boxing.boxInt(i2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0018acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public acgpossk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final int i = 0;
        this.prefs = LazyKt.lazy(new Function0(this) { // from class: z.ki
            public final /* synthetic */ com.wave.zero.flow.inject.acgpossk fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return com.wave.zero.flow.inject.acgpossk.bidzel(this.fgxivodr);
                    case 1:
                        return com.wave.zero.flow.inject.acgpossk.ahdpsbxig(this.fgxivodr);
                    default:
                        return com.wave.zero.flow.inject.acgpossk.ay(this.fgxivodr);
                }
            }
        });
        final int i2 = 1;
        this.configFile = LazyKt.lazy(new Function0(this) { // from class: z.ki
            public final /* synthetic */ com.wave.zero.flow.inject.acgpossk fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return com.wave.zero.flow.inject.acgpossk.bidzel(this.fgxivodr);
                    case 1:
                        return com.wave.zero.flow.inject.acgpossk.ahdpsbxig(this.fgxivodr);
                    default:
                        return com.wave.zero.flow.inject.acgpossk.ay(this.fgxivodr);
                }
            }
        });
        final int i3 = 2;
        this.htmlDir = LazyKt.lazy(new Function0(this) { // from class: z.ki
            public final /* synthetic */ com.wave.zero.flow.inject.acgpossk fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return com.wave.zero.flow.inject.acgpossk.bidzel(this.fgxivodr);
                    case 1:
                        return com.wave.zero.flow.inject.acgpossk.ahdpsbxig(this.fgxivodr);
                    default:
                        return com.wave.zero.flow.inject.acgpossk.ay(this.fgxivodr);
                }
            }
        });
        this.configLock = new Object();
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File ahdpsbxig(acgpossk acgposskVar) {
        return new File(acgposskVar.context.getFilesDir(), "injection_configs.json");
    }

    public static /* synthetic */ void ajlywc(acgpossk acgposskVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        acgposskVar.ajdxikfuw(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ajtwyktop(acgpossk acgposskVar, String str, String str2, Function1 function1, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        acgposskVar.ajquo(str, str2, function1, i);
    }

    private final int aklt(JSONArray configs, String packageName) {
        int length = configs.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = configs.optJSONObject(i);
            if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("packageName") : null, packageName)) {
                return i;
            }
        }
        return -1;
    }

    private final File ap() {
        return (File) this.configFile.getValue();
    }

    private final File atann() {
        return (File) this.htmlDir.getValue();
    }

    private final SharedPreferences avhryddcoh() {
        Object value = this.prefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File ay(acgpossk acgposskVar) {
        File file = new File(acgposskVar.context.getFilesDir(), "injection_html");
        file.mkdirs();
        return file;
    }

    private final JSONArray ayvgesiiaw() {
        try {
            if (ap().exists()) {
                String text$default = FilesKt__FileReadWriteKt.readText$default(ap(), null, 1, null);
                if (!StringsKt.isBlank(text$default)) {
                    return new JSONArray(text$default);
                }
            }
            String string = avhryddcoh().getString(aitdjevuve, null);
            if (string != null) {
                bej(new JSONArray(string));
                avhryddcoh().edit().remove(aitdjevuve).apply();
                return ayvgesiiaw();
            }
        } catch (Exception unused) {
        }
        return new JSONArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bcllp() {
        avhryddcoh().edit().putBoolean(ahf, true).apply();
    }

    private final void bej(JSONArray configs) {
        JSONArray jSONArray = new JSONArray();
        int length = configs.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = configs.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("packageName", BuildConfig.FLAVOR);
                String strOptString2 = jSONObjectOptJSONObject.optString("htmlContent", BuildConfig.FLAVOR);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() > 0) {
                        bsocljmojg(strOptString, strOptString2);
                    }
                }
                jSONObjectOptJSONObject.remove("htmlContent");
                jSONArray.put(jSONObjectOptJSONObject);
            }
        }
        synchronized (this.configLock) {
            try {
                File fileAp = ap();
                String string = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                FilesKt__FileReadWriteKt.writeText$default(fileAp, string, null, 2, null);
            } catch (Exception unused) {
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bfg(acgpossk acgposskVar, String str, String str2, Function2 function2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        acgposskVar.bfbyn(str, str2, function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences bidzel(acgpossk acgposskVar) {
        return acgposskVar.context.getSharedPreferences(ahdpsbxig, 0);
    }

    public static /* synthetic */ void bjszptugg(acgpossk acgposskVar, String str, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        acgposskVar.bjbfx(str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bqyxran(JSONArray configs) {
        try {
            File fileAp = ap();
            String string = configs.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt__FileReadWriteKt.writeText$default(fileAp, string, null, 2, null);
        } catch (Exception unused) {
        }
    }

    public final void ahf(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            String strReplace = new Regex("[^a-zA-Z0-9._-]").replace(packageName, "_");
            File file = new File(atann(), strReplace + ".html");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public final void aitdjevuve(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (this.configLock) {
            try {
                try {
                    JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                    int iAklt = aklt(jSONArrayAyvgesiiaw, packageName);
                    if (iAklt >= 0) {
                        JSONObject jSONObject = jSONArrayAyvgesiiaw.getJSONObject(iAklt);
                        jSONObject.put(Nj.KEY_ENABLED, false);
                        jSONObject.put("updatedAt", System.currentTimeMillis());
                        bqyxran(jSONArrayAyvgesiiaw);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(agdkcbl, "禁用注入失败 pkg=" + packageName + ": " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ajdxikfuw(String packageName, String templateId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        synchronized (this.configLock) {
            try {
                try {
                    JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                    int iAklt = aklt(jSONArrayAyvgesiiaw, packageName);
                    if (iAklt >= 0) {
                        JSONObject jSONObject = jSONArrayAyvgesiiaw.getJSONObject(iAklt);
                        jSONObject.put(Nj.KEY_ENABLED, true);
                        jSONObject.put("templateId", templateId);
                        jSONObject.put("updatedAt", System.currentTimeMillis());
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("packageName", packageName);
                        jSONObject2.put(Nj.KEY_ENABLED, true);
                        jSONObject2.put("templateId", templateId);
                        jSONObject2.put("createdAt", System.currentTimeMillis());
                        jSONObject2.put("updatedAt", System.currentTimeMillis());
                        jSONArrayAyvgesiiaw.put(jSONObject2);
                    }
                    bqyxran(jSONArrayAyvgesiiaw);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(agdkcbl, "启用注入失败 pkg=" + packageName + ": " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ajquo(String serverHttpUrl, String deviceId, Function1<? super Boolean, Unit> onComplete, int retryCount) {
        Intrinsics.checkNotNullParameter(serverHttpUrl, "serverHttpUrl");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (ayfrdqeyh()) {
            Hb.aatfw.adwzbugqk(agdkcbl, "注入配置已初始化 跳过拉取");
            if (onComplete != null) {
                onComplete.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (serverHttpUrl.length() != 0 && deviceId.length() != 0) {
            Hb.aatfw.adwzbugqk(agdkcbl, "开始从服务器拉取注入配置... retry=" + retryCount);
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new abwuff(serverHttpUrl, retryCount, this, deviceId, onComplete, null), 3, null);
            return;
        }
        Hb.aatfw.afsjusblk(agdkcbl, "注入配置拉取参数不完整 url=" + (serverHttpUrl.length() == 0) + " deviceId=" + (deviceId.length() == 0));
        if (onComplete != null) {
            onComplete.invoke(Boolean.FALSE);
        }
    }

    public final Set<String> anhzavru() {
        LinkedHashSet linkedHashSet;
        synchronized (this.configLock) {
            linkedHashSet = new LinkedHashSet();
            try {
                JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                int length = jSONArrayAyvgesiiaw.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayAyvgesiiaw.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("packageName", BuildConfig.FLAVOR);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            linkedHashSet.add(strOptString);
                        } else {
                            continue;
                        }
                    }
                }
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(agdkcbl, "读取本地注入配置失败: " + e.getMessage());
            }
        }
        return linkedHashSet;
    }

    public final List<Pair<String, String>> apnge() {
        ArrayList arrayList;
        synchronized (this.configLock) {
            arrayList = new ArrayList();
            try {
                JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                int length = jSONArrayAyvgesiiaw.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayAyvgesiiaw.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("packageName", BuildConfig.FLAVOR);
                        String strOptString2 = jSONObjectOptJSONObject.optString("templateId", BuildConfig.FLAVOR);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0 && jSONObjectOptJSONObject.optBoolean(Nj.KEY_ENABLED, true)) {
                            arrayList.add(new Pair(strOptString, strOptString2));
                        }
                    }
                }
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(agdkcbl, "读取本地注入配置失败: " + e.getMessage());
            }
        }
        return arrayList;
    }

    public final Set<String> aqgh() {
        LinkedHashSet linkedHashSet;
        synchronized (this.configLock) {
            linkedHashSet = new LinkedHashSet();
            try {
                JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                int length = jSONArrayAyvgesiiaw.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayAyvgesiiaw.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("packageName", BuildConfig.FLAVOR);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0 && jSONObjectOptJSONObject.optBoolean(Nj.KEY_ENABLED, true)) {
                            linkedHashSet.add(strOptString);
                        }
                    }
                }
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(agdkcbl, "读取本地注入配置失败: " + e.getMessage());
            }
        }
        return linkedHashSet;
    }

    public final boolean awabjxeyau(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            String strReplace = new Regex("[^a-zA-Z0-9._-]").replace(packageName, "_");
            File file = new File(atann(), strReplace + ".html");
            return file.exists() && file.length() > 0;
        } catch (Exception unused) {
        }
    }

    public final boolean ayfrdqeyh() {
        return avhryddcoh().getBoolean(ahf, false);
    }

    public final String bbsaicu(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            String strReplace = new Regex("[^a-zA-Z0-9._-]").replace(packageName, "_");
            File file = new File(atann(), strReplace + ".html");
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return FilesKt__FileReadWriteKt.readText$default(file, null, 1, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void bd() {
        bcllp();
    }

    public final void bfbyn(String serverHttpUrl, String deviceId, Function2<? super Integer, ? super Integer, Unit> onProgress, Function1<? super Integer, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(serverHttpUrl, "serverHttpUrl");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (serverHttpUrl.length() != 0 && deviceId.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C0018acgpossk(onComplete, serverHttpUrl, onProgress, deviceId, null), 3, null);
        } else if (onComplete != null) {
            onComplete.invoke(0);
        }
    }

    public final void bjbfx(String packageName, boolean keepHtml) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (this.configLock) {
            try {
                try {
                    JSONArray jSONArrayAyvgesiiaw = ayvgesiiaw();
                    int iAklt = aklt(jSONArrayAyvgesiiaw, packageName);
                    if (iAklt >= 0) {
                        JSONArray jSONArray = new JSONArray();
                        int length = jSONArrayAyvgesiiaw.length();
                        for (int i = 0; i < length; i++) {
                            if (i != iAklt) {
                                jSONArray.put(jSONArrayAyvgesiiaw.getJSONObject(i));
                            }
                        }
                        bqyxran(jSONArray);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(agdkcbl, "删除注入配置失败 pkg=" + packageName + ": " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (keepHtml) {
            return;
        }
        ahf(packageName);
    }

    public final void bolzggiu() {
        avhryddcoh().edit().putBoolean(ahf, false).apply();
    }

    public final void bsocljmojg(String packageName, String html) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(html, "html");
        try {
            String strReplace = new Regex("[^a-zA-Z0-9._-]").replace(packageName, "_");
            FilesKt__FileReadWriteKt.writeText$default(new File(atann(), strReplace + ".html"), html, null, 2, null);
        } catch (Exception e) {
            Hb.aatfw.afsjusblk(agdkcbl, rdhgeljl.afiwz("保存注入HTML文件失败 pkg=", packageName, ": ", e.getMessage()));
        }
    }
}
