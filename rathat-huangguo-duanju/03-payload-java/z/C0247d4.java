package z;

import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 p2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0017J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u0017J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0017J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0017J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0017J\u001f\u0010'\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\t2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\t2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\t2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00100J\u001f\u00105\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\r2\u0006\u00104\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u00106J)\u0010<\u001a\u00020;2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\b\b\u0002\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=J/\u0010B\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>2\u0006\u00108\u001a\u00020\r2\u0006\u0010@\u001a\u00020;2\u0006\u0010A\u001a\u000209H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0002¢\u0006\u0004\bD\u0010EJ/\u0010H\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002¢\u0006\u0004\bL\u00106J\u000f\u0010M\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010\u000bJ\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020>H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\rH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ!\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\r2\b\b\u0002\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\bY\u00106J!\u0010\\\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020Z2\b\b\u0002\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\b^\u0010*R\u001a\u0010c\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR \u0010g\u001a\b\u0012\u0004\u0012\u00020\r0d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010e\u001a\u0004\b_\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010kR\u0014\u0010o\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010n¨\u0006q"}, d2 = {"Lz/d4;", "Lz/Z3;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "abwuff", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "adwzbugqk", "()Z", "ccde", BuildConfig.FLAVOR, Nj.KEY_COMMAND, "Lorg/json/JSONObject;", "payload", "Lz/Wl;", "response", "acgpossk", "(Ljava/lang/String;Lorg/json/JSONObject;Lz/Wl;)V", "destroy", "bjbfx", "(Lorg/json/JSONObject;Lz/Wl;)V", "ayfrdqeyh", "avhryddcoh", "ay", "atann", "bcllp", "aqgh", "apnge", "ayvgesiiaw", "bd", "bej", "bfbyn", "awabjxeyau", "bbsaicu", Nj.KEY_PATH, "showHidden", "ccffgn", "(Ljava/lang/String;Z)Lorg/json/JSONObject;", "ccuvjvbsoz", "(Ljava/lang/String;)Lorg/json/JSONObject;", "bidzel", "(Ljava/lang/String;)Z", "oldPath", Nj.KEY_NEW_NAME, "ccxzei", "(Ljava/lang/String;Ljava/lang/String;)Z", "src", "dst", "bfg", "base64Data", "ces", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "rootPath", "keyword", BuildConfig.FLAVOR, "maxResults", "Lorg/json/JSONArray;", "cffijftn", "(Ljava/lang/String;Ljava/lang/String;I)Lorg/json/JSONArray;", "Ljava/io/File;", "dir", "out", "limit", "cgdldbywkz", "(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONArray;I)V", "cgokpq", "()Lorg/json/JSONObject;", "uploadUrl", "requestId", "cgr", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "downloadUrl", "targetPath", "bjszptugg", "bypu", "file", "ap", "(Ljava/io/File;)Lorg/json/JSONObject;", "fileName", "bvkuyawo", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "bytes", "btzcnjle", "(J)Ljava/lang/String;", NotificationCompat.CATEGORY_MESSAGE, "bolzggiu", BuildConfig.FLAVOR, "t", "bqyxran", "(Ljava/lang/Throwable;Ljava/lang/String;)Lorg/json/JSONObject;", "ccudb", "aatfw", "Ljava/lang/String;", "afiwz", "()Ljava/lang/String;", "moduleId", BuildConfig.FLAVOR, "Ljava/util/Set;", "()Ljava/util/Set;", "supportedCommands", "Landroid/content/Context;", "appContext", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormat", "afsjusblk", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C0247d4 implements Z3 {
    private static final String afx = "文件管理";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private Context appContext;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final String moduleId = "files";

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Set<String> supportedCommands = SetsKt.setOf((Object[]) new String[]{Nj.FILES, "FILE_LIST", "FILE_DOWNLOAD", "FILE_DOWNLOAD_HTTP", "FILE_DELETE", "FILE_RENAME", "FILE_CREATE_FOLDER", "FILE_COPY", "FILE_MOVE", "FILE_SEARCH", "FILE_STORAGE_INFO", "FILE_UPLOAD", "FILE_DOWNLOAD_FROM_SERVER", "FILE_OPEN"});

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    /* JADX INFO: renamed from: z.d4$abwuff */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdCopy$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ Wl ftrwp;
        final /* synthetic */ String fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public abwuff(String str, String str2, Wl wl, String str3, Continuation<? super abwuff> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = wl;
            this.fubqnfu = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            abwuff abwuffVar = C0247d4.this.new abwuff(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
            abwuffVar.fgxivodr = obj;
            return abwuffVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                objM6constructorimpl = Result.m6constructorimpl(Boxing.boxBoolean(c0247d4.bfg(str, str2)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.ftrwp;
            String str3 = this.fubqnfu;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                boolean zBooleanValue = ((Boolean) objM6constructorimpl).booleanValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", str3);
                jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
                Unit unit = Unit.INSTANCE;
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.ftrwp;
            C0247d4 c0247d5 = C0247d4.this;
            String str4 = this.fubqnfu;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str4);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$acgpossk */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdCreateFolder$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ Wl fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ C0247d4 ftrwp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public acgpossk(String str, Wl wl, String str2, C0247d4 c0247d4, Continuation<? super acgpossk> continuation) {
            super(2, continuation);
            this.fpekqu = str;
            this.fpistwzdj = wl;
            this.frw = str2;
            this.ftrwp = c0247d4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            acgpossk acgposskVar = new acgpossk(this.fpekqu, this.fpistwzdj, this.frw, this.ftrwp, continuation);
            acgposskVar.fgxivodr = obj;
            return acgposskVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.fpekqu;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(Boxing.boxBoolean(new File(str).mkdirs()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.fpistwzdj;
            String str2 = this.frw;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                boolean zBooleanValue = ((Boolean) objM6constructorimpl).booleanValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", str2);
                jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
                Unit unit = Unit.INSTANCE;
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.fpistwzdj;
            C0247d4 c0247d4 = this.ftrwp;
            String str3 = this.frw;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str3);
                wl2.adwzbugqk("file_response", c0247d4.bqyxran(thM9exceptionOrNullimpl, str3));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$adwzbugqk */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdDelete$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ Wl frw;
        final /* synthetic */ String ftrwp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public adwzbugqk(String str, Wl wl, String str2, Continuation<? super adwzbugqk> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = wl;
            this.ftrwp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            adwzbugqk adwzbugqkVar = C0247d4.this.new adwzbugqk(this.fpistwzdj, this.frw, this.ftrwp, continuation);
            adwzbugqkVar.fgxivodr = obj;
            return adwzbugqkVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                objM6constructorimpl = Result.m6constructorimpl(Boxing.boxBoolean(c0247d4.bidzel(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.frw;
            String str2 = this.ftrwp;
            String str3 = this.fpistwzdj;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                boolean zBooleanValue = ((Boolean) objM6constructorimpl).booleanValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", str2);
                jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
                jSONObject.put(Nj.KEY_PATH, str3);
                Unit unit = Unit.INSTANCE;
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.frw;
            C0247d4 c0247d5 = C0247d4.this;
            String str4 = this.ftrwp;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str4);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$afiwz */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdDownload$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afiwz extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fgxivodr;
        final /* synthetic */ Wl fpekqu;
        final /* synthetic */ C0247d4 fpistwzdj;
        final /* synthetic */ String frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afiwz(String str, Wl wl, C0247d4 c0247d4, String str2, Continuation<? super afiwz> continuation) {
            super(2, continuation);
            this.fgxivodr = str;
            this.fpekqu = wl;
            this.fpistwzdj = c0247d4;
            this.frw = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afiwz(this.fgxivodr, this.fpekqu, this.fpistwzdj, this.frw, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(this.fgxivodr);
                if (!file.exists()) {
                    Wl wl = this.fpekqu;
                    C0247d4 c0247d4 = this.fpistwzdj;
                    String str = this.frw;
                    Intrinsics.checkNotNull(str);
                    wl.adwzbugqk("file_response", c0247d4.bolzggiu("文件不存在", str));
                    return Unit.INSTANCE;
                }
                if (file.length() <= 5242880) {
                    C0247d4 c0247d5 = this.fpistwzdj;
                    String str2 = this.fgxivodr;
                    Intrinsics.checkNotNull(str2);
                    JSONObject jSONObjectCcuvjvbsoz = c0247d5.ccuvjvbsoz(str2);
                    jSONObjectCcuvjvbsoz.put("requestId", this.frw);
                    this.fpekqu.adwzbugqk("file_response", jSONObjectCcuvjvbsoz);
                    return Unit.INSTANCE;
                }
                Wl wl2 = this.fpekqu;
                C0247d4 c0247d6 = this.fpistwzdj;
                long j = 1024;
                String str3 = "文件过大(" + ((file.length() / j) / j) + "MB)，请使用HTTP下载";
                String str4 = this.frw;
                Intrinsics.checkNotNull(str4);
                wl2.adwzbugqk("file_response", c0247d6.bolzggiu(str3, str4));
                return Unit.INSTANCE;
            } catch (Exception e) {
                Wl wl3 = this.fpekqu;
                C0247d4 c0247d7 = this.fpistwzdj;
                String str5 = this.frw;
                Intrinsics.checkNotNull(str5);
                wl3.adwzbugqk("file_response", c0247d7.bqyxran(e, str5));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afiwz) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$afsjusblk */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdDownloadFromServer$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afsjusblk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ String ftrwp;
        final /* synthetic */ String fubqnfu;
        final /* synthetic */ Wl futhmnkn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afsjusblk(String str, String str2, String str3, String str4, Wl wl, Continuation<? super afsjusblk> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = str3;
            this.fubqnfu = str4;
            this.futhmnkn = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            afsjusblk afsjusblkVar = C0247d4.this.new afsjusblk(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, this.futhmnkn, continuation);
            afsjusblkVar.fgxivodr = obj;
            return afsjusblkVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str2);
                objM6constructorimpl = Result.m6constructorimpl(c0247d4.bjszptugg(str, str2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            String str3 = this.ftrwp;
            String str4 = this.fubqnfu;
            Wl wl = this.futhmnkn;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                JSONObject jSONObject = (JSONObject) objM6constructorimpl;
                jSONObject.put("requestId", str3);
                jSONObject.put(Nj.KEY_NAME, str4);
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.futhmnkn;
            C0247d4 c0247d5 = C0247d4.this;
            String str5 = this.ftrwp;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str5);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str5));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afsjusblk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$afx */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdDownloadHttp$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ Context fpekqu;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ String ftrwp;
        final /* synthetic */ Wl fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afx(Context context, String str, String str2, String str3, Wl wl, Continuation<? super afx> continuation) {
            super(2, continuation);
            this.fpekqu = context;
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = str3;
            this.fubqnfu = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0247d4.this.new afx(this.fpekqu, this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                C0247d4 c0247d4 = C0247d4.this;
                Context context = this.fpekqu;
                String str = this.fpistwzdj;
                Intrinsics.checkNotNull(str);
                String str2 = this.frw;
                String str3 = this.ftrwp;
                Intrinsics.checkNotNull(str3);
                this.fubqnfu.adwzbugqk("file_response", c0247d4.cgr(context, str, str2, str3));
            } catch (Exception e) {
                Wl wl = this.fubqnfu;
                C0247d4 c0247d5 = C0247d4.this;
                String str4 = this.ftrwp;
                Intrinsics.checkNotNull(str4);
                wl.adwzbugqk("file_response", c0247d5.bqyxran(e, str4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$agdkcbl */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdList$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class agdkcbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ boolean frw;
        final /* synthetic */ String ftrwp;
        final /* synthetic */ Wl fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public agdkcbl(String str, boolean z2, String str2, Wl wl, Continuation<? super agdkcbl> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = z2;
            this.ftrwp = str2;
            this.fubqnfu = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            agdkcbl agdkcblVar = C0247d4.this.new agdkcbl(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
            agdkcblVar.fgxivodr = obj;
            return agdkcblVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            boolean z2 = this.frw;
            String str2 = this.ftrwp;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                JSONObject jSONObjectCcffgn = c0247d4.ccffgn(str, z2);
                jSONObjectCcffgn.put("requestId", str2);
                objM6constructorimpl = Result.m6constructorimpl(jSONObjectCcffgn);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.fubqnfu;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                wl.adwzbugqk("file_response", (JSONObject) objM6constructorimpl);
            }
            Wl wl2 = this.fubqnfu;
            C0247d4 c0247d5 = C0247d4.this;
            String str3 = this.ftrwp;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str3);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str3));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((agdkcbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ahdpsbxig */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdMove$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ahdpsbxig extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ Wl ftrwp;
        final /* synthetic */ String fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ahdpsbxig(String str, String str2, Wl wl, String str3, Continuation<? super ahdpsbxig> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = wl;
            this.fubqnfu = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ahdpsbxig ahdpsbxigVar = C0247d4.this.new ahdpsbxig(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
            ahdpsbxigVar.fgxivodr = obj;
            return ahdpsbxigVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                if (!c0247d4.bfg(str, str2)) {
                    throw new Exception("复制失败");
                }
                objM6constructorimpl = Result.m6constructorimpl(Boxing.boxBoolean(c0247d4.bidzel(str)));
                Wl wl = this.ftrwp;
                String str3 = this.fubqnfu;
                if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                    boolean zBooleanValue = ((Boolean) objM6constructorimpl).booleanValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("requestId", str3);
                    jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
                    Unit unit = Unit.INSTANCE;
                    wl.adwzbugqk("file_response", jSONObject);
                }
                Wl wl2 = this.ftrwp;
                C0247d4 c0247d5 = C0247d4.this;
                String str4 = this.fubqnfu;
                Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
                if (thM9exceptionOrNullimpl != null) {
                    Intrinsics.checkNotNull(str4);
                    wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str4));
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ahdpsbxig) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ahf */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdOpen$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ahf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fgxivodr;
        final /* synthetic */ Wl fpekqu;
        final /* synthetic */ C0247d4 fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ Context ftrwp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ahf(String str, Wl wl, C0247d4 c0247d4, String str2, Context context, Continuation<? super ahf> continuation) {
            super(2, continuation);
            this.fgxivodr = str;
            this.fpekqu = wl;
            this.fpistwzdj = c0247d4;
            this.frw = str2;
            this.ftrwp = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ahf(this.fgxivodr, this.fpekqu, this.fpistwzdj, this.frw, this.ftrwp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(this.fgxivodr);
                if (!file.exists()) {
                    Wl wl = this.fpekqu;
                    C0247d4 c0247d4 = this.fpistwzdj;
                    String str = this.frw;
                    Intrinsics.checkNotNull(str);
                    wl.adwzbugqk("file_response", c0247d4.bolzggiu("文件不存在", str));
                    return Unit.INSTANCE;
                }
                Context context = this.ftrwp;
                Uri uriAbwuff = FileProvider.abwuff(context, context.getPackageName() + ".fileprovider", file);
                Intent intent = new Intent("android.intent.action.VIEW");
                C0247d4 c0247d5 = this.fpistwzdj;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                intent.setDataAndType(uriAbwuff, c0247d5.bvkuyawo(name));
                intent.addFlags(268435457);
                this.ftrwp.startActivity(intent);
                Wl wl2 = this.fpekqu;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", this.frw);
                jSONObject.put(Nj.KEY_SUCCESS, true);
                Unit unit = Unit.INSTANCE;
                wl2.adwzbugqk("file_response", jSONObject);
                return Unit.INSTANCE;
            } catch (Exception e) {
                Wl wl3 = this.fpekqu;
                C0247d4 c0247d6 = this.fpistwzdj;
                String str2 = this.frw;
                Intrinsics.checkNotNull(str2);
                wl3.adwzbugqk("file_response", c0247d6.bqyxran(e, str2));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ahf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$aitdjevuve */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdRename$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class aitdjevuve extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ Wl ftrwp;
        final /* synthetic */ String fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public aitdjevuve(String str, String str2, Wl wl, String str3, Continuation<? super aitdjevuve> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = wl;
            this.fubqnfu = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            aitdjevuve aitdjevuveVar = C0247d4.this.new aitdjevuve(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
            aitdjevuveVar.fgxivodr = obj;
            return aitdjevuveVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                objM6constructorimpl = Result.m6constructorimpl(Boxing.boxBoolean(c0247d4.ccxzei(str, str2)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.ftrwp;
            String str3 = this.fubqnfu;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                boolean zBooleanValue = ((Boolean) objM6constructorimpl).booleanValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", str3);
                jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
                Unit unit = Unit.INSTANCE;
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.ftrwp;
            C0247d4 c0247d5 = C0247d4.this;
            String str4 = this.fubqnfu;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str4);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((aitdjevuve) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ajdxikfuw */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdSearch$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajdxikfuw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ Wl ftrwp;
        final /* synthetic */ String fubqnfu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ajdxikfuw(String str, String str2, Wl wl, String str3, Continuation<? super ajdxikfuw> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = wl;
            this.fubqnfu = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ajdxikfuw ajdxikfuwVar = C0247d4.this.new ajdxikfuw(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, continuation);
            ajdxikfuwVar.fgxivodr = obj;
            return ajdxikfuwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                objM6constructorimpl = Result.m6constructorimpl(C0247d4.cfqzbizuf(c0247d4, str, str2, 0, 4, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.ftrwp;
            String str3 = this.fubqnfu;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                JSONArray jSONArray = (JSONArray) objM6constructorimpl;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestId", str3);
                jSONObject.put("files", jSONArray);
                jSONObject.put("count", jSONArray.length());
                Unit unit = Unit.INSTANCE;
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.ftrwp;
            C0247d4 c0247d5 = C0247d4.this;
            String str4 = this.fubqnfu;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str4);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajdxikfuw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ajlywc */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdStorageInfo$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajlywc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ Wl frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ajlywc(String str, Wl wl, Continuation<? super ajlywc> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ajlywc ajlywcVar = C0247d4.this.new ajlywc(this.fpistwzdj, this.frw, continuation);
            ajlywcVar.fgxivodr = obj;
            return ajlywcVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObjectCgokpq = c0247d4.cgokpq();
                jSONObjectCgokpq.put("requestId", str);
                objM6constructorimpl = Result.m6constructorimpl(jSONObjectCgokpq);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.frw;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                wl.adwzbugqk("file_response", (JSONObject) objM6constructorimpl);
            }
            Wl wl2 = this.frw;
            C0247d4 c0247d5 = C0247d4.this;
            String str2 = this.fpistwzdj;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str2);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajlywc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ajquo */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$cmdUpload$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajquo extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ String frw;
        final /* synthetic */ String ftrwp;
        final /* synthetic */ String fubqnfu;
        final /* synthetic */ Wl futhmnkn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ajquo(String str, String str2, String str3, String str4, Wl wl, Continuation<? super ajquo> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = str2;
            this.ftrwp = str3;
            this.fubqnfu = str4;
            this.futhmnkn = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ajquo ajquoVar = C0247d4.this.new ajquo(this.fpistwzdj, this.frw, this.ftrwp, this.fubqnfu, this.futhmnkn, continuation);
            ajquoVar.fgxivodr = obj;
            return ajquoVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            String str2 = this.frw;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                objM6constructorimpl = Result.m6constructorimpl(c0247d4.ces(str, str2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            String str3 = this.ftrwp;
            String str4 = this.fubqnfu;
            Wl wl = this.futhmnkn;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                JSONObject jSONObject = (JSONObject) objM6constructorimpl;
                jSONObject.put("requestId", str3);
                jSONObject.put(Nj.KEY_NAME, str4);
                wl.adwzbugqk("file_response", jSONObject);
            }
            Wl wl2 = this.futhmnkn;
            C0247d4 c0247d5 = C0247d4.this;
            String str5 = this.ftrwp;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                Intrinsics.checkNotNull(str5);
                wl2.adwzbugqk("file_response", c0247d5.bqyxran(thM9exceptionOrNullimpl, str5));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajquo) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ajtwyktop */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$dispatchFasonStyle$1", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajtwyktop extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ Wl frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ajtwyktop(String str, Wl wl, Continuation<? super ajtwyktop> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ajtwyktop ajtwyktopVar = C0247d4.this.new ajtwyktop(this.fpistwzdj, this.frw, continuation);
            ajtwyktopVar.fgxivodr = obj;
            return ajtwyktopVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                objM6constructorimpl = Result.m6constructorimpl(c0247d4.ccffgn(str, false));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.frw;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                wl.adwzbugqk(Nj.FILES, (JSONObject) objM6constructorimpl);
            }
            Wl wl2 = this.frw;
            C0247d4 c0247d5 = C0247d4.this;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                rdhgeljl.awabjxeyau("列出文件失败: ", thM9exceptionOrNullimpl.getMessage(), Hb.aatfw, C0247d4.afx);
                wl2.adwzbugqk(Nj.FILES, C0247d4.bsu(c0247d5, thM9exceptionOrNullimpl, null, 2, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajtwyktop) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$aklt */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$dispatchFasonStyle$2", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class aklt extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        private /* synthetic */ Object fgxivodr;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ Wl frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public aklt(String str, Wl wl, Continuation<? super aklt> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            aklt akltVar = C0247d4.this.new aklt(this.fpistwzdj, this.frw, continuation);
            akltVar.fgxivodr = obj;
            return akltVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM6constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpistwzdj;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(str);
                objM6constructorimpl = Result.m6constructorimpl(c0247d4.ccuvjvbsoz(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
            }
            Wl wl = this.frw;
            if (Result.m13isSuccessimpl(objM6constructorimpl)) {
                wl.adwzbugqk(Nj.FILES, (JSONObject) objM6constructorimpl);
            }
            Wl wl2 = this.frw;
            C0247d4 c0247d5 = C0247d4.this;
            Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objM6constructorimpl);
            if (thM9exceptionOrNullimpl != null) {
                rdhgeljl.awabjxeyau("文件下载失败: ", thM9exceptionOrNullimpl.getMessage(), Hb.aatfw, C0247d4.afx);
                wl2.adwzbugqk(Nj.FILES, C0247d4.bsu(c0247d5, thM9exceptionOrNullimpl, null, 2, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((aklt) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$anhzavru */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$dispatchFasonStyle$3", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class anhzavru extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ Wl fpistwzdj;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public anhzavru(String str, Wl wl, Continuation<? super anhzavru> continuation) {
            super(2, continuation);
            this.fpekqu = str;
            this.fpistwzdj = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0247d4.this.new anhzavru(this.fpekqu, this.fpistwzdj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpekqu;
            Intrinsics.checkNotNull(str);
            boolean zBidzel = c0247d4.bidzel(str);
            if (!zBidzel) {
                Hb.aatfw.afsjusblk(C0247d4.afx, "文件删除失败");
            }
            Wl wl = this.fpistwzdj;
            JSONObject jSONObject = new JSONObject();
            String str2 = this.fpekqu;
            jSONObject.put(Nj.KEY_TYPE, "modify_result");
            jSONObject.put(Nj.KEY_ACTION, Nj.ACT_DELETE);
            jSONObject.put(Nj.KEY_PATH, str2);
            jSONObject.put(Nj.KEY_SUCCESS, zBidzel);
            Unit unit = Unit.INSTANCE;
            wl.adwzbugqk(Nj.FILES, jSONObject);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((anhzavru) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$ap */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.files.FileModule$dispatchFasonStyle$4", f = "FileModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ap extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ Wl frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ap(String str, String str2, Wl wl, Continuation<? super ap> continuation) {
            super(2, continuation);
            this.fpekqu = str;
            this.fpistwzdj = str2;
            this.frw = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0247d4.this.new ap(this.fpekqu, this.fpistwzdj, this.frw, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0247d4 c0247d4 = C0247d4.this;
            String str = this.fpekqu;
            Intrinsics.checkNotNull(str);
            String str2 = this.fpistwzdj;
            Intrinsics.checkNotNull(str2);
            boolean zCcxzei = c0247d4.ccxzei(str, str2);
            if (!zCcxzei) {
                Hb.aatfw.afsjusblk(C0247d4.afx, "重命名失败");
            }
            Wl wl = this.frw;
            JSONObject jSONObject = new JSONObject();
            String str3 = this.fpekqu;
            jSONObject.put(Nj.KEY_TYPE, "modify_result");
            jSONObject.put(Nj.KEY_ACTION, Nj.ACT_RENAME);
            jSONObject.put(Nj.KEY_PATH, str3);
            jSONObject.put(Nj.KEY_SUCCESS, zCcxzei);
            Unit unit = Unit.INSTANCE;
            wl.adwzbugqk(Nj.FILES, jSONObject);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ap) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.d4$apnge */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class apnge<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(!((File) t).isDirectory()), Boolean.valueOf(!((File) t2).isDirectory()));
        }
    }

    /* JADX INFO: renamed from: z.d4$aqgh */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class aqgh<T> implements Comparator {
        final /* synthetic */ Comparator aatfw;

        public aqgh(Comparator comparator) {
            this.aatfw = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.aatfw.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            String name = ((File) t).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = name.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String name2 = ((File) t2).getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            String lowerCase2 = name2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return ComparisonsKt.compareValues(lowerCase, lowerCase2);
        }
    }

    private final JSONObject ap(File file) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_NAME, file.getName());
        jSONObject.put(Nj.KEY_PATH, file.getAbsolutePath());
        jSONObject.put("isDirectory", file.isDirectory());
        jSONObject.put("isFile", file.isFile());
        jSONObject.put(Nj.KEY_SIZE, file.isFile() ? file.length() : 0L);
        jSONObject.put("sizeFormatted", btzcnjle(file.isFile() ? file.length() : 0L));
        jSONObject.put("lastModified", file.lastModified());
        jSONObject.put("lastModifiedFormatted", this.dateFormat.format(new Date(file.lastModified())));
        jSONObject.put("isHidden", file.isHidden());
        jSONObject.put("canRead", file.canRead());
        jSONObject.put("canWrite", file.canWrite());
        if (file.isFile()) {
            jSONObject.put("extension", FilesKt.getExtension(file));
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            jSONObject.put("mimeType", bvkuyawo(name));
        }
        if (file.isDirectory()) {
            int length = 0;
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    length = fileArrListFiles.length;
                }
            } catch (Exception unused) {
            }
            jSONObject.put("childCount", length);
        }
        return jSONObject;
    }

    private final void apnge(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString("sourcePath", BuildConfig.FLAVOR);
        String strOptString2 = payload.optString("destPath", BuildConfig.FLAVOR);
        String strOptString3 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new abwuff(strOptString, strOptString2, response, strOptString3, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", ccudb(strOptString3));
        }
    }

    private final void aqgh(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        String strOptString2 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new acgpossk(strOptString, response, strOptString2, this, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString2);
            response.adwzbugqk("file_response", ccudb(strOptString2));
        }
    }

    private final void atann(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        String strOptString2 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new adwzbugqk(strOptString, response, strOptString2, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString2);
            response.adwzbugqk("file_response", ccudb(strOptString2));
        }
    }

    private final void avhryddcoh(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new afiwz(payload.optString(Nj.KEY_PATH, BuildConfig.FLAVOR), response, this, payload.optString("requestId", BuildConfig.FLAVOR), null), 3, null);
    }

    private final void awabjxeyau(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = payload;
        }
        String strOptString = jSONObjectOptJSONObject.optString("targetPath", BuildConfig.FLAVOR);
        String strOptString2 = jSONObjectOptJSONObject.optString("fileName", BuildConfig.FLAVOR);
        String strOptString3 = jSONObjectOptJSONObject.optString("requestId", BuildConfig.FLAVOR);
        Context context = this.appContext;
        if (!bypu()) {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", ccudb(strOptString3));
            return;
        }
        if (context == null) {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", bolzggiu("服务未初始化", strOptString3));
            return;
        }
        uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
        String strAfsjusblk = uxtbqvayeVar.afsjusblk(context);
        if (strAfsjusblk.length() == 0) {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", bolzggiu("服务器地址未配置", strOptString3));
            return;
        }
        String strAbwuff = uxtbqvayeVar.abwuff(context);
        String strAatfw = Xl.INSTANCE.aatfw();
        StringBuilder sb = new StringBuilder();
        sb.append(StringsKt.trimEnd(strAfsjusblk, '/'));
        sb.append("/f/d?requestId=");
        sb.append(URLEncoder.encode(strOptString3, "UTF-8"));
        sb.append("&d=");
        sb.append(URLEncoder.encode(strAbwuff, "UTF-8"));
        if (strAatfw.length() > 0) {
            sb.append("&t=");
            sb.append(URLEncoder.encode(strAatfw, "UTF-8"));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new afsjusblk(string, strOptString, strOptString3, strOptString2, response, null), 3, null);
    }

    private final void ay(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = payload;
        }
        String strOptString = jSONObjectOptJSONObject.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        String strOptString2 = jSONObjectOptJSONObject.optString("requestId", BuildConfig.FLAVOR);
        Context context = this.appContext;
        if (context == null) {
            Intrinsics.checkNotNull(strOptString2);
            response.adwzbugqk("file_response", bolzggiu("服务未初始化", strOptString2));
            return;
        }
        String strAfsjusblk = uxtbqvaye.aatfw.afsjusblk(context);
        if (strAfsjusblk.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new afx(context, strOptString, AbstractC0475jj.ahf(StringsKt.trimEnd(strAfsjusblk, '/'), "/f/u"), strOptString2, response, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString2);
            response.adwzbugqk("file_response", bolzggiu("服务器地址未配置", strOptString2));
        }
    }

    private final void ayfrdqeyh(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString(Nj.KEY_PATH, "/sdcard");
        boolean zOptBoolean = payload.optBoolean("showHidden", false);
        String strOptString2 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new agdkcbl(strOptString, zOptBoolean, strOptString2, response, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString2);
            response.adwzbugqk("file_response", ccudb(strOptString2));
        }
    }

    private final void ayvgesiiaw(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString("sourcePath", BuildConfig.FLAVOR);
        String strOptString2 = payload.optString("destPath", BuildConfig.FLAVOR);
        String strOptString3 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ahdpsbxig(strOptString, strOptString2, response, strOptString3, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", ccudb(strOptString3));
        }
    }

    private final void bbsaicu(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = payload;
        }
        String strOptString = jSONObjectOptJSONObject.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        String strOptString2 = jSONObjectOptJSONObject.optString("requestId", BuildConfig.FLAVOR);
        Context context = this.appContext;
        if (context == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ahf(strOptString, response, this, strOptString2, context, null), 3, null);
    }

    private final void bcllp(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString("oldPath", BuildConfig.FLAVOR);
        String strOptString2 = payload.optString(Nj.KEY_NEW_NAME, BuildConfig.FLAVOR);
        String strOptString3 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new aitdjevuve(strOptString, strOptString2, response, strOptString3, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", ccudb(strOptString3));
        }
    }

    private final void bd(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString(Nj.KEY_PATH, "/sdcard");
        String strOptString2 = payload.optString("keyword", BuildConfig.FLAVOR);
        String strOptString3 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ajdxikfuw(strOptString, strOptString2, response, strOptString3, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString3);
            response.adwzbugqk("file_response", ccudb(strOptString3));
        }
    }

    private final void bej(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ajlywc(payload.optString("requestId", BuildConfig.FLAVOR), response, null), 3, null);
    }

    private final void bfbyn(JSONObject payload, Wl response) {
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject(Nj.KEY_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            payload = jSONObjectOptJSONObject;
        }
        String strOptString = payload.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        String strOptString2 = payload.optString("data", BuildConfig.FLAVOR);
        String strOptString3 = payload.optString(Nj.KEY_NAME, BuildConfig.FLAVOR);
        String strOptString4 = payload.optString("requestId", BuildConfig.FLAVOR);
        if (bypu()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ajquo(strOptString, strOptString2, strOptString4, strOptString3, response, null), 3, null);
        } else {
            Intrinsics.checkNotNull(strOptString4);
            response.adwzbugqk("file_response", ccudb(strOptString4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean bfg(String src, String dst) {
        File file = new File(src);
        if (!file.exists()) {
            return false;
        }
        FilesKt__UtilsKt.copyTo$default(file, new File(dst), true, 0, 4, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean bidzel(String path) {
        Context context;
        File file = new File(path);
        if (!file.exists()) {
            return false;
        }
        boolean zDeleteRecursively = file.isDirectory() ? FilesKt.deleteRecursively(file) : file.delete();
        if (zDeleteRecursively && (context = this.appContext) != null) {
            try {
                MediaScannerConnection.scanFile(context, new String[]{path}, null, null);
            } catch (Exception unused) {
            }
            try {
                context.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_data=?", new String[]{path});
            } catch (Exception unused2) {
            }
        }
        return zDeleteRecursively;
    }

    private final void bjbfx(JSONObject payload, Wl response) {
        Wl wl;
        String strOptString = payload.optString(Nj.KEY_ACTION);
        String strOptString2 = payload.optString(Nj.KEY_PATH, BuildConfig.FLAVOR);
        if (strOptString == null) {
            wl = response;
        } else {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1335458389) {
                if (iHashCode != -934594754) {
                    if (iHashCode != 3208) {
                        if (iHashCode == 3463 && strOptString.equals(Nj.ACT_LS)) {
                            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ajtwyktop(strOptString2, response, null), 3, null);
                            return;
                        }
                    } else if (strOptString.equals(Nj.ACT_DL)) {
                        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new aklt(strOptString2, response, null), 3, null);
                        return;
                    }
                } else if (strOptString.equals(Nj.ACT_RENAME)) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ap(strOptString2, payload.optString(Nj.KEY_NEW_NAME, BuildConfig.FLAVOR), response, null), 3, null);
                    return;
                }
                wl = response;
            } else {
                wl = response;
                if (strOptString.equals(Nj.ACT_DELETE)) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new anhzavru(strOptString2, wl, null), 3, null);
                    return;
                }
            }
        }
        Hb.aatfw.afsjusblk(afx, "收到未知文件指令: " + strOptString);
        wl.adwzbugqk(Nj.FILES, bsocljmojg(this, "Unknown file action: " + strOptString, null, 2, null));
        Unit unit = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject bjszptugg(String downloadUrl, String targetPath) throws IOException {
        JSONObject jSONObject = new JSONObject();
        URLConnection uRLConnectionOpenConnection = new URL(downloadUrl).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(300000);
        try {
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                jSONObject.put("error", "服务器返回错误: " + responseCode);
                httpURLConnection.disconnect();
                return jSONObject;
            }
            File file = new File(targetPath);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
                    long j = 0;
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        j += (long) i;
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStream, null);
                    Context context = this.appContext;
                    if (context != null) {
                        try {
                            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, null, null);
                        } catch (Exception unused) {
                        }
                    }
                    jSONObject.put(Nj.KEY_SUCCESS, true);
                    jSONObject.put(Nj.KEY_PATH, targetPath);
                    jSONObject.put(Nj.KEY_SIZE, j);
                    jSONObject.put("sizeFormatted", btzcnjle(j));
                    httpURLConnection.disconnect();
                    return jSONObject;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject bolzggiu(String msg, String requestId) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_TYPE, "error");
        jSONObject.put("error", msg);
        if (requestId.length() > 0) {
            jSONObject.put("requestId", requestId);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject bqyxran(Throwable t, String requestId) {
        String message = t.getMessage();
        if (message == null) {
            message = "未知错误";
        }
        return bolzggiu(message, requestId);
    }

    public static /* synthetic */ JSONObject bsocljmojg(C0247d4 c0247d4, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        return c0247d4.bolzggiu(str, str2);
    }

    public static /* synthetic */ JSONObject bsu(C0247d4 c0247d4, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = BuildConfig.FLAVOR;
        }
        return c0247d4.bqyxran(th, str);
    }

    private final String btzcnjle(long bytes) {
        if (bytes <= 0) {
            return "0 B";
        }
        double d = bytes;
        int iLog10 = (int) (Math.log10(d) / Math.log10(1024.0d));
        String str = String.format("%.2f %s", Arrays.copyOf(new Object[]{Double.valueOf(d / Math.pow(1024.0d, iLog10)), new String[]{"B", "KB", "MB", "GB", "TB"}[iLog10]}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String bvkuyawo(String fileName) {
        String lowerCase = StringsKt.bqyxran(fileName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension != null) {
            return mimeTypeFromExtension;
        }
        switch (lowerCase.hashCode()) {
            case 1827:
                return !lowerCase.equals("7z") ? "*/*" : "application/x-7z-compressed";
            case 3669:
                return !lowerCase.equals("sh") ? "*/*" : "text/plain";
            case 96796:
                return lowerCase.equals("apk") ? "application/vnd.android.package-archive" : "*/*";
            case 104420:
                return !lowerCase.equals("ini") ? "*/*" : "text/plain";
            case 107332:
                return !lowerCase.equals("log") ? "*/*" : "text/plain";
            case 108184:
                return !lowerCase.equals("mkv") ? "*/*" : "video/x-matroska";
            case 112675:
                return !lowerCase.equals("rar") ? "*/*" : "application/x-rar-compressed";
            case 3059492:
                return !lowerCase.equals("conf") ? "*/*" : "text/plain";
            default:
                return "*/*";
        }
    }

    private final boolean bypu() {
        Context context = this.appContext;
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return Q8.acgpossk(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    public final JSONObject ccffgn(String path, boolean showHidden) throws JSONException {
        File file = new File(path);
        if (!file.exists()) {
            throw new IllegalArgumentException("路径不存在");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("不是目录");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new SecurityException("无法读取目录内容，请检查权限");
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (showHidden) {
                arrayList.add(file2);
            } else {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (!StringsKt.bidzel(name, ".")) {
                    arrayList.add(file2);
                }
            }
        }
        List<File> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new aqgh(new apnge()));
        JSONArray jSONArray = new JSONArray();
        for (File file3 : listSortedWith) {
            Intrinsics.checkNotNull(file3);
            jSONArray.put(ap(file3));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_PATH, path);
        jSONObject.put("files", jSONArray);
        jSONObject.put("count", jSONArray.length());
        String parent = file.getParent();
        if (parent == null) {
            parent = "/";
        }
        jSONObject.put("parentPath", parent);
        return jSONObject;
    }

    private final JSONObject ccudb(String requestId) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", "需要存储权限");
        jSONObject.put("needPermission", true);
        if (requestId.length() > 0) {
            jSONObject.put("requestId", requestId);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject ccuvjvbsoz(String path) throws JSONException {
        File file = new File(path);
        if (!file.exists()) {
            throw new IllegalArgumentException("文件不存在");
        }
        if (file.length() > 52428800) {
            throw new IllegalArgumentException(rdhgeljl.acgpossk("文件过大，最大支持 ", btzcnjle(52428800L)).toString());
        }
        String strEncodeToString = Base64.encodeToString(FilesKt.readBytes(file), 2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_PATH, path);
        jSONObject.put("data", strEncodeToString);
        jSONObject.put(Nj.KEY_SIZE, file.length());
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        jSONObject.put("mimeType", bvkuyawo(name));
        jSONObject.put(Nj.KEY_NAME, file.getName());
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ccxzei(String oldPath, String newName) {
        File file = new File(oldPath);
        if (file.exists()) {
            return file.renameTo(new File(file.getParent(), newName));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject ces(String path, String base64Data) throws JSONException {
        File file = new File(path);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        byte[] bArrDecode = Base64.decode(base64Data, 0);
        Intrinsics.checkNotNull(bArrDecode);
        FilesKt.writeBytes(file, bArrDecode);
        Context context = this.appContext;
        if (context != null) {
            try {
                MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, null, null);
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_SUCCESS, true);
        jSONObject.put(Nj.KEY_PATH, path);
        jSONObject.put(Nj.KEY_SIZE, bArrDecode.length);
        jSONObject.put("sizeFormatted", btzcnjle(bArrDecode.length));
        return jSONObject;
    }

    private final JSONArray cffijftn(String rootPath, String keyword, int maxResults) {
        JSONArray jSONArray = new JSONArray();
        File file = new File(rootPath);
        if (file.exists() && file.isDirectory()) {
            String lowerCase = keyword.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            cgdldbywkz(file, lowerCase, jSONArray, maxResults);
        }
        return jSONArray;
    }

    public static /* synthetic */ JSONArray cfqzbizuf(C0247d4 c0247d4, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 100;
        }
        return c0247d4.cffijftn(str, str2, i);
    }

    private final void cgdldbywkz(File dir, String keyword, JSONArray out, int limit) {
        if (out.length() >= limit) {
            return;
        }
        try {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (out.length() >= limit) {
                        return;
                    }
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String lowerCase = name.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt.afiwz(lowerCase, keyword)) {
                        Intrinsics.checkNotNull(file);
                        out.put(ap(file));
                    }
                    if (file.isDirectory()) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.bidzel(name2, ".")) {
                            Intrinsics.checkNotNull(file);
                            cgdldbywkz(file, keyword, out, limit);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject cgokpq() throws JSONException {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        long totalSpace = externalStorageDirectory.getTotalSpace();
        long freeSpace = externalStorageDirectory.getFreeSpace();
        long j = totalSpace - freeSpace;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_TOTAL, totalSpace);
        jSONObject.put("totalFormatted", btzcnjle(totalSpace));
        jSONObject.put("free", freeSpace);
        jSONObject.put("freeFormatted", btzcnjle(freeSpace));
        jSONObject.put("used", j);
        jSONObject.put("usedFormatted", btzcnjle(j));
        jSONObject.put("usedPercent", totalSpace > 0 ? (j * ((long) 100)) / totalSpace : 0L);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject cgr(Context context, String path, String uploadUrl, String requestId) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        File file = new File(path);
        if (!file.exists()) {
            jSONObject.put("error", "文件不存在");
            return jSONObject;
        }
        if (file.length() > 52428800) {
            jSONObject.put("error", "文件过大，最大支持 " + btzcnjle(52428800L));
            return jSONObject;
        }
        StringBuilder sbAjtwyktop = AbstractC0506ke.ajtwyktop(uploadUrl, "?requestId=");
        sbAjtwyktop.append(URLEncoder.encode(requestId, "UTF-8"));
        sbAjtwyktop.append("&fileName=");
        sbAjtwyktop.append(URLEncoder.encode(file.getName(), "UTF-8"));
        sbAjtwyktop.append("&path=");
        sbAjtwyktop.append(URLEncoder.encode(path, "UTF-8"));
        sbAjtwyktop.append("&mimeType=");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sbAjtwyktop.append(URLEncoder.encode(bvkuyawo(name), "UTF-8"));
        String string = sbAjtwyktop.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        URLConnection uRLConnectionOpenConnection = new URL(string).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(file.length()));
        httpURLConnection.setRequestProperty("X-K", uxtbqvaye.aatfw.abwuff(context));
        String strAatfw = Xl.INSTANCE.aatfw();
        if (strAatfw.length() > 0) {
            httpURLConnection.setRequestProperty("X-T", strAatfw);
        }
        httpURLConnection.setFixedLengthStreamingMode(file.length());
        httpURLConnection.setConnectTimeout(120000);
        httpURLConnection.setReadTimeout(600000);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, ConstantsKt.DEFAULT_BUFFER_SIZE);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(fileInputStream, th);
                            throw th;
                        }
                    }
                    bufferedOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (httpURLConnection.getResponseCode() == 200) {
                        jSONObject.put(Nj.KEY_SUCCESS, true);
                    } else {
                        jSONObject.put("error", "上传失败: " + httpURLConnection.getResponseCode());
                    }
                    httpURLConnection.disconnect();
                    return jSONObject;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    @Override // z.Z3
    public Set<String> aatfw() {
        return this.supportedCommands;
    }

    @Override // z.Z3
    public void abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // z.Z3
    public void acgpossk(String command, JSONObject payload, Wl response) throws JSONException {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!ccde()) {
            Hb.aatfw.afsjusblk(afx, "文件管理功能未启用");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", "文件管理功能未启用");
            Unit unit = Unit.INSTANCE;
            response.adwzbugqk("file_error", jSONObject);
        }
        switch (command.hashCode()) {
            case -1877697650:
                if (command.equals("FILE_CREATE_FOLDER")) {
                    aqgh(payload, response);
                    break;
                }
                break;
            case -1798678687:
                if (command.equals("FILE_RENAME")) {
                    bcllp(payload, response);
                    break;
                }
                break;
            case -1770420789:
                if (command.equals("FILE_SEARCH")) {
                    bd(payload, response);
                    break;
                }
                break;
            case -1702679004:
                if (command.equals("FILE_UPLOAD")) {
                    bfbyn(payload, response);
                    break;
                }
                break;
            case -1055900892:
                if (command.equals("FILE_DOWNLOAD_FROM_SERVER")) {
                    awabjxeyau(payload, response);
                    break;
                }
                break;
            case -28153877:
                if (command.equals("FILE_DOWNLOAD")) {
                    avhryddcoh(payload, response);
                    break;
                }
                break;
            case 1547531:
                if (command.equals(Nj.FILES)) {
                    bjbfx(payload, response);
                }
                break;
            case 854609397:
                if (command.equals("FILE_STORAGE_INFO")) {
                    bej(payload, response);
                    break;
                }
                break;
            case 1499365464:
                if (command.equals("FILE_COPY")) {
                    apnge(payload, response);
                    break;
                }
                break;
            case 1499627905:
                if (command.equals("FILE_LIST")) {
                    ayfrdqeyh(payload, response);
                    break;
                }
                break;
            case 1499663540:
                if (command.equals("FILE_MOVE")) {
                    ayvgesiiaw(payload, response);
                    break;
                }
                break;
            case 1499723565:
                if (command.equals("FILE_OPEN")) {
                    bbsaicu(payload, response);
                    break;
                }
                break;
            case 2095424974:
                if (command.equals("FILE_DELETE")) {
                    atann(payload, response);
                    break;
                }
                break;
            case 2121632860:
                if (command.equals("FILE_DOWNLOAD_HTTP")) {
                    ay(payload, response);
                    break;
                }
                break;
        }
    }

    @Override // z.Z3
    public boolean adwzbugqk() {
        return this.appContext != null;
    }

    @Override // z.Z3
    /* JADX INFO: renamed from: afiwz, reason: from getter */
    public String getModuleId() {
        return this.moduleId;
    }

    public final boolean ccde() {
        Context context = this.appContext;
        if (context == null) {
            return true;
        }
        return uxtbqvaye.aatfw.aqgh(context);
    }

    @Override // z.Z3
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.appContext = null;
    }
}
