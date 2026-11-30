/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 Создайте класс TemperatureSensor с закрытыми полями названия, помещения, текущей температуры и допустимого диапазона.
 * 
Реализуйте обновление показания.
Реализуйте получение описания датчика.
При пустом названии, пустом помещении или неверном диапазоне выбрасывайте стандартное исключение Java.
Если новое показание выходит за допустимый диапазон, выбрасывайте стандартное исключение. Например:
     throw new IllegalArgumentException("Температура вне диапазона");
Считайте границы диапазона допустимыми.
Создайте несколько объектов и продемонстрируйте работу каждого метода.
 */
public final class pr4_1 {
    private final String name;
    private final String room;
    private double currentTemperature;
    private final double minTemperature;
    private final double maxTemperature;

    public pr4_1(String name, String room, double currentTemperature, double minTemperature, double maxTemperature) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название датчика не может быть пустым");
        }
        if (room == null || room.trim().isEmpty()) {
            throw new IllegalArgumentException("Название помещения не может быть пустым");
        }
        if (minTemperature > maxTemperature) {
            throw new IllegalArgumentException("Минимальная температура диапазона не может быть больше максимальной");
        }

        this.name = name;
        this.room = room;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;

        updateTemperature(currentTemperature);
    }

    public void updateTemperature(double newTemperature) {
        if (newTemperature < minTemperature || newTemperature > maxTemperature) {
            throw new IllegalArgumentException("Температура вне диапазона");
        }
        this.currentTemperature = newTemperature;
    }

    public String getDescription() {
        return String.format(
            "Датчик '%s' (Помещение: %s) | Текущая температура: %.1f°C | Допустимый диапазон: [%.1f°C .. %.1f°C]",
            name, room, currentTemperature, minTemperature, maxTemperature
        );
    }
    
    public static void main() {
        System.out.println("=== Создание датчиков и получение описания ===");
        pr4_1 livingRoomSensor = new pr4_1("Первый", "Гостиная", 22.5, 18.0, 26.0);
        pr4_1 serverRoomSensor = new pr4_1("Второй", "Серверная", 19.0, 15.0, 22.0);

        System.out.println(livingRoomSensor.getDescription());
        System.out.println(serverRoomSensor.getDescription());

        System.out.println("\n=== Обновление показаний (включая границы диапазона) ===");
        livingRoomSensor.updateTemperature(26.0);
        System.out.println("После обновления (верхняя граница): " + livingRoomSensor.getDescription());

        serverRoomSensor.updateTemperature(15.0);
        System.out.println("После обновления (нижняя граница): " + serverRoomSensor.getDescription());

        System.out.println("\n=== Проверка обработки исключений ===");
        
        // Выход за допустимый диапазон при обновлении
        try {
            livingRoomSensor.updateTemperature(28.5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка обновления: " + e.getMessage());
        }

        // Пустое название датчика
        try {
            pr4_1 var1 = new pr4_1("   ", "Кухня", 21.0, 15.0, 30.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания (название): " + e.getMessage());
        }

        // Пустое помещение
        try {
            pr4_1 var2 = new pr4_1("BME280", "", 21.0, 15.0, 30.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания (помещение): " + e.getMessage());
        }

        // Неверный диапазон (min > max)
        try {
            pr4_1 var3 = new pr4_1("LM35", "Склад", 10.0, 25.0, 10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания (диапазон): " + e.getMessage());
        }
    }
}
