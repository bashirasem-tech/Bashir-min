# راهنمای ساخت APK از طریق GitHub با موبایل

1. فایل ZIP پروژه را استخراج نکنید؛ آن را به‌عنوان یک فایل به مخزن GitHub بارگذاری و Commit کنید.
2. در مخزن، از Add file > Create new file استفاده کنید.
3. نام فایل را دقیقاً `.github/workflows/build-apk.yml` بگذارید.
4. محتوای YAML زیر را در فایل بچسبانید و Commit کنید.
5. در تب Actions، اجرای workflow با نام Build Bashir Min APK را آغاز کنید.
6. پس از موفقیت، artifact با نام Bashir-Min-debug-APK را دانلود و از حالت ZIP خارج کنید.
7. فایل `app-debug.apk` را روی گوشی نصب کنید.

توجه: این راهنما از یک workflow استفاده می‌کند که ZIP بارگذاری‌شده را باز می‌کند، فایل‌های پروژه را در مخزن قرار می‌دهد و سپس APK را می‌سازد.
