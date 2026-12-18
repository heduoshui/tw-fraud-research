package z;

import android.content.Context;
import android.content.SharedPreferences;
import com.wave.zero.flow.security.Ed25519Auth;
import java.io.IOException;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Q2\u00020\u0001:\u0001+B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ<\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\"H\u0082@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00106\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R)\u0010B\u001a\n <*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u0010'\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bC\u0010.R\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u0010.R\u0014\u0010H\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bG\u0010.R\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lz/Xl;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "serverUrl", "deviceId", BuildConfig.FLAVOR, "apnge", "(Ljava/lang/String;Ljava/lang/String;)V", "token", "bej", "(Ljava/lang/String;)V", "avhryddcoh", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "deviceInfo", "Lkotlin/Result;", "bcllp", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Nj.KEY_PATH, "body", "Lz/Cl;", "ap", "(Ljava/lang/String;Ljava/lang/String;)Lz/Cl;", "anhzavru", "(Ljava/lang/String;)Lz/Cl;", Nj.ACT_REQUEST, BuildConfig.FLAVOR, "maxRetries", BuildConfig.FLAVOR, "retryDelayMs", BuildConfig.FLAVOR, "allowReRegisterOn403", "aqgh", "(Lz/Cl;IJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bd", "()V", "ayvgesiiaw", "bfbyn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aatfw", "Landroid/content/Context;", "abwuff", "Ljava/lang/String;", "acgpossk", "adwzbugqk", "deviceToken", "afiwz", "lastRegisterDeviceInfo", "afsjusblk", "J", "tokenObtainedAt", "Ljava/util/Timer;", "afx", "Ljava/util/Timer;", "refreshTimer", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "agdkcbl", "Lkotlin/Lazy;", "awabjxeyau", "()Landroid/content/SharedPreferences;", "ay", "prefs", "ahdpsbxig", "KEY_DEVICE_TOKEN", "ahf", "KEY_LAST_REG_INFO", "aitdjevuve", "KEY_TOKEN_TIME", "Lz/eh;", "ajdxikfuw", "Lz/eh;", "client", "Lz/Ge;", "ajlywc", "Lz/Ge;", "jsonMediaType", "ajquo", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Xl {
    private static final String ajtwyktop = "RestEndpoint";
    private static final long aklt = 82800000;
    private static volatile Xl ap;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private volatile String serverUrl;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private volatile String deviceId;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private volatile String deviceToken;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private volatile String lastRegisterDeviceInfo;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private volatile long tokenObtainedAt;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private Timer refreshTimer;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private final String KEY_DEVICE_TOKEN;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private final String KEY_LAST_REG_INFO;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private final String KEY_TOKEN_TIME;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private final C0295eh client;

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private final Ge jsonMediaType;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile String anhzavru = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: z.Xl$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz/Xl$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lz/Xl;", "abwuff", "(Landroid/content/Context;)Lz/Xl;", BuildConfig.FLAVOR, "value", "currentToken", "Ljava/lang/String;", "aatfw", "()Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "TOKEN_REFRESH_INTERVAL_MS", "J", "instance", "Lz/Xl;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aatfw() {
            return Xl.anhzavru;
        }

        public final Xl abwuff(Context context) {
            Xl xl;
            Intrinsics.checkNotNullParameter(context, "context");
            Xl xl2 = Xl.ap;
            if (xl2 != null) {
                return xl2;
            }
            synchronized (this) {
                xl = Xl.ap;
                if (xl == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    xl = new Xl(applicationContext, null);
                    Xl.ap = xl;
                }
            }
            return xl;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/Xl$abwuff", "Ljava/util/TimerTask;", BuildConfig.FLAVOR, "run", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff extends TimerTask {
        public abwuff() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Hb.aatfw.adwzbugqk(Xl.ajtwyktop, "Token 即将过期，自动刷新");
            Xl.this.ayvgesiiaw();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint", f = "RestEndpoint.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {275, 285, 304}, m = "executeRequest-yxL6bBk", n = {"this", "lastException", "currentDelay", "reRegistered", "req", "maxRetries", "allowReRegisterOn403", "attempt", "this", "lastException", "currentDelay", "reRegistered", "req", "response", "maxRetries", "allowReRegisterOn403", "attempt", "this", "lastException", "currentDelay", "reRegistered", "req", "maxRetries", "allowReRegisterOn403"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "Z$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0"})
    public static final class acgpossk extends ContinuationImpl {
        Object ffxhxfettt;
        Object fgxivodr;
        Object fpekqu;
        Object fpistwzdj;
        Object frw;
        Object ftrwp;
        Object fubqnfu;
        int futhmnkn;
        int fxjvw;
        int fxwdeqg;
        boolean gb;
        /* synthetic */ Object gbvwwj;
        int gel;

        public acgpossk(Continuation<? super acgpossk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.gbvwwj = obj;
            this.gel |= IntCompanionObject.MIN_VALUE;
            Object objAqgh = Xl.this.aqgh(null, 0, 0L, false, this);
            return objAqgh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAqgh : Result.m5boximpl(objAqgh);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lz/Tl;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lz/Tl;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint$executeRequest$2$result$1", f = "RestEndpoint.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Tl>, Object> {
        int ffxhxfettt;
        final /* synthetic */ Ref.ObjectRef<Cl> fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public adwzbugqk(Ref.ObjectRef<Cl> objectRef, Continuation<? super adwzbugqk> continuation) {
            super(2, continuation);
            this.fpekqu = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Xl.this.new adwzbugqk(this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Xl.this.client.aatfw(this.fpekqu.element).afiwz();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Tl> continuation) {
            return ((adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint$refreshTokenNow$1$1", f = "RestEndpoint.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    public static final class afiwz extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afiwz(String str, Continuation<? super afiwz> continuation) {
            super(2, continuation);
            this.fpekqu = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Xl.this.new afiwz(this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objBcllp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Xl xl = Xl.this;
                JSONObject jSONObject = new JSONObject(this.fpekqu);
                this.ffxhxfettt = 1;
                objBcllp = xl.bcllp(jSONObject, this);
                if (objBcllp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objBcllp = ((Result) obj).getValue();
            }
            return Boxing.boxInt(Result.m13isSuccessimpl(objBcllp) ? Hb.aatfw.adwzbugqk(Xl.ajtwyktop, "Token 自动刷新成功") : Hb.aatfw.afsjusblk(Xl.ajtwyktop, "Token 自动刷新失败"));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((afiwz) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint", f = "RestEndpoint.kt", i = {}, l = {162}, m = "register-gIAlu-s", n = {}, s = {})
    public static final class afsjusblk extends ContinuationImpl {
        /* synthetic */ Object ffxhxfettt;
        int fpekqu;

        public afsjusblk(Continuation<? super afsjusblk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.ffxhxfettt = obj;
            this.fpekqu |= IntCompanionObject.MIN_VALUE;
            Object objBcllp = Xl.this.bcllp(null, this);
            return objBcllp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBcllp : Result.m5boximpl(objBcllp);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint$register$2", f = "RestEndpoint.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    public static final class afx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JSONObject>>, Object> {
        int ffxhxfettt;
        final /* synthetic */ JSONObject fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afx(JSONObject jSONObject, Continuation<? super afx> continuation) {
            super(2, continuation);
            this.fpekqu = jSONObject;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence abwuff(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Xl.this.new afx(this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM6constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (uzujomxnke.aatfw.aatfw(Xl.this.context)) {
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m5boximpl(Result.m6constructorimpl(ResultKt.createFailure(new IOException("device blocked"))));
                    }
                    Ed25519Auth ed25519Auth = Ed25519Auth.INSTANCE;
                    if (!ed25519Auth.isInitialized()) {
                        ed25519Auth.init(Xl.this.context);
                    }
                    byte[] bArrGenerateNonce = ed25519Auth.generateNonce();
                    byte[] bytes = Xl.this.deviceId.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    String strSign = ed25519Auth.sign(ArraysKt.plus(bytes, bArrGenerateNonce));
                    String strAjdxikfuw = ArraysKt.ajdxikfuw(bArrGenerateNonce, BuildConfig.FLAVOR, null, null, new oxc(2), 30);
                    String strAatfw = uxtbqvaye.aatfw.aatfw(Xl.this.context, "ownerUsername");
                    if (strAatfw == null) {
                        strAatfw = BuildConfig.FLAVOR;
                    }
                    JSONObject jSONObject = new JSONObject();
                    Xl xl = Xl.this;
                    JSONObject jSONObject2 = this.fpekqu;
                    jSONObject.put("di", xl.deviceId);
                    jSONObject.put("pk", ed25519Auth.getPublicKeyHex());
                    jSONObject.put("md", jSONObject2.optString("model", BuildConfig.FLAVOR));
                    jSONObject.put("br", jSONObject2.optString("brand", BuildConfig.FLAVOR));
                    jSONObject.put("mf", jSONObject2.optString("manufacturer", BuildConfig.FLAVOR));
                    jSONObject.put("an", jSONObject2.optString("android", jSONObject2.optString("osVersion", BuildConfig.FLAVOR)));
                    jSONObject.put("appName", jSONObject2.optString("appName", BuildConfig.FLAVOR));
                    jSONObject.put("cy", jSONObject2.optString("country", BuildConfig.FLAVOR));
                    jSONObject.put("cr", jSONObject2.optString("carrier", BuildConfig.FLAVOR));
                    jSONObject.put("ir", jSONObject2.optBoolean("is_rooted", false));
                    jSONObject.put("em", jSONObject2.optBoolean("isEmulator", false));
                    jSONObject.put("er", jSONObject2.optString("emulatorReason", BuildConfig.FLAVOR));
                    String strOptString = jSONObject2.optString("pkg", jSONObject2.optString("packageName", xl.context.getPackageName()));
                    jSONObject.put("pkg", strOptString);
                    jSONObject.put("packageName", strOptString);
                    jSONObject.put("nc", strAjdxikfuw);
                    jSONObject.put("sg", strSign);
                    if (strAatfw.length() > 0) {
                        jSONObject.put("ou", strAatfw);
                    }
                    Bl bl = new Bl();
                    bl.afsjusblk(Xl.this.serverUrl + "/n");
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    bl.adwzbugqk(Q8.agdkcbl(string, Xl.this.jsonMediaType));
                    Cl clAatfw = bl.aatfw();
                    try {
                        Xl.this.lastRegisterDeviceInfo = this.fpekqu.toString();
                        Xl.this.awabjxeyau().edit().putString(Xl.this.KEY_LAST_REG_INFO, Xl.this.lastRegisterDeviceInfo).apply();
                    } catch (Exception unused) {
                    }
                    Xl xl2 = Xl.this;
                    this.ffxhxfettt = 1;
                    objM6constructorimpl = Xl.atann(xl2, clAatfw, 1, 0L, false, this, 4, null);
                    if (objM6constructorimpl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objM6constructorimpl = ((Result) obj).getValue();
                }
                Xl xl3 = Xl.this;
                if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                    JSONObject jSONObject3 = (JSONObject) objM6constructorimpl;
                    String strOptString2 = jSONObject3.optString("tk", jSONObject3.optString("token", BuildConfig.FLAVOR));
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() > 0) {
                        xl3.bej(strOptString2);
                        Hb.aatfw.adwzbugqk(Xl.ajtwyktop, "注册成功 token已保存");
                    }
                }
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("注册异常: ", e.getMessage(), Hb.aatfw, Xl.ajtwyktop);
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(e));
            }
            return Result.m5boximpl(objM6constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JSONObject>> continuation) {
            return ((afx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/Xl$agdkcbl", "Ljava/util/TimerTask;", BuildConfig.FLAVOR, "run", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class agdkcbl extends TimerTask {
        public agdkcbl() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Hb.aatfw.adwzbugqk(Xl.ajtwyktop, "Token 即将过期，自动刷新");
            Xl.this.ayvgesiiaw();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.network.RestEndpoint", f = "RestEndpoint.kt", i = {0}, l = {253}, m = "tryReRegisterOnce", n = {"this"}, s = {"L$0"})
    public static final class ahdpsbxig extends ContinuationImpl {
        Object ffxhxfettt;
        /* synthetic */ Object fgxivodr;
        int fpistwzdj;

        public ahdpsbxig(Continuation<? super ahdpsbxig> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.fgxivodr = obj;
            this.fpistwzdj |= IntCompanionObject.MIN_VALUE;
            return Xl.this.bfbyn(this);
        }
    }

    public /* synthetic */ Xl(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static /* synthetic */ Object atann(Xl xl, Cl cl, int i, long j, boolean z2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = 1000;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        return xl.aqgh(cl, i3, j2, z2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences awabjxeyau() {
        return (SharedPreferences) this.prefs.getValue();
    }

    private static /* synthetic */ void ay() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences ayfrdqeyh(Xl xl) {
        return xl.context.getSharedPreferences("net_state", 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ayvgesiiaw() {
        String str = BuildConfig.FLAVOR;
        String str2 = this.lastRegisterDeviceInfo;
        if (str2.length() == 0) {
            try {
                String string = awabjxeyau().getString(this.KEY_LAST_REG_INFO, BuildConfig.FLAVOR);
                if (string != null) {
                    str = string;
                }
            } catch (Exception unused) {
            }
            str2 = str;
        }
        if (str2.length() == 0 || this.serverUrl.length() == 0 || this.deviceId.length() == 0) {
            Hb.aatfw.afsjusblk(ajtwyktop, "无法刷新 token：缺少设备信息或服务器配置");
        } else {
            new Thread(new RunnableC0474ji(25, this, str2)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bbsaicu(Xl xl, String str) {
        try {
            ((Number) BuildersKt__BuildersKt.runBlocking$default(null, xl.new afiwz(str, null), 1, null)).intValue();
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("Token 刷新异常: ", e.getMessage(), Hb.aatfw, ajtwyktop);
        }
    }

    private final void bd() {
        Timer timer = this.refreshTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer("token-refresh", true);
        timer2.schedule(new agdkcbl(), aklt);
        this.refreshTimer = timer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object bfbyn(Continuation<? super Boolean> continuation) {
        ahdpsbxig ahdpsbxigVar;
        Object objBcllp;
        Xl xl;
        String str = BuildConfig.FLAVOR;
        if (continuation instanceof ahdpsbxig) {
            ahdpsbxigVar = (ahdpsbxig) continuation;
            int i = ahdpsbxigVar.fpistwzdj;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                ahdpsbxigVar.fpistwzdj = i - IntCompanionObject.MIN_VALUE;
            } else {
                ahdpsbxigVar = new ahdpsbxig(continuation);
            }
        } else {
            ahdpsbxigVar = new ahdpsbxig(continuation);
        }
        Object obj = ahdpsbxigVar.fgxivodr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ahdpsbxigVar.fpistwzdj;
        boolean z2 = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = this.lastRegisterDeviceInfo;
                if (str2.length() == 0) {
                    try {
                        String string = awabjxeyau().getString(this.KEY_LAST_REG_INFO, BuildConfig.FLAVOR);
                        if (string != null) {
                            str = string;
                        }
                    } catch (Exception unused) {
                    }
                    str2 = str;
                }
                if (str2.length() == 0) {
                    return Boxing.boxBoolean(false);
                }
                JSONObject jSONObject = new JSONObject(str2);
                ahdpsbxigVar.ffxhxfettt = this;
                ahdpsbxigVar.fpistwzdj = 1;
                objBcllp = bcllp(jSONObject, ahdpsbxigVar);
                if (objBcllp == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xl = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xl = (Xl) ahdpsbxigVar.ffxhxfettt;
                ResultKt.throwOnFailure(obj);
                objBcllp = ((Result) obj).getValue();
            }
            if (Result.m13isSuccessimpl(objBcllp) && xl.deviceToken.length() > 0) {
                z2 = true;
            }
        } catch (Exception unused2) {
        }
        return Boxing.boxBoolean(z2);
    }

    public final Cl anhzavru(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Bl bl = new Bl();
        bl.afsjusblk(this.serverUrl + path);
        bl.acgpossk("GET", null);
        String value = this.deviceId;
        Intrinsics.checkNotNullParameter("X-K", Nj.KEY_NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        C0321f7 c0321f7 = bl.acgpossk;
        c0321f7.getClass();
        Intrinsics.checkNotNullParameter("X-K", Nj.KEY_NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        Yh.afx("X-K");
        Yh.agdkcbl(value, "X-K");
        c0321f7.abwuff("X-K", value);
        if (this.deviceToken.length() > 0) {
            bl.abwuff("X-T", this.deviceToken);
        }
        return bl.aatfw();
    }

    public final Cl ap(String path, String body) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(body, "body");
        Bl bl = new Bl();
        bl.afsjusblk(this.serverUrl + path);
        bl.adwzbugqk(Q8.agdkcbl(body, this.jsonMediaType));
        String value = this.deviceId;
        Intrinsics.checkNotNullParameter("X-K", Nj.KEY_NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        C0321f7 c0321f7 = bl.acgpossk;
        c0321f7.getClass();
        Intrinsics.checkNotNullParameter("X-K", Nj.KEY_NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        Yh.afx("X-K");
        Yh.agdkcbl(value, "X-K");
        c0321f7.abwuff("X-K", value);
        if (this.deviceToken.length() > 0) {
            bl.abwuff("X-T", this.deviceToken);
        }
        return bl.aatfw();
    }

    public final void apnge(String serverUrl, String deviceId) {
        String str = BuildConfig.FLAVOR;
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.serverUrl = StringsKt.trimEnd(serverUrl, '/');
        this.deviceId = deviceId;
        if (this.deviceToken.length() == 0) {
            try {
                String string = awabjxeyau().getString(this.KEY_DEVICE_TOKEN, BuildConfig.FLAVOR);
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    this.deviceToken = str;
                    anhzavru = str;
                    this.tokenObtainedAt = awabjxeyau().getLong(this.KEY_TOKEN_TIME, 0L);
                }
            } catch (Exception unused) {
            }
        }
        if (this.deviceToken.length() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.tokenObtainedAt;
            if (jCurrentTimeMillis >= aklt) {
                Hb.aatfw.adwzbugqk(ajtwyktop, "Token 已过期或即将过期，立即刷新");
                ayvgesiiaw();
                return;
            }
            long j = aklt - jCurrentTimeMillis;
            Timer timer = this.refreshTimer;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer("token-refresh", true);
            timer2.schedule(new abwuff(), j);
            this.refreshTimer = timer2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0290  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:126:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x012b  */
    /* JADX WARN: Code duplicated, block: B:51:0x016a  */
    /* JADX WARN: Code duplicated, block: B:52:0x016c A[Catch: all -> 0x0148, TRY_ENTER, TryCatch #6 {all -> 0x0148, blocks: (B:38:0x0139, B:40:0x013f, B:42:0x0143, B:46:0x014f, B:52:0x016c, B:54:0x0172, B:56:0x0176), top: B:130:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, z.Cl] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T] */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.Object, z.Xl] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object, kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [T, z.Cl] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v28, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v20, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [z.Xl] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.Object, z.Xl] */
    /* JADX WARN: Type inference failed for: r7v29, types: [z.Xl] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x02c9 -> B:110:0x02ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x02eb -> B:111:0x02e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object aqgh(z.Cl r21, int r22, long r23, boolean r25, kotlin.coroutines.Continuation<? super kotlin.Result<? extends org.json.JSONObject>> r26) {
        /*
            Method dump skipped, instruction units count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.Xl.aqgh(z.Cl, int, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: avhryddcoh, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bcllp(JSONObject jSONObject, Continuation<? super Result<? extends JSONObject>> continuation) {
        afsjusblk afsjusblkVar;
        if (continuation instanceof afsjusblk) {
            afsjusblkVar = (afsjusblk) continuation;
            int i = afsjusblkVar.fpekqu;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                afsjusblkVar.fpekqu = i - IntCompanionObject.MIN_VALUE;
            } else {
                afsjusblkVar = new afsjusblk(continuation);
            }
        } else {
            afsjusblkVar = new afsjusblk(continuation);
        }
        Object objWithContext = afsjusblkVar.ffxhxfettt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = afsjusblkVar.fpekqu;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            afx afxVar = new afx(jSONObject, null);
            afsjusblkVar.fpekqu = 1;
            objWithContext = BuildersKt.withContext(io2, afxVar, afsjusblkVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final void bej(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.deviceToken = token;
        anhzavru = token;
        this.tokenObtainedAt = System.currentTimeMillis();
        try {
            awabjxeyau().edit().putString(this.KEY_DEVICE_TOKEN, token).putLong(this.KEY_TOKEN_TIME, this.tokenObtainedAt).apply();
        } catch (Exception unused) {
        }
        bd();
    }

    private Xl(Context context) {
        this.context = context;
        String str = BuildConfig.FLAVOR;
        this.serverUrl = BuildConfig.FLAVOR;
        this.deviceId = BuildConfig.FLAVOR;
        this.deviceToken = BuildConfig.FLAVOR;
        this.lastRegisterDeviceInfo = BuildConfig.FLAVOR;
        this.prefs = LazyKt.lazy(new ugqgpsh(6, this));
        this.KEY_DEVICE_TOKEN = "device_token";
        this.KEY_LAST_REG_INFO = "last_reg_device_info";
        this.KEY_TOKEN_TIME = "token_obtained_at";
        C0260dh c0260dh = new C0260dh();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0260dh.abwuff(10L);
        c0260dh.acgpossk(30L);
        c0260dh.adwzbugqk(30L);
        c0260dh.afsjusblk = true;
        c0260dh.aatfw(Lo.aatfw.acgpossk());
        this.client = new C0295eh(c0260dh);
        Pattern pattern = Ge.acgpossk;
        this.jsonMediaType = Fe.aatfw("application/json; charset=utf-8");
        try {
            String string = awabjxeyau().getString("device_token", BuildConfig.FLAVOR);
            this.deviceToken = string == null ? BuildConfig.FLAVOR : string;
            String string2 = awabjxeyau().getString("last_reg_device_info", BuildConfig.FLAVOR);
            if (string2 != null) {
                str = string2;
            }
            this.lastRegisterDeviceInfo = str;
            this.tokenObtainedAt = awabjxeyau().getLong("token_obtained_at", 0L);
            if (this.deviceToken.length() > 0) {
                anhzavru = this.deviceToken;
            }
        } catch (Exception unused) {
        }
    }
}
