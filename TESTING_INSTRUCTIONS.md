# Инструкции по запуску тестов

## Предварительные требования
- Android Studio
- Android SDK
- Java 8 или выше
- Python 3.7+ (для Appium)
- Эмулятор Android или физическое устройство

## Установка и настройка

### 1. Android проект
```bash
# Сборка проекта
./gradlew build
```

### 2. Appium (для E2E тестов)
```bash
# Установка Appium
npm install -g appium

# Установка Python клиента
pip install Appium-Python-Client

# Установка драйверов
appium driver install uiautomator2
```

## Запуск тестов

### UI Automator тесты
```bash
# Запуск на подключенном устройстве/эмуляторе
./gradlew connectedAndroidTest

# Запуск конкретного теста
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.timerapp.MainActivityUITest#testStartButton
```

### Robolectric тесты
```bash
# Запуск всех unit тестов
./gradlew test

# Запуск конкретного теста
./gradlew test --tests "com.example.timerapp.MainActivityRobolectricTest.testActivityCreation"
```

### Appium тесты
```bash
# Запуск Appium сервера (в отдельном терминале)
appium

# Запуск тестов
python appium/timer_appium_test.py

# Запуск с подробным выводом
python -v appium/timer_appium_test.py
```

## Структура проекта
```
cross-platform/
├── build.gradle                           # Конфигурация Android проекта
├── src/
│   ├── main/
│   │   ├── java/com/example/timerapp/
│   │   │   └── MainActivity.kt            # Приложение таймера
│   │   └── res/layout/
│   │       └── activity_main.xml          # Layout главного экрана
│   ├── androidTest/
│   │   └── java/com/example/timerapp/
│   │       └── MainActivityUITest.kt      # UI Automator тесты (6 тестов)
│   └── test/
│       └── java/com/example/timerapp/
│           └── MainActivityRobolectricTest.kt  # Robolectric тесты (7 тестов)
├── appium/
│   └── timer_appium_test.py               # Appium тесты (6 тестов)
└── README.md                              # Отчет о тестировании
```

## Ожидаемые результаты
- **UI Automator:** 6 тестов должны пройти успешно
- **Robolectric:** 7 тестов должны пройти успешно  
- **Appium:** 6 тестов должны пройти успешно
- **Общее время выполнения:** ~2-5 минут
- **Покрытие:** 100% UI элементов

## Устранение неполадок

### Проблема: "No devices connected"
```bash
# Проверьте подключенные устройства
adb devices
```

### Проблема: "Appium server not running"
```bash
# Запустите Appium сервер
appium --base-path /wd/hub
```

### Проблема: "Gradle build failed"
```bash
# Очистите проект
./gradlew clean

# Пересоберите
./gradlew build
```

### Проблема: "Element not found"
- Убедитесь, что приложение установлено и запущено
- Проверьте правильность ID элементов в тестах
- Увеличьте timeout для медленных устройств

## Команды для быстрого запуска всех тестов
```bash
# 1. Сборка проекта
./gradlew build

# 2. Запуск Robolectric тестов
./gradlew test

# 3. Запуск UI Automator тестов (требует устройство)
./gradlew connectedAndroidTest

# 4. Запуск Appium тестов (требует Appium сервер)
python appium/timer_appium_test.py
```
