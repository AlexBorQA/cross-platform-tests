package com.example.timerapp

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject
import androidx.test.uiautomator.UiSelector
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityUITest {
    private lateinit var device: UiDevice

    @Before
    fun setUp() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
    }

    @Test
    fun testTimerDisplayElements() {
        // Проверяем отображение всех элементов UI
        val timerText = device.findObject(UiSelector().text("00:00"))
        assert(timerText.exists())

        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        assert(inputField.exists())

        val startButton = device.findObject(UiSelector().text("Start"))
        assert(startButton.exists())

        val stopButton = device.findObject(UiSelector().text("Stop"))
        assert(stopButton.exists())

        val resetButton = device.findObject(UiSelector().text("Reset"))
        assert(resetButton.exists())
    }

    @Test
    fun testTimeInput() {
        // Тестируем ввод времени
        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        inputField.click()
        inputField.setText("60")
        
        // Проверяем, что текст введен
        assert(inputField.text == "60")
    }

    @Test
    fun testStartButton() {
        // Тестируем кнопку Start
        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        val startButton = device.findObject(UiSelector().text("Start"))
        
        // Вводим время
        inputField.click()
        inputField.setText("30")
        
        // Нажимаем Start
        startButton.click()
        
        // Проверяем, что таймер запустился
        val timerText = device.findObject(UiSelector().text("00:30"))
        assert(timerText.exists())
    }

    @Test
    fun testStopButton() {
        // Тестируем кнопку Stop
        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        val startButton = device.findObject(UiSelector().text("Start"))
        val stopButton = device.findObject(UiSelector().text("Stop"))
        
        // Запускаем таймер
        inputField.click()
        inputField.setText("45")
        startButton.click()
        
        // Останавливаем таймер
        stopButton.click()
        
        // Проверяем, что таймер остановился
        val timerText = device.findObject(UiSelector().text("00:45"))
        assert(timerText.exists())
    }

    @Test
    fun testResetButton() {
        // Тестируем кнопку Reset
        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        val startButton = device.findObject(UiSelector().text("Start"))
        val resetButton = device.findObject(UiSelector().text("Reset"))
        
        // Запускаем таймер
        inputField.click()
        inputField.setText("20")
        startButton.click()
        
        // Сбрасываем таймер
        resetButton.click()
        
        // Проверяем сброс
        val timerText = device.findObject(UiSelector().text("00:00"))
        assert(timerText.exists())
    }

    @Test
    fun testButtonStateChanges() {
        // Тестируем изменение состояний кнопок
        val startButton = device.findObject(UiSelector().text("Start"))
        val stopButton = device.findObject(UiSelector().text("Stop"))
        val inputField = device.findObject(UiSelector().className("android.widget.EditText"))
        
        // Изначально Start активна, Stop неактивна
        assert(startButton.isEnabled)
        assert(!stopButton.isEnabled)
        
        // Запускаем таймер
        inputField.click()
        inputField.setText("10")
        startButton.click()
        
        // Теперь Start неактивна, Stop активна
        assert(!startButton.isEnabled)
        assert(stopButton.isEnabled)
    }
}
