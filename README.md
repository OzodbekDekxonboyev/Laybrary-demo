# Kutubxona boshqaruv tizimi

Java 17+ va PostgreSQL asosidagi desktop ilova. Interfeys Swing’da, ma'lumotlar qatlami Spring JDBC (`JdbcTemplate`) va Spring annotatsiyalari (`@Repository`, `@Service`, `@Component`) orqali qurilgan. Talabalar katalogdan foydalanadi, kitob oladi va qaytaradi; xodim hamda administrator katalog, foydalanuvchilar va hisobotlarni boshqaradi.

## Ishga tushirish

1. PostgreSQL o'rnating va `library_db` nomli bo'sh ma'lumotlar bazasini yarating.
2. PostgreSQL foydalanuvchisi va ulanish sozlamalarini muhit o'zgaruvchilarida belgilang. PowerShell misoli:

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5432/library_db'
$env:DB_USERNAME = 'postgres'
$env:DB_PASSWORD = 'parolingiz'
$env:INIT_ADMIN_LOGIN = 'admin'
$env:INIT_ADMIN_PASSWORD = 'xavfsiz-vaqtinchalik-parol'
```

`INIT_ADMIN_LOGIN` va `INIT_ADMIN_PASSWORD` birinchi ishga tushirishda boshlang'ich administrator yaratadi; maxfiy qiymatlar manba kodida saqlanmaydi. `INIT_ADMIN_NAME`, `INIT_ADMIN_SURNAME` va `INIT_ADMIN_PHONE` ixtiyoriy sozlamalardir.

3. Maven yordamida testlarni ishga tushiring va desktop ilovani boshlang:

```text
mvn test
mvn exec:java -Dexec.mainClass=demo.uz.Main
```

Jadvallar birinchi ishga tushganda avtomatik yaratiladi. `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` ko'rsatilmasa, koddagi standart qiymatlar `library_db`, `postgres` va bo'sh paroldir; amaliy muhitda o'zingizga mos qiymatlarni kiriting.

## Ma'lumotlar yaxlitligi qoidalari

- Har bir kitob bir vaqtda faqat bitta faol foydalanuvchiga beriladi.
- Kitob va kategoriyalar mantiqiy o'chiriladi, shu sababli berish tarixi saqlanib qoladi.
- Parollar PBKDF2-HMAC-SHA256 va tasodifiy salt bilan xeshlanadi; eski MD5 xeshi tekshiruvdan o'tsa, muvaffaqiyatli kirishda yangilanadi.