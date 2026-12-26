# Kutubxona boshqaruv tizimi

Java 17+ va PostgreSQL asosidagi konsol ilovasi. Talabalar katalogni ko'rishi, qidirishi, kitob olishi va qaytarishi mumkin; xodim, administrator hamda hisobot funksiyalari rollar bo'yicha boshqariladi.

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

3. Maven yordamida testlarni ishga tushiring va konsol ilovasini boshlang:

```text
mvn test
mvn exec:java -Dexec.mainClass=demo.uz.Main
```

Jadvallar birinchi ishga tushganda avtomatik yaratiladi. `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` ko'rsatilmasa, koddagi standart qiymatlar `library_db`, `postgres` va bo'sh paroldir; amaliy muhitda o'zingizga mos qiymatlarni kiriting.

## Гол өгөгдлийн дүрэм

- Олон хэрэглэгчээр нэг номын ганц хувь л зэрэг идэвхтэй олгогдоно.
- Ном, категори устгах үйлдэл логик нууцлалт бөгөөд зээлийн түүх үлдэнэ.
- Парол PBKDF2-HMAC-SHA256, random salt ашиглана; хуучин MD5 хэш зөв таарвал амжилттай нэвтрэх үед шинэ хэшээр солигдоно.