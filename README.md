# بيت الحكمة — تطبيق أندرويد

لعبتك كما هي داخل WebView، مع تضمين Three.js والخطوط (Amiri, Reem Kufi, Aref Ruqaa) داخل التطبيق، فتعمل بلا إنترنت أيضاً.

## بناء ملف APK بدون Android Studio
1. أنشئ مستودعاً جديداً على github.com وارفع محتويات هذا المجلد (بما فيه المجلد المخفي .github).
   إن لم يُرفع .github: Add file ← Create new file، واكتب المسار .github/workflows/build.yml والصق محتواه.
2. افتح تبويب Actions ← Build APK ← Run workflow.
3. بعد دقائق نزّل BaytAlHikma-APK من أسفل صفحة التشغيل، فك الضغط، وثبّت app-debug.apk على جوالك.

## تعديل اللعبة لاحقاً
استبدل app/src/main/assets/www/index.html ثم أعد التشغيل في Actions.
