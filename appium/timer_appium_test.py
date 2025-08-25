from appium import webdriver
from appium.options.android import UiAutomator2Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
import unittest
import time

class TimerAppiumTest(unittest.TestCase):
    
    def setUp(self):
        # Конфигурация для Android
        options = UiAutomator2Options()
        options.platform_name = 'Android'
        options.platform_version = '16'
        options.device_name = 'Pixel 7 Pro'
        options.automation_name = 'UiAutomator2'
        options.app_package = 'com.example.timerapp'
        options.app_activity = 'com.example.timerapp.MainActivity'
        options.no_reset = True
        
        self.driver = webdriver.Remote('http://localhost:4723/wd/hub', options=options)
        self.wait = WebDriverWait(self.driver, 10)
    
    def tearDown(self):
        if self.driver:
            self.driver.quit()
    
    def test_timer_display_elements(self):
        """Тест отображения элементов таймера"""
        # Проверяем наличие всех элементов UI
        timer_text = self.wait.until(
            EC.presence_of_element_located((By.ID, "com.example.timerapp:id/timerTextView"))
        )
        self.assertEqual(timer_text.text, "00:00")
        
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        self.assertTrue(input_field.is_displayed())
        
        start_button = self.driver.find_element(By.ID, "com.example.timerapp:id/startButton")
        self.assertTrue(start_button.is_displayed())
        
        stop_button = self.driver.find_element(By.ID, "com.example.timerapp:id/stopButton")
        self.assertTrue(stop_button.is_displayed())
        
        reset_button = self.driver.find_element(By.ID, "com.example.timerapp:id/resetButton")
        self.assertTrue(reset_button.is_displayed())
    
    def test_time_input_functionality(self):
        """Тест ввода времени"""
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        input_field.clear()
        input_field.send_keys("60")
        
        # Проверяем, что текст введен
        self.assertEqual(input_field.text, "60")
    
    def test_start_button_functionality(self):
        """Тест кнопки Start"""
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        start_button = self.driver.find_element(By.ID, "com.example.timerapp:id/startButton")
        
        # Вводим время
        input_field.clear()
        input_field.send_keys("30")
        
        # Нажимаем Start
        start_button.click()
        
        # Проверяем, что таймер запустился
        timer_text = self.driver.find_element(By.ID, "com.example.timerapp:id/timerTextView")
        self.assertEqual(timer_text.text, "00:30")
    
    def test_stop_button_functionality(self):
        """Тест кнопки Stop"""
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        start_button = self.driver.find_element(By.ID, "com.example.timerapp:id/startButton")
        stop_button = self.driver.find_element(By.ID, "com.example.timerapp:id/stopButton")
        
        # Запускаем таймер
        input_field.clear()
        input_field.send_keys("45")
        start_button.click()
        
        # Останавливаем таймер
        stop_button.click()
        
        # Проверяем, что таймер остановился
        timer_text = self.driver.find_element(By.ID, "com.example.timerapp:id/timerTextView")
        self.assertEqual(timer_text.text, "00:45")
    
    def test_reset_button_functionality(self):
        """Тест кнопки Reset"""
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        start_button = self.driver.find_element(By.ID, "com.example.timerapp:id/startButton")
        reset_button = self.driver.find_element(By.ID, "com.example.timerapp:id/resetButton")
        
        # Запускаем таймер
        input_field.clear()
        input_field.send_keys("20")
        start_button.click()
        
        # Сбрасываем таймер
        reset_button.click()
        
        # Проверяем сброс
        timer_text = self.driver.find_element(By.ID, "com.example.timerapp:id/timerTextView")
        self.assertEqual(timer_text.text, "00:00")
        
        # Проверяем, что поле ввода очищено
        self.assertEqual(input_field.text, "")
    
    def test_button_state_changes(self):
        """Тест изменения состояний кнопок"""
        start_button = self.driver.find_element(By.ID, "com.example.timerapp:id/startButton")
        stop_button = self.driver.find_element(By.ID, "com.example.timerapp:id/stopButton")
        input_field = self.driver.find_element(By.ID, "com.example.timerapp:id/inputEditText")
        
        # Изначально Start активна, Stop неактивна
        self.assertTrue(start_button.is_enabled())
        self.assertFalse(stop_button.is_enabled())
        
        # Запускаем таймер
        input_field.clear()
        input_field.send_keys("10")
        start_button.click()
        
        # Теперь Start неактивна, Stop активна
        self.assertFalse(start_button.is_enabled())
        self.assertTrue(stop_button.is_enabled())

if __name__ == '__main__':
    unittest.main()
