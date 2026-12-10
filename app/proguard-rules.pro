# =========================================================
#  HelloApk R8 / ProGuard 規則
#  目的：令 release build（R8 壓縮+混淆）可以成功編譯而且行為正確
# =========================================================

# Firestore 用反射按欄位名映射 Record（toObject），混淆欄位名會令數據靜默變預設值，必須保留
-keep class com.example.hello.Record { *; }
-keep class com.example.hello.Record$* { *; }

# Firestore 映射需要泛型簽名
-keepattributes Signature

# Firebase / ML Kit 自帶 consumer rules，呢度只兜底唔好因為缺類別警告而失敗
-dontwarn com.google.firebase.**
-dontwarn com.google.mlkit.**
-dontwarn com.google.android.gms.**
