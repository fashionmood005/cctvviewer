-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**

-keepattributes Signature, InnerClasses, EnclosingMethod
-keepclassmembers class kotlinx.coroutines.** { volatile <fields>; }
-keepclassmembers class com.acme.cctvviewer.** { *; }
