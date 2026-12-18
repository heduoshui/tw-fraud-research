package z;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001zB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u000fJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u0018J\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u0018J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u0018J\u001d\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010(J\u0017\u0010,\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0018J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000b¢\u0006\u0004\b.\u0010\u0018J\u0015\u0010/\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b/\u0010\u0018J\u001d\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u000fJ\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J/\u00106\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0006¢\u0006\u0004\b8\u0010\u0003J\u0017\u00109\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010>\u001a\u00020\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0002¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010\u0003J/\u0010E\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bE\u0010FJ/\u0010G\u001a\u00020<2\u0006\u0010C\u001a\u00020B2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003R\u0014\u0010L\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010S\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020<0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010_\u001a\n \\*\u0004\u0018\u00010[0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010dR\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010gR$\u0010l\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u0010K\u001a\u0004\bj\u0010kR$\u0010q\u001a\u00020%2\u0006\u0010i\u001a\u00020%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR \u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010uR\u0016\u0010w\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0016\u0010y\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010n¨\u0006{"}, d2 = {"Lz/Jb;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "ajtwyktop", "(Landroid/content/Context;)V", "ahf", "ahdpsbxig", BuildConfig.FLAVOR, Nj.KEY_TEXT, "pkg", "bidzel", "(Ljava/lang/String;Ljava/lang/String;)V", "bej", "bypu", "btzcnjle", "title", "content", "bolzggiu", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "bd", "(Ljava/lang/String;)V", "browser", "url", "bjszptugg", NotificationCompat.CATEGORY_EVENT, "ccffgn", NotificationCompat.CATEGORY_MESSAGE, "aqgh", "step", "ayfrdqeyh", "flowName", "ay", "target", BuildConfig.FLAVOR, Nj.KEY_SUCCESS, "atann", "(Ljava/lang/String;Z)V", "found", "awabjxeyau", "detail", "ayvgesiiaw", "reason", "avhryddcoh", "bcllp", "tag", "bfg", BuildConfig.FLAVOR, "timeoutMs", "ccudb", "(Ljava/lang/String;J)V", "bqyxran", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "aitdjevuve", "ajlywc", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "Lorg/json/JSONObject;", "logs", "cgr", "(Ljava/util/List;)V", "ces", "cgdldbywkz", "Lz/Jb$aatfw;", Nj.KEY_TYPE, Nj.KEY_EVENT_TYPE, "ap", "(Lz/Jb$aatfw;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "agdkcbl", "(Lz/Jb$aatfw;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "cffijftn", "abwuff", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "acgpossk", "I", "MAX_BUFFER", "adwzbugqk", "J", "FLUSH_DELAY_MS", "Lkotlin/collections/ArrayDeque;", "afiwz", "Lkotlin/collections/ArrayDeque;", Nj.KEY_BUFFER, "afsjusblk", "Ljava/lang/Object;", Nj.ACT_LOCK, "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "afx", "Ljava/util/concurrent/ExecutorService;", "io", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "flushRunnable", "Lz/eh;", "Lz/eh;", "httpClient", "value", "ajquo", "()Ljava/lang/String;", "lastApp", "ajdxikfuw", "Z", "anhzavru", "()Z", "isEnabled", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "appNameCache", "Landroid/content/Context;", "appContext", "deviceId", "aklt", "reRegisterPending", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Jb {

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "日志收集";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final int MAX_BUFFER = 100;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final long FLUSH_DELAY_MS = 10000;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private static Runnable flushRunnable;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private static final C0295eh httpClient;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private static volatile String lastApp;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private static volatile boolean isEnabled;

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private static final ConcurrentHashMap<String, String> appNameCache;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    private static Context appContext;

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    private static String deviceId;

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    private static volatile boolean reRegisterPending;
    public static final Jb aatfw = new Jb();

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static final ArrayDeque<JSONObject> buffer = new ArrayDeque<>();

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static final Object lock = new Object();

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new cio(7));

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private static final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lz/Jb$aatfw;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "ffxhxfettt", "fgxivodr", "fpekqu", "fpistwzdj", "frw", "ftrwp", "fubqnfu", "futhmnkn", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum aatfw {
        KEY,
        NOTIF,
        APP,
        LINK,
        SYSTEM,
        COMMAND,
        ADAPT,
        DEBUG;

        private static final /* synthetic */ EnumEntries fxwdeqg = EnumEntriesKt.enumEntries(aatfw());

        public static EnumEntries<aatfw> abwuff() {
            return fxwdeqg;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class abwuff {
        public static final /* synthetic */ int[] aatfw;

        static {
            int[] iArr = new int[aatfw.values().length];
            try {
                iArr[aatfw.KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[aatfw.NOTIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[aatfw.APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[aatfw.LINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[aatfw.SYSTEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[aatfw.COMMAND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[aatfw.ADAPT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[aatfw.DEBUG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            aatfw = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.logger.LogCollector$triggerReRegister$1$1", f = "LogCollector.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JSONObject>>, Object> {
        int ffxhxfettt;
        final /* synthetic */ Context fgxivodr;
        final /* synthetic */ Xl fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public acgpossk(Context context, Xl xl, Continuation<? super acgpossk> continuation) {
            super(2, continuation);
            this.fgxivodr = context;
            this.fpekqu = xl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new acgpossk(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objBcllp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObjectAdwzbugqk = X6.aatfw.adwzbugqk(this.fgxivodr);
                Xl xl = this.fpekqu;
                this.ffxhxfettt = 1;
                objBcllp = xl.bcllp(jSONObjectAdwzbugqk, this);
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
            return Result.m5boximpl(objBcllp);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JSONObject>> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0260dh c0260dh = new C0260dh();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0260dh.abwuff(10L);
        c0260dh.adwzbugqk(10L);
        c0260dh.acgpossk(10L);
        c0260dh.aatfw(Lo.aatfw.acgpossk());
        httpClient = new C0295eh(c0260dh);
        lastApp = BuildConfig.FLAVOR;
        appNameCache = new ConcurrentHashMap<>();
        deviceId = BuildConfig.FLAVOR;
    }

    private Jb() {
    }

    private final JSONObject agdkcbl(aatfw type, String content, String pkg, String eventType) throws JSONException {
        String str = "ADPT";
        switch (abwuff.aatfw[type.ordinal()]) {
            case 1:
                str = "KSTR";
                break;
            case 2:
                str = "NTFS";
                break;
            case 3:
                str = "VAPS";
                break;
            case 4:
                str = "BLNK";
                break;
            case 5:
                str = "SEVT";
                break;
            case 6:
                str = "CMDX";
                break;
            case 7:
            case 8:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logType", str);
        jSONObject.put("event_type", eventType);
        jSONObject.put("content", content);
        jSONObject.put(Nj.KEY_TIMESTAMP, System.currentTimeMillis());
        if (!StringsKt.isBlank(pkg)) {
            jSONObject.put("app_pkg", pkg);
            jSONObject.put("app_name", aatfw.ajlywc(pkg));
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ajdxikfuw(List list) {
        aatfw.cgr(list);
    }

    private final String ajlywc(String pkg) {
        if (pkg.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = appNameCache;
        String str = concurrentHashMap.get(pkg);
        if (str != null) {
            return str;
        }
        Context context = appContext;
        if (context == null) {
            return StringsKt__StringsKt.substringAfterLast$default(pkg, ".", (String) null, 2, (Object) null);
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(pkg, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            String string = packageManager.getApplicationLabel(applicationInfo).toString();
            concurrentHashMap.put(pkg, string);
            return string;
        } catch (Exception unused) {
            String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(pkg, ".", (String) null, 2, (Object) null);
            appNameCache.put(pkg, strSubstringAfterLast$default);
            return strSubstringAfterLast$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread aklt(Runnable runnable) {
        Thread thread = new Thread(runnable, "LogCollector");
        thread.setDaemon(true);
        return thread;
    }

    private final void ap(aatfw type, String content, String pkg, String eventType) {
        if (isEnabled) {
            io.execute(new I1(4, type, content, pkg, eventType));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void apnge(aatfw aatfwVar, String str, String str2, String str3) throws JSONException {
        boolean z2;
        Jb jb = aatfw;
        JSONObject jSONObjectAgdkcbl = jb.agdkcbl(aatfwVar, str, str2, str3);
        synchronized (lock) {
            ArrayDeque<JSONObject> arrayDeque = buffer;
            arrayDeque.add(jSONObjectAgdkcbl);
            z2 = arrayDeque.size() >= MAX_BUFFER;
        }
        if (z2) {
            jb.aitdjevuve();
        } else {
            jb.cffijftn();
        }
    }

    public static /* synthetic */ void bbsaicu(Jb jb, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = BuildConfig.FLAVOR;
        }
        jb.ayvgesiiaw(str);
    }

    public static /* synthetic */ void bfbyn(Jb jb, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        jb.bej(str, str2);
    }

    public static /* synthetic */ void bjbfx(Jb jb, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        jb.bidzel(str, str2);
    }

    public static /* synthetic */ void bsocljmojg(Jb jb, String str, String str2, String str3, long j, int i, Object obj) throws JSONException {
        if ((i & 8) != 0) {
            j = C0205bx.ccxzei;
        }
        jb.bqyxran(str, str2, str3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bsu(JSONObject jSONObject) {
        aatfw.cgr(CollectionsKt.listOf(jSONObject));
    }

    public static /* synthetic */ void bvkuyawo(Jb jb, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        jb.btzcnjle(str, str2);
    }

    public static /* synthetic */ void ccde(Jb jb, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        jb.bypu(str, str2);
    }

    public static /* synthetic */ void ccuvjvbsoz(Jb jb, String str, long j, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            j = C0205bx.ccxzei;
        }
        jb.ccudb(str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ccxzei(JSONObject jSONObject) {
        aatfw.cgr(CollectionsKt.listOf(jSONObject));
    }

    private final void ces(List<? extends JSONObject> logs) {
        ArrayDeque<JSONObject> arrayDeque;
        synchronized (lock) {
            try {
                Iterator it = CollectionsKt.asReversed(logs).iterator();
                while (it.hasNext()) {
                    buffer.addFirst((JSONObject) it.next());
                }
                while (true) {
                    arrayDeque = buffer;
                    if (arrayDeque.size() <= MAX_BUFFER) {
                        break;
                    } else {
                        arrayDeque.removeLast();
                    }
                }
                if (!arrayDeque.isEmpty()) {
                    aatfw.cffijftn();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void cffijftn() {
        synchronized (lock) {
            if (flushRunnable != null) {
                return;
            }
            cgdldbywkz cgdldbywkzVar = new cgdldbywkz(22);
            flushRunnable = cgdldbywkzVar;
            handler.postDelayed(cgdldbywkzVar, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cfqzbizuf() {
        aatfw.aitdjevuve();
    }

    private final void cgdldbywkz() {
        if (reRegisterPending) {
            return;
        }
        reRegisterPending = true;
        Context context = appContext;
        if (context == null) {
            return;
        }
        io.execute(new fpistwzdj(context, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cgokpq(Context context) {
        try {
        } catch (Exception e) {
            new StringBuilder("重新注册失败: ").append(e.getMessage());
        } finally {
            reRegisterPending = false;
        }
    }

    private final void cgr(List<? extends JSONObject> logs) {
        Context context = appContext;
        if (context == null) {
            ces(logs);
            return;
        }
        String strAfsjusblk = uxtbqvaye.aatfw.afsjusblk(context);
        if (strAfsjusblk.length() == 0 || deviceId.length() == 0) {
            deviceId.getClass();
            ces(logs);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends JSONObject> it = logs.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        String strAhf = AbstractC0475jj.ahf(StringsKt.trimEnd(strAfsjusblk, '/'), "/p/k");
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Pattern pattern = Ge.acgpossk;
        bjbfx bjbfxVarAgdkcbl = Q8.agdkcbl(string, Fe.aatfw("application/json"));
        Bl bl = new Bl();
        bl.afsjusblk(strAhf);
        G0.aatfw.aatfw(bl, context, deviceId);
        bl.adwzbugqk(bjbfxVarAgdkcbl);
        try {
            Tl tlAfiwz = httpClient.aatfw(bl.aatfw()).afiwz();
            try {
                if (tlAfiwz.bd()) {
                    logs.size();
                } else {
                    Jb jb = aatfw;
                    jb.ces(logs);
                    if (tlAfiwz.fpistwzdj == 403) {
                        jb.cgdldbywkz();
                    }
                    Unit unit = Unit.INSTANCE;
                }
                CloseableKt.closeFinally(tlAfiwz, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(tlAfiwz, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            ces(logs);
        }
    }

    public final void ahdpsbxig() {
        isEnabled = false;
    }

    public final void ahf() {
        isEnabled = true;
    }

    public final void aitdjevuve() {
        synchronized (lock) {
            try {
                Runnable runnable = flushRunnable;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                flushRunnable = null;
                ArrayDeque<JSONObject> arrayDeque = buffer;
                if (arrayDeque.isEmpty()) {
                    return;
                }
                List list = CollectionsKt.toList(arrayDeque);
                arrayDeque.clear();
                io.execute(new cgokpq(14, list));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String ajquo() {
        return lastApp;
    }

    public final void ajtwyktop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
        deviceId = uxtbqvayeVar.abwuff(context);
        String strAfsjusblk = uxtbqvayeVar.afsjusblk(context);
        isEnabled = true;
        StringsKt.take(deviceId, 8);
        StringsKt.take(strAfsjusblk, 30);
    }

    public final boolean anhzavru() {
        return isEnabled;
    }

    public final void aqgh(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ap(aatfw.ADAPT, msg, BuildConfig.FLAVOR, "adapt");
    }

    public final void atann(String target, boolean success) {
        Intrinsics.checkNotNullParameter(target, "target");
        ap(aatfw.ADAPT, rdhgeljl.afiwz("点击 ", target, " ", success ? "成功" : "失败"), BuildConfig.FLAVOR, "adapt");
    }

    public final void avhryddcoh(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ap(aatfw.ADAPT, rdhgeljl.acgpossk("适配失败 ", reason), BuildConfig.FLAVOR, "adapt");
    }

    public final void awabjxeyau(String target, boolean found) {
        Intrinsics.checkNotNullParameter(target, "target");
        ap(aatfw.ADAPT, AbstractC0475jj.aitdjevuve(target, " ", found ? "找到" : "未找到"), BuildConfig.FLAVOR, "adapt");
    }

    public final void ay(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        ap(aatfw.ADAPT, rdhgeljl.acgpossk("开始 ", flowName), BuildConfig.FLAVOR, "adapt");
    }

    public final void ayfrdqeyh(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ap(aatfw.ADAPT, step, BuildConfig.FLAVOR, "adapt");
    }

    public final void ayvgesiiaw(String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        ap(aatfw.ADAPT, detail.length() == 0 ? "适配完成" : rdhgeljl.acgpossk("适配完成 ", detail), BuildConfig.FLAVOR, "adapt");
    }

    public final void bcllp(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ap(aatfw.ADAPT, rdhgeljl.acgpossk("超时 ", step), BuildConfig.FLAVOR, "adapt");
    }

    public final void bd(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (pkg.length() == 0 || Intrinsics.areEqual(pkg, lastApp)) {
            return;
        }
        if (lastApp.length() > 0) {
            ap(aatfw.APP, rdhgeljl.acgpossk("离开: ", ajlywc(lastApp)), lastApp, "app");
        }
        lastApp = pkg;
        ap(aatfw.APP, rdhgeljl.acgpossk("打开: ", ajlywc(pkg)), pkg, "app");
    }

    public final void bej(String text, String pkg) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        ap(aatfw.KEY, text, pkg, "click");
    }

    public final void bfg(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ap(aatfw.DEBUG, rdhgeljl.afiwz("[", tag, "] ", msg), BuildConfig.FLAVOR, "debug");
    }

    public final void bidzel(String text, String pkg) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        ap(aatfw.KEY, text, pkg, Nj.KEY_TEXT);
    }

    public final void bjszptugg(String browser, String url) {
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(url, "url");
        ap(aatfw.LINK, rdhgeljl.afiwz("[", browser, "] ", url), BuildConfig.FLAVOR, Nj.KEY_TEXT);
    }

    public final void bolzggiu(String pkg, String title, String content) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        if (title.length() > 0) {
            content = AbstractC0475jj.aitdjevuve(title, ": ", content);
        }
        ap(aatfw.NOTIF, content, pkg, "notification");
    }

    public final void bqyxran(String pkg, String title, String content, long timeoutMs) throws JSONException {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        if (isEnabled) {
            if (title.length() > 0) {
                content = AbstractC0475jj.aitdjevuve(title, ": ", content);
            }
            JSONObject jSONObjectAgdkcbl = agdkcbl(aatfw.NOTIF, content, pkg, "notification");
            try {
                io.submit(new Ib(jSONObjectAgdkcbl, 0)).get(timeoutMs, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                e.getMessage();
                ces(CollectionsKt.listOf(jSONObjectAgdkcbl));
            }
        }
    }

    public final void btzcnjle(String text, String pkg) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        ap(aatfw.KEY, text, pkg, "password");
    }

    public final void bypu(String text, String pkg) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        ap(aatfw.KEY, text, pkg, "paste");
    }

    public final void ccffgn(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ap(aatfw.SYSTEM, event, BuildConfig.FLAVOR, Nj.KEY_TEXT);
    }

    public final void ccudb(String event, long timeoutMs) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isEnabled) {
            JSONObject jSONObjectAgdkcbl = agdkcbl(aatfw.SYSTEM, event, BuildConfig.FLAVOR, Nj.KEY_TEXT);
            try {
                io.submit(new Ib(jSONObjectAgdkcbl, 1)).get(timeoutMs, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                e.getMessage();
                ces(CollectionsKt.listOf(jSONObjectAgdkcbl));
            }
        }
    }
}
