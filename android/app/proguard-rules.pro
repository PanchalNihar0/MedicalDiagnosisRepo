# Add project specific ProGuard rules here.
# Keep Retrofit and Gson models
-keepattributes Signature
-keepattributes *Annotation*

# Retrofit
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }

# Gson
-keep class com.mediscreen.data.model.** { *; }
