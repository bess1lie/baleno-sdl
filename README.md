# Baleno SDL

![BALENO SDL](docs/images/wordmark.svg)

**Native Suzuki SDL diagnostics for Suzuki Baleno.**

Специализированная диагностика Suzuki Baleno через штатный протокол SDL. Этот каталог —
**публичный кандидат** на базе независимо подтверждённых материалов. Он не содержит
upstream-кода `thatdevsherry/suzuki_sdl` и не заявляет лицензию до урегулирования прав.

## Что здесь есть сейчас

- независимая спецификация подтверждённых фактов протокола;
- независимое Kotlin-ядро кадров: сборка, длина, checksum, разбор;
- независимый Python CLI для проверки кадров;
- Kotlin/JUnit и Python/unittest наборы тестов;
- техническая документация и реальные скриншоты исходного приложения;
- Third-party notices с описанием правового блокера.

## Что пока НЕ реализовано

Полная диагностика ЭБУ, декодирование параметров, DTC и расчёт расхода из live-данных.
Причины: адреса и формулы декодирования в старом прототипе восходят к upstream без
лицензии, а независимых доказательств для них пока недостаточно. См.
[INDEPENDENT_SPEC.md](docs/protocol/INDEPENDENT_SPEC.md).

## Для чего появился проект

Приложение создавалось для отца: чтобы он мог самостоятельно проверять основные
параметры Suzuki Baleno и реже обращаться к дорогостоящей диагностике по бытовым
вопросам. Эта история сохраняется, но не подменяет техническую достоверность.

## Галерея (реальные скриншоты исходного прототипа)

Кадры с показаниями сняты во встроенном демо-режиме **без подключения к ЭБУ**.
Dashboard показывает «Не подключено», reports — пустое состояние.

| Кокпит, альбомный режим | Кокпит, тёмная тема |
|---|---|
| <img src="docs/screenshots/cockpit-landscape-demo.png" width="420" alt="Cockpit landscape demo"> | <img src="docs/screenshots/cockpit-demo.png" width="260" alt="Cockpit dark demo"> |

| Live Data (демо) | Настройки |
|---|---|
| <img src="docs/screenshots/live-data-demo.png" width="260" alt="Live data demo"> | <img src="docs/screenshots/settings.png" width="260" alt="Settings"> |

Подробности — [docs/screenshots/README.md](docs/screenshots/README.md).

## Протокол

Подтверждённые факты: SDL, FTDI USB-UART, 7812 бод, кадр
`[HEADER][LENGTH][DATA][CHECKSUM]`, checksum `(-sum(bytes)) & 0xFF`, отдельные группы
опроса и DTC. Историческая проверка связана с G13BB и ЭБУ 33920-65GP; текущий расчётный
профиль исходного Android-прототипа — G16B. Разделение описано в
[INDEPENDENT_SPEC.md](docs/protocol/INDEPENDENT_SPEC.md).

## Архитектура

[docs/architecture/overview.md](docs/architecture/overview.md).

## Установка и проверка

```bash
# Python tests
python3 -m unittest discover -s tools/tests -v
python3 tools/frame_check.py 1003ed 1306040508d6

# Kotlin tests (needs local JDK17/Gradle8.7; toolchain is not in the repository)
export JAVA_HOME=/mnt/DATA/suzuki/toolchain/jdk17
export PATH=$JAVA_HOME/bin:$PATH
GRADLE_USER_HOME=/mnt/DATA/suzuki/.gradle \
  /mnt/DATA/suzuki/toolchain/gradle87/gradle-8.7/bin/gradle :protocol:test --offline
```

## Ограничения

- Нет лицензии: публикация заблокирована до урегулирования прав на upstream.
- Нет декодирования параметров, DTC и live-расхода.
- Нет Perl/Python upstream-скриптов и старых APK.
- Скриншоты демонстрационные, не являются показаниями реального авто.

## Документация

- [Independent specification](docs/protocol/INDEPENDENT_SPEC.md)
- [Architecture](docs/architecture/overview.md)
- [Screenshots](docs/screenshots/README.md)
- [Roadmap](ROADMAP.md)
- [Third-party notices](THIRD_PARTY_NOTICES.md)

## License

Лицензия не объявлена. Не считайте репозиторий MIT/Apache/open-source.
