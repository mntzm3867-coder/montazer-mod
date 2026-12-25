# منتظر

مود ماين كرافت (Fabric) لنسخة 26.4 — بُني عبر ModForge v9.

## الميزات (5)

- **hud** — hud
- **my_car** — vehicle
- **creature_jar** — jar
- **magic_wand** — wand
- **spawn_egg** — egg

## معلومات تقنية

- **Mod ID**: `montazer`
- **Package**: `com.example.montazer`
- **Minecraft**: `26.4`
- **Fabric Loader**: `>= 0.20.1`
- **Fabric API**: `0.169.4+26.4`
- **Java**: 25 (لتشغيل اللعبة) — أدوات البناء تستخدم JDK 25

## البناء يدوياً

```bash
./gradlew build
```
الملف الجاهز للتوزيع يكون في `build/libs/montazer-1.0.0.jar` (تجاهل ملفات `-sources` و `-dev`).

## التثبيت

1. ثبّت [Fabric Loader](https://fabricmc.net/use/).
2. ضع Fabric API وملف هذا المود داخل مجلد `mods`.
