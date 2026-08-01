# Qalam AI Studio — Starter

هذا المشروع هو هيكل مبدئي (starter) لتطبيق Qalam AI Studio حسب مواصفات MAS v1.0.

ماذا يحتوي:
- Kotlin + Jetpack Compose
- Hilt DI
- Room (أساس طبقة بيانات)
- واجهة موحدة لمزودات AI (AiProvider)
- نظام بلجن مبسط (Plugin)
- EncryptionManager لاستخدام EncryptedSharedPreferences

خطوات التشغيل:
1. افتح المشروع في Android Studio Bumblebee أو أحدث.
2. قم بالمزامنة (Gradle Sync).
3. شغّل على جهاز أو محاكي Android 10+.

الخطوات التالية الموصى بها:
- ربط محرر Markdown بـ Markwon بشكل كامل عبر AndroidView(TextView) لعرض الـHTML/Spannable الناتج.
- تنفيذ كيان Chapter، StoryBible، DAOs، وميزات البحث الذكي.
- تفعيل تشفير DB (SQLCipher) إن رغبت بحماية كاملة للبيانات المحلية.
- تنفيذ AiProvider connector (مثال: OpenAI) عبر Plugin/Connector منفصلة تطلب موافقة المستخدم على مفاتيحه.
- اختبار شامل، كتابة وحدات اختبار (JUnit + Robolectric) واختبارات UI (Compose Tests).
- إضافة نظام الإصدار/النسخ الاحتياطي المحلي.

إذا تريـد، أستطيع الآن:
- أ) توليد مشروع GitHub جاهز وادراجه في repo إذا أعطيتني owner/repo لرفع الملفات.
- ب) توسيع أجزاء محددة: محرر Markdown متقدم، تشفير قاعدة البيانات، أو مثال Connector لـ OpenAI/GPT.
